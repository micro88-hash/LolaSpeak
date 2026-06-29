package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter;

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ShortOnboardingPresenterInput.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/presenter/ShortOnboardingPresenterInput;", "", "displayPages", "", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "presentPage", "index", "", "presentWhatYouGetPaging", "presentFreeTrialEnabled", "presentPaywall", "presentLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ShortOnboardingPresenterInput {
    void displayPages(List<ShortOnboardingPageItem> pages);

    void presentFreeTrialEnabled(int index);

    void presentLanguagesActivity();

    void presentPage(int index);

    void presentPaywall();

    void presentWhatYouGetPaging(int index);
}
