package com.lolaspeak.lolaspeak.modules.inbox.presenter;

import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: InboxPresenterInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0016\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/inbox/presenter/InboxPresenterInput;", "", "close", "", "hideLoader", "presentInboxItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/inbox/model/InboxItem;", "presentInboxTip", "tipId", "", "updateInboxItemsAt", "index", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface InboxPresenterInput {
    void close();

    void hideLoader();

    void presentInboxItems(List<InboxItem> items);

    void presentInboxTip(int tipId);

    void updateInboxItemsAt(int index);
}
