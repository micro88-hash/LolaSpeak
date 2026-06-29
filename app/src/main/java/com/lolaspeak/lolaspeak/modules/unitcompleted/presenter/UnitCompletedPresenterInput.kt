package com.lolaspeak.lolaspeak.modules.unitcompleted.presenter;

import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage;
import java.util.List;
import kotlin.Metadata;

/* compiled from: UnitCompletedPresenterInput.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/presenter/UnitCompletedPresenterInput;", "", "close", "", "shareAchievement", "shareImageUrl", "", "presentViewPager", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPage;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UnitCompletedPresenterInput {
    void close();

    void presentViewPager(List<UnitCompletedPage> pages);

    void shareAchievement(String shareImageUrl);
}
