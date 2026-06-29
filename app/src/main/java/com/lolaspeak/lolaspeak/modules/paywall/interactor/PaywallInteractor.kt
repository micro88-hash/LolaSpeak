package com.lolaspeak.lolaspeak.modules.paywall.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.revenuecat.purchases.Package;
import java.text.NumberFormat;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PaywallInteractor.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020&H\u0002J\u0010\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020&H\u0016J\u0010\u0010,\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010-\u001a\u00020&H\u0016J\b\u0010.\u001a\u00020&H\u0016J\b\u0010/\u001a\u00020&H\u0016J\b\u00100\u001a\u00020&H\u0016J\b\u00101\u001a\u00020&H\u0016J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0016J\u0010\u00104\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u000206X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/interactor/PaywallInteractor;", "Lcom/lolaspeak/lolaspeak/modules/paywall/interactor/PaywallInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/paywall/presenter/PaywallPresenterInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "activitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/paywall/presenter/PaywallPresenterInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Ljava/lang/String;)V", "paywallSessionId", "startTimeMillis", "", "paywallActivitiesCount", "", "scrollEventTracked", "", "isDualOptionPaywall", "isWeeklyThreeMonthTest", "()Z", "isWeeklyThreeMonthTest$delegate", "Lkotlin/Lazy;", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "initialize", "", "processSubscriptionData", "requestPayment", "activity", "Landroid/app/Activity;", "requestPaywallOptionsModal", "requestOfferByDuration", "resetOfferDuration", "requestPrivacyPolicy", "requestTermsAndConditions", "closeButtonClick", "requestClose", "trackCloseEvent", "onScroll", "requestPriceAndDurationTextUpdate", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallInteractor implements PaywallInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Source activitySource;
    private final String episodeName;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isDualOptionPaywall;

    /* renamed from: isWeeklyThreeMonthTest$delegate, reason: from kotlin metadata */
    private final Lazy isWeeklyThreeMonthTest;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private OfferDuration offerDuration;
    private int paywallActivitiesCount;
    private final PaywallServiceInput paywallService;
    private final String paywallSessionId;
    private final PaywallPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private boolean scrollEventTracked;
    private final long startTimeMillis;

    /* compiled from: PaywallInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PaywallType.values().length];
            try {
                iArr[PaywallType.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaywallType.SPECIAL_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaywallType.BEST_OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OfferDuration.values().length];
            try {
                iArr2[OfferDuration.WEEKLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OfferDuration.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OfferDuration.THREE_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OfferDuration.ANNUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public PaywallInteractor(PaywallPresenterInput presenter, PaywallServiceInput paywallService, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, RemoteConfigServiceInput remoteConfigService, Source activitySource, String episodeName) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(activitySource, "activitySource");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.paywallService = paywallService;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.remoteConfigService = remoteConfigService;
        this.activitySource = activitySource;
        this.episodeName = episodeName;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.paywallSessionId = uuid;
        this.startTimeMillis = System.currentTimeMillis();
        this.isDualOptionPaywall = true;
        this.isWeeklyThreeMonthTest = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean isWeeklyThreeMonthTest_delegate$lambda$0;
                isWeeklyThreeMonthTest_delegate$lambda$0 = PaywallInteractor.isWeeklyThreeMonthTest_delegate$lambda$0(PaywallInteractor.this);
                return Boolean.valueOf(isWeeklyThreeMonthTest_delegate$lambda$0);
            }
        });
        this.offerDuration = OfferDuration.ANNUAL;
    }

    private final boolean isWeeklyThreeMonthTest() {
        return ((Boolean) this.isWeeklyThreeMonthTest.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isWeeklyThreeMonthTest_delegate$lambda$0(PaywallInteractor paywallInteractor) {
        return paywallInteractor.remoteConfigService.getAbTest19();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void initialize() {
        PaywallType paywallType;
        PaywallInfo.FreeTrialData annualFreeTrial;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
            paywallType = PaywallType.NONE;
        }
        boolean isAvailable = (currentPaywallInfo == null || (annualFreeTrial = currentPaywallInfo.getAnnualFreeTrial()) == null) ? false : annualFreeTrial.isAvailable();
        this.offerDuration = (isWeeklyThreeMonthTest() && isAvailable) ? OfferDuration.THREE_MONTH : OfferDuration.ANNUAL;
        PaywallInteractor paywallInteractor = this;
        BuildersKt.launch(paywallInteractor, Dispatchers.getIO(), null, new PaywallInteractor$initialize$1(this, paywallType, null), 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[paywallType.ordinal()];
        if (i == 1) {
            this.presenter.presentFullPriceOfferScreen(isAvailable, this.isDualOptionPaywall);
        } else if (i == 2) {
            this.presenter.presentSpecialOfferScreen();
            long offerExpiresMillis = currentPaywallInfo != null ? currentPaywallInfo.getOfferExpiresMillis() : 0L;
            if (offerExpiresMillis > 0) {
                this.presenter.presentOfferTimer(offerExpiresMillis);
            }
        } else if (i == 3) {
            BuildersKt.launch(paywallInteractor, Dispatchers.getIO(), null, new PaywallInteractor$initialize$2(this, null), 2, null);
            this.presenter.presentBestOfferScreen();
        } else {
            requestClose();
            return;
        }
        processSubscriptionData();
    }

    private final void processSubscriptionData() {
        float baseMonthlyPrice;
        float baseAnnualPrice;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo != null) {
            PaywallServiceInput paywallServiceInput = this.paywallService;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            NumberFormat priceFormatter = paywallServiceInput.getPriceFormatter(currentLanguage);
            boolean isAvailable = currentPaywallInfo.getAnnualFreeTrial().isAvailable();
            boolean z = isWeeklyThreeMonthTest() && isAvailable;
            if (currentPaywallInfo.getPaywallType() != PaywallType.FREE_TRIAL) {
                baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseMonthlyPrice();
            } else if (z) {
                baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseWeeklyPrice();
            } else {
                baseMonthlyPrice = currentPaywallInfo.getPrices().getBaseThreeMonthPrice();
            }
            String format = priceFormatter.format(Float.valueOf(baseMonthlyPrice));
            int i = WhenMappings.$EnumSwitchMapping$0[currentPaywallInfo.getPaywallType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    baseAnnualPrice = currentPaywallInfo.getPrices().getSpecialOfferPrice();
                } else {
                    baseAnnualPrice = i != 3 ? 0.0f : currentPaywallInfo.getPrices().getBestOfferPrice();
                }
            } else if (z) {
                baseAnnualPrice = currentPaywallInfo.getPrices().getBaseThreeMonthPrice();
            } else {
                baseAnnualPrice = currentPaywallInfo.getPrices().getBaseAnnualPrice();
            }
            String format2 = priceFormatter.format(Float.valueOf(baseAnnualPrice));
            String format3 = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseAnnualPrice()));
            if (currentPaywallInfo.getPaywallType() != PaywallType.FREE_TRIAL) {
                if (currentPaywallInfo.getPaywallType() == PaywallType.SPECIAL_OFFER) {
                    String format4 = priceFormatter.format(Float.valueOf(baseAnnualPrice / 12));
                    PaywallPresenterInput paywallPresenterInput = this.presenter;
                    PaywallInfo currentPaywallInfo2 = this.paywallService.getCurrentPaywallInfo();
                    paywallPresenterInput.presentDiscountAnimation(currentPaywallInfo2 != null ? currentPaywallInfo2.getCurrentDiscount() : 0);
                    PaywallPresenterInput paywallPresenterInput2 = this.presenter;
                    OfferDuration offerDuration = OfferDuration.MONTHLY;
                    Intrinsics.checkNotNull(format);
                    OfferDuration offerDuration2 = OfferDuration.ANNUAL;
                    Intrinsics.checkNotNull(format2);
                    Intrinsics.checkNotNull(format3);
                    Intrinsics.checkNotNull(format4);
                    paywallPresenterInput2.presentSpecialOfferData(offerDuration, format, offerDuration2, format2, format3, format4);
                    return;
                }
                if (currentPaywallInfo.getPaywallType() == PaywallType.BEST_OFFER) {
                    PaywallPresenterInput paywallPresenterInput3 = this.presenter;
                    PaywallInfo currentPaywallInfo3 = this.paywallService.getCurrentPaywallInfo();
                    paywallPresenterInput3.presentDiscountAnimation(currentPaywallInfo3 != null ? currentPaywallInfo3.getCurrentDiscount() : 0);
                    PaywallPresenterInput paywallPresenterInput4 = this.presenter;
                    Intrinsics.checkNotNull(format2);
                    Intrinsics.checkNotNull(format3);
                    paywallPresenterInput4.presentBestOfferData(format2, format3);
                    return;
                }
                return;
            }
            if (z) {
                OfferDuration offerDuration3 = OfferDuration.WEEKLY;
                String format5 = priceFormatter.format(Float.valueOf(baseMonthlyPrice));
                int days = currentPaywallInfo.getWeeklyFreeTrial().getDays();
                OfferDuration offerDuration4 = OfferDuration.THREE_MONTH;
                String format6 = priceFormatter.format(Float.valueOf(baseAnnualPrice / 13));
                int days2 = currentPaywallInfo.getThreeMonthFreeTrial().getDays();
                PaywallPresenterInput paywallPresenterInput5 = this.presenter;
                Intrinsics.checkNotNull(format);
                Intrinsics.checkNotNull(format5);
                Intrinsics.checkNotNull(format2);
                Intrinsics.checkNotNull(format6);
                paywallPresenterInput5.presentFullPriceOfferData(offerDuration3, format, format5, days, offerDuration4, format2, format6, days2, this.remoteConfigService.showLongSubscribeButtonText());
                this.presenter.presentFreeTrialContinueButton(days2, this.remoteConfigService.showLongSubscribeButtonText());
                return;
            }
            OfferDuration offerDuration5 = OfferDuration.THREE_MONTH;
            String format7 = priceFormatter.format(Float.valueOf(baseMonthlyPrice / 3));
            int days3 = currentPaywallInfo.getThreeMonthFreeTrial().getDays();
            OfferDuration offerDuration6 = OfferDuration.ANNUAL;
            String format8 = priceFormatter.format(Float.valueOf(baseAnnualPrice / 12));
            int days4 = currentPaywallInfo.getAnnualFreeTrial().getDays();
            PaywallPresenterInput paywallPresenterInput6 = this.presenter;
            Intrinsics.checkNotNull(format);
            Intrinsics.checkNotNull(format7);
            Intrinsics.checkNotNull(format2);
            Intrinsics.checkNotNull(format8);
            paywallPresenterInput6.presentFullPriceOfferData(offerDuration5, format, format7, days3, offerDuration6, format2, format8, days4, this.remoteConfigService.showLongSubscribeButtonText());
            if (isAvailable) {
                this.presenter.presentFreeTrialContinueButton(days4, this.remoteConfigService.showLongSubscribeButtonText());
                return;
            } else {
                this.presenter.presentSubscribeButton();
                return;
            }
        }
        requestClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestPayment(Activity activity) {
        PaywallInfo.ProductPackageData products;
        PaywallType paywallType;
        PaywallInfo.ProductPackageData products2;
        PaywallInfo.ProductPackageData products3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.paywallActivitiesCount++;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        int i = WhenMappings.$EnumSwitchMapping$1[this.offerDuration.ordinal()];
        Package r2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PaywallType paywallType2 = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
                    int i2 = paywallType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paywallType2.ordinal()];
                    if (i2 == 1) {
                        r2 = currentPaywallInfo.getProducts().getBaseAnnualPackage();
                    } else if (i2 == 2) {
                        r2 = currentPaywallInfo.getProducts().getSpecialOfferPackage();
                    } else if (i2 == 3) {
                        r2 = currentPaywallInfo.getProducts().getBestOfferPackage();
                    }
                } else if (currentPaywallInfo != null && (products3 = currentPaywallInfo.getProducts()) != null) {
                    r2 = products3.getBaseThreeMonthPackage();
                }
            } else if (currentPaywallInfo != null && (products2 = currentPaywallInfo.getProducts()) != null) {
                r2 = products2.getBaseMonthlyPackage();
            }
        } else if (currentPaywallInfo != null && (products = currentPaywallInfo.getProducts()) != null) {
            r2 = products.getBaseWeeklyPackage();
        }
        Package r7 = r2;
        if (r7 != null) {
            if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
                paywallType = PaywallType.NONE;
            }
            PaywallType paywallType3 = paywallType;
            this.mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(this.activitySource, paywallType3.getAnalyticsName(), this.offerDuration.name());
            BuildersKt.launch(this, Dispatchers.getIO(), null, new PaywallInteractor$requestPayment$1(currentPaywallInfo, paywallType3, this, activity, r7, null), 2, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestPaywallOptionsModal() {
        this.presenter.presentPaywallOptionsModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestOfferByDuration(OfferDuration offerDuration) {
        PaywallType paywallType;
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        boolean z = this.offerDuration == offerDuration;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo == null || (paywallType = currentPaywallInfo.getPaywallType()) == null) {
            paywallType = PaywallType.NONE;
        }
        this.mixpanelAnalytics.PAYWALL_TAPPED_OPTION(this.activitySource, paywallType.getAnalyticsName(), this.episodeName, this.offerDuration.name(), z);
        if (z) {
            this.presenter.presentRepeatTap();
        } else {
            this.paywallActivitiesCount++;
            this.offerDuration = offerDuration;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void resetOfferDuration() {
        PaywallInfo.FreeTrialData annualFreeTrial;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        boolean z = false;
        boolean isAvailable = (currentPaywallInfo == null || (annualFreeTrial = currentPaywallInfo.getAnnualFreeTrial()) == null) ? false : annualFreeTrial.isAvailable();
        if (isWeeklyThreeMonthTest() && isAvailable) {
            z = true;
        }
        if (this.isDualOptionPaywall && isAvailable) {
            PaywallInfo currentPaywallInfo2 = this.paywallService.getCurrentPaywallInfo();
            if ((currentPaywallInfo2 != null ? currentPaywallInfo2.getPaywallType() : null) != PaywallType.SPECIAL_OFFER) {
                return;
            }
        }
        this.offerDuration = z ? OfferDuration.THREE_MONTH : OfferDuration.ANNUAL;
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestPrivacyPolicy() {
        this.presenter.presentPrivacyPolicy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestTermsAndConditions() {
        this.presenter.presentTermsAndConditions();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void closeButtonClick() {
        this.mixpanelAnalytics.PAYWALL_CLOSE();
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if ((currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null) == PaywallType.BEST_OFFER) {
            this.presenter.presentConfirmationAlert();
        } else {
            requestClose();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestClose() {
        trackCloseEvent();
        BuildersKt.launch(this, Dispatchers.getMain(), null, new PaywallInteractor$requestClose$1(this, null), 2, null);
    }

    private final void trackCloseEvent() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PaywallInteractor$trackCloseEvent$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void onScroll() {
        if (this.scrollEventTracked) {
            return;
        }
        this.scrollEventTracked = true;
        this.mixpanelAnalytics.PAYWALL_SCROLL();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
    public void requestPriceAndDurationTextUpdate(OfferDuration offerDuration) {
        String format;
        int days;
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if ((currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null) == PaywallType.FREE_TRIAL) {
            PaywallServiceInput paywallServiceInput = this.paywallService;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            NumberFormat priceFormatter = paywallServiceInput.getPriceFormatter(currentLanguage);
            int i = WhenMappings.$EnumSwitchMapping$1[offerDuration.ordinal()];
            if (i == 1) {
                format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseWeeklyPrice()));
            } else if (i == 2) {
                format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseMonthlyPrice()));
            } else if (i == 3) {
                format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseThreeMonthPrice()));
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                format = priceFormatter.format(Float.valueOf(currentPaywallInfo.getPrices().getBaseAnnualPrice()));
            }
            int i2 = WhenMappings.$EnumSwitchMapping$1[offerDuration.ordinal()];
            if (i2 == 1) {
                days = currentPaywallInfo.getWeeklyFreeTrial().getDays();
            } else if (i2 == 2) {
                days = 0;
            } else if (i2 == 3) {
                days = currentPaywallInfo.getThreeMonthFreeTrial().getDays();
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                days = currentPaywallInfo.getAnnualFreeTrial().getDays();
            }
            PaywallPresenterInput paywallPresenterInput = this.presenter;
            Intrinsics.checkNotNull(format);
            paywallPresenterInput.presentPriceAndDurationText(days, format, offerDuration);
            if (days > 0) {
                this.presenter.presentFreeTrialContinueButton(days, this.remoteConfigService.showLongSubscribeButtonText());
            } else {
                this.presenter.presentSubscribeButton();
            }
        }
    }
}
