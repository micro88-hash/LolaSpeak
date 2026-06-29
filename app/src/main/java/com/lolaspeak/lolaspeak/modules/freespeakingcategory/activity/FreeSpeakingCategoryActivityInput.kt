package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity;

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FreeSpeakingCategoryActivityInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J&\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u000b\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000eH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivityInput;", "", "close", "", "displayCategoryList", "categoryImage", "", "categoryName", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "displayMyTopicsList", "displayLoaderState", "visible", "", "displayTopic", "topicId", "", "difficulty", "isUserGenerated", "displayFeedbackModal", "displayPaywall", "displayWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingCategoryActivityInput {
    void close();

    void displayCategoryList(String categoryImage, String categoryName, List<FreeSpeakingCategoryTopicItem> items);

    void displayFeedbackModal(int topicId);

    void displayLoaderState(boolean visible);

    void displayMyTopicsList(List<FreeSpeakingCategoryTopicItem> items);

    void displayPaywall();

    void displayTopic(int topicId, String difficulty, boolean isUserGenerated);

    void displayWinbackOffer();
}
