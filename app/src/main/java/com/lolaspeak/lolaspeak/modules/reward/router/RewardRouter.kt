package com.lolaspeak.lolaspeak.modules.reward.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RewardRouter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u001e\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/router/RewardRouter;", "Lcom/lolaspeak/lolaspeak/modules/reward/router/RewardRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "closeAndTryAgain", "openPronunciation", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "episodeId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardRouter implements RewardRouterInput {
    private final WeakReference<RewardActivity> activity;

    public RewardRouter(WeakReference<RewardActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
    public void close() {
        RewardActivity rewardActivity = this.activity.get();
        if (rewardActivity != null) {
            rewardActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
    public void closeAndTryAgain() {
        Intent intent = new Intent();
        intent.putExtra("TRY_AGAIN_EXTRA", true);
        RewardActivity rewardActivity = this.activity.get();
        if (rewardActivity != null) {
            rewardActivity.setResult(-1, intent);
        }
        RewardActivity rewardActivity2 = this.activity.get();
        if (rewardActivity2 != null) {
            rewardActivity2.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
    public void openPronunciation(ActivityResultLauncher<Intent> launcher, int episodeId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        RewardActivity rewardActivity = this.activity.get();
        if (rewardActivity != null) {
            Intent intent = new Intent(rewardActivity, (Class<?>) PronunciationActivity.class);
            intent.putExtra("EPISODE_ID_EXTRA", episodeId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.REWARD_SCREEN);
            launcher.launch(intent);
        }
    }
}
