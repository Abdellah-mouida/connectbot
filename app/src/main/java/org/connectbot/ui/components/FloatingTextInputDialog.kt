/*
 * ConnectBot: simple, powerful, open-source SSH client for Android
 * Copyright 2025-2026 Kenny Root
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.connectbot.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.OpenInFull
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.core.content.edit
import androidx.preference.PreferenceManager
import org.connectbot.R
import org.connectbot.service.TerminalBridge
import org.connectbot.ui.theme.motionTween
import org.connectbot.ui.theme.rememberReducedMotion
import org.connectbot.util.rememberTerminalTypefaceResultFromStoredValue
import kotlin.math.roundToInt

private const val PREF_FLOATING_INPUT_X = "floating_input_x"
private const val PREF_FLOATING_INPUT_Y = "floating_input_y"
private const val PREF_FLOATING_INPUT_WIDTH = "floating_input_width"
private const val PREF_FLOATING_INPUT_HEIGHT = "floating_input_height"
private const val DEFAULT_X_RATIO = 0.05f
private const val DEFAULT_Y_RATIO = 0.3f
private const val DEFAULT_WIDTH_RATIO = 0.9f
private const val DEFAULT_HEIGHT_RATIO = 0.25f
private const val MIN_WIDTH_DP = 200f
private const val MIN_HEIGHT_DP = 96f

/**
 * Floating, draggable text input dialog with Compose TextField for full IME support.
 */
@Composable
fun FloatingTextInputDialog(
    bridge: TerminalBridge,
    initialText: String = "",
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val prefs = remember { PreferenceManager.getDefaultSharedPreferences(context) }
    val containerSize = LocalWindowInfo.current.containerSize
    if (containerSize.width == 0 || containerSize.height == 0) return
    val density = LocalDensity.current
    val reducedMotion = rememberReducedMotion()

    val screenWidthPx = containerSize.width.toFloat()
    val screenHeightPx = containerSize.height.toFloat()
    val minWidthPx = with(density) { MIN_WIDTH_DP.dp.toPx() }.coerceAtMost(screenWidthPx)
    val minHeightPx = with(density) { MIN_HEIGHT_DP.dp.toPx() }.coerceAtMost(screenHeightPx)
    val headerHeightDp = 44.dp
    val headerHeightPx = with(density) { headerHeightDp.toPx() }

    val savedX = prefs.getFloat(PREF_FLOATING_INPUT_X, DEFAULT_X_RATIO)
    val savedY = prefs.getFloat(PREF_FLOATING_INPUT_Y, DEFAULT_Y_RATIO)
    val savedWidth = prefs.getFloat(PREF_FLOATING_INPUT_WIDTH, DEFAULT_WIDTH_RATIO)
    val savedHeight = prefs.getFloat(PREF_FLOATING_INPUT_HEIGHT, DEFAULT_HEIGHT_RATIO)

    var windowWidthPx by remember {
        mutableFloatStateOf((screenWidthPx * savedWidth).coerceIn(minWidthPx, screenWidthPx))
    }
    var windowHeightPx by remember {
        mutableFloatStateOf((screenHeightPx * savedHeight).coerceIn(minHeightPx, screenHeightPx))
    }
    var offsetX by remember {
        mutableFloatStateOf((screenWidthPx * savedX).coerceIn(0f, (screenWidthPx - windowWidthPx).coerceAtLeast(0f)))
    }
    var offsetY by remember {
        mutableFloatStateOf((screenHeightPx * savedY).coerceIn(0f, (screenHeightPx - windowHeightPx).coerceAtLeast(0f)))
    }

    var text by remember { mutableStateOf(initialText) }
    val focusRequester = remember { FocusRequester() }
    val terminalTypeface = rememberTerminalTypefaceResultFromStoredValue(bridge.fontFamily).typeface
    val inputFontFamily = remember(terminalTypeface) { FontFamily(terminalTypeface) }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    DisposableEffect(Unit) {
        onDispose {
            prefs.edit {
                putFloat(PREF_FLOATING_INPUT_X, offsetX / screenWidthPx)
                putFloat(PREF_FLOATING_INPUT_Y, offsetY / screenHeightPx)
                putFloat(PREF_FLOATING_INPUT_WIDTH, windowWidthPx / screenWidthPx)
                putFloat(PREF_FLOATING_INPUT_HEIGHT, windowHeightPx / screenHeightPx)
            }
        }
    }

    fun sendText() {
        if (text.isNotEmpty()) {
            bridge.injectString(text)
            text = ""
        }
    }

    val containerShape = RoundedCornerShape(18.dp)

    Popup(
        onDismissRequest = onDismiss,
        properties = PopupProperties(focusable = true),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectDragGestures { _, _ -> }
                },
        ) {
            Column(
                modifier = Modifier
                    .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                    .width(with(density) { windowWidthPx.toDp() })
                    .shadow(16.dp, containerShape)
                    .clip(containerShape)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, containerShape)
                    .animateContentSize(animationSpec = motionTween(180, reducedMotion)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(headerHeightDp)
                        .background(
                            MaterialTheme.colorScheme.surfaceContainerHigh,
                            RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
                        )
                        .pointerInput(screenWidthPx, screenHeightPx) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                offsetX = (offsetX + dragAmount.x).coerceIn(
                                    0f,
                                    (screenWidthPx - windowWidthPx).coerceAtLeast(0f),
                                )
                                offsetY = (offsetY + dragAmount.y).coerceIn(
                                    0f,
                                    (screenHeightPx - windowHeightPx).coerceAtLeast(0f),
                                )
                            }
                        }
                        .padding(start = 14.dp, end = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = stringResource(R.string.terminal_text_input_dialog_title),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                    )

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(44.dp),
                    ) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = stringResource(R.string.button_close),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(with(density) { (windowHeightPx - headerHeightPx).coerceAtLeast(minHeightPx).toDp() }),
                ) {
                    TextField(
                        value = text,
                        onValueChange = { text = it },
                        placeholder = {
                            Text(
                                stringResource(R.string.terminal_text_input_dialog_label),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                        ),
                        textStyle = TextStyle(
                            fontFamily = inputFontFamily,
                            fontSize = 14.sp,
                            letterSpacing = 0.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                        ),
                        visualTransformation = SpecialCharVisualTransformation,
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                        ),
                        shape = RoundedCornerShape(bottomStart = 18.dp),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .focusRequester(focusRequester),
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .background(
                                MaterialTheme.colorScheme.surfaceContainerLow,
                                RoundedCornerShape(bottomEnd = 18.dp),
                            ),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        IconButton(
                            onClick = { sendText() },
                            modifier = Modifier
                                .padding(4.dp)
                                .size(44.dp)
                                .background(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    RoundedCornerShape(14.dp),
                                ),
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.Send,
                                contentDescription = stringResource(R.string.button_send),
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .pointerInput(screenWidthPx, screenHeightPx) {
                                    detectDragGestures { change, dragAmount ->
                                        change.consume()
                                        windowWidthPx = (windowWidthPx + dragAmount.x).coerceIn(
                                            minWidthPx,
                                            (screenWidthPx - offsetX).coerceAtLeast(minWidthPx),
                                        )
                                        windowHeightPx = (windowHeightPx + dragAmount.y).coerceIn(
                                            minHeightPx,
                                            (screenHeightPx - offsetY).coerceAtLeast(minHeightPx),
                                        )
                                    }
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                Icons.Default.OpenInFull,
                                contentDescription = stringResource(R.string.terminal_text_input_resize_handle),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
