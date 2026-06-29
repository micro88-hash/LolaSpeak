package com.lolaspeak.lolaspeak.modules.halloffame.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement;
import com.lolaspeak.lolaspeak.networking.model.progress.LoscarAwardItem;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: HallOfFameInteractor.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0002J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\fH\u0002J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\fH\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\rH\u0016J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010&\u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020(X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/interactor/HallOfFameInteractor;", "Lcom/lolaspeak/lolaspeak/modules/halloffame/interactor/HallOfFameInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/halloffame/presenter/HallOfFamePresenterInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/halloffame/presenter/HallOfFamePresenterInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "loscarAwardsItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "lordOfTimeItems", "pronunciationGuruItems", "speakingMasterItems", "streakPowerItems", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "", "onResume", "", "updateData", "getAchievementItems", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "achievements", "Lcom/lolaspeak/lolaspeak/networking/model/progress/Achievement;", "addSeeMoreItem", "items", "getLoscarAwardsItems", "loscarAwardItems", "Lcom/lolaspeak/lolaspeak/networking/model/progress/LoscarAwardItem;", "openAchievement", "item", "openAchievementList", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameInteractor implements HallOfFameInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Job initializationJob;
    private boolean isInitialized;
    private List<AchievementItem> lordOfTimeItems;
    private List<AchievementItem> loscarAwardsItems;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final HallOfFamePresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private List<AchievementItem> pronunciationGuruItems;
    private List<AchievementItem> speakingMasterItems;
    private List<AchievementItem> streakPowerItems;

    /* compiled from: HallOfFameInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AchievementKind.values().length];
            try {
                iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public HallOfFameInteractor(HallOfFamePresenterInput presenter, ProfileNetworkingInput profileNetworking, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.profileNetworking = profileNetworking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.loscarAwardsItems = CollectionsKt.emptyList();
        this.lordOfTimeItems = CollectionsKt.emptyList();
        this.pronunciationGuruItems = CollectionsKt.emptyList();
        this.speakingMasterItems = CollectionsKt.emptyList();
        this.streakPowerItems = CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
    public void onResume() {
        updateData();
    }

    private final void updateData() {
        Job launch$default;
        if (!this.isInitialized) {
            this.presenter.presentLoaderState(true);
        }
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new HallOfFameInteractor$updateData$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AchievementItem> getAchievementItems(AchievementKind kind, List<Achievement> achievements) {
        List<Achievement> list = achievements;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Achievement achievement = (Achievement) obj;
            AchievementState parse = AchievementState.INSTANCE.parse(achievement.getState());
            String image = achievement.getImage();
            String str = image == null ? "" : image;
            String bigImage = achievement.getBigImage();
            String str2 = bigImage == null ? "" : bigImage;
            String shareImage = achievement.getShareImage();
            arrayList.add(new AchievementItem(kind, parse, str, str2, shareImage == null ? "" : shareImage, achievement.getAmount(), 0, 0, achievement.getTotalAmount(), i2, 0, false, 3264, null));
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AchievementItem> addSeeMoreItem(List<AchievementItem> items) {
        return CollectionsKt.toList(items);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AchievementItem> getLoscarAwardsItems(List<LoscarAwardItem> loscarAwardItems) {
        List<LoscarAwardItem> list = loscarAwardItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LoscarAwardItem loscarAwardItem : list) {
            AchievementKind achievementKind = AchievementKind.LOSCAR_AWARDS;
            int courseId = loscarAwardItem.getCourseId();
            String titleImage = loscarAwardItem.getTitleImage();
            if (titleImage == null) {
                titleImage = "";
            }
            arrayList.add(new AchievementItem(achievementKind, null, titleImage, null, null, loscarAwardItem.getCompletedEpisodesCount(), 0, 0, loscarAwardItem.getEpisodesCount(), 0, courseId, false, 2778, null));
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
    public void openAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getKind() == AchievementKind.LOSCAR_AWARDS) {
            this.presenter.presentCourse(item.getCourseId());
        } else if (item.getState() == AchievementState.COMPLETED) {
            this.presenter.presentAchievement(item, false);
            this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.getKind(), item.getLevel());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
    public void openAchievementList(AchievementKind kind) {
        List<AchievementItem> list;
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                list = this.loscarAwardsItems;
                break;
            case 2:
                list = this.lordOfTimeItems;
                break;
            case 3:
                list = this.pronunciationGuruItems;
                break;
            case 4:
                list = this.speakingMasterItems;
                break;
            case 5:
                list = this.streakPowerItems;
                break;
            case 6:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.presenter.presentAchievementsList(list);
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
    public void close() {
        this.presenter.close();
    }
}
