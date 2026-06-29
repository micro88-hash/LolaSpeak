package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage;
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPageType;
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: UnitCompletedInteractor.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0011H\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u0018H\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\fH\u0016J\b\u0010$\u001a\u00020\u001dH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/interactor/UnitCompletedInteractor;", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/interactor/UnitCompletedInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/presenter/UnitCompletedPresenterInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "unitNumber", "", "showSectionCompleted", "", "sectionNumber", "sectionName", "", "sectionImage", "sectionLessons", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/unitcompleted/presenter/UnitCompletedPresenterInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IZILjava/lang/String;Ljava/lang/String;I)V", "earnedAwards", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPage;", "initialize", "", "shareUnitCompleted", "imageUrl", "shareAchievement", "item", "onPageSelected", "position", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UnitCompletedInteractor implements UnitCompletedInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private List<AchievementItem> earnedAwards;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final List<UnitCompletedPage> pages;
    private final UnitCompletedPresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private final String sectionImage;
    private final int sectionLessons;
    private final String sectionName;
    private final int sectionNumber;
    private final boolean showSectionCompleted;
    private final int unitNumber;

    /* compiled from: UnitCompletedInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnitCompletedPageType.values().length];
            try {
                iArr[UnitCompletedPageType.UNIT_COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnitCompletedPageType.SECTION_COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UnitCompletedPageType.EARNED_AWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UnitCompletedPageType.AWARDS_IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UnitCompletedPageType.LEADERBOARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public UnitCompletedInteractor(UnitCompletedPresenterInput presenter, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, MixpanelAnalyticsInput mixpanelAnalytics, int i, boolean z, int i2, String sectionName, String sectionImage, int i3) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.unitNumber = i;
        this.showSectionCompleted = z;
        this.sectionNumber = i2;
        this.sectionName = sectionName;
        this.sectionImage = sectionImage;
        this.sectionLessons = i3;
        this.earnedAwards = CollectionsKt.emptyList();
        this.pages = new ArrayList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
    public void initialize() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new UnitCompletedInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
    public void shareUnitCompleted(String imageUrl) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.presenter.shareAchievement(imageUrl);
        this.mixpanelAnalytics.ACHIEVEMENTS_SHARE_TODAY_COMPLETED(this.unitNumber);
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
    public void shareAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.presenter.shareAchievement(item.getShareImage());
        this.mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(item.getKind());
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
    public void onPageSelected(int position) {
        UnitCompletedPage unitCompletedPage = (UnitCompletedPage) CollectionsKt.getOrNull(this.pages, position);
        if (unitCompletedPage == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[unitCompletedPage.getType().ordinal()];
        if (i == 1) {
            this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED(this.unitNumber);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                if (unitCompletedPage.getEarnedAward() != null) {
                    this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.UNIT_COMPLETED, unitCompletedPage.getEarnedAward().getKind(), unitCompletedPage.getEarnedAward().getLevel());
                }
            } else if (i == 4) {
                this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                this.mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.UNIT_COMPLETED);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
    public void close() {
        this.presenter.close();
    }
}
