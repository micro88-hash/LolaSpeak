package com.lolaspeak.lolaspeak.modules.dailywords.widget;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DailyWordsWidgetUpdateWorker.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/dailywords/widget/DailyWordsWidgetUpdateWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DailyWordsWidgetUpdateWorker extends CoroutineWorker {
    public static final String WORK_NAME = "DailyWordsWidgetUpdateWork";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyWordsWidgetUpdateWorker(Context context, WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r7, r4, r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1 r0 = (com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1 r0 = new com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.L$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r6 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L87
            goto L7f
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            java.lang.Object r2 = r0.L$0
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r2 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L87
            goto L62
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.Context r7 = r6.getApplicationContext()     // Catch: java.lang.Exception -> L87
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r2 = com.lolaspeak.lolaspeak.services.localstorage.LocalStorage.createInstance(r7)     // Catch: java.lang.Exception -> L87
            java.lang.String r7 = "createInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7)     // Catch: java.lang.Exception -> L87
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion r7 = com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.INSTANCE     // Catch: java.lang.Exception -> L87
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Exception -> L87
            r0.L$0 = r5     // Catch: java.lang.Exception -> L87
            r0.label = r4     // Catch: java.lang.Exception -> L87
            java.lang.Object r7 = r7.updateWidgetsData(r2, r0)     // Catch: java.lang.Exception -> L87
            if (r7 != r1) goto L62
            goto L7e
        L62:
            kotlinx.coroutines.MainCoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L87
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7     // Catch: java.lang.Exception -> L87
            com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$2 r4 = new com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker$doWork$2     // Catch: java.lang.Exception -> L87
            r5 = 0
            r4.<init>(r6, r5)     // Catch: java.lang.Exception -> L87
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L87
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Exception -> L87
            r0.L$0 = r6     // Catch: java.lang.Exception -> L87
            r0.label = r3     // Catch: java.lang.Exception -> L87
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r4, r0)     // Catch: java.lang.Exception -> L87
            if (r6 != r1) goto L7f
        L7e:
            return r1
        L7f:
            androidx.work.ListenableWorker$Result r6 = androidx.work.ListenableWorker.Result.success()     // Catch: java.lang.Exception -> L87
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Exception -> L87
            return r6
        L87:
            r6 = move-exception
            r6.printStackTrace()
            androidx.work.ListenableWorker$Result r6 = androidx.work.ListenableWorker.Result.retry()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidgetUpdateWorker.doWork(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
