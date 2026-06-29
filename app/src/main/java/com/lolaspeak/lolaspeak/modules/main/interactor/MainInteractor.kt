package com.lolaspeak.lolaspeak.modules.main.interactor;

import android.net.Uri;
import com.google.firebase.auth.EmailAuthProvider;
import com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput;
import com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.modules.main.networking.MainNetworkingInput;
import com.lolaspeak.lolaspeak.modules.main.presenter.MainPresenterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo;
import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MainInteractor.kt */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001\\By\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020+H\u0016J\u000e\u0010-\u001a\u00020+H\u0082@¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020+H\u0016J\u000e\u00100\u001a\u00020+H\u0082@¢\u0006\u0002\u0010.J\u0016\u00101\u001a\u00020+2\u0006\u00102\u001a\u000203H\u0082@¢\u0006\u0002\u00104J\u000e\u00105\u001a\u00020+H\u0082@¢\u0006\u0002\u0010.J\b\u00106\u001a\u00020+H\u0002J\u0010\u00107\u001a\u00020+2\u0006\u00108\u001a\u00020\u0016H\u0016J\u0016\u00109\u001a\u00020+2\u0006\u00108\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020+H\u0082@¢\u0006\u0002\u0010.J\b\u0010<\u001a\u00020+H\u0016J\b\u0010=\u001a\u00020+H\u0002J\u0016\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010@J\b\u0010A\u001a\u00020+H\u0016J\u0016\u0010B\u001a\u00020+2\u0006\u0010C\u001a\u00020DH\u0082@¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u00020+H\u0016J\u0010\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020+H\u0016J\b\u0010K\u001a\u00020+H\u0016J\b\u0010L\u001a\u00020+H\u0002J\b\u0010M\u001a\u00020+H\u0016J\u0010\u0010N\u001a\u00020+2\u0006\u0010C\u001a\u00020DH\u0016J\b\u0010O\u001a\u00020+H\u0016J\b\u0010P\u001a\u00020+H\u0016J\b\u0010Q\u001a\u00020+H\u0016J\b\u0010R\u001a\u00020+H\u0016J\b\u0010S\u001a\u00020+H\u0016J\u0010\u0010T\u001a\u00020+2\u0006\u0010C\u001a\u00020UH\u0016J\u0010\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020'H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010X\u001a\u00020YX\u0096\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/interactor/MainInteractor;", "Lcom/lolaspeak/lolaspeak/modules/main/interactor/MainInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/main/presenter/MainPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/main/networking/MainNetworkingInput;", "languagesNetworking", "Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "emailAuthLink", "Landroid/net/Uri;", "openedFromOnboardingLanguages", "", "openedFromLogout", "openJourneyTab", "openWordsToLearn", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/main/presenter/MainPresenterInput;Lcom/lolaspeak/lolaspeak/modules/main/networking/MainNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Landroid/net/Uri;ZZZZ)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "loaderMessageJob", "Lkotlinx/coroutines/Job;", "initializationComplete", "lastShownPaywall", "", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "navigationState", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "healthCheckResponse", "Lcom/lolaspeak/lolaspeak/networking/model/main/HealthCheckResponse;", "initialize", "", "checkOnboardingOnNewIntent", "checkSoftAndForceUpdate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestContinueWithoutUpdate", "updateStatusChecked", "checkOnboardingFlow", "onboardingStartScreen", "Lcom/lolaspeak/lolaspeak/modules/main/model/OnboardingStartScreen;", "(Lcom/lolaspeak/lolaspeak/modules/main/model/OnboardingStartScreen;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSelectedLanguages", "playLoaderMessageAnimation", "requestAuthorizeByEmailLink", "emailLink", "authorizeByEmailLink", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeUserIdForAnalytics", "hideLoader", "initializeTabsUI", "emailLinkAuthorizationComplete", "success", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "successScreenVideoFinished", "checkAndShowPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "(Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestUpdate", "trackApplicationOpenedFromNotificationEvent", "notificationText", "", "stopLoaderAnimation", "requestPaywallUpdate", "updatePaywallAndGiftBadges", "paywallBadgeTimeExpired", "requestPaywall", "firstLoadStarted", "firstLoadCompleted", "requestProfileStreak", "requestWordsToLearn", "requestDailyWidgetUpdate", "trackWidgetAppOpenedEvent", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WidgetAppOpenedSource;", "requestNavigationState", "state", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MainInteractor implements MainInteractorInput, CoroutineScope {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> loaderMessages = CollectionsKt.listOf((Object[]) new String[]{"Personalizing content...", "Downloading interactive videos...", "Preparing your pronunciation pack...", "Translating subtitles...", "Adding music...", "Preparing awards...", "Getting video tips for you...", "Finishing touches (hopefully)!", "You are a few seconds early!", "Still faster than a Windows update...", "Want a joke while you wait?", "Here is a joke for you:", "Why are spiders so smart?", "They can find everything on the web!", "Still waiting? Oh oh!", "Did anyone tell you,", "you are extremely patient...", "Ok, here is another joke:", "Knock, knock", "Who's there?", "Interrupting cow", "Interrupting what?!", "MOO!", "Still waiting?", "Our bad, we'll fix it", "Here is another joke:", "Why was the cat sitting", "on the computer?", "It wanted to keep an eye on the mouse!", "Another one? Here you go:", "A man walks into a bar", "with a piece of asphalt", "under his arm and says:", "One beer, please, and one for the road!", "Still waiting?", "I would close the app by now...", "Patience truly is a virtue!", "Perhaps download the", "latest update instead?"});
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Uri emailAuthLink;
    private HealthCheckResponse healthCheckResponse;
    private boolean initializationComplete;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final LanguagesNetworkingInput languagesNetworking;
    private Set<PaywallType> lastShownPaywall;
    private Job loaderMessageJob;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private TabItemState navigationState;
    private final MainNetworkingInput networking;
    private boolean openJourneyTab;
    private boolean openWordsToLearn;
    private final boolean openedFromLogout;
    private boolean openedFromOnboardingLanguages;
    private final PaywallServiceInput paywallService;
    private final MainPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public MainInteractor(MainPresenterInput presenter, MainNetworkingInput networking, LanguagesNetworkingInput languagesNetworking, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, PaywallServiceInput paywallService, RemoteConfigServiceInput remoteConfigService, LocalStorageInput localStorage, Uri uri, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(languagesNetworking, "languagesNetworking");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.languagesNetworking = languagesNetworking;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.paywallService = paywallService;
        this.remoteConfigService = remoteConfigService;
        this.localStorage = localStorage;
        this.emailAuthLink = uri;
        this.openedFromOnboardingLanguages = z;
        this.openedFromLogout = z2;
        this.openJourneyTab = z3;
        this.openWordsToLearn = z4;
        this.user = new User();
        this.lastShownPaywall = new LinkedHashSet();
        this.navigationState = TabItemState.JOURNEY;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void checkOnboardingOnNewIntent() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$checkOnboardingOnNewIntent$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r6.fetch(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkSoftAndForceUpdate(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1 r0 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1 r0 = new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L74
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput r6 = r5.remoteConfigService
            r0.label = r4
            java.lang.Object r6 = r6.fetch(r0)
            if (r6 != r1) goto L47
            goto L73
        L47:
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r6 = r5.mixpanelAnalytics
            com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput r2 = r5.remoteConfigService
            java.util.List r2 = r2.getInactiveEvents()
            r6.setInactiveEvents(r2)
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r6 = r5.mixpanelAnalytics
            com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput r2 = r5.remoteConfigService
            boolean r2 = r2.isMixpanelEnabled()
            r6.setMixpanelEnabled(r2)
            kotlinx.coroutines.MainCoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$2 r2 = new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$checkSoftAndForceUpdate$2
            r4 = 0
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkSoftAndForceUpdate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestContinueWithoutUpdate() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$requestContinueWithoutUpdate$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateStatusChecked(Continuation<? super Unit> continuation) {
        OnboardingStartScreen onboardingStartScreen;
        Uri uri = this.emailAuthLink;
        if (uri != null) {
            Object authorizeByEmailLink = authorizeByEmailLink(uri, continuation);
            return authorizeByEmailLink == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? authorizeByEmailLink : Unit.INSTANCE;
        }
        String reviewAccountEmail = this.localStorage.getReviewAccountEmail();
        Intrinsics.checkNotNullExpressionValue(reviewAccountEmail, "getReviewAccountEmail(...)");
        if (reviewAccountEmail.length() > 0) {
            onboardingStartScreen = OnboardingStartScreen.LANGUAGES;
        } else {
            onboardingStartScreen = OnboardingStartScreen.GET_STARTED;
        }
        Object checkOnboardingFlow = checkOnboardingFlow(onboardingStartScreen, continuation);
        return checkOnboardingFlow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? checkOnboardingFlow : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0128, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r2, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e9, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008c, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r12, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010c, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r12, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0147, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r2, r0) == r1) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkOnboardingFlow(com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkOnboardingFlow(com.lolaspeak.lolaspeak.modules.main.model.OnboardingStartScreen, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSelectedLanguages(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1 r0 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1 r0 = new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$updateSelectedLanguages$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput r5 = r4.languagesNetworking
            r0.label = r3
            java.lang.Object r5 = r5.getSelectedLanguages(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse r5 = (com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse) r5
            if (r5 == 0) goto L86
            com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage r0 = r5.getLanguage()
            java.lang.String r1 = ""
            if (r0 == 0) goto L61
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r2 = r4.localStorage
            java.lang.String r3 = r0.getIso()
            r2.setCurrentLanguage(r3)
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r2 = r4.localStorage
            java.lang.String r0 = r0.getName()
            if (r0 != 0) goto L5e
            r0 = r1
        L5e:
            r2.setCurrentLanguageName(r0)
        L61:
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r0 = r4.localStorage
            com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage r2 = r5.getSecondLanguage()
            if (r2 == 0) goto L6f
            java.lang.String r2 = r2.getIso()
            if (r2 != 0) goto L70
        L6f:
            r2 = r1
        L70:
            r0.setSecondLanguage(r2)
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r4 = r4.localStorage
            com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage r5 = r5.getSecondLanguage()
            if (r5 == 0) goto L83
            java.lang.String r5 = r5.getName()
            if (r5 != 0) goto L82
            goto L83
        L82:
            r1 = r5
        L83:
            r4.setSecondLanguageName(r1)
        L86:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.updateSelectedLanguages(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playLoaderMessageAnimation() {
        Job launch$default;
        Job job = this.loaderMessageJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getMain(), null, new MainInteractor$playLoaderMessageAnimation$1(this, null), 2, null);
        this.loaderMessageJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestAuthorizeByEmailLink(Uri emailLink) {
        Intrinsics.checkNotNullParameter(emailLink, "emailLink");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$requestAuthorizeByEmailLink$1(this, emailLink, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0150, code lost:
    
        if (r12.signIn(r10, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0128, code lost:
    
        if (emailLinkAuthorizationComplete(true, r0) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b1, code lost:
    
        if (r12 == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a1, code lost:
    
        if (emailLinkAuthorizationComplete(false, r0) == r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object authorizeByEmailLink(android.net.Uri r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.authorizeByEmailLink(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changeUserIdForAnalytics(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1 r0 = (com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1 r0 = new com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor$changeUserIdForAnalytics$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r6 = r5.localStorage
            java.lang.String r6 = r6.getTokenForUserIdChanging()
            java.lang.String r2 = "getTokenForUserIdChanging(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L63
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r6 = r5.internalAnalytics
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r4 = r5.localStorage
            java.lang.String r4 = r4.getTokenForUserIdChanging()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            r0.label = r3
            java.lang.Object r6 = r6.changeUserId(r4, r0)
            if (r6 != r1) goto L5c
            return r1
        L5c:
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r5 = r5.localStorage
            java.lang.String r6 = ""
            r5.setTokenForUserIdChanging(r6)
        L63:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.changeUserIdForAnalytics(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void hideLoader() {
        this.presenter.hideLoader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeTabsUI() {
        this.presenter.presentTabs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0148, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0163, code lost:
    
        if (checkOnboardingFlow(r3, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        if (r10 != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bb, code lost:
    
        if (r10.authorize(r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a4, code lost:
    
        if (r10 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0180, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0) == r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emailLinkAuthorizationComplete(boolean r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.emailLinkAuthorizationComplete(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void successScreenVideoFinished() {
        this.presenter.presentLoaderTitle("", true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$successScreenVideoFinished$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0104, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r6, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0134, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r6, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0074, code lost:
    
        if (r10 == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkAndShowPaywall(com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractor.checkAndShowPaywall(com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestUpdate() {
        this.presenter.presentUpdate();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void trackApplicationOpenedFromNotificationEvent(String notificationText) {
        Intrinsics.checkNotNullParameter(notificationText, "notificationText");
        this.mixpanelAnalytics.APPLICATION_OPENED_NOTIFICATION(notificationText);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void stopLoaderAnimation() {
        Job job = this.loaderMessageJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.presenter.presentLoaderTitle("", false);
        this.presenter.presentLoaderMessage("");
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestPaywallUpdate() {
        if (this.initializationComplete) {
            BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$requestPaywallUpdate$1(this, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePaywallAndGiftBadges() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo != null) {
            if (currentPaywallInfo.getPaywallType() == PaywallType.NONE) {
                this.presenter.hidePaywallBadge();
            } else {
                this.presenter.showPaywallBadge(currentPaywallInfo.getPaywallType(), currentPaywallInfo.getAnnualFreeTrial().isAvailable(), currentPaywallInfo.getOfferExpiresMillis(), currentPaywallInfo.getCurrentDiscount());
            }
            if (currentPaywallInfo.getIsSubscribed() && !currentPaywallInfo.getGiftPromoList().isEmpty()) {
                GiftPromo giftPromo = (GiftPromo) CollectionsKt.first((List) currentPaywallInfo.getGiftPromoList());
                if (!this.localStorage.getGiftPromoViewed(this.user.getId(), giftPromo.getId())) {
                    MainPresenterInput mainPresenterInput = this.presenter;
                    String image = giftPromo.getImage();
                    if (image == null) {
                        image = "";
                    }
                    mainPresenterInput.showGiftBadge(image, giftPromo.getTitle());
                    return;
                }
                this.presenter.hideGiftBadge();
                return;
            }
            this.presenter.hideGiftBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void paywallBadgeTimeExpired() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$paywallBadgeTimeExpired$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer(source, false);
        } else {
            this.presenter.presentPaywall(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void firstLoadStarted() {
        updatePaywallAndGiftBadges();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void firstLoadCompleted() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$firstLoadCompleted$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestProfileStreak() {
        this.presenter.presentProfileStreak();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestWordsToLearn() {
        this.presenter.presentWordsToLearn();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestDailyWidgetUpdate() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new MainInteractor$requestDailyWidgetUpdate$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void trackWidgetAppOpenedEvent(WidgetAppOpenedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.mixpanelAnalytics.WIDGET_APP_OPENED(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
    public void requestNavigationState(TabItemState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.navigationState = state;
        this.presenter.presentNavigationState(state);
    }

    /* compiled from: MainInteractor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/interactor/MainInteractor$Companion;", "", "<init>", "()V", "loaderMessages", "", "", "getLoaderMessages", "()Ljava/util/List;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getLoaderMessages() {
            return MainInteractor.loaderMessages;
        }
    }
}
