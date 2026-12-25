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

package org.connectbot.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import org.connectbot.util.ThemeAccent
import org.connectbot.util.ThemeMode

private data class AccentPalette(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val inversePrimary: Color,
)

private fun accentPaletteFor(accent: ThemeAccent, darkTheme: Boolean): AccentPalette = when (accent) {
    ThemeAccent.DYNAMIC, ThemeAccent.CYAN -> if (darkTheme) {
        AccentPalette(
            primary = md_theme_dark_primary,
            onPrimary = md_theme_dark_onPrimary,
            primaryContainer = md_theme_dark_primaryContainer,
            onPrimaryContainer = md_theme_dark_onPrimaryContainer,
            secondary = md_theme_dark_secondary,
            onSecondary = md_theme_dark_onSecondary,
            secondaryContainer = md_theme_dark_secondaryContainer,
            onSecondaryContainer = md_theme_dark_onSecondaryContainer,
            tertiary = md_theme_dark_tertiary,
            onTertiary = md_theme_dark_onTertiary,
            inversePrimary = md_theme_dark_inversePrimary,
        )
    } else {
        AccentPalette(
            primary = md_theme_light_primary,
            onPrimary = md_theme_light_onPrimary,
            primaryContainer = md_theme_light_primaryContainer,
            onPrimaryContainer = md_theme_light_onPrimaryContainer,
            secondary = md_theme_light_secondary,
            onSecondary = md_theme_light_onSecondary,
            secondaryContainer = md_theme_light_secondaryContainer,
            onSecondaryContainer = md_theme_light_onSecondaryContainer,
            tertiary = md_theme_light_tertiary,
            onTertiary = md_theme_light_onTertiary,
            inversePrimary = md_theme_light_inversePrimary,
        )
    }

    ThemeAccent.EMERALD -> if (darkTheme) {
        AccentPalette(
            primary = Color(0xFF34D399),
            onPrimary = Color(0xFF003825),
            primaryContainer = Color(0xFF065F46),
            onPrimaryContainer = Color(0xFFD1FAE5),
            secondary = Color(0xFF6EE7B7),
            onSecondary = Color(0xFF003825),
            secondaryContainer = Color(0xFF064E3B),
            onSecondaryContainer = Color(0xFFA7F3D0),
            tertiary = Color(0xFF2DD4BF),
            onTertiary = Color(0xFF003731),
            inversePrimary = Color(0xFF059669),
        )
    } else {
        AccentPalette(
            primary = Color(0xFF059669),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD1FAE5),
            onPrimaryContainer = Color(0xFF022C22),
            secondary = Color(0xFF0D9488),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFCCFBF1),
            onSecondaryContainer = Color(0xFF042F2E),
            tertiary = Color(0xFF10B981),
            onTertiary = Color(0xFFFFFFFF),
            inversePrimary = Color(0xFF34D399),
        )
    }

    ThemeAccent.VIOLET -> if (darkTheme) {
        AccentPalette(
            primary = Color(0xFFA78BFA),
            onPrimary = Color(0xFF251254),
            primaryContainer = Color(0xFF4C1D95),
            onPrimaryContainer = Color(0xFFEDE9FE),
            secondary = Color(0xFFC4B5FD),
            onSecondary = Color(0xFF241352),
            secondaryContainer = Color(0xFF3B0764),
            onSecondaryContainer = Color(0xFFDDD6FE),
            tertiary = Color(0xFFF472B6),
            onTertiary = Color(0xFF4A0729),
            inversePrimary = Color(0xFF7C3AED),
        )
    } else {
        AccentPalette(
            primary = Color(0xFF7C3AED),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFEDE9FE),
            onPrimaryContainer = Color(0xFF2E1065),
            secondary = Color(0xFF6D28D9),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFDDD6FE),
            onSecondaryContainer = Color(0xFF2E1065),
            tertiary = Color(0xFFDB2777),
            onTertiary = Color(0xFFFFFFFF),
            inversePrimary = Color(0xFFA78BFA),
        )
    }

    ThemeAccent.AMBER -> if (darkTheme) {
        AccentPalette(
            primary = Color(0xFFFBBF24),
            onPrimary = Color(0xFF3F2800),
            primaryContainer = Color(0xFF78350F),
            onPrimaryContainer = Color(0xFFFEF3C7),
            secondary = Color(0xFFFCD34D),
            onSecondary = Color(0xFF3D2700),
            secondaryContainer = Color(0xFF713F12),
            onSecondaryContainer = Color(0xFFFDE68A),
            tertiary = Color(0xFFFB923C),
            onTertiary = Color(0xFF431A00),
            inversePrimary = Color(0xFFD97706),
        )
    } else {
        AccentPalette(
            primary = Color(0xFFB45309),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFFEF3C7),
            onPrimaryContainer = Color(0xFF451A03),
            secondary = Color(0xFFD97706),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDE68A),
            onSecondaryContainer = Color(0xFF451A03),
            tertiary = Color(0xFFEA580C),
            onTertiary = Color(0xFFFFFFFF),
            inversePrimary = Color(0xFFFBBF24),
        )
    }

    ThemeAccent.CORAL -> if (darkTheme) {
        AccentPalette(
            primary = Color(0xFFFB7185),
            onPrimary = Color(0xFF4C0519),
            primaryContainer = Color(0xFF881337),
            onPrimaryContainer = Color(0xFFFFE4E6),
            secondary = Color(0xFFFDA4AF),
            onSecondary = Color(0xFF4C0519),
            secondaryContainer = Color(0xFF701A34),
            onSecondaryContainer = Color(0xFFFECDD3),
            tertiary = Color(0xFFFB923C),
            onTertiary = Color(0xFF431A00),
            inversePrimary = Color(0xFFE11D48),
        )
    } else {
        AccentPalette(
            primary = Color(0xFFE11D48),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFFFE4E6),
            onPrimaryContainer = Color(0xFF4C0519),
            secondary = Color(0xFFBE123C),
            onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFECDD3),
            onSecondaryContainer = Color(0xFF4C0519),
            tertiary = Color(0xFFEA580C),
            onTertiary = Color(0xFFFFFFFF),
            inversePrimary = Color(0xFFFB7185),
        )
    }
}

