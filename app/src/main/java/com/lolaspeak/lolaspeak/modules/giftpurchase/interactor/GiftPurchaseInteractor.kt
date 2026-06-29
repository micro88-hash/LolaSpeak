package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworkingInput;
import com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPromo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import com.revenuecat.purchases.Package;
import io.sentry.SentryBaseEvent;
import java.text.NumberFormat;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GiftPurchaseInteractor.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001dH\u0016J\b\u0010%\u001a\u00020\u001dH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00020'X\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/interactor/GiftPurchaseInteractor;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/interactor/GiftPurchaseInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/presenter/GiftPurchasePresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/networking/GiftPurchaseNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/giftpurchase/presenter/GiftPurchasePresenterInput;Lcom/lolaspeak/lolaspeak/modules/giftpurchase/networking/GiftPurchaseNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "purchasedDuration", "", "generatedGiftCode", "", "isPurchasing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "analyticsName", "initialize", "", "requestToClose", "close", "requestOfferByDuration", "requestPayment", "activity", "Landroid/app/Activity;", "requestActivationCodeCopy", "requestActivationCodeShare", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseInteractor implements GiftPurchaseInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String analyticsName;
    private String generatedGiftCode;
    private AtomicBoolean isPurchasing;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final GiftPurchaseNetworkingInput networking;
    private OfferDuration offerDuration;
    private final PaywallServiceInput paywallService;
    private final GiftPurchasePresenterInput presenter;
    private int purchasedDuration;
    private final Source source;
    private final UserInput user;

    /* compiled from: GiftPurchaseInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferDuration.values().length];
            try {
                iArr[OfferDuration.THREE_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferDuration.ANNUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public GiftPurchaseInteractor(GiftPurchasePresenterInput presenter, GiftPurchaseNetworkingInput networking, PaywallServiceInput paywallService, LocalStorageInput localStorage, MixpanelAnalyticsInput mixpanelAnalytics, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.paywallService = paywallService;
        this.localStorage = localStorage;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.source = source;
        this.user = new User();
        this.offerDuration = OfferDuration.ANNUAL;
        this.generatedGiftCode = "";
        this.isPurchasing = new AtomicBoolean(false);
        this.analyticsName = "GIFT";
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void initialize() {
        this.mixpanelAnalytics.PAYWALL_VIEW(this.source, this.analyticsName, "");
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo != null) {
            float giftAnnualPrice = currentPaywallInfo.getPrices().getGiftAnnualPrice();
            float giftThreeMonthPrice = currentPaywallInfo.getPrices().getGiftThreeMonthPrice();
            GiftPromo giftPromo = (GiftPromo) CollectionsKt.firstOrNull((List) currentPaywallInfo.getGiftPromoList());
            if (giftPromo != null) {
                this.localStorage.setGiftPromoViewed(this.user.getId(), giftPromo.getId(), true);
            }
            PaywallServiceInput paywallServiceInput = this.paywallService;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            NumberFormat priceFormatter = paywallServiceInput.getPriceFormatter(currentLanguage);
            String format = priceFormatter.format(Float.valueOf(giftAnnualPrice));
            String format2 = priceFormatter.format(Float.valueOf(giftThreeMonthPrice));
            GiftPurchasePresenterInput giftPurchasePresenterInput = this.presenter;
            Intrinsics.checkNotNull(format);
            Intrinsics.checkNotNull(format2);
            giftPurchasePresenterInput.presentPriceData(format, format2);
            return;
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void requestToClose() {
        if (this.source == Source.GIFT_BADGE) {
            this.presenter.presentCloseAlert();
        } else {
            close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void requestOfferByDuration(OfferDuration offerDuration) {
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        if (this.isPurchasing.get()) {
            return;
        }
        if (this.offerDuration == offerDuration) {
            this.presenter.presentRepeatTap();
        } else {
            this.offerDuration = offerDuration;
            this.presenter.presentOptionsAnimation(offerDuration);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void requestPayment(Activity activity) {
        Integer num;
        PaywallInfo.ProductPackageData products;
        PaywallInfo currentPaywallInfo;
        PaywallInfo.ProductPackageData products2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.isPurchasing.get()) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.offerDuration.ordinal()];
        Package r4 = null;
        if (i == 1) {
            num = 3;
        } else {
            num = i != 2 ? null : 12;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.offerDuration.ordinal()];
        if (i2 == 1) {
            PaywallInfo currentPaywallInfo2 = this.paywallService.getCurrentPaywallInfo();
            if (currentPaywallInfo2 != null && (products = currentPaywallInfo2.getProducts()) != null) {
                r4 = products.getGiftThreeMonthPackage();
            }
        } else if (i2 == 2 && (currentPaywallInfo = this.paywallService.getCurrentPaywallInfo()) != null && (products2 = currentPaywallInfo.getProducts()) != null) {
            r4 = products2.getGiftAnnualPackage();
        }
        Package r3 = r4;
        if (r3 == null || num == null) {
            return;
        }
        this.isPurchasing.set(true);
        this.presenter.presentContinueButtonState(true);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new GiftPurchaseInteractor$requestPayment$1(this, activity, r3, num, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void requestActivationCodeCopy() {
        this.presenter.presentActivationCodeCopy(this.generatedGiftCode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
    public void requestActivationCodeShare() {
        this.presenter.presentActivationCodeShare(this.purchasedDuration, this.generatedGiftCode);
    }
}
