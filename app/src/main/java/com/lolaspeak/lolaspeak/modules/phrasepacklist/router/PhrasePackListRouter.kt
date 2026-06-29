package com.lolaspeak.lolaspeak.modules.phrasepacklist.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListRouter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u001e\u0010\u0014\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/router/PhrasePackListRouter;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/router/PhrasePackListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openPhrasePack", "packId", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openPaywall", "openWinbackOffer", "openContentFilterPicker", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "request", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListRouter implements PhrasePackListRouterInput {
    private final WeakReference<PhrasePackListActivity> activity;

    public PhrasePackListRouter(WeakReference<PhrasePackListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void close() {
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            phrasePackListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openPhrasePack(int packId) {
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            Intent intent = new Intent(phrasePackListActivity, (Class<?>) PronunciationActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST);
            phrasePackListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            Intent intent = new Intent(phrasePackListActivity, (Class<?>) AchievementActivity.class);
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
            phrasePackListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            Intent intent = new Intent(phrasePackListActivity, (Class<?>) StreakDayCompletedActivity.class);
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
            phrasePackListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST);
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            phrasePackListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        PhrasePackListActivity phrasePackListActivity = this.activity.get();
        if (phrasePackListActivity != null) {
            phrasePackListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
    public void openContentFilterPicker(ActivityResultLauncher<ContentFilterRequest> launcher, ContentFilterRequest request) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(request, "request");
        launcher.launch(request);
    }
}
