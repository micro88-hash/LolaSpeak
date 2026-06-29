package com.lolaspeak.lolaspeak.modules.journey.interactor;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;

/* compiled from: JourneyInteractorInput.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\rH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\rH&J\b\u0010\u0019\u001a\u00020\u0003H&J \u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH&J\b\u0010\u001e\u001a\u00020\u0003H&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\tH&J\u0016\u0010!\u001a\u00020\u00032\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\tH&J\b\u0010%\u001a\u00020\u0003H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\b\u0010+\u001a\u00020\u0003H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020-H&J\b\u0010.\u001a\u00020\u0003H&¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/interactor/JourneyInteractorInput;", "", "onViewCreated", "", "onPause", "onResume", "selectedEnglishLevelChanged", "setCanShowWidgetPicker", "canShowWidgetPicker", "", "setReturnedFromPractice", "setCurrentSectionId", "selectedSectionId", "", "openJourneyItem", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "requestJourneySettingsActivity", "requestPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "requestSectionDataOld", "firstVisibleItemPosition", "requestScrollToCurrentItem", "fromPosition", "showFiveStarRateFeedback", "sendFiveStarRateResult", "result", "requestJourneySettings", "requestToDisableItemType", "sendFiveStarRateSkip", "requestProfile", "scrollToStreak", "requestSelectedWordsPractice", "wordsToLearn", "", "trackDailyWordsWidgetModalResult", "requestSectionsList", "requestNextSection", "nextSection", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "onFirstPaywallClosed", "trackFiveStarRateExtendedUIEvent", "requestLeaderboard", "requestCompetitionStart", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/LeaderboardSource;", "requestGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneyInteractorInput {
    void onFirstPaywallClosed();

    void onPause();

    void onResume();

    void onViewCreated();

    void openJourneyItem(JourneyItem item);

    void requestCompetitionStart(LeaderboardSource source);

    void requestGiftPurchaseScreen();

    void requestJourneySettingsActivity();

    void requestLeaderboard();

    void requestNextSection(JourneyNextSectionItem nextSection);

    void requestPaywall(Source source);

    void requestProfile(boolean scrollToStreak);

    void requestScrollToCurrentItem(int fromPosition);

    void requestSectionDataOld(int firstVisibleItemPosition);

    void requestSectionsList();

    void requestSelectedWordsPractice(List<Integer> wordsToLearn);

    void selectedEnglishLevelChanged();

    void sendFiveStarRateResult(int result, boolean requestJourneySettings, boolean requestToDisableItemType);

    void sendFiveStarRateSkip();

    void setCanShowWidgetPicker(boolean canShowWidgetPicker);

    void setCurrentSectionId(int selectedSectionId);

    void setReturnedFromPractice();

    void showFiveStarRateFeedback();

    void trackDailyWordsWidgetModalResult(boolean result);

    void trackFiveStarRateExtendedUIEvent();
}
