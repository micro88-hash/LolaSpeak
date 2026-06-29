package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor;

import com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworkingInput;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: CancelSubscriptionInteractor.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/interactor/CancelSubscriptionInteractor;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/interactor/CancelSubscriptionInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/presenter/CancelSubscriptionPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/networking/CancelSubscriptionNetworkingInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/presenter/CancelSubscriptionPresenterInput;Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/networking/CancelSubscriptionNetworkingInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;)V", "cancellationReasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "reasonText", "", "initialize", "", "reasonSelected", "model", "reasonTextChanged", "text", "requestContinue", "continueCancellation", "requestGooglePlayStartScreen", "checkContinueButton", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelSubscriptionInteractor implements CancelSubscriptionInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<UserComplaintReasonItem> cancellationReasons;
    private final InternalAnalyticsInput internalAnalytics;
    private final CancelSubscriptionNetworkingInput networking;
    private final PaywallServiceInput paywallService;
    private final CancelSubscriptionPresenterInput presenter;
    private String reasonText;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public CancelSubscriptionInteractor(CancelSubscriptionPresenterInput presenter, CancelSubscriptionNetworkingInput networking, PaywallServiceInput paywallService, InternalAnalyticsInput internalAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.paywallService = paywallService;
        this.internalAnalytics = internalAnalytics;
        List listOf = CollectionsKt.listOf((Object[]) new UserComplaintReason[]{UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.DOESNT_UNDERSTAND_ME, UserComplaintReason.OTHER, UserComplaintReason.SUBSCRIBED_ACCIDENTALLY, UserComplaintReason.TOO_EXPENSIVE, UserComplaintReason.NOT_VALUABLE, UserComplaintReason.FOUND_BETTER});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserComplaintReasonItem((UserComplaintReason) it.next(), false));
        }
        this.cancellationReasons = arrayList;
        this.reasonText = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void initialize() {
        this.presenter.presentCancellationReasons(this.cancellationReasons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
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

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void reasonTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.reasonText = text;
        checkContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void requestContinue() {
        this.presenter.presentConfirmationAlert();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void continueCancellation() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new CancelSubscriptionInteractor$continueCancellation$1(this, null), 2, null);
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        if ((currentPaywallInfo != null ? currentPaywallInfo.getSubscriptionSource() : null) != SubscriptionSource.STRIPE) {
            PaywallInfo currentPaywallInfo2 = this.paywallService.getCurrentPaywallInfo();
            if ((currentPaywallInfo2 != null ? currentPaywallInfo2.getSubscriptionSource() : null) != SubscriptionSource.FAMILY_ATTACHMENT) {
                this.presenter.presentStoreInstructions();
                return;
            }
        }
        this.presenter.presentWebInstructions();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void requestGooglePlayStartScreen() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new CancelSubscriptionInteractor$requestGooglePlayStartScreen$1(this, null), 2, null);
        this.presenter.presentGooglePlayStartScreen();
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
            this.presenter.presentContinueButtonState(z);
        }
        z = true;
        this.presenter.presentContinueButtonState(z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
    public void close() {
        this.presenter.close();
    }
}
