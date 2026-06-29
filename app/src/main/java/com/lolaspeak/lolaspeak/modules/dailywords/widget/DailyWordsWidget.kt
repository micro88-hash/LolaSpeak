package com.lolaspeak.lolaspeak.modules.dailywords.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ListenableWorker
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class DailyWordsWidget : AppWidgetProvider {
    private var xi: ,
    fun getNetworking(): WordsToLearnNetworkingInput {
        return WordsToLearnNetworking(NetworkApi.INSTANCE.getService())
    }
    fun getLocalStorage(context: Context): LocalStorageInput {
        val createInstance: LocalStorageInput = LocalStorage.createInstance(context)
        Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)")
        return createInstance
    }
    fun canShowWidgetPicker(context: Context): Boolean {
        val appWidgetManager: AppWidgetManager = AppWidgetManager.getInstance(context)
        val appWidgetIds: Array<Int> = appWidgetManager.getAppWidgetIds(ComponentName(context, (Class<?>) DailyWordsWidget.class))
        Intrinsics.checkNotNull(appWidgetIds)
        return appWidgetIds.length == 0 && appWidgetManager.isRequestPinAppWidgetSupported()
    }
    override suspend fun updateWidgetsData(r10: LocalStorageInput): Any {
        /*
        r9 = this
        val r0: Boolean = r11 instanceof com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1
        if (r0 == 0) goto L14
        r0 = r11
        val r0: DailyWordsWidget$Companion$updateWidgetsData$1 = (com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r11: Int = r0.label
        val r11: Int = r11 - r2
        r0.label = r11
        goto L19
        L14:
        val r0: DailyWordsWidget$Companion$updateWidgetsData$1 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1
        r0.<init>(r9, r11)
        L19:
        val r11: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L37
        if (r2 != r3) goto L2f
        val r9: Any = r0.L$0
        r10 = r9
        val r10: LocalStorageInput = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r10
        kotlin.ResultKt.throwOnFailure(r11)
        goto L49
        L2f:
        val r9: IllegalStateException = java.lang.IllegalStateException
        val r10: String = "call to 'resume' before 'invoke' with coroutine"
        r9.<init>(r10)
        throw r9
        L37:
        kotlin.ResultKt.throwOnFailure(r11)
        val r9: WordsToLearnNetworkingInput = r9.getNetworking()
        r0.L$0 = r10
        r0.label = r3
        val r11: Any = r9.getDailyWordsWidgetData(r0)
        if (r11 != r1) goto L49
        return r1
        L49:
        val r11: DailyWordsWidgetDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse) r11
        if (r11 == 0) goto La5
        val r9: WordsToLearnItem = r11.getWord()
        val r9: Int = r9.getId()
        r10.setDailyWordsWidgetWordId(r9)
        val r9: WordsToLearnItem = r11.getWord()
        val r9: String = r9.getWord()
        r10.setDailyWordsWidgetWordText(r9)
        val r9: WordsToLearnItem = r11.getWord()
        val r9: String = r9.getTranslation()
        r10.setDailyWordsWidgetWordTranslation(r9)
        val r9: WordsToLearnItem = r11.getWord()
        val r9: List = r9.getDescription()
        if (r9 == 0) goto L8e
        r0 = r9
        val r0: Iterable = (java.lang.Iterable) r0
        val r9: String = "\n"
        r1 = r9
        val r1: CharSequence = (java.lang.CharSequence) r1
        r7 = 62
        r8 = 0
        r2 = 0
        r3 = 0
        r4 = 0
        r5 = 0
        r6 = 0
        val r9: String = kotlin.collections.joinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        if (r9 != 0) goto L90
        L8e:
        val r9: String = ""
        L90:
        r10.setDailyWordsWidgetWordDescription(r9)
        val r9: Int = r11.getStreaksCount()
        r10.setDailyWordsWidgetStreaksCount(r9)
        val r9: Boolean = r11.getTodayStreakActivated()
        val r9: Boolean = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
        r10.setDailyWordsWidgetTodayStreakActivated(r9)
        La5:
        val r9: Unit = kotlin.Unit
        return r9
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.Companion.updateWidgetsData(com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getSkipWordIntent(context: Context): PendingIntent {
        val intent: Intent = Intent(context, (Class<?>) DailyWordsWidget.class)
        intent.setAction(DailyWordsWidget.ACTION_SKIP_WORD)
        return PendingIntent.getBroadcast(context, 0, intent, 201326592)
    }
    fun getMainActivityIntentWithExtra(context: Context, extraName: String, requestCode: Int): PendingIntent {
        val intent: Intent = Intent(context, (Class<?>) MainActivity.class)
        intent.putExtra(extraName, true)
        intent.setFlags(67108864)
        return PendingIntent.getActivity(context, requestCode, intent, 201326592)
    }
}
