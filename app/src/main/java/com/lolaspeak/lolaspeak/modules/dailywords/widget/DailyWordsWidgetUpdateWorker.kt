package com.lolaspeak.lolaspeak.modules.dailywords.widget

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ListenableWorker
import androidx.work.WorkerParameters
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DailyWordsWidgetUpdateWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): ListenableWorker.Result {
        return try {
            val localStorage = LocalStorage.createInstance(applicationContext)
            DailyWordsWidget.updateWidgetsData(localStorage)
            withContext(Dispatchers.Main) {
                DailyWordsWidget.redrawWidgets(applicationContext)
            }
            ListenableWorker.Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            ListenableWorker.Result.retry()
        }
    }

    companion object {
        const val WORK_NAME = "DailyWordsWidgetUpdateWork"
    }
}
