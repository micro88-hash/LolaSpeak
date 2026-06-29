package com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListPresenter.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/presenter/PhrasePackListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/presenter/PhrasePackListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentPhrasePack", "packId", "", "presentPhrasePacks", "packs", "", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "presentAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentPaywall", "presentWinbackOffer", "presentContentFilterPicker", "contentFilterRequest", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "presentContentFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListPresenter implements PhrasePackListPresenterInput {
    private final WeakReference<PhrasePackListActivityInput> activity;

    public PhrasePackListPresenter(WeakReference<PhrasePackListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void close() {
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentPhrasePack(int packId) {
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayPhrasePack(packId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentPhrasePacks(List<PhrasePackListItem> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayPhrasePacks(packs);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayAchievement(achievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentPaywall() {
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentWinbackOffer() {
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentContentFilterPicker(ContentFilterRequest contentFilterRequest) {
        Intrinsics.checkNotNullParameter(contentFilterRequest, "contentFilterRequest");
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayContentFilterPicker(contentFilterRequest);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
    public void presentContentFilter(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        PhrasePackListActivityInput phrasePackListActivityInput = this.activity.get();
        if (phrasePackListActivityInput != null) {
            phrasePackListActivityInput.displayContentFilter(contentFilter);
        }
    }
}