private fun ColorScheme.withAccent(palette: AccentPalette): ColorScheme = copy(
    primary = palette.primary,
    onPrimary = palette.onPrimary,
    primaryContainer = palette.primaryContainer,
    onPrimaryContainer = palette.onPrimaryContainer,
    secondary = palette.secondary,
    onSecondary = palette.onSecondary,
    secondaryContainer = palette.secondaryContainer,
    onSecondaryContainer = palette.onSecondaryContainer,
    tertiary = palette.tertiary,
    onTertiary = palette.onTertiary,
    inversePrimary = palette.inversePrimary,
)

private fun ColorScheme.withDynamicAccentFrom(dynamic: ColorScheme): ColorScheme = copy(
    primary = dynamic.primary,
    onPrimary = dynamic.onPrimary,
    primaryContainer = dynamic.primaryContainer,
    onPrimaryContainer = dynamic.onPrimaryContainer,
    secondary = dynamic.secondary,
    onSecondary = dynamic.onSecondary,
    secondaryContainer = dynamic.secondaryContainer,
    onSecondaryContainer = dynamic.onSecondaryContainer,
    tertiary = dynamic.tertiary,
    onTertiary = dynamic.onTertiary,
    inversePrimary = dynamic.inversePrimary,
)

private val lightScheme = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    primaryContainer = md_theme_light_primaryContainer,
    onPrimaryContainer = md_theme_light_onPrimaryContainer,
    secondary = md_theme_light_secondary,
    onSecondary = md_theme_light_onSecondary,
    secondaryContainer = md_theme_light_secondaryContainer,
    onSecondaryContainer = md_theme_light_onSecondaryContainer,
    tertiary = md_theme_light_tertiary,
    onTertiary = md_theme_light_onTertiary,
    error = md_theme_light_error,
    errorContainer = md_theme_light_errorContainer,
    onError = md_theme_light_onError,
    onErrorContainer = md_theme_light_onErrorContainer,
    background = md_theme_light_background,
    onBackground = md_theme_light_onBackground,
    surface = md_theme_light_surface,
    onSurface = md_theme_light_onSurface,
    surfaceVariant = md_theme_light_surfaceVariant,
    onSurfaceVariant = md_theme_light_onSurfaceVariant,
    outline = md_theme_light_outline,
    outlineVariant = md_theme_light_outlineVariant,
    inverseOnSurface = md_theme_light_inverseOnSurface,
    inverseSurface = md_theme_light_inverseSurface,
    inversePrimary = md_theme_light_inversePrimary,
    surfaceDim = md_theme_light_surfaceDim,
    surfaceBright = md_theme_light_surfaceBright,
    surfaceContainerLowest = md_theme_light_surfaceContainerLowest,
    surfaceContainerLow = md_theme_light_surfaceContainerLow,
    surfaceContainer = md_theme_light_surfaceContainer,
    surfaceContainerHigh = md_theme_light_surfaceContainerHigh,
    surfaceContainerHighest = md_theme_light_surfaceContainerHighest,
)

