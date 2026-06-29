package com.lolaspeak.lolaspeak.modules.grammar.interactor;

import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import kotlin.Metadata;

/* compiled from: GrammarInteractorInput.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\b\u0010\u001f\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H&J\b\u0010#\u001a\u00020\u0003H&J\b\u0010$\u001a\u00020\u0003H&¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/interactor/GrammarInteractorInput;", "", "onResume", "", "onPause", "requestProfile", "requestHeaderState", "state", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "requestLevel", "position", "", "onTopicClicked", "onExerciseClicked", "topic", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "exercise", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "requestSearchOpen", "requestSearchClose", "searchTextChanged", "text", "", "onSearchTopicClicked", "item", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "setNextPractice", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "collapseExpandedHeader", "onExpandedTopicVisibilityChanged", "shouldShowBanner", "", "requestPaywallFromBadge", "requestGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarInteractorInput {
    void collapseExpandedHeader();

    void onExerciseClicked(GrammarTopic topic, GrammarExercise exercise, GrammarExerciseSource exerciseSource);

    void onExpandedTopicVisibilityChanged(boolean shouldShowBanner);

    void onPause();

    void onResume();

    void onSearchTopicClicked(GrammarSearchItem item);

    void onTopicClicked(int position);

    void requestGiftPurchaseScreen();

    void requestHeaderState(GrammarHeaderState state);

    void requestLevel(int position);

    void requestPaywallFromBadge();

    void requestProfile();

    void requestSearchClose();

    void requestSearchOpen();

    void searchTextChanged(String text);

    void setNextPractice(GrammarNextPractice nextPractice);
}
