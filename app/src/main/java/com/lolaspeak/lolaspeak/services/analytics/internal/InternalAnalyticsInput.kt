package com.lolaspeak.lolaspeak.services.analytics.internal;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: InternalAnalyticsInput.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJR\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020(0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020(0-H¦@¢\u0006\u0002\u0010/J&\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020\bH¦@¢\u0006\u0002\u00104J\u0016\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020(H¦@¢\u0006\u0002\u00107¨\u00068À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "", "eventFirstLaunch", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchEventResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInstanceId", "", "instanceId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventNotificationEnabled", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventLanguage", "language", "eventUsersLevel", "level", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventOnboardingFinished", "eventJourneysItemFinished", "kind", "eventTipFinished", "eventEpisodeFinished", "quality", "", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventWatchVideoFinished", "eventPhraseFinished", "eventChatFinished", "getTokenForUserIdChanging", "changeUserId", "token", "experimentAndroidPaywallMar16", "isNew", "eventOnboardingFlowFinished", "onboardingFlowTime", "", "topicsCount", "", "strugglesCount", "strugglesVideosCount", "name", "how", "", "why", "(JIIILjava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventSubscriptionSuccessful", "paywallTime", "paywallActivitiesCount", "paywallSource", "(JILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventCancelSubscriptionView", "step", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface InternalAnalyticsInput {
    Object changeUserId(String str, Continuation<? super Unit> continuation);

    Object eventCancelSubscriptionView(int i, Continuation<? super Unit> continuation);

    Object eventChatFinished(float f, Continuation<? super Unit> continuation);

    Object eventEpisodeFinished(float f, Continuation<? super Unit> continuation);

    Object eventFirstLaunch(Continuation<? super InternalAnalytics.FirstLaunchEventResult> continuation);

    Object eventJourneysItemFinished(String str, Continuation<? super Unit> continuation);

    Object eventLanguage(String str, Continuation<? super Unit> continuation);

    Object eventNotificationEnabled(boolean z, Continuation<? super Unit> continuation);

    Object eventOnboardingFinished(Continuation<? super Unit> continuation);

    Object eventOnboardingFlowFinished(long j, int i, int i2, int i3, String str, List<Integer> list, List<Integer> list2, Continuation<? super Unit> continuation);

    Object eventPhraseFinished(float f, Continuation<? super Unit> continuation);

    Object eventSubscriptionSuccessful(long j, int i, String str, Continuation<? super Unit> continuation);

    Object eventTipFinished(Continuation<? super Unit> continuation);

    Object eventUsersLevel(EnglishLevel englishLevel, Continuation<? super Unit> continuation);

    Object eventWatchVideoFinished(Continuation<? super Unit> continuation);

    Object experimentAndroidPaywallMar16(boolean z, Continuation<? super Unit> continuation);

    Object getTokenForUserIdChanging(Continuation<? super String> continuation);

    Object setInstanceId(String str, Continuation<? super Unit> continuation);
}