private val darkScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = md_theme_dark_primaryContainer,
    onPrimaryContainer = md_theme_dark_onPrimaryContainer,
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    secondaryContainer = md_theme_dark_secondaryContainer,
    onSecondaryContainer = md_theme_dark_onSecondaryContainer,
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    error = md_theme_dark_error,
    errorContainer = md_theme_dark_errorContainer,
    onError = md_theme_dark_onError,
    onErrorContainer = md_theme_dark_onErrorContainer,
    background = md_theme_dark_background,
    onBackground = md_theme_dark_onBackground,
    surface = md_theme_dark_surface,
    onSurface = md_theme_dark_onSurface,
    surfaceVariant = md_theme_dark_surfaceVariant,
    onSurfaceVariant = md_theme_dark_onSurfaceVariant,
    outline = md_theme_dark_outline,
    outlineVariant = md_theme_dark_outlineVariant,
    inverseOnSurface = md_theme_dark_inverseOnSurface,
    inverseSurface = md_theme_dark_inverseSurface,
    inversePrimary = md_theme_dark_inversePrimary,
    surfaceDim = md_theme_dark_surfaceDim,
    surfaceBright = md_theme_dark_surfaceBright,
    surfaceContainerLowest = md_theme_dark_surfaceContainerLowest,
    surfaceContainerLow = md_theme_dark_surfaceContainerLow,
    surfaceContainer = md_theme_dark_surfaceContainer,
    surfaceContainerHigh = md_theme_dark_surfaceContainerHigh,
    surfaceContainerHighest = md_theme_dark_surfaceContainerHighest,
)

private val amoledScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = Color(0xFF004C6D),
    onPrimaryContainer = Color(0xFFE0F2FE),
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    secondaryContainer = Color(0xFF003B56),
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    error = md_theme_dark_error,
    errorContainer = md_theme_dark_errorContainer,
    onError = md_theme_dark_onError,
    onErrorContainer = md_theme_dark_onErrorContainer,
    background = md_theme_amoled_background,
    onBackground = md_theme_amoled_onBackground,
    surface = md_theme_amoled_surface,
    onSurface = md_theme_amoled_onSurface,
    surfaceVariant = md_theme_amoled_surfaceVariant,
    onSurfaceVariant = md_theme_amoled_onSurfaceVariant,
    outline = md_theme_amoled_outline,
    outlineVariant = md_theme_amoled_outlineVariant,
    inverseOnSurface = md_theme_amoled_inverseOnSurface,
    inverseSurface = md_theme_amoled_inverseSurface,
    inversePrimary = md_theme_dark_inversePrimary,
    surfaceDim = md_theme_amoled_surfaceDim,
    surfaceBright = md_theme_amoled_surfaceBright,
    surfaceContainerLowest = md_theme_amoled_surfaceContainerLowest,
    surfaceContainerLow = md_theme_amoled_surfaceContainerLow,
    surfaceContainer = md_theme_amoled_surfaceContainer,
    surfaceContainerHigh = md_theme_amoled_surfaceContainerHigh,
    surfaceContainerHighest = md_theme_amoled_surfaceContainerHighest,
)

private val midnightScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = Color(0xFF0E3E68),
    onPrimaryContainer = Color(0xFFE0F2FE),
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    secondaryContainer = Color(0xFF153459),
    onSecondaryContainer = Color(0xFFBAE6FD),
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    error = md_theme_dark_error,
    errorContainer = md_theme_dark_errorContainer,
    onError = md_theme_dark_onError,
    onErrorContainer = md_theme_dark_onErrorContainer,
    background = md_theme_midnight_background,
    onBackground = md_theme_midnight_onBackground,
    surface = md_theme_midnight_surface,
    onSurface = md_theme_midnight_onSurface,
    surfaceVariant = md_theme_midnight_surfaceVariant,
    onSurfaceVariant = md_theme_midnight_onSurfaceVariant,
    outline = md_theme_midnight_outline,
    outlineVariant = md_theme_midnight_outlineVariant,
    inverseOnSurface = md_theme_midnight_inverseOnSurface,
    inverseSurface = md_theme_midnight_inverseSurface,
    inversePrimary = md_theme_dark_inversePrimary,
    surfaceDim = md_theme_midnight_surfaceDim,
    surfaceBright = md_theme_midnight_surfaceBright,
    surfaceContainerLowest = md_theme_midnight_surfaceContainerLowest,
    surfaceContainerLow = md_theme_midnight_surfaceContainerLow,
    surfaceContainer = md_theme_midnight_surfaceContainer,
    surfaceContainerHigh = md_theme_midnight_surfaceContainerHigh,
    surfaceContainerHighest = md_theme_midnight_surfaceContainerHighest,
)

