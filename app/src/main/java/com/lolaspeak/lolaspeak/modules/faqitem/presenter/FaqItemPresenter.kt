package com.lolaspeak.lolaspeak.modules.faqitem.presenter;

import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivityInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqItemPresenter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqitem/presenter/FaqItemPresenter;", "Lcom/lolaspeak/lolaspeak/modules/faqitem/presenter/FaqItemPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/faqitem/activity/FaqItemActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentFaqItem", "item", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqItemPresenter implements FaqItemPresenterInput {
    private final WeakReference<FaqItemActivityInput> activity;

    public FaqItemPresenter(WeakReference<FaqItemActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenterInput
    public void close() {
        FaqItemActivityInput faqItemActivityInput = this.activity.get();
        if (faqItemActivityInput != null) {
            faqItemActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqitem.presenter.FaqItemPresenterInput
    public void presentFaqItem(FaqItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FaqItemActivityInput faqItemActivityInput = this.activity.get();
        if (faqItemActivityInput != null) {
            faqItemActivityInput.displayFaqItem(item);
        }
    }
}
