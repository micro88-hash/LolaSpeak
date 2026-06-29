package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor;

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem;
import kotlin.Metadata;

/* compiled from: FreeSpeakingCategoryInteractorInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/interactor/FreeSpeakingCategoryInteractorInput;", "", "close", "", "onResume", "requestTopic", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingCategoryInteractorInput {
    void close();

    void onResume();

    void requestTopic(FreeSpeakingCategoryTopicItem item);
}
