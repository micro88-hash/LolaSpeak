package com.lolaspeak.lolaspeak.modules.achievementlist.interactor;

import android.os.Parcelable;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: AchievementListInteractor.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u0015X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/interactor/AchievementListInteractor;", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/interactor/AchievementListInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/presenter/AchievementListPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "items", "", "Landroid/os/Parcelable;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievementlist/presenter/AchievementListPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Ljava/util/List;)V", "initialize", "", "close", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementListInteractor implements AchievementListInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final List<Parcelable> items;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final AchievementListPresenterInput presenter;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AchievementListInteractor(AchievementListPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, List<? extends Parcelable> items) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(items, "items");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.items = items;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput
    public void initialize() {
        if (!this.items.isEmpty()) {
            AchievementListPresenterInput achievementListPresenterInput = this.presenter;
            List<Parcelable> list = this.items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Parcelable parcelable : list) {
                Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem");
                arrayList.add((AchievementItem) parcelable);
            }
            achievementListPresenterInput.presentAchievements(arrayList);
            Object first = CollectionsKt.first((List<? extends Object>) this.items);
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem");
            AchievementItem achievementItem = (AchievementItem) first;
            if (achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
                this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST();
                return;
            } else {
                this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(achievementItem.getKind());
                return;
            }
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput
    public void close() {
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput
    public void openAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getKind() == AchievementKind.LOSCAR_AWARDS) {
            this.presenter.presentCourse(item.getCourseId());
        } else if (item.getState() == AchievementState.COMPLETED) {
            this.presenter.presentAchievement(item);
            this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME_NESTED_LIST, item.getKind(), item.getLevel());
        }
    }
}
