package com.lolaspeak.lolaspeak.modules.freespeaking.interactor;

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem;
import kotlin.Metadata;

/* compiled from: FreeSpeakingInteractorInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/interactor/FreeSpeakingInteractorInput;", "", "close", "", "onResume", "requestCategoryTopicItemsList", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "setCurrentFreeSpeakingTopic", "position", "", "startSelectedTopicItem", "requestFreeSpeakingProgram", "requestFreeSpeakingTopics", "onSectionSelected", "index", "requestProgramItem", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingInteractorInput {
    void close();

    void onResume();

    void onSectionSelected(int index);

    void requestCategoryTopicItemsList(FreeSpeakingCategoryItem item);

    void requestFreeSpeakingProgram();

    void requestFreeSpeakingTopics();

    void requestProgramItem(FreeSpeakingProgramItem item);

    void setCurrentFreeSpeakingTopic(int position);

    void startSelectedTopicItem();
}
