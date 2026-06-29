package com.lolaspeak.lolaspeak.modules.phrasepacklist.router;

import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import kotlin.Metadata;

/* compiled from: PhrasePackListRouterInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u001e\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0012H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/router/PhrasePackListRouterInput;", "", "close", "", "openPhrasePack", "packId", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openPaywall", "openWinbackOffer", "openContentFilterPicker", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "request", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PhrasePackListRouterInput {
    void close();

    void openAchievement(AchievementItem achievement);

    void openContentFilterPicker(ActivityResultLauncher<ContentFilterRequest> launcher, ContentFilterRequest request);

    void openPaywall();

    void openPhrasePack(int packId);

    void openStreakDayCompleted(StreakProgress streakProgress);

    void openWinbackOffer();
}
