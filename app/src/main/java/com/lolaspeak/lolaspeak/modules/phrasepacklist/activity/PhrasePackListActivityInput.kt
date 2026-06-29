package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PhrasePackListActivityInput.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivityInput;", "", "close", "", "displayPhrasePack", "packId", "", "displayPhrasePacks", "packs", "", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayPaywall", "displayWinbackOffer", "displayContentFilterPicker", "contentFilterRequest", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "displayContentFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PhrasePackListActivityInput {
    void close();

    void displayAchievement(AchievementItem achievement);

    void displayContentFilter(ContentFilter contentFilter);

    void displayContentFilterPicker(ContentFilterRequest contentFilterRequest);

    void displayPaywall();

    void displayPhrasePack(int packId);

    void displayPhrasePacks(List<PhrasePackListItem> packs);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displayWinbackOffer();
}
