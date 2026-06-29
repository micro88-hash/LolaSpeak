package com.lolaspeak.lolaspeak.modules.freespeaking.presenter;

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FreeSpeakingPresenterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\nH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u001e\u0010\u001a\u001a\u00020\u00032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\t2\u0006\u0010\u001d\u001a\u00020\u0010H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\u001e\u0010 \u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010#\u001a\u00020$H&J\b\u0010%\u001a\u00020\u0003H&¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/presenter/FreeSpeakingPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentCategoryItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "presentCategoryTopicItemsList", "category", "presentMyTopicItemsList", "presentFeedbackModal", "topicId", "", "presentStartTopicItemButton", "available", "started", "presentChatPractice", "chatId", "chatDifficulty", "", "presentPaywall", "presentWinbackOffer", "presentSelectedTopicItems", "topics", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "currentPosition", "presentFreeSpeakingProgram", "presentFreeSpeakingTopics", "presentProgramSections", "sections", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "scrollingParams", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/ProgramSectionsScrollingParams;", "presentLockedContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingPresenterInput {
    void close();

    void presentCategoryItems(List<FreeSpeakingCategoryItem> items);

    void presentCategoryTopicItemsList(FreeSpeakingCategoryItem category);

    void presentChatPractice(int chatId, String chatDifficulty);

    void presentFeedbackModal(int topicId);

    void presentFreeSpeakingProgram();

    void presentFreeSpeakingTopics();

    void presentLoaderState(boolean visible);

    void presentLockedContentHint();

    void presentMyTopicItemsList();

    void presentPaywall();

    void presentProgramSections(List<FreeSpeakingProgramSection> sections, ProgramSectionsScrollingParams scrollingParams);

    void presentSelectedTopicItems(List<FreeSpeakingSelectedTopicItem> topics, int currentPosition);

    void presentStartTopicItemButton(boolean available, boolean started);

    void presentWinbackOffer();
}
