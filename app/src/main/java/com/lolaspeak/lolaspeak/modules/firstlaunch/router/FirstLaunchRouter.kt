package com.lolaspeak.lolaspeak.modules.firstlaunch.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity;
import com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchRouter.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u001e\u0010\u000f\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J9\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010\u001cR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/router/FirstLaunchRouter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/router/FirstLaunchRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openTips", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "tips", "", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "openLanguageTest", "showExtendedTest", "", "openEstimatedResults", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "engagementRate", "", "ageTitle", "", "howId", "", "userLevel", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchRouter implements FirstLaunchRouterInput {
    private final WeakReference<FirstLaunchActivity> activity;

    public FirstLaunchRouter(WeakReference<FirstLaunchActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
    public void openTips(ActivityResultLauncher<Intent> launcher, List<TipData> tips) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(tips, "tips");
        FirstLaunchActivity firstLaunchActivity = this.activity.get();
        if (firstLaunchActivity != null) {
            Intent intent = new Intent(firstLaunchActivity, (Class<?>) TipsActivity.class);
            intent.putExtra(TipsActivity.TIPS_DATA_EXTRA, new TipsData(null, tips, null));
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.STRUGGLE_TIPS);
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO);
            intent.putExtra(TipsActivity.SHOW_SETTINGS_EXTRA, false);
            intent.putExtra(TipsActivity.SHOW_FAVORITES_EXTRA, false);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
    public void openLanguageTest(ActivityResultLauncher<Intent> launcher, boolean showExtendedTest) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        FirstLaunchActivity firstLaunchActivity = this.activity.get();
        if (firstLaunchActivity != null) {
            Intent intent = new Intent(firstLaunchActivity, (Class<?>) LanguageTestActivity.class);
            intent.putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false);
            intent.putExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, showExtendedTest);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
    public void openEstimatedResults(PracticeGoal practiceGoal, float engagementRate, String ageTitle, Integer howId, String userLevel) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        Intent intent = new Intent(this.activity.get(), (Class<?>) EstimatedResultsActivity.class);
        intent.putExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA, practiceGoal);
        intent.putExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, engagementRate);
        intent.putExtra(EstimatedResultsActivity.AGE_EXTRA, ageTitle);
        intent.putExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA, userLevel);
        if (howId != null) {
            intent.putExtra(EstimatedResultsActivity.HOW_EXTRA, howId.intValue());
        }
        FirstLaunchActivity firstLaunchActivity = this.activity.get();
        if (firstLaunchActivity != null) {
            firstLaunchActivity.startActivity(intent);
        }
        FirstLaunchActivity firstLaunchActivity2 = this.activity.get();
        if (firstLaunchActivity2 != null) {
            firstLaunchActivity2.finish();
        }
    }
}
