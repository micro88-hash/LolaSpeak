package com.lolaspeak.lolaspeak.modules.dailywords.widget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: DailyWordsWidget.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J \u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/dailywords/widget/DailyWordsWidget;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "onEnabled", "", "context", "Landroid/content/Context;", "onDisabled", "onUpdate", "appWidgetManager", "Landroid/appwidget/AppWidgetManager;", "appWidgetIds", "", "onReceive", "intent", "Landroid/content/Intent;", "setWidgetsData", "skipWordAndUpdateAllWidgets", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DailyWordsWidget extends AppWidgetProvider {
    private static final String ACTION_SKIP_WORD = "com.lolaspeak.lolaspeak.modules.dailywords.widget.action.SKIP_WORD";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_CODE_JOURNEY_TAB = 1;
    private static final int REQUEST_CODE_SKIP = 0;
    private static final int REQUEST_CODE_WORDS_TO_LEARN = 2;

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onEnabled(context);
        WorkManager.INSTANCE.getInstance(context).enqueueUniquePeriodicWork(DailyWordsWidgetUpdateWorker.WORK_NAME, ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE, new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) DailyWordsWidgetUpdateWorker.class, 15L, TimeUnit.MINUTES).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).setRequiresBatteryNotLow(true).build()).build());
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onDisabled(context);
        WorkManager.INSTANCE.getInstance(context).cancelUniqueWork(DailyWordsWidgetUpdateWorker.WORK_NAME);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(appWidgetIds, "appWidgetIds");
        setWidgetsData(context, appWidgetManager, appWidgetIds);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (context != null) {
            if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_SKIP_WORD)) {
                skipWordAndUpdateAllWidgets(context);
            }
        }
    }

    private final void setWidgetsData(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        String dailyWordsWidgetWordDescription;
        LocalStorageInput localStorage = INSTANCE.getLocalStorage(context);
        boolean areEqual = Intrinsics.areEqual(localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE);
        for (int i : appWidgetIds) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.daily_words_widget);
            Companion companion = INSTANCE;
            remoteViews.setOnClickPendingIntent(R.id.skipButton, companion.getSkipWordIntent(context));
            remoteViews.setOnClickPendingIntent(R.id.streakButton, companion.getMainActivityIntentWithExtra(context, MainActivity.OPEN_JOURNEY_TAB_EXTRA, 1));
            remoteViews.setOnClickPendingIntent(R.id.practiceButton, companion.getMainActivityIntentWithExtra(context, MainActivity.OPEN_WORDS_TO_LEARN_EXTRA, 2));
            remoteViews.setTextViewText(R.id.wordTextView, localStorage.getDailyWordsWidgetWordText());
            int i2 = R.id.translationTextView;
            if (!areEqual) {
                dailyWordsWidgetWordDescription = localStorage.getDailyWordsWidgetWordTranslation();
            } else {
                dailyWordsWidgetWordDescription = localStorage.getDailyWordsWidgetWordDescription();
            }
            remoteViews.setTextViewText(i2, dailyWordsWidgetWordDescription);
            if (localStorage.getDailyWordsWidgetTodayStreakActivated().booleanValue()) {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_40);
                remoteViews.setTextColor(R.id.streakButtonText, context.getColor(R.color.text_label01));
            } else {
                remoteViews.setImageViewResource(R.id.streakButtonIcon, R.drawable.ic_flame_gray_40);
                remoteViews.setTextColor(R.id.streakButtonText, context.getColor(R.color.interface_int04));
            }
            remoteViews.setTextViewText(R.id.streakButtonText, String.valueOf(localStorage.getDailyWordsWidgetStreaksCount()));
            appWidgetManager.updateAppWidget(i, remoteViews);
        }
    }

    private final void skipWordAndUpdateAllWidgets(Context context) {
        BuildersKt.launch(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new DailyWordsWidget$skipWordAndUpdateAllWidgets$1(context, null), 3, null);
    }

    /* compiled from: DailyWordsWidget.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/dailywords/widget/DailyWordsWidget$Companion;", "", "<init>", "()V", "REQUEST_CODE_SKIP", "", "REQUEST_CODE_JOURNEY_TAB", "REQUEST_CODE_WORDS_TO_LEARN", "ACTION_SKIP_WORD", "", "networking", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "getNetworking", "()Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "getLocalStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "context", "Landroid/content/Context;", "canShowWidgetPicker", "", "showWidgetPicker", "", "ignoreWidgetAdded", "redrawWidgets", "updateWidgetsData", "localStorage", "(Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSkipWordIntent", "Landroid/app/PendingIntent;", "getMainActivityIntentWithExtra", "extraName", "requestCode", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WordsToLearnNetworkingInput getNetworking() {
            return new WordsToLearnNetworking(NetworkApi.INSTANCE.getService());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LocalStorageInput getLocalStorage(Context context) {
            LocalStorageInput createInstance = LocalStorage.createInstance(context);
            Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)");
            return createInstance;
        }

        public final boolean canShowWidgetPicker(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) DailyWordsWidget.class));
            Intrinsics.checkNotNull(appWidgetIds);
            return appWidgetIds.length == 0 && appWidgetManager.isRequestPinAppWidgetSupported();
        }

        public static /* synthetic */ void showWidgetPicker$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            companion.showWidgetPicker(context, z);
        }

        public final void showWidgetPicker(Context context, boolean ignoreWidgetAdded) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            ComponentName componentName = new ComponentName(context, (Class<?>) DailyWordsWidget.class);
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(componentName);
            Intrinsics.checkNotNull(appWidgetIds);
            if ((appWidgetIds.length == 0 || ignoreWidgetAdded) && appWidgetManager.isRequestPinAppWidgetSupported()) {
                appWidgetManager.requestPinAppWidget(componentName, null, null);
            }
        }

        public final void redrawWidgets(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            int[] appWidgetIds = AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) DailyWordsWidget.class));
            Intent intent = new Intent(context, (Class<?>) DailyWordsWidget.class);
            intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            intent.putExtra("appWidgetIds", appWidgetIds);
            context.sendBroadcast(intent);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object updateWidgetsData(com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1
                if (r0 == 0) goto L14
                r0 = r11
                com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1 r0 = (com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r11 = r0.label
                int r11 = r11 - r2
                r0.label = r11
                goto L19
            L14:
                com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1 r0 = new com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget$Companion$updateWidgetsData$1
                r0.<init>(r9, r11)
            L19:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r9 = r0.L$0
                r10 = r9
                com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r10 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto L49
            L2f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L37:
                kotlin.ResultKt.throwOnFailure(r11)
                com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput r9 = r9.getNetworking()
                r0.L$0 = r10
                r0.label = r3
                java.lang.Object r11 = r9.getDailyWordsWidgetData(r0)
                if (r11 != r1) goto L49
                return r1
            L49:
                com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse r11 = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse) r11
                if (r11 == 0) goto La5
                com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem r9 = r11.getWord()
                int r9 = r9.getId()
                r10.setDailyWordsWidgetWordId(r9)
                com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem r9 = r11.getWord()
                java.lang.String r9 = r9.getWord()
                r10.setDailyWordsWidgetWordText(r9)
                com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem r9 = r11.getWord()
                java.lang.String r9 = r9.getTranslation()
                r10.setDailyWordsWidgetWordTranslation(r9)
                com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem r9 = r11.getWord()
                java.util.List r9 = r9.getDescription()
                if (r9 == 0) goto L8e
                r0 = r9
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.lang.String r9 = "\n"
                r1 = r9
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                r7 = 62
                r8 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                java.lang.String r9 = kotlin.collections.CollectionsKt.joinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                if (r9 != 0) goto L90
            L8e:
                java.lang.String r9 = ""
            L90:
                r10.setDailyWordsWidgetWordDescription(r9)
                int r9 = r11.getStreaksCount()
                r10.setDailyWordsWidgetStreaksCount(r9)
                boolean r9 = r11.getTodayStreakActivated()
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
                r10.setDailyWordsWidgetTodayStreakActivated(r9)
            La5:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget.Companion.updateWidgetsData(com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PendingIntent getSkipWordIntent(Context context) {
            Intent intent = new Intent(context, (Class<?>) DailyWordsWidget.class);
            intent.setAction(DailyWordsWidget.ACTION_SKIP_WORD);
            return PendingIntent.getBroadcast(context, 0, intent, 201326592);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PendingIntent getMainActivityIntentWithExtra(Context context, String extraName, int requestCode) {
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.putExtra(extraName, true);
            intent.setFlags(67108864);
            return PendingIntent.getActivity(context, requestCode, intent, 201326592);
        }
    }
}
