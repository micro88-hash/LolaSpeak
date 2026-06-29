package com.lolaspeak.lolaspeak.modules.settings.interactor;

import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.helpers.ValidationHelper;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput;
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworkingInput;
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType;
import com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworkingInput;
import com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SettingFieldName;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SettingsInteractor.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010*\u001a\u00020+2\u0006\u0010%\u001a\u00020 H\u0016J\b\u0010,\u001a\u00020+H\u0002J\u0018\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0016J\b\u00101\u001a\u00020+H\u0016J\b\u00102\u001a\u00020+H\u0016J\u0010\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020'H\u0016J\b\u00105\u001a\u00020+H\u0016J\b\u00106\u001a\u00020+H\u0016J\u000e\u00107\u001a\u00020+H\u0082@¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020+2\u0006\u0010:\u001a\u00020 H\u0002J\b\u0010;\u001a\u00020+H\u0016J\b\u0010<\u001a\u00020+H\u0016J\b\u0010=\u001a\u00020+H\u0016J\b\u0010>\u001a\u00020+H\u0016J\b\u0010?\u001a\u00020+H\u0016J\u0010\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020 H\u0016J\b\u0010B\u001a\u00020+H\u0016J\b\u0010C\u001a\u00020+H\u0016J\b\u0010D\u001a\u00020+H\u0016J\b\u0010E\u001a\u00020+H\u0016J\b\u0010F\u001a\u00020+H\u0016J\b\u0010G\u001a\u00020+H\u0016J\b\u0010H\u001a\u00020+H\u0016J\u0010\u0010I\u001a\u00020+2\u0006\u0010J\u001a\u00020 H\u0016J\u0010\u0010K\u001a\u00020+2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u0010N\u001a\u00020+2\u0006\u0010O\u001a\u00020 H\u0016J\u000e\u0010P\u001a\u00020+H\u0082@¢\u0006\u0002\u00108J\b\u0010Q\u001a\u00020+H\u0016J\b\u0010R\u001a\u00020+H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010S\u001a\u00020TX\u0096\u0005¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/interactor/SettingsInteractor;", "Lcom/lolaspeak/lolaspeak/modules/settings/interactor/SettingsInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/settings/presenter/SettingsPresenterInput;", "settingsNetworking", "Lcom/lolaspeak/lolaspeak/modules/settings/networking/SettingsNetworkingInput;", "englishLevelNetworking", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;", "giftPurchaseListNetworking", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/networking/GiftPurchaseListNetworkingInput;", "journeyNetworking", "Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;", "familyPlanListNetworking", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/networking/FamilyPlanListNetworkingInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "menuType", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsMenuType;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/settings/presenter/SettingsPresenterInput;Lcom/lolaspeak/lolaspeak/modules/settings/networking/SettingsNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/networking/GiftPurchaseListNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/familyplanlist/networking/FamilyPlanListNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsMenuType;)V", "newJourneyFlow", "", "subscriptionData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionData;", "hasGiftPurchases", "hasFamilyPlan", "notificationsPermissionGranted", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "initialize", "", "presentMenu", "requestAuthorization", "email", "", "packageName", "requestEnglishLevelActivity", "requestJourneySettingsActivity", "setSelectedEnglishLevel", "selectedEnglishLevel", "requestChangeLanguageDialog", "requestLogout", "performLogout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openMainActivity", "fromLogout", "requestIssueReportModal", "deleteAccount", "cancelSubscription", "requestFaqList", "requestDailyWordsWidgetModal", "trackDailyWordsWidgetModalResult", "result", "requestGiftPurchaseScreen", "requestGiftPurchaseList", "requestGiftActivationScreen", "updateGiftPurchases", "requestFamilyPlanListScreen", "requestFamilyPlanPaywall", "updateSubscriptionData", "requestNotificationStateChanged", "isEnabled", "requestNotificationTimeChanged", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "notificationPermissionCompleted", "granted", "saveNotifications", "requestSharePopup", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsInteractor implements SettingsInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private EnglishLevel currentEnglishLevel;
    private final EnglishLevelNetworkingInput englishLevelNetworking;
    private final FamilyPlanListNetworkingInput familyPlanListNetworking;
    private final GiftPurchaseListNetworkingInput giftPurchaseListNetworking;
    private boolean hasFamilyPlan;
    private boolean hasGiftPurchases;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final JourneyNetworkingInput journeyNetworking;
    private final LocalStorageInput localStorage;
    private final SettingsMenuType menuType;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private boolean newJourneyFlow;
    private boolean notificationsPermissionGranted;
    private final PaywallServiceInput paywallService;
    private final SettingsPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private final SettingsNetworkingInput settingsNetworking;
    private SubscriptionData subscriptionData;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public SettingsInteractor(SettingsPresenterInput presenter, SettingsNetworkingInput settingsNetworking, EnglishLevelNetworkingInput englishLevelNetworking, GiftPurchaseListNetworkingInput giftPurchaseListNetworking, JourneyNetworkingInput journeyNetworking, FamilyPlanListNetworkingInput familyPlanListNetworking, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, PaywallServiceInput paywallService, LocalStorageInput localStorage, RemoteConfigServiceInput remoteConfigService, SettingsMenuType menuType) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(settingsNetworking, "settingsNetworking");
        Intrinsics.checkNotNullParameter(englishLevelNetworking, "englishLevelNetworking");
        Intrinsics.checkNotNullParameter(giftPurchaseListNetworking, "giftPurchaseListNetworking");
        Intrinsics.checkNotNullParameter(journeyNetworking, "journeyNetworking");
        Intrinsics.checkNotNullParameter(familyPlanListNetworking, "familyPlanListNetworking");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(menuType, "menuType");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.settingsNetworking = settingsNetworking;
        this.englishLevelNetworking = englishLevelNetworking;
        this.giftPurchaseListNetworking = giftPurchaseListNetworking;
        this.journeyNetworking = journeyNetworking;
        this.familyPlanListNetworking = familyPlanListNetworking;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.paywallService = paywallService;
        this.localStorage = localStorage;
        this.remoteConfigService = remoteConfigService;
        this.menuType = menuType;
        this.subscriptionData = new SubscriptionData();
        this.currentEnglishLevel = EnglishLevel.INTERMEDIATE;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void initialize(boolean notificationsPermissionGranted) {
        this.mixpanelAnalytics.SETTINGS_VIEW();
        this.notificationsPermissionGranted = notificationsPermissionGranted;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$initialize$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void presentMenu() {
        boolean z;
        String reviewAccountEmail = this.localStorage.getReviewAccountEmail();
        if (reviewAccountEmail.length() == 0) {
            reviewAccountEmail = this.user.getEmail();
        }
        String str = reviewAccountEmail;
        String id = this.user.getId();
        SettingsPresenterInput settingsPresenterInput = this.presenter;
        SettingsMenuType settingsMenuType = this.menuType;
        Intrinsics.checkNotNull(str);
        boolean z2 = true;
        boolean z3 = false;
        if (str.length() > 0) {
            z = true;
        } else {
            z = true;
            z2 = false;
        }
        if (this.localStorage.getNotificationIsEnabled() && this.notificationsPermissionGranted) {
            z3 = z;
        }
        DailyNotificationTime dailyNotificationTime = this.localStorage.getDailyNotificationTime();
        Intrinsics.checkNotNullExpressionValue(dailyNotificationTime, "getDailyNotificationTime(...)");
        settingsPresenterInput.presentMenu(settingsMenuType, z2, str, z3, dailyNotificationTime, BuildConfig.VERSION_NAME, 607, id, this.subscriptionData.isSubscribed(), this.hasGiftPurchases, this.newJourneyFlow, this.hasFamilyPlan);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestAuthorization(final String email, String packageName) {
        Object obj;
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
            this.presenter.presentButtonLoader(true);
            Iterator<T> it = this.remoteConfigService.getReviewAccounts().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (StringsKt.equals(((ReviewAccount) obj).getEmail(), StringsKt.trim((CharSequence) email).toString(), true)) {
                        break;
                    }
                }
            }
            ReviewAccount reviewAccount = (ReviewAccount) obj;
            if (reviewAccount != null) {
                this.localStorage.setReviewAccountEmail(reviewAccount.getEmail());
                this.presenter.presentMainActivity(false);
            } else {
                this.user.sendSignInLink(email, packageName, new UserInput.AuthorizationCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$requestAuthorization$1
                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void success() {
                        LocalStorageInput localStorageInput;
                        SettingsPresenterInput settingsPresenterInput;
                        SettingsPresenterInput settingsPresenterInput2;
                        localStorageInput = SettingsInteractor.this.localStorage;
                        localStorageInput.setEmailLinkAuthorization(email);
                        settingsPresenterInput = SettingsInteractor.this.presenter;
                        settingsPresenterInput.presentButtonLoader(false);
                        settingsPresenterInput2 = SettingsInteractor.this.presenter;
                        settingsPresenterInput2.presentSuccessEmailSent(email);
                        BuildersKt.launch(SettingsInteractor.this, Dispatchers.getIO(), null, new SettingsInteractor$requestAuthorization$1$success$1(SettingsInteractor.this, email, null), 2, null);
                    }

                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void failure(Exception e) {
                        SettingsPresenterInput settingsPresenterInput;
                        Intrinsics.checkNotNullParameter(e, "e");
                        settingsPresenterInput = SettingsInteractor.this.presenter;
                        settingsPresenterInput.presentButtonLoader(false);
                    }
                });
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestEnglishLevelActivity() {
        this.presenter.presentEnglishLevelActivity(this.currentEnglishLevel);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestJourneySettingsActivity() {
        this.presenter.presentJourneySettingsActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void setSelectedEnglishLevel(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        this.currentEnglishLevel = selectedEnglishLevel;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestChangeLanguageDialog() {
        this.mixpanelAnalytics.SETTINGS_PRESS_FIELD(SettingFieldName.LANGUAGE);
        if (Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
            this.presenter.presentChangeLanguageScreen();
        } else {
            this.presenter.presentLanguagesScreen(LanguagesScreenType.COMMON_LANGUAGE);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestLogout() {
        this.presenter.presentLoaderState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$requestLogout$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performLogout(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1 r0 = (com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1 r0 = new com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$1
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
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r5 = r4.internalAnalytics
            r0.label = r3
            java.lang.Object r5 = r5.getTokenForUserIdChanging(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            java.lang.String r5 = (java.lang.String) r5
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r0 = r4.localStorage
            if (r5 != 0) goto L48
            java.lang.String r5 = ""
        L48:
            r0.setTokenForUserIdChanging(r5)
            com.lolaspeak.lolaspeak.services.user.UserInput r5 = r4.user
            com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$2 r0 = new com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor$performLogout$2
            r0.<init>()
            com.lolaspeak.lolaspeak.services.user.UserInput$AuthorizationCallback r0 = (com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback) r0
            r5.logout(r0)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractor.performLogout(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openMainActivity(boolean fromLogout) {
        this.presenter.presentMainActivity(fromLogout);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestIssueReportModal() {
        this.presenter.presentIssueReportModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void deleteAccount() {
        this.presenter.presentLoaderState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$deleteAccount$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void cancelSubscription() {
        this.presenter.presentCancelSubscription();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$cancelSubscription$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestFaqList() {
        this.presenter.presentFaqList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestDailyWordsWidgetModal() {
        this.presenter.presentDailyWordsWidgetModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void trackDailyWordsWidgetModalResult(boolean result) {
        if (result) {
            this.mixpanelAnalytics.WIDGET_ADD(Source.SETTINGS);
        } else {
            this.mixpanelAnalytics.WIDGET_SKIP(Source.SETTINGS);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestGiftPurchaseScreen() {
        this.presenter.presentGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestGiftPurchaseList() {
        this.presenter.presentGiftPurchaseList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestGiftActivationScreen() {
        this.presenter.presentGiftActivationScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void updateGiftPurchases() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$updateGiftPurchases$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestFamilyPlanListScreen() {
        this.presenter.presentFamilyPlanListScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestFamilyPlanPaywall() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void updateSubscriptionData() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$updateSubscriptionData$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestNotificationStateChanged(boolean isEnabled) {
        if (isEnabled) {
            this.presenter.requestNotification();
            return;
        }
        this.localStorage.setNotificationIsEnabled(false);
        this.presenter.disableNotification();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$requestNotificationStateChanged$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestNotificationTimeChanged(DailyNotificationTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.localStorage.setDailyNotificationTime(time);
        if (this.localStorage.getNotificationIsEnabled()) {
            this.presenter.disableNotification();
            this.presenter.requestNotification();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void notificationPermissionCompleted(boolean granted) {
        this.notificationsPermissionGranted = granted;
        this.localStorage.setNotificationIsEnabled(granted);
        presentMenu();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$notificationPermissionCompleted$1(this, granted, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveNotifications(Continuation<? super Unit> continuation) {
        Object saveNotifications = this.settingsNetworking.saveNotifications(this.localStorage.getNotificationIsEnabled(), this.localStorage.getDailyNotificationTime().toString(), continuation);
        return saveNotifications == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? saveNotifications : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void requestSharePopup() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new SettingsInteractor$requestSharePopup$1(this, null), 2, null);
        this.presenter.presentSharePopup();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
    public void close() {
        this.presenter.close();
    }
}
