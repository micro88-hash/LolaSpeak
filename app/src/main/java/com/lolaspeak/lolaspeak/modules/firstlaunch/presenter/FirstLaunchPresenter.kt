package com.lolaspeak.lolaspeak.modules.firstlaunch.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchPresenter.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\u001e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016Jp\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\nH\u0016J\u0010\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020,H\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020,H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020,H\u0016J\u0016\u00102\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u0002040\nH\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020,H\u0016J9\u00107\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u00182\b\u0010;\u001a\u0004\u0018\u00010\u000e2\u0006\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010=J\u0018\u0010>\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u00100\u001a\u00020,H\u0016J\u0010\u0010?\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/presenter/FirstLaunchPresenter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/presenter/FirstLaunchPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentPager", "", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "presentScreen", "index", "", "requestNotificationPermission", "presentHowDidYouFindStep", "presentPersonalizingStep", "position", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "presentNameStep", "presentWelcomeAboardHeader", "username", "", "presentWelcomeVideoPlay", "presentWelcomeVideoPause", "presentGoodHandsStep", "presentGoodHandsVideoPause", "presentGoodCompanyStep", "presentSummaryStep", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "currentLanguage", "currentLanguageName", "struggleItems", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "whysItems", "topicItems", "howsItems", "presentContinueButtonAsStart", "showStartText", "", "presentContinueButtonEnabled", "enabled", "presentSkipButtonVisible", "visible", "presentBackButtonVisible", "presentTips", "tips", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "presentLanguageTest", "showExtendedTest", "presentEstimatedResults", "engagementRate", "", "ageTitle", "howId", "userLevel", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "presentKeyboardStateChanged", "presentEnglishLevelChangedBroadcast", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPresenter implements FirstLaunchPresenterInput {
    private final WeakReference<FirstLaunchActivityInput> activity;

    public FirstLaunchPresenter(WeakReference<FirstLaunchActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentPager(List<FirstLaunchPageItem> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayPager(pages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentScreen(int index) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayScreen(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void requestNotificationPermission() {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.requestNotification();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentHowDidYouFindStep() {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayHowDidYouFindStep();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentPersonalizingStep(int position, List<Topic> topics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayPersonalizingStep(position, topics);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentNameStep(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayNameStep(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentWelcomeAboardHeader(int position, String username) {
        Intrinsics.checkNotNullParameter(username, "username");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayWelcomeAboardHeader(position, username);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentWelcomeVideoPlay(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayWelcomeVideoPlay(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentWelcomeVideoPause(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayWelcomeVideoPause(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentGoodHandsStep(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayGoodHandsStep(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentGoodHandsVideoPause(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayGoodHandsVideoPause(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentGoodCompanyStep(int position) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayGoodCompanyStep(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentSummaryStep(int position, String username, EnglishLevel englishLevel, PracticeGoal practiceGoal, String currentLanguage, String currentLanguageName, List<FirstLaunchSummaryListItem> struggleItems, List<FirstLaunchSummaryListItem> whysItems, List<FirstLaunchSummaryListItem> topicItems, List<FirstLaunchSummaryListItem> howsItems) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(currentLanguageName, "currentLanguageName");
        Intrinsics.checkNotNullParameter(struggleItems, "struggleItems");
        Intrinsics.checkNotNullParameter(whysItems, "whysItems");
        Intrinsics.checkNotNullParameter(topicItems, "topicItems");
        Intrinsics.checkNotNullParameter(howsItems, "howsItems");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displaySummaryStep(position, username, englishLevel, practiceGoal, currentLanguage, currentLanguageName, struggleItems, whysItems, topicItems, howsItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentContinueButtonAsStart(boolean showStartText) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayContinueButtonAsStart(showStartText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentContinueButtonEnabled(boolean enabled) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayContinueButtonEnabled(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentSkipButtonVisible(boolean visible) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displaySkipButtonVisible(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentBackButtonVisible(boolean visible) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayBackButtonVisible(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentTips(List<TipData> tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayTips(tips);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentLanguageTest(boolean showExtendedTest) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayLanguageTest(showExtendedTest);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentEstimatedResults(PracticeGoal practiceGoal, float engagementRate, String ageTitle, Integer howId, String userLevel) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentKeyboardStateChanged(int position, boolean visible) {
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayKeyboardStateChanged(position, visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.presenter.FirstLaunchPresenterInput
    public void presentEnglishLevelChangedBroadcast(EnglishLevel englishLevel) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        FirstLaunchActivityInput firstLaunchActivityInput = this.activity.get();
        if (firstLaunchActivityInput != null) {
            firstLaunchActivityInput.displayEnglishLevelChangedBroadcast(englishLevel);
        }
    }
}
