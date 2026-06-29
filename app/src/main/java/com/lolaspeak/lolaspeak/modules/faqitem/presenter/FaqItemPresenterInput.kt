package com.lolaspeak.lolaspeak.modules.faqitem.presenter;

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import kotlin.Metadata;

/* compiled from: FaqItemPresenterInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqitem/presenter/FaqItemPresenterInput;", "", "close", "", "presentFaqItem", "item", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FaqItemPresenterInput {
    void close();

    void presentFaqItem(FaqItem item);
}
