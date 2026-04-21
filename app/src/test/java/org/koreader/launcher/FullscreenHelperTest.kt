package org.koreader.launcher

import android.view.View
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FullscreenHelperTest {
    @Test
    fun usesLegacyFullscreenFlagsOnAndroid11AndNewer() {
        assertTrue(FullscreenHelper.usesLegacyFullscreenFlags(30))
    }

    @Test
    fun usesLegacyFullscreenFlagsOnKitkatAndNewer() {
        assertTrue(FullscreenHelper.usesLegacyFullscreenFlags(19))
    }

    @Test
    fun doesNotUseLegacyFullscreenFlagsBeforeKitkat() {
        assertFalse(FullscreenHelper.usesLegacyFullscreenFlags(18))
    }

    @Test
    fun schedulesInsetsRecoveryOnlyOnAndroid11AndNewer() {
        assertTrue(FullscreenHelper.shouldScheduleInsetsRecovery(30))
        assertFalse(FullscreenHelper.shouldScheduleInsetsRecovery(29))
    }

    @Test
    fun resyncsInsetsAfterPauseOnlyOnAndroid11AndNewer() {
        assertTrue(FullscreenHelper.shouldResyncInsetsAfterPause(30))
        assertFalse(FullscreenHelper.shouldResyncInsetsAfterPause(29))
    }

    @Test
    fun resyncsInsetsAfterFocusLossOnlyOnAndroid11AndNewer() {
        assertTrue(FullscreenHelper.shouldResyncInsetsAfterFocusLoss(30))
        assertFalse(FullscreenHelper.shouldResyncInsetsAfterFocusLoss(29))
    }

    @Test
    fun insetsResyncFallbackDelayMatchesExpectedTimeoutWindow() {
        assertEquals(500L, FullscreenHelper.insetsResyncFallbackDelayMillis())
    }

    @Test
    fun insetsRecoveryDelayMatchesExpectedRetryWindow() {
        assertEquals(200L, FullscreenHelper.insetsRecoveryDelayMillis())
    }

    @Test
    fun legacySystemUiVisibilityIncludesImmersiveFlags() {
        val expected = View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE

        assertEquals(expected, FullscreenHelper.legacySystemUiVisibility())
    }

    @Test
    fun shouldRestoreLegacyFullscreenWhenStatusBarReturns() {
        val visibleStatusBar = FullscreenHelper.legacySystemUiVisibility() and
            View.SYSTEM_UI_FLAG_FULLSCREEN.inv()

        assertTrue(FullscreenHelper.shouldRestoreLegacyFullscreen(visibleStatusBar))
    }

    @Test
    fun doesNotRestoreLegacyFullscreenWhenRequiredFlagsAreSet() {
        assertFalse(FullscreenHelper.shouldRestoreLegacyFullscreen(
            FullscreenHelper.legacySystemUiVisibility()))
    }
}
