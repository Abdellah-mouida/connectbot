/*
 * ConnectBot: simple, powerful, open-source SSH client for Android
 * Copyright 2026 Kenny Root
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

package org.connectbot.util

import android.content.Context
import android.graphics.Typeface
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.mockito.Mockito.mock
import org.mockito.Mockito.mockStatic
import org.mockito.Mockito.`when`
import org.robolectric.RobolectricTestRunner
import java.io.File

@RunWith(RobolectricTestRunner::class)
class TerminalFontTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun consolasPresetIsRecognizedByNameAndDisplayName() {
        assertEquals(TerminalFont.CONSOLAS, TerminalFont.fromName("CONSOLAS"))
        assertEquals(TerminalFont.CONSOLAS, TerminalFont.fromName("Consolas"))
        assertTrue(TerminalFont.isPresetFont("CONSOLAS"))
        assertTrue(TerminalFont.isPresetFont("Consolas"))
        assertEquals("Consolas", TerminalFont.getDisplayName("CONSOLAS"))
        assertEquals("", TerminalFont.getGoogleFontName("CONSOLAS"))
    }

    @Test
    fun resolveConsolasFallsBackToMonospaceWhenUnavailable() {
        TerminalFontProvider.invalidateConsolasCache()
        val context = mock(Context::class.java)
        `when`(context.filesDir).thenReturn(temp.root)

        val resolved = TerminalFontProvider.resolveConsolasOrMonospace(context)
        assertSame(Typeface.MONOSPACE, resolved)
    }

    @Test
    fun resolveConsolasPrefersLocallyImportedConsolasFont() {
        TerminalFontProvider.invalidateConsolasCache()
        val context = mock(Context::class.java)
        `when`(context.filesDir).thenReturn(temp.root)
        val fontsDir = File(temp.root, "fonts").apply { mkdirs() }
        val localConsolas = File(fontsDir, "Consolas.ttf").apply { writeText("font") }
        val customTypeface = mock(Typeface::class.java)

        mockStatic(Typeface::class.java).use { typefaces ->
            typefaces.`when`<Typeface> { Typeface.createFromFile(localConsolas) }.thenReturn(customTypeface)
            val resolved = TerminalFontProvider.resolveConsolasOrMonospace(context)
            assertSame(customTypeface, resolved)
        }
        TerminalFontProvider.invalidateConsolasCache()
    }
}
