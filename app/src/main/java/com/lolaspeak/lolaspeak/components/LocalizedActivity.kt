package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.os.LocaleList
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.media3.common.C
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import java.util.Locale

abstract class LocalizedActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val currentLanguage = LocalStorage.createInstance(newBase).currentLanguage.orEmpty()
        if (currentLanguage.isNotEmpty()) {
            val parts = currentLanguage.split(Regex("[-_]")).filter { it.isNotEmpty() }
            val locale = if (parts.size == 2) {
                Locale(parts[0], parts[1])
            } else {
                Locale(currentLanguage)
            }
            val configuration = Configuration(newBase.resources.configuration)
            val localeList = LocaleList(locale)
            LocaleList.setDefault(localeList)
            configuration.setLocales(localeList)
            super.attachBaseContext(newBase.createConfigurationContext(configuration))
        } else {
            super.attachBaseContext(newBase)
        }
    }

    fun displayXpNotification(iconUrl: String, xpDelta: Int, newPosition: Int? = null): Boolean {
        if (!lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            return false
        }
        val title = if (newPosition != null) {
            getString(R.string.screen_leaderboard_plus_xp_with_place, xpDelta, newPosition)
        } else {
            getString(R.string.screen_leaderboard_plus_xp, xpDelta)
        }
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.CUSTOM)
            .duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
            .title(title)
            .iconUrl(iconUrl)
            .show()
        return true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.enableEdgeToEdge(window)
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller.isAppearanceLightStatusBars = false
        controller.isAppearanceLightNavigationBars = false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
        }
    }
}