private val nordScheme = darkColorScheme(
    primary = Color(0xFF88C0D0),
    onPrimary = Color(0xFF1C2933),
    primaryContainer = Color(0xFF3E5668),
    onPrimaryContainer = Color(0xFFECEFF4),
    secondary = Color(0xFF81A1C1),
    onSecondary = Color(0xFF1D2838),
    secondaryContainer = Color(0xFF3D4C61),
    onSecondaryContainer = Color(0xFFE5E9F0),
    tertiary = Color(0xFFA3BE8C),
    onTertiary = Color(0xFF212B1C),
    error = Color(0xFFBF616A),
    errorContainer = Color(0xFF5D262C),
    onError = Color(0xFFECEFF4),
    onErrorContainer = Color(0xFFFDE8EA),
    background = md_theme_nord_background,
    onBackground = md_theme_nord_onBackground,
    surface = md_theme_nord_surface,
    onSurface = md_theme_nord_onSurface,
    surfaceVariant = md_theme_nord_surfaceVariant,
    onSurfaceVariant = md_theme_nord_onSurfaceVariant,
    outline = md_theme_nord_outline,
    outlineVariant = md_theme_nord_outlineVariant,
    inverseOnSurface = md_theme_nord_inverseOnSurface,
    inverseSurface = md_theme_nord_inverseSurface,
    inversePrimary = Color(0xFF5E81AC),
    surfaceDim = md_theme_nord_surfaceDim,
    surfaceBright = md_theme_nord_surfaceBright,
    surfaceContainerLowest = md_theme_nord_surfaceContainerLowest,
    surfaceContainerLow = md_theme_nord_surfaceContainerLow,
    surfaceContainer = md_theme_nord_surfaceContainer,
    surfaceContainerHigh = md_theme_nord_surfaceContainerHigh,
    surfaceContainerHighest = md_theme_nord_surfaceContainerHighest,
)

internal fun resolveColorScheme(
    themeMode: ThemeMode,
    themeAccent: ThemeAccent,
    systemDarkTheme: Boolean,
    dynamicDark: ColorScheme?,
    dynamicLight: ColorScheme?,
): Pair<ColorScheme, Boolean> {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.AMOLED, ThemeMode.MIDNIGHT, ThemeMode.NORD -> true
        ThemeMode.SYSTEM -> systemDarkTheme
    }

    val useDynamic = themeAccent == ThemeAccent.DYNAMIC && (dynamicDark != null && dynamicLight != null)
    val baseScheme = when (themeMode) {
        ThemeMode.AMOLED -> amoledScheme

        ThemeMode.MIDNIGHT -> midnightScheme

        ThemeMode.NORD -> nordScheme

        ThemeMode.LIGHT -> if (useDynamic) dynamicLight else lightScheme

        ThemeMode.DARK -> if (useDynamic) dynamicDark else darkScheme

        ThemeMode.SYSTEM -> if (useDynamic) {
            if (darkTheme) dynamicDark else dynamicLight
        } else {
            if (darkTheme) darkScheme else lightScheme
        }
    }

    val finalScheme = when {
        useDynamic && (themeMode == ThemeMode.AMOLED || themeMode == ThemeMode.MIDNIGHT || themeMode == ThemeMode.NORD) -> {
            baseScheme.withDynamicAccentFrom(dynamicDark)
        }

        themeAccent == ThemeAccent.DYNAMIC -> baseScheme

        else -> baseScheme.withAccent(accentPaletteFor(themeAccent, darkTheme))
    }

    return finalScheme to darkTheme
}

@Composable
fun ConnectBotTheme(
    modifier: Modifier = Modifier,
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    themeAccent: ThemeAccent = ThemeAccent.DYNAMIC,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val systemDark = isSystemInDarkTheme()
    val supportsDynamic = dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val (dynamicDark, dynamicLight) = if (supportsDynamic) {
        val context = LocalContext.current
        dynamicDarkColorScheme(context) to dynamicLightColorScheme(context)
    } else {
        null to null
    }
    val (colorScheme, darkTheme) = resolveColorScheme(
        themeMode = themeMode,
        themeAccent = themeAccent,
        systemDarkTheme = systemDark,
        dynamicDark = dynamicDark,
        dynamicLight = dynamicLight,
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
    ) {
        Box(modifier) {
            content()
            if (!view.isInEditMode && Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                Spacer(
                    Modifier
                        .fillMaxWidth()
                        .windowInsetsTopHeight(WindowInsets.statusBars)
                        .background(colorScheme.background),
                )
            }
        }
    }
}

/**
 * Terminal-specific colors for overlays that appear over the terminal view.
 * These are independent of light/dark theme since the terminal background is always dark.
 */
data class TerminalColors(
    val overlayBackground: Color,
    val overlayText: Color,
    val overlayTextSecondary: Color,
)

private val terminalColors = TerminalColors(
    overlayBackground = TerminalOverlayBackground,
    overlayText = TerminalOverlayText,
    overlayTextSecondary = TerminalOverlayTextSecondary,
)

/**
 * Access terminal-specific colors via MaterialTheme.colorScheme.terminal
 */
val ColorScheme.terminal: TerminalColors
    @Composable
    @ReadOnlyComposable
    get() = terminalColors
