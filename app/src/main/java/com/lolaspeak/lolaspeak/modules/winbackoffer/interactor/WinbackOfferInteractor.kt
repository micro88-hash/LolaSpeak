package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworkingInput;
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: WinbackOfferInteractor.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020%H\u0016J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0016H\u0016J\u0010\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u001dH\u0016J\b\u0010-\u001a\u00020%H\u0016J\b\u0010.\u001a\u00020%H\u0016J\b\u0010/\u001a\u00020%H\u0016J\u0010\u00100\u001a\u00020%2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020%H\u0016J\b\u00104\u001a\u00020%H\u0002J\b\u00105\u001a\u00020%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u000207X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/winbackoffer/interactor/WinbackOfferInteractor;", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/interactor/WinbackOfferInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/presenter/WinbackOfferPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/networking/WinbackOfferNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "activitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "isFirstOffer", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/winbackoffer/presenter/WinbackOfferPresenterInput;Lcom/lolaspeak/lolaspeak/modules/winbackoffer/networking/WinbackOfferNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Ljava/lang/String;Z)V", "cancellationReasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "paywallSessionId", "reasonText", "startTimeMillis", "", "paywallActivitiesCount", "", "initialize", "", "trackPaywallOpenEvent", "processSubscriptionData", "requestFeedbackScreen", "reasonTextChanged", "text", "reasonSelected", "model", "requestSubscriptionScreen", "requestPrivacyPolicy", "requestTermsAndConditions", "requestPayment", "activity", "Landroid/app/Activity;", "trackCloseEvent", "checkContinueButton", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WinbackOfferInteractor implements WinbackOfferInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Source activitySource;
    private List<UserComplaintReasonItem> cancellationReasons;
    private final String episodeName;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final boolean isFirstOffer;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final WinbackOfferNetworkingInput networking;
    private int paywallActivitiesCount;
    private final PaywallServiceInput paywallService;
    private final String paywallSessionId;
    private final WinbackOfferPresenterInput presenter;
    private String reasonText;
    private final RemoteConfigServiceInput remoteConfigService;
    private long startTimeMillis;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public WinbackOfferInteractor(WinbackOfferPresenterInput presenter, WinbackOfferNetworkingInput networking, PaywallServiceInput paywallService, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, RemoteConfigServiceInput remoteConfigService, Source activitySource, String episodeName, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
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
        this.networking = networking;
        this.paywallService = paywallService;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.remoteConfigService = remoteConfigService;
        this.activitySource = activitySource;
        this.episodeName = episodeName;
        this.isFirstOffer = z;
        List listOf = CollectionsKt.listOf((Object[]) new UserComplaintReason[]{UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.DID_NOT_LIKE_THE_QUALITY, UserComplaintReason.TOO_EXPENSIVE, UserComplaintReason.NOT_READY_TO_SUBSCRIBE, UserComplaintReason.TECHNICAL_ISSUES});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserComplaintReasonItem((UserComplaintReason) it.next(), false));
        }
        this.cancellationReasons = arrayList;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.paywallSessionId = uuid;
        this.reasonText = "";
        this.startTimeMillis = System.currentTimeMillis();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void initialize() {
        if (this.isFirstOffer) {
            this.activitySource = Source.WINBACK;
            this.presenter.presentCancellationReasons(this.cancellationReasons);
        } else {
            this.presenter.presentLoaderState(true);
            this.presenter.presentOnlyOffer();
            WinbackOfferPresenterInput winbackOfferPresenterInput = this.presenter;
            PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
            winbackOfferPresenterInput.presentOfferTimer(currentPaywallInfo != null ? currentPaywallInfo.getOfferExpiresMillis() : 0L);
            trackPaywallOpenEvent();
        }
        processSubscriptionData();
    }

    private final void trackPaywallOpenEvent() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WinbackOfferInteractor$trackPaywallOpenEvent$1(this, null), 2, null);
    }

    private final void processSubscriptionData() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if (currentPaywallInfo != null) {
            PaywallServiceInput paywallServiceInput = this.paywallService;
            String currentLanguage = this.localStorage.getCurrentLanguage();
            Intrinsics.checkNotNullExpressionValue(currentLanguage, "getCurrentLanguage(...)");
            NumberFormat priceFormatter = paywallServiceInput.getPriceFormatter(currentLanguage);
            float winbackOfferPrice = currentPaywallInfo.getPrices().getWinbackOfferPrice();
            String format = priceFormatter.format(Float.valueOf(winbackOfferPrice));
            String format2 = priceFormatter.format(Float.valueOf(winbackOfferPrice / 13.0f));
            this.presenter.presentDiscountImage(currentPaywallInfo.getCurrentDiscount());
            if (!this.isFirstOffer) {
                this.presenter.presentDiscountImageAnimation();
            }
            WinbackOfferPresenterInput winbackOfferPresenterInput = this.presenter;
            Intrinsics.checkNotNull(format);
            winbackOfferPresenterInput.presentFullPrice(format);
            WinbackOfferPresenterInput winbackOfferPresenterInput2 = this.presenter;
            Intrinsics.checkNotNull(format2);
            winbackOfferPresenterInput2.presentPricePerWeek(format2);
            this.presenter.presentLoaderState(false);
            return;
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void requestFeedbackScreen() {
        this.presenter.presentFeedbackScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void reasonTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.reasonText = text;
        checkContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void reasonSelected(UserComplaintReasonItem model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        List list = CollectionsKt.toList(this.cancellationReasons);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(UserComplaintReasonItem.copy$default((UserComplaintReasonItem) it.next(), null, false, 3, null));
            }
        }
        ArrayList arrayList2 = arrayList;
        this.cancellationReasons = arrayList2;
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((UserComplaintReasonItem) next).getReason() == model.getReason()) {
                obj = next;
                break;
            }
        }
        UserComplaintReasonItem userComplaintReasonItem = (UserComplaintReasonItem) obj;
        if (userComplaintReasonItem != null) {
            userComplaintReasonItem.setSelected(!model.isSelected());
        }
        this.presenter.presentCancellationReasons(this.cancellationReasons);
        checkContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void requestSubscriptionScreen() {
        WinbackOfferInteractor winbackOfferInteractor = this;
        BuildersKt.launch(winbackOfferInteractor, Dispatchers.getIO(), null, new WinbackOfferInteractor$requestSubscriptionScreen$1(this, null), 2, null);
        BuildersKt.launch(winbackOfferInteractor, Dispatchers.getIO(), null, new WinbackOfferInteractor$requestSubscriptionScreen$2(this, null), 2, null);
        this.startTimeMillis = System.currentTimeMillis();
        trackPaywallOpenEvent();
        this.presenter.presentOfferTimer(System.currentTimeMillis() + 14400000);
        this.presenter.presentSubscriptionScreen();
        this.presenter.presentDiscountImageAnimation();
        this.presenter.presentGratitudeBanner();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void requestPrivacyPolicy() {
        this.presenter.presentPrivacyPolicy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void requestTermsAndConditions() {
        this.presenter.presentTermsAndConditions();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void requestPayment(Activity activity) {
        PaywallInfo.ProductPackageData products;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.paywallActivitiesCount++;
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        Package winbackOfferPackage = (currentPaywallInfo == null || (products = currentPaywallInfo.getProducts()) == null) ? null : products.getWinbackOfferPackage();
        if (winbackOfferPackage != null) {
            this.mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(this.activitySource, PaywallType.WINBACK_OFFER.getAnalyticsName(), "");
            BuildersKt.launch(this, Dispatchers.getIO(), null, new WinbackOfferInteractor$requestPayment$1(this, activity, winbackOfferPackage, null), 2, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void trackCloseEvent() {
        this.mixpanelAnalytics.PAYWALL_CLOSE();
    }

    private final void checkContinueButton() {
        boolean z;
        if (StringsKt.trim((CharSequence) this.reasonText).toString().length() <= 0) {
            List<UserComplaintReasonItem> list = this.cancellationReasons;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((UserComplaintReasonItem) it.next()).isSelected()) {
                    }
                }
            }
            z = false;
            this.presenter.presentFeedbackNextButtonState(z);
        }
        z = true;
        this.presenter.presentFeedbackNextButtonState(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
    public void close() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new WinbackOfferInteractor$close$1(this, null), 2, null);
        this.presenter.close();
    }
}
