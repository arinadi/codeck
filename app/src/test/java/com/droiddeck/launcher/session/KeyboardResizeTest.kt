package com.droiddeck.launcher.session

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class KeyboardResizeTest {
    @Test fun test_R1_TC_001_desktopViewKeepsHeightAboveKeyboard() {
        assertEquals(1440, KeyboardResize.visibleHeight(desktop = true, window = 2340, keyboard = 900))
    }

    @Test fun test_R1_TC_002_fixedResolutionLosesCoveredShare() {
        assertEquals(1280 to 432, KeyboardResize.fixedOutput(1280 to 720, window = 2340, visible = 1404))
    }

    @Test fun test_R2_TC_003_closedKeyboardKeepsFullHeight() {
        assertNull(KeyboardResize.visibleHeight(desktop = true, window = 2340, keyboard = 0))
    }

    @Test fun test_R3_TC_004_otherSessionsKeepFullHeight() {
        assertNull(KeyboardResize.visibleHeight(desktop = false, window = 2340, keyboard = 900))
    }

    @Test fun test_R1_TC_005_impossibleSizesKeepFullHeight() {
        assertNull(KeyboardResize.visibleHeight(desktop = true, window = 900, keyboard = 900))
        assertNull(KeyboardResize.visibleHeight(desktop = true, window = 0, keyboard = 300))
    }
}
