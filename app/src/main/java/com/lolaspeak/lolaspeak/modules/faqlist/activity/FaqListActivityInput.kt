package com.lolaspeak.lolaspeak.modules.faqlist.activity;

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FaqListActivityInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/activity/FaqListActivityInput;", "", "close", "", "displayFaqItems", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "displayFaqItem", "item", "displayLoaderState", "visible", "", "displaySendButtonState", "enabled", "displayGratitudeBanner", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FaqListActivityInput {
    void close();

    void displayFaqItem(FaqItem item);

    void displayFaqItems(List<FaqItem> items);

    void displayGratitudeBanner();

    void displayLoaderState(boolean visible);

    void displaySendButtonState(boolean enabled);
}
