package com.lolaspeak.lolaspeak.modules.profile.interactor;

import com.lolaspeak.lolaspeak.helpers.ValidationHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput;
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput;
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData;
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement;
import com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData;
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ProfileInteractor.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0016J\b\u0010&\u001a\u00020$H\u0016J\u000e\u0010'\u001a\u00020$H\u0082@¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020$H\u0002J\u0018\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0010H\u0002J$\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u0002040/H\u0002J\b\u00105\u001a\u00020$H\u0016J\b\u00106\u001a\u00020$H\u0016J\b\u00107\u001a\u00020$H\u0016J\b\u00108\u001a\u00020$H\u0016J\b\u00109\u001a\u00020$H\u0016J\b\u0010:\u001a\u00020$H\u0016J\b\u0010;\u001a\u00020$H\u0016J\b\u0010<\u001a\u00020$H\u0016J\u0018\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0016J\b\u0010A\u001a\u00020$H\u0016J\u0010\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u000200H\u0016J\b\u0010D\u001a\u00020$H\u0016J\b\u0010E\u001a\u00020$H\u0016J\b\u0010F\u001a\u00020$H\u0016J\b\u0010G\u001a\u00020$H\u0016J\b\u0010H\u001a\u00020$H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010I\u001a\u00020JX\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/interactor/ProfileInteractor;", "Lcom/lolaspeak/lolaspeak/modules/profile/interactor/ProfileInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/profile/presenter/ProfilePresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "profileNetworking", "Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "leaderboardNetworking", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;", "scrollToStreak", "", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/profile/presenter/ProfilePresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/leaderboard/networking/LeaderboardNetworkingInput;ZLcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "leaderboardButtonsData", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "currentStreakCount", "", "lastAvailableIconNumber", "initializationJob", "Lkotlinx/coroutines/Job;", "isInitialized", "isAnonymousUser", "()Z", "updateData", "", "initialize", "onResume", "trackCurrentActivityTime", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkNewAchievements", "updateProfileUI", "progressData", "Lcom/lolaspeak/lolaspeak/networking/model/progress/ProgressData;", "isSubscribed", "getAchievementItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "achievements", "Lcom/lolaspeak/lolaspeak/networking/model/progress/Achievement;", "openSettings", "requestShareStreak", "requestChangeIcon", "requestCurrentIconUpdate", "requestClose", "requestLeaderboard", "requestCompetitionStart", "requestLeaderboardUserEdit", "requestAuthorization", "email", "", "packageName", "requestHallOfFame", "requestAchievement", "item", "requestYoutube", "requestTiktok", "requestFacebook", "requestInstagram", "requestPaywall", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProfileInteractor implements ProfileInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private int currentStreakCount;
    private Job initializationJob;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private boolean isInitialized;
    private int lastAvailableIconNumber;
    private LeaderboardButtonsData leaderboardButtonsData;
    private final LeaderboardNetworkingInput leaderboardNetworking;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final PaywallServiceInput paywallService;
    private final ProfilePresenterInput presenter;
    private final ProfileNetworkingInput profileNetworking;
    private final RemoteConfigServiceInput remoteConfigService;
    private final boolean scrollToStreak;
    private final UserInput user;

    /* compiled from: ProfileInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AchievementState.values().length];
            try {
                iArr[AchievementState.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AchievementState.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AchievementState.LOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ProfileInteractor(ProfilePresenterInput presenter, LocalStorageInput localStorage, RemoteConfigServiceInput remoteConfigService, PaywallServiceInput paywallService, ProfileNetworkingInput profileNetworking, LeaderboardNetworkingInput leaderboardNetworking, boolean z, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsV2Input internalAnalyticsV2) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        Intrinsics.checkNotNullParameter(profileNetworking, "profileNetworking");
        Intrinsics.checkNotNullParameter(leaderboardNetworking, "leaderboardNetworking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.remoteConfigService = remoteConfigService;
        this.paywallService = paywallService;
        this.profileNetworking = profileNetworking;
        this.leaderboardNetworking = leaderboardNetworking;
        this.scrollToStreak = z;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.user = new User();
        this.leaderboardButtonsData = new LeaderboardButtonsData();
        this.lastAvailableIconNumber = -1;
    }

    private final boolean isAnonymousUser() {
        String reviewAccountEmail = this.localStorage.getReviewAccountEmail();
        Intrinsics.checkNotNullExpressionValue(reviewAccountEmail, "getReviewAccountEmail(...)");
        return reviewAccountEmail.length() == 0 && this.user.getEmail().length() == 0;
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
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new ProfileInteractor$updateData$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void initialize() {
        this.mixpanelAnalytics.PROGRESS_VIEW();
        this.presenter.presentLoginButtons(isAnonymousUser());
        if (this.scrollToStreak) {
            this.presenter.presentScrollToStreak();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void onResume() {
        updateData();
        checkNewAchievements();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object trackCurrentActivityTime(Continuation<? super Unit> continuation) {
        long j = 1000;
        int currentTimeMillis = (int) ((System.currentTimeMillis() / j) - this.localStorage.getUserSessionStartTime());
        if (currentTimeMillis != 0) {
            this.localStorage.setUserSessionDuration(0);
            this.localStorage.setUserSessionStartTime(System.currentTimeMillis() / j);
            Object increaseActivityTime = this.profileNetworking.increaseActivityTime(new ActivityTimeResponseData(currentTimeMillis), continuation);
            return increaseActivityTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? increaseActivityTime : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final void checkNewAchievements() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ProfileInteractor$checkNewAchievements$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProfileUI(ProgressData progressData, boolean isSubscribed) {
        this.presenter.presentLeaderboardButtons(this.leaderboardButtonsData);
        this.presenter.presentLoginButtons(isAnonymousUser());
        this.presenter.presentUserStreak(progressData.getCurrentStreaksCount(), progressData.getNumberOfFreezes(), progressData.getStreaks(), progressData.getChallengeStreaksDays(), progressData.getChallengeStreaksProgress());
        this.presenter.presentActivityTime(progressData.getActivityTime());
        this.presenter.presentWordsSpoken(progressData.getTotalWords());
        if (AppIconSelectorHelper.INSTANCE.getAvailableIcons(this.lastAvailableIconNumber).isEmpty()) {
            this.presenter.presentUserStreakIconButtonHide();
        } else {
            requestCurrentIconUpdate();
        }
        if (!this.isInitialized) {
            AchievementsData achievements = progressData.getAchievements();
            this.presenter.presentHallOfFameCarousel(CollectionsKt.sortedWith(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) getAchievementItems(AchievementKind.LORD_OF_TIME, achievements.getLordOfTime()), (Iterable) getAchievementItems(AchievementKind.PRONUNCIATION_GURU, achievements.getPronunciationGuru())), (Iterable) getAchievementItems(AchievementKind.SPEAKING_MASTER, achievements.getSpeakingMaster())), (Iterable) getAchievementItems(AchievementKind.STREAKS_POWER, achievements.getStreakPower())), new Comparator() { // from class: com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor$updateProfileUI$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int i;
                    int i2 = ProfileInteractor.WhenMappings.$EnumSwitchMapping$0[((AchievementItem) t).getState().ordinal()];
                    int i3 = 0;
                    if (i2 == 1) {
                        i = 0;
                    } else if (i2 == 2) {
                        i = 1;
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i = 2;
                    }
                    Integer valueOf = Integer.valueOf(i);
                    int i4 = ProfileInteractor.WhenMappings.$EnumSwitchMapping$0[((AchievementItem) t2).getState().ordinal()];
                    if (i4 != 1) {
                        if (i4 == 2) {
                            i3 = 1;
                        } else {
                            if (i4 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i3 = 2;
                        }
                    }
                    return ComparisonsKt.compareValues(valueOf, Integer.valueOf(i3));
                }
            }));
        }
        this.presenter.presentYourSubscription(isSubscribed);
    }

    private final List<AchievementItem> getAchievementItems(AchievementKind kind, List<Achievement> achievements) {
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

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void openSettings() {
        this.presenter.presentSettings();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestShareStreak() {
        this.presenter.presentShareStreak(this.currentStreakCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestChangeIcon() {
        this.presenter.presentIconChangeModal(this.lastAvailableIconNumber);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestCurrentIconUpdate() {
        this.presenter.presentUserStreakIconButtonShow(AppIconSelectorHelper.INSTANCE.getIconData(this.localStorage.getCurrentIconId()).getIconResource());
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestClose() {
        this.presenter.presentClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestLeaderboard() {
        this.mixpanelAnalytics.LEADERBOARD_TABLE_VIEW(LeaderboardSource.PROFILE);
        this.presenter.presentLeaderboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestCompetitionStart() {
        this.mixpanelAnalytics.LEADERBOARD_JOIN_VIEW(LeaderboardSource.PROFILE);
        this.presenter.presentCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestLeaderboardUserEdit() {
        this.presenter.presentLeaderboardUserEdit(this.leaderboardButtonsData.getAvatar(), this.leaderboardButtonsData.getUsername());
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestAuthorization(final String email, String packageName) {
        Object obj;
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
            this.presenter.presentLoginButtonEnabled(false);
            Iterator<T> it = this.remoteConfigService.getReviewAccounts().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (StringsKt.equals(((ReviewAccount) obj).getEmail(), StringsKt.trim((CharSequence) email).toString(), true)) {
                        break;
                    }
                }
            }
            ReviewAccount reviewAccount = (ReviewAccount) obj;
            if (reviewAccount != null) {
                this.localStorage.setReviewAccountEmail(reviewAccount.getEmail());
                this.presenter.presentMainActivity(false);
            } else {
                this.user.sendSignInLink(email, packageName, new UserInput.AuthorizationCallback() { // from class: com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor$requestAuthorization$1
                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void success() {
                        LocalStorageInput localStorageInput;
                        ProfilePresenterInput profilePresenterInput;
                        ProfilePresenterInput profilePresenterInput2;
                        localStorageInput = ProfileInteractor.this.localStorage;
                        localStorageInput.setEmailLinkAuthorization(email);
                        profilePresenterInput = ProfileInteractor.this.presenter;
                        profilePresenterInput.presentLoginButtonEnabled(true);
                        profilePresenterInput2 = ProfileInteractor.this.presenter;
                        profilePresenterInput2.presentSuccessEmailSent(email);
                        BuildersKt.launch(ProfileInteractor.this, Dispatchers.getIO(), null, new ProfileInteractor$requestAuthorization$1$success$1(ProfileInteractor.this, email, null), 2, null);
                    }

                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void failure(Exception e) {
                        ProfilePresenterInput profilePresenterInput;
                        Intrinsics.checkNotNullParameter(e, "e");
                        profilePresenterInput = ProfileInteractor.this.presenter;
                        profilePresenterInput.presentLoginButtonEnabled(true);
                    }
                });
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestHallOfFame() {
        this.presenter.presentHallOfFame();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getState() == AchievementState.COMPLETED) {
            this.presenter.presentAchievement(item, false);
            this.mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source.HALL_OF_FAME, item.getKind(), item.getLevel());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestYoutube() {
        this.presenter.presentYoutube();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestTiktok() {
        this.presenter.presentTiktok();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestFacebook() {
        this.presenter.presentFacebook();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestInstagram() {
        this.presenter.presentInstagram();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
    public void requestPaywall() {
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer();
        } else {
            this.presenter.presentPaywall();
        }
    }
}
