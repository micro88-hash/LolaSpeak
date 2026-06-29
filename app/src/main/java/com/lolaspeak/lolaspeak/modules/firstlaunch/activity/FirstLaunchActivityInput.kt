package com.lolaspeak.lolaspeak.modules.firstlaunch.activity;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FirstLaunchActivityInput.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH&Jp\u0010\u0019\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u0005H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020(H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020(H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010,\u001a\u00020(H&J\u0016\u0010.\u001a\u00020\u00032\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0005H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020(H&J9\u00103\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u00132\b\u00107\u001a\u0004\u0018\u00010\t2\u0006\u00108\u001a\u00020\u0013H&¢\u0006\u0002\u00109J\u0018\u0010:\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\t2\u0006\u0010,\u001a\u00020(H&J\u0010\u0010;\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&¨\u0006<À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivityInput;", "", "displayPager", "", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "displayScreen", "step", "", "requestNotification", "displayHowDidYouFindStep", "displayPersonalizingStep", "position", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "displayNameStep", "displayWelcomeAboardHeader", "name", "", "displayWelcomeVideoPlay", "displayWelcomeVideoPause", "displayGoodHandsStep", "displayGoodHandsVideoPause", "displayGoodCompanyStep", "displaySummaryStep", "username", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "currentLanguage", "currentLanguageName", "struggleItems", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "whysItems", "topicItems", "howsItems", "displayContinueButtonAsStart", "showStartText", "", "displayContinueButtonEnabled", "enabled", "displaySkipButtonVisible", "visible", "displayBackButtonVisible", "displayTips", "tips", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "displayLanguageTest", "showExtendedTest", "displayEstimatedResults", "engagementRate", "", "ageTitle", "howId", "userLevel", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "displayKeyboardStateChanged", "displayEnglishLevelChangedBroadcast", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FirstLaunchActivityInput {
    void displayBackButtonVisible(boolean visible);

    void displayContinueButtonAsStart(boolean showStartText);

    void displayContinueButtonEnabled(boolean enabled);

    void displayEnglishLevelChangedBroadcast(EnglishLevel englishLevel);

    void displayEstimatedResults(PracticeGoal practiceGoal, float engagementRate, String ageTitle, Integer howId, String userLevel);

    void displayGoodCompanyStep(int position);

    void displayGoodHandsStep(int position);

    void displayGoodHandsVideoPause(int position);

    void displayHowDidYouFindStep();

    void displayKeyboardStateChanged(int position, boolean visible);

    void displayLanguageTest(boolean showExtendedTest);

    void displayNameStep(int position);

    void displayPager(List<FirstLaunchPageItem> pages);

    void displayPersonalizingStep(int position, List<Topic> topics);

    void displayScreen(int step);

    void displaySkipButtonVisible(boolean visible);

    void displaySummaryStep(int position, String username, EnglishLevel englishLevel, PracticeGoal practiceGoal, String currentLanguage, String currentLanguageName, List<FirstLaunchSummaryListItem> struggleItems, List<FirstLaunchSummaryListItem> whysItems, List<FirstLaunchSummaryListItem> topicItems, List<FirstLaunchSummaryListItem> howsItems);

    void displayTips(List<TipData> tips);

    void displayWelcomeAboardHeader(int position, String name);

    void displayWelcomeVideoPause(int position);

    void displayWelcomeVideoPlay(int position);

    void requestNotification();
}
