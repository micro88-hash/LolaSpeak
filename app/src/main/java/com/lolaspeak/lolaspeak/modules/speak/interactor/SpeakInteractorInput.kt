package com.lolaspeak.lolaspeak.modules.speak.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import java.util.List;
import kotlin.Metadata;

/* compiled from: SpeakInteractorInput.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0016\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0019H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/interactor/SpeakInteractorInput;", "", "requestPreviewImages", "", "onResume", "requestCourse", "item", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "requestFreeSpeaking", "requestReadingChat", "requestPhrasePack", "requestProfile", "requestCourseList", "requestPhrasePackList", "requestFreeSpeakingList", "requestReadingChats", "requestLastGeneratedAiContent", "requestSelectedWordsPractice", "wordsToLearnList", "", "", "requestGrammarNextPractice", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "onPromptItemClickedFromHeader", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "requestStudyBuddy", "onStudyBuddyLanguageSelected", "requestSearchHistory", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SpeakInteractorInput {
    void onPromptItemClickedFromHeader(SearchPromptItem item);

    void onResume();

    void onStudyBuddyLanguageSelected();

    void requestCourse(SpeakListItem item);

    void requestCourseList();

    void requestFreeSpeaking(SpeakListItem item);

    void requestFreeSpeakingList();

    void requestGiftPurchaseScreen();

    void requestGrammarNextPractice(GrammarNextPractice nextPractice);

    void requestLastGeneratedAiContent();

    void requestPaywallFromBadge();

    void requestPhrasePack(SpeakListItem item);

    void requestPhrasePackList();

    void requestPreviewImages();

    void requestProfile();

    void requestReadingChat(SpeakListItem item);

    void requestReadingChats();

    void requestSearchHistory();

    void requestSelectedWordsPractice(List<Integer> wordsToLearnList);

    void requestStudyBuddy();
}
