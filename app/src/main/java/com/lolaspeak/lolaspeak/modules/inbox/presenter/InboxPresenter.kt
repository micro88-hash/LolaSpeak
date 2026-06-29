package com.lolaspeak.lolaspeak.modules.inbox.presenter;

import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput;
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InboxPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/inbox/presenter/InboxPresenter;", "Lcom/lolaspeak/lolaspeak/modules/inbox/presenter/InboxPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/inbox/activity/InboxActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "hideLoader", "presentInboxItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/inbox/model/InboxItem;", "presentInboxTip", "tipId", "", "updateInboxItemsAt", "index", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InboxPresenter implements InboxPresenterInput {
    private final WeakReference<InboxActivityInput> activity;

    public InboxPresenter(WeakReference<InboxActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
    public void close() {
        InboxActivityInput inboxActivityInput = this.activity.get();
        if (inboxActivityInput != null) {
            inboxActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
    public void hideLoader() {
        InboxActivityInput inboxActivityInput = this.activity.get();
        if (inboxActivityInput != null) {
            inboxActivityInput.hideLoader();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
    public void presentInboxItems(List<InboxItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        InboxActivityInput inboxActivityInput = this.activity.get();
        if (inboxActivityInput != null) {
            inboxActivityInput.displayInboxItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
    public void presentInboxTip(int tipId) {
        InboxActivityInput inboxActivityInput = this.activity.get();
        if (inboxActivityInput != null) {
            inboxActivityInput.displayInboxTip(tipId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.presenter.InboxPresenterInput
    public void updateInboxItemsAt(int index) {
        InboxActivityInput inboxActivityInput = this.activity.get();
        if (inboxActivityInput != null) {
            inboxActivityInput.updateInboxItemsAt(index);
        }
    }
}
