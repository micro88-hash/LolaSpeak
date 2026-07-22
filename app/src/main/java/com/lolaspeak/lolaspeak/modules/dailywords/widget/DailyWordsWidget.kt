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
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DailyWordsWidget : AppWidgetProvider() {

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        val workRequest = PeriodicWorkRequest.Builder(
            DailyWordsWidgetUpdateWorker::class.java,
            15L,
            TimeUnit.MINUTES
        )
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                    .setRequiresBatteryNotLow(true)
                    .build()
            )
            .build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            DailyWordsWidgetUpdateWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE,
            workRequest
        )
    }

    override fun onDisabled(context: Context) {
        super.onDisabled(context)
        WorkManager.getInstance(context).cancelUniqueWork(DailyWordsWidgetUpdateWorker.WORK_NAME)
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        setWidgetsData(context, appWidgetManager, appWidgetIds)
    }

    override fun onReceive(context: Context?, intent: Intent?) {
        super.onReceive(context, intent)
        if (context != null && intent?.action == ACTION_SKIP_WORD) {
            skipWordAndUpdateAllWidgets(context)
        }
    }

    private fun setWidgetsData(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val localStorage = getLocalStorage(context)
        val isEnglish = localStorage.currentLanguage == "en"
        for (widgetId in appWidgetIds) {
            val remoteViews = RemoteViews(context.packageName, R.layout.daily_words_widget)
            remoteViews.setOnClickPendingIntent(R.id.skipButton, getSkipWordIntent(context))
            remoteViews.setOnClickPendingIntent(
                R.id.streakButton,
                getMainActivityIntentWithExtra(
                    context,
                    MainActivity.OPEN_JOURNEY_TAB_EXTRA,
                    REQUEST_CODE_JOURNEY_TAB
                )
            )
            remoteViews.setOnClickPendingIntent(
                R.id.practiceButton,
                getMainActivityIntentWithExtra(
                    context,
                    MainActivity.OPEN_WORDS_TO_LEARN_EXTRA,
                    REQUEST_CODE_WORDS_TO_LEARN
                )
            )
            remoteViews.setTextViewText(R.id.wordTextView, localStorage.dailyWordsWidgetWordText)
            val translationText = if (isEnglish) {
                localStorage.dailyWordsWidgetWordDescription
            } else {
                localStorage.dailyWordsWidgetWordTranslation
            }
            remoteViews.setTextViewText(R.id.translationTextView, translationText)
            if (localStorage.dailyWordsWidgetTodayStreakActivated) {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_40)
                remoteViews.setTextColor(
                    R.id.streakButtonText,
                    context.getColor(R.color.text_label01)
                )
            } else {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_gray_40)
                remoteViews.setTextColor(
                    R.id.streakButtonText,
                    context.getColor(R.color.interface_int04)
                )
            }
            remoteViews.setTextViewText(
                R.id.streakButtonText,
                localStorage.dailyWordsWidgetStreaksCount.toString()
            )
            appWidgetManager.updateAppWidget(widgetId, remoteViews)
        }
    }

    private fun skipWordAndUpdateAllWidgets(context: Context) {
        CoroutineScope(Dispatchers.IO).launch {
            val localStorage = getLocalStorage(context)
            networking.saveSelectedWords(
                listOf(WordSelectionAnswer(localStorage.dailyWordsWidgetWordId, true)),
                false
            )
            updateWidgetsData(localStorage)
            withContext(Dispatchers.Main) {
                redrawWidgets(context)
            }
            MixpanelAnalytics.createInstance(context).WIDGET_WORD_SKIP()
        }
    }

    companion object {
        private const val ACTION_SKIP_WORD =
            "com.lolaspeak.lolaspeak.modules.dailywords.widget.action.SKIP_WORD"
        private const val REQUEST_CODE_SKIP = 0
        private const val REQUEST_CODE_JOURNEY_TAB = 1
        private const val REQUEST_CODE_WORDS_TO_LEARN = 2

        private val networking: WordsToLearnNetworkingInput
            get() = WordsToLearnNetworking(NetworkApi.INSTANCE.service)

        private fun getLocalStorage(context: Context): LocalStorageInput {
            return LocalStorage.createInstance(context)
        }

        fun canShowWidgetPicker(context: Context): Boolean {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val widgetIds = appWidgetManager.getAppWidgetIds(
                ComponentName(context, DailyWordsWidget::class.java)
            )
            return widgetIds.isEmpty() && appWidgetManager.isRequestPinAppWidgetSupported
        }

        fun showWidgetPicker(context: Context, ignoreWidgetAdded: Boolean = false) {
            val appWidgetManager = AppWidgetManager.getInstance(context)
            val componentName = ComponentName(context, DailyWordsWidget::class.java)
            val widgetIds = appWidgetManager.getAppWidgetIds(componentName)
            if ((widgetIds.isEmpty() || ignoreWidgetAdded) &&
                appWidgetManager.isRequestPinAppWidgetSupported
            ) {
                appWidgetManager.requestPinAppWidget(componentName, null, null)
            }
        }

        fun redrawWidgets(context: Context) {
            val widgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(
                ComponentName(context, DailyWordsWidget::class.java)
            )
            val intent = Intent(context, DailyWordsWidget::class.java)
            intent.action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
            intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, widgetIds)
            context.sendBroadcast(intent)
        }

        suspend fun updateWidgetsData(localStorage: LocalStorageInput) {
            val data = networking.getDailyWordsWidgetData()
            if (data != null) {
                localStorage.dailyWordsWidgetWordId = data.word.id
                localStorage.dailyWordsWidgetWordText = data.word.word
                localStorage.dailyWordsWidgetWordTranslation = data.word.translation
                localStorage.dailyWordsWidgetWordDescription =
                    data.word.description?.joinToString("\n") ?: ""
                localStorage.dailyWordsWidgetStreaksCount = data.streaksCount
                localStorage.dailyWordsWidgetTodayStreakActivated = data.todayStreakActivated
            }
        }

        private fun getSkipWordIntent(context: Context): PendingIntent {
            val intent = Intent(context, DailyWordsWidget::class.java)
            intent.action = ACTION_SKIP_WORD
            return PendingIntent.getBroadcast(
                context,
                REQUEST_CODE_SKIP,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }

        private fun getMainActivityIntentWithExtra(
            context: Context,
            extraName: String,
            requestCode: Int
        ): PendingIntent {
            val intent = Intent(context, MainActivity::class.java)
            intent.putExtra(extraName, true)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            return PendingIntent.getActivity(
                context,
                requestCode,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        }
    }
}
