package com.lolaspeak.lolaspeak.modules.faqlist.presenter;

import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqListPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0016\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/presenter/FaqListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/faqlist/presenter/FaqListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/faqlist/activity/FaqListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentSendButtonState", "enabled", "presentFaqItems", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "presentFaqItem", "item", "presentGratitudeBanner", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqListPresenter implements FaqListPresenterInput {
    private final WeakReference<FaqListActivityInput> activity;

    public FaqListPresenter(WeakReference<FaqListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void close() {
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void presentLoaderState(boolean visible) {
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void presentSendButtonState(boolean enabled) {
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.displaySendButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void presentFaqItems(List<FaqItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.displayFaqItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void presentFaqItem(FaqItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.displayFaqItem(item);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.presenter.FaqListPresenterInput
    public void presentGratitudeBanner() {
        FaqListActivityInput faqListActivityInput = this.activity.get();
        if (faqListActivityInput != null) {
            faqListActivityInput.displayGratitudeBanner();
        }
    }
}
