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

package org.connectbot.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import org.connectbot.util.ThemeAccent
import org.connectbot.util.ThemeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemeResolutionTest {

    @Test
    fun amoledThemeUsesPureBlackBackgroundAndSurfaces() {
        val (scheme, isDark) = resolveColorScheme(
            themeMode = ThemeMode.AMOLED,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = false,
            dynamicDark = null,
            dynamicLight = null,
        )

        assertTrue(isDark)
        assertEquals(Color.Black, scheme.background)
        assertEquals(Color.Black, scheme.surface)
        assertEquals(Color.Black, scheme.surfaceContainerLowest)
    }

    @Test
    fun amoledPreservesPureBlackWhenAccentChanges() {
        for (accent in ThemeAccent.entries) {
            val dynamicDark = darkColorScheme(primary = Color(0xFF123456))
            val dynamicLight = lightColorScheme(primary = Color(0xFF654321))
            val (scheme, isDark) = resolveColorScheme(
                themeMode = ThemeMode.AMOLED,
                themeAccent = accent,
                systemDarkTheme = false,
                dynamicDark = dynamicDark,
                dynamicLight = dynamicLight,
            )

            assertTrue(isDark)
            assertEquals(Color.Black, scheme.background)
            assertEquals(Color.Black, scheme.surface)
        }
    }

    @Test
    fun accentSelectionUpdatesPrimaryWhileKeepingThemeSurfaces() {
        val (emeraldDark, _) = resolveColorScheme(
            themeMode = ThemeMode.DARK,
            themeAccent = ThemeAccent.EMERALD,
            systemDarkTheme = true,
            dynamicDark = null,
            dynamicLight = null,
        )
        val (violetDark, _) = resolveColorScheme(
            themeMode = ThemeMode.DARK,
            themeAccent = ThemeAccent.VIOLET,
            systemDarkTheme = true,
            dynamicDark = null,
            dynamicLight = null,
        )

        assertNotEquals(emeraldDark.primary, violetDark.primary)
        assertEquals(emeraldDark.background, violetDark.background)
    }

    @Test
    fun midnightAndNordThemesAreDarkAndDistinct() {
        val (midnight, midnightDark) = resolveColorScheme(
            themeMode = ThemeMode.MIDNIGHT,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = false,
            dynamicDark = null,
            dynamicLight = null,
        )
        val (nord, nordDark) = resolveColorScheme(
            themeMode = ThemeMode.NORD,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = false,
            dynamicDark = null,
            dynamicLight = null,
        )

        assertTrue(midnightDark)
        assertTrue(nordDark)
        assertNotEquals(midnight.background, nord.background)
        assertNotEquals(Color.Black, midnight.background)
    }

    @Test
    fun systemThemeFollowsSystemPreferenceAndLightThemeIsLight() {
        val (_, systemLight) = resolveColorScheme(
            themeMode = ThemeMode.SYSTEM,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = false,
            dynamicDark = null,
            dynamicLight = null,
        )
        val (_, systemDark) = resolveColorScheme(
            themeMode = ThemeMode.SYSTEM,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = true,
            dynamicDark = null,
            dynamicLight = null,
        )
        val (_, explicitLight) = resolveColorScheme(
            themeMode = ThemeMode.LIGHT,
            themeAccent = ThemeAccent.CYAN,
            systemDarkTheme = true,
            dynamicDark = null,
            dynamicLight = null,
        )

        assertFalse(systemLight)
        assertTrue(systemDark)
        assertFalse(explicitLight)
    }

    @Test
    fun themeModeAndAccentParseSafelyWithFallback() {
        assertEquals(ThemeMode.AMOLED, ThemeMode.fromString("AMOLED"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromString("UNKNOWN"))
        assertEquals(ThemeMode.SYSTEM, ThemeMode.fromString(null))

        assertEquals(ThemeAccent.AMBER, ThemeAccent.fromString("AMBER"))
        assertEquals(ThemeAccent.DYNAMIC, ThemeAccent.fromString("UNKNOWN"))
        assertEquals(ThemeAccent.DYNAMIC, ThemeAccent.fromString(null))
    }
}
