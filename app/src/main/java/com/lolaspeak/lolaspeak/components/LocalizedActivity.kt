package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.os.LocaleList
import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.media3.common.C
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import java.util.List
import java.util.ListIterator
import java.util.Locale
import kotlin.collections.CollectionsKt
import kotlin.text.Regex
class LocalizedActivity : AppCompatActivity {
    private var xi: ,
    private var locale: Locale
    private var currentLanguage: String
    private var str: String
    private var split: List<String>
    private var listIterator: ListIterator<String>
    private var strArr: Array<String>
    private var configuration: Configuration
    private var localeList: LocaleList
    fun displayXpNotification(iconUrl: String, xpDelta: Int, newPosition: Integer): Boolean {
        String string
        if (!getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        return false
        if (newPosition != null) {
        string = getString(R.string.screen_leaderboard_plus_xp_with_place, Object[]{Integer.valueOf(xpDelta), newPosition})
        } else {
        string = getString(R.string.screen_leaderboard_plus_xp, Object[]{Integer.valueOf(xpDelta)})
        Intrinsics.checkNotNull(string)
        InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.CUSTOM).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS).title(string).iconUrl(iconUrl).show()
        return true
    }
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        EdgeToEdge.enable$default(this, null, null, 3, null)
        val insetsController: WindowInsetsControllerCompat = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
        insetsController.setAppearanceLightStatusBars(false)
        insetsController.setAppearanceLightNavigationBars(false)
        getWindow().setNavigationBarContrastEnforced(false)
    }
}
