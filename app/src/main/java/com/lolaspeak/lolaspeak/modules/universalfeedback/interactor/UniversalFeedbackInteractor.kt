package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor;

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput;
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

/* compiled from: UniversalFeedbackInteractor.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020!X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/interactor/UniversalFeedbackInteractor;", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/interactor/UniversalFeedbackInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/presenter/UniversalFeedbackPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/networking/UniversalFeedbackNetworkingInput;", "rate", "", "itemId", "containerId", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/universalfeedback/presenter/UniversalFeedbackPresenterInput;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/networking/UniversalFeedbackNetworkingInput;IILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;Ljava/util/List;)V", "Ljava/lang/Integer;", "userComplaintReasons", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "reasonText", "", "initialize", "", "reasonSelected", "model", "reasonTextChanged", "text", "sendFeedback", "checkContinueButton", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UniversalFeedbackInteractor implements UniversalFeedbackInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Integer containerId;
    private final FeedbackKind feedbackKind;
    private final int itemId;
    private final UniversalFeedbackNetworkingInput networking;
    private final UniversalFeedbackPresenterInput presenter;
    private final int rate;
    private String reasonText;
    private List<UserComplaintReasonItem> userComplaintReasons;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public UniversalFeedbackInteractor(UniversalFeedbackPresenterInput presenter, UniversalFeedbackNetworkingInput networking, int i, int i2, Integer num, FeedbackKind feedbackKind, List<? extends UserComplaintReason> reasons) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.rate = i;
        this.itemId = i2;
        this.containerId = num;
        this.feedbackKind = feedbackKind;
        List<? extends UserComplaintReason> list = reasons;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserComplaintReasonItem((UserComplaintReason) it.next(), false));
        }
        this.userComplaintReasons = arrayList;
        this.reasonText = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
    public void initialize() {
        if (!this.userComplaintReasons.isEmpty()) {
            this.presenter.presentUserComplaintReasons(this.userComplaintReasons);
        } else {
            this.presenter.presentNoComplaintReasons();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
    public void reasonSelected(UserComplaintReasonItem model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        List list = CollectionsKt.toList(this.userComplaintReasons);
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
        this.userComplaintReasons = arrayList2;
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
        this.presenter.presentUserComplaintReasons(this.userComplaintReasons);
        checkContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
    public void reasonTextChanged(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.reasonText = text;
        checkContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
    public void sendFeedback() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new UniversalFeedbackInteractor$sendFeedback$1(this, null), 2, null);
        this.presenter.presentActivityResult();
        close();
    }

    private final void checkContinueButton() {
        boolean z;
        if (StringsKt.trim((CharSequence) this.reasonText).toString().length() <= 0) {
            List<UserComplaintReasonItem> list = this.userComplaintReasons;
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

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
    public void close() {
        this.presenter.close();
    }
}
