package com.lolaspeak.lolaspeak.modules.dailywords.widget

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
class DailyWordsWidgetUpdateWorker : CoroutineWorker {
    private var xi: ,
    fun DailyWordsWidgetUpdateWorker(context: Context, params: WorkerParameters): public {
        super(context, params)
    }
    override suspend fun doWork(): Any {
        /*
        r6 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: DailyWordsWidgetUpdateWorker$doWork$1 = (com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: DailyWordsWidgetUpdateWorker$doWork$1 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1
        r0.<init>(r6, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L41
        if (r2 == r4) goto L39
        if (r2 != r3) goto L31
        val r6: Any = r0.L$0
        val r6: LocalStorageInput = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r6
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L87
        goto L7f
        L31:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L39:
        val r2: Any = r0.L$0
        val r2: LocalStorageInput = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r2
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L87
        goto L62
        L41:
        kotlin.ResultKt.throwOnFailure(r7)
        val r7: Context = r6.getApplicationContext()     // Catch: java.lang.Exception -> L87
        val r2: LocalStorageInput = com.lolaspeak.lolaspeak.services.localstorage.LocalStorage.createInstance(r7)     // Catch: java.lang.Exception -> L87
        val r7: String = "createInstance(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7)     // Catch: java.lang.Exception -> L87
        val r7: DailyWordsWidget$Companion = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE     // Catch: java.lang.Exception -> L87
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Exception -> L87
        r0.L$0 = r5     // Catch: java.lang.Exception -> L87
        r0.label = r4     // Catch: java.lang.Exception -> L87
        val r7: Any = r7.updateWidgetsData(r2, r0)     // Catch: java.lang.Exception -> L87
        if (r7 != r1) goto L62
        goto L7e
        L62:
        val r7: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L87
        val r7: CoroutineContext = (kotlin.coroutines.CoroutineContext) r7     // Catch: java.lang.Exception -> L87
        val r4: DailyWordsWidgetUpdateWorker$doWork$2 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$2     // Catch: java.lang.Exception -> L87
        r5 = 0
        r4.<init>(r6, r5)     // Catch: java.lang.Exception -> L87
        val r4: Function2 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L87
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Exception -> L87
        r0.L$0 = r6     // Catch: java.lang.Exception -> L87
        r0.label = r3     // Catch: java.lang.Exception -> L87
        val r6: Any = kotlinx.coroutines.withContext(r7, r4, r0)     // Catch: java.lang.Exception -> L87
        if (r6 != r1) goto L7f
        L7e:
        return r1
        L7f:
        val r6: ListenableWorker$Result = androidx.work.ListenableWorker.Result.success()     // Catch: java.lang.Exception -> L87
        kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Exception -> L87
        return r6
        L87:
        r6 = move-exception
        r6.printStackTrace()
        val r6: ListenableWorker$Result = androidx.work.ListenableWorker.Result.retry()
        kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
