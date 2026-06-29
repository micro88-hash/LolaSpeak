package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FirstLaunchPresenterInput.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&Jp\u0010\u0019\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u0005H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020'H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020'H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020'H&J\u0016\u0010-\u001a\u00020\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u0005H&J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020'H&J9\u00102\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u00132\b\u00106\u001a\u0004\u0018\u00010\t2\u0006\u00107\u001a\u00020\u0013H&¢\u0006\u0002\u00108J\u0018\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010+\u001a\u00020'H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&¨\u0006;À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/presenter/FirstLaunchPresenterInput;", "", "presentPager", "", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "presentScreen", "index", "", "requestNotificationPermission", "presentHowDidYouFindStep", "presentPersonalizingStep", "position", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "presentNameStep", "presentWelcomeAboardHeader", "username", "", "presentWelcomeVideoPlay", "presentWelcomeVideoPause", "presentGoodHandsStep", "presentGoodHandsVideoPause", "presentGoodCompanyStep", "presentSummaryStep", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "currentLanguage", "currentLanguageName", "struggleItems", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "whysItems", "topicItems", "howsItems", "presentContinueButtonAsStart", "showStartText", "", "presentContinueButtonEnabled", "enabled", "presentSkipButtonVisible", "visible", "presentBackButtonVisible", "presentTips", "tips", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "presentLanguageTest", "showExtendedTest", "presentEstimatedResults", "engagementRate", "", "ageTitle", "howId", "userLevel", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "presentKeyboardStateChanged", "presentEnglishLevelChangedBroadcast", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FirstLaunchPresenterInput {
    void presentBackButtonVisible(boolean visible);

    void presentContinueButtonAsStart(boolean showStartText);

    void presentContinueButtonEnabled(boolean enabled);

    void presentEnglishLevelChangedBroadcast(EnglishLevel englishLevel);

    void presentEstimatedResults(PracticeGoal practiceGoal, float engagementRate, String ageTitle, Integer howId, String userLevel);

    void presentGoodCompanyStep(int position);

    void presentGoodHandsStep(int position);

    void presentGoodHandsVideoPause(int position);

    void presentHowDidYouFindStep();

    void presentKeyboardStateChanged(int position, boolean visible);

    void presentLanguageTest(boolean showExtendedTest);

    void presentNameStep(int position);

    void presentPager(List<FirstLaunchPageItem> pages);

    void presentPersonalizingStep(int position, List<Topic> topics);

    void presentScreen(int index);

    void presentSkipButtonVisible(boolean visible);

    void presentSummaryStep(int position, String username, EnglishLevel englishLevel, PracticeGoal practiceGoal, String currentLanguage, String currentLanguageName, List<FirstLaunchSummaryListItem> struggleItems, List<FirstLaunchSummaryListItem> whysItems, List<FirstLaunchSummaryListItem> topicItems, List<FirstLaunchSummaryListItem> howsItems);

    void presentTips(List<TipData> tips);

    void presentWelcomeAboardHeader(int position, String username);

    void presentWelcomeVideoPause(int position);

    void presentWelcomeVideoPlay(int position);

    void requestNotificationPermission();
}
