package org.koreader.launcher

import android.os.Build
import android.view.View

internal object FullscreenHelper {
    private const val INSETS_RESYNC_FALLBACK_DELAY_MS = 500L
    private const val INSETS_RECOVERY_DELAY_MS = 200L

    fun usesLegacyFullscreenFlags(sdkInt: Int): Boolean {
        return sdkInt >= Build.VERSION_CODES.KITKAT
    }

    fun shouldScheduleInsetsRecovery(sdkInt: Int): Boolean {
        return sdkInt >= Build.VERSION_CODES.R
    }

    fun shouldResyncInsetsAfterPause(sdkInt: Int): Boolean {
        return sdkInt >= Build.VERSION_CODES.R
    }

    fun shouldResyncInsetsAfterFocusLoss(sdkInt: Int): Boolean {
        return sdkInt >= Build.VERSION_CODES.R
    }

    fun insetsResyncFallbackDelayMillis(): Long {
        return INSETS_RESYNC_FALLBACK_DELAY_MS
    }

    fun insetsRecoveryDelayMillis(): Long {
        return INSETS_RECOVERY_DELAY_MS
    }

    @Suppress("DEPRECATION")
    fun legacySystemUiVisibility(): Int {
        return View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
    }

    @Suppress("DEPRECATION")
    fun shouldRestoreLegacyFullscreen(systemUiVisibility: Int): Boolean {
        val requiredFlags = View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        return systemUiVisibility and requiredFlags != requiredFlags
    }
}
