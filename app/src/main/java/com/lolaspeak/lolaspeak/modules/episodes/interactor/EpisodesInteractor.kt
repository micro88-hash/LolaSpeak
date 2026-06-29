package com.lolaspeak.lolaspeak.modules.episodes.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.episodes.networking.EpisodesNetworkingInput;
import com.lolaspeak.lolaspeak.modules.episodes.presenter.EpisodesPresenterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview;
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EpisodesInteractor.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J\b\u0010&\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020(X\u0096\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/interactor/EpisodesInteractor;", "Lcom/lolaspeak/lolaspeak/modules/episodes/interactor/EpisodesInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "networking", "Lcom/lolaspeak/lolaspeak/modules/episodes/networking/EpisodesNetworkingInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/episodes/presenter/EpisodesPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "paywallService", "Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "courseId", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/episodes/networking/EpisodesNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/episodes/presenter/EpisodesPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;I)V", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "course", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "hasOscar", "", "initializationJob", "Lkotlinx/coroutines/Job;", "initialize", "", "showOscarModal", "requestCloseActivity", "requestOpenEpisodeInfo", "position", "requestPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "showMoreAboutCourseIfNeeded", "requestMoreAboutCourseActivity", "requestLoscarAward", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesInteractor implements EpisodesInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private CourseData course;
    private final int courseId;
    private boolean hasOscar;
    private Job initializationJob;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final EpisodesNetworkingInput networking;
    private final PaywallServiceInput paywallService;
    private final EpisodesPresenterInput presenter;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public EpisodesInteractor(EpisodesNetworkingInput networking, EpisodesPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, PaywallServiceInput paywallService, int i) {
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(paywallService, "paywallService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.networking = networking;
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.paywallService = paywallService;
        this.courseId = i;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void initialize() {
        Job launch$default;
        Job job = this.initializationJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt.launch(this, Dispatchers.getIO(), null, new EpisodesInteractor$initialize$1(this, null), 2, null);
        this.initializationJob = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOscarModal() {
        int i;
        boolean z;
        boolean z2;
        boolean oscarUnlockedShown;
        CourseData courseData;
        List<EpisodePreview> episodes;
        List<EpisodePreview> episodes2;
        boolean z3;
        List<EpisodePreview> episodes3;
        int i2;
        Float oscarQuality;
        CourseData courseData2 = this.course;
        int i3 = 0;
        if (courseData2 == null || (episodes3 = courseData2.getEpisodes()) == null) {
            i = 0;
        } else {
            List<EpisodePreview> list = episodes3;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    EpisodePreviewProgress progress = ((EpisodePreview) it.next()).getProgress();
                    if ((((progress == null || (oscarQuality = progress.getOscarQuality()) == null) ? 0.0f : oscarQuality.floatValue()) >= 80.0f) && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = i2;
        }
        CourseData courseData3 = this.course;
        if (courseData3 == null || (episodes2 = courseData3.getEpisodes()) == null) {
            z = false;
        } else {
            List<EpisodePreview> list2 = episodes2;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (EpisodePreview episodePreview : list2) {
                    EpisodePreviewProgress progress2 = episodePreview.getProgress();
                    if ((progress2 != null ? progress2.getTipsPassed() : 0) > 0 || (episodePreview.getProgress() != null && episodePreview.getTipsCount() == 0)) {
                        z3 = true;
                        break;
                    }
                }
            }
            z3 = false;
            z = z3;
        }
        if (i > 0) {
            oscarUnlockedShown = this.localStorage.getOscarProgressShown(this.user.getId());
            this.localStorage.setOscarProgressShown(this.user.getId(), true);
        } else if (z) {
            oscarUnlockedShown = this.localStorage.getOscarUnlockedShown(this.user.getId());
            this.localStorage.setOscarUnlockedShown(this.user.getId(), true);
        } else {
            z2 = true;
            EpisodesPresenterInput episodesPresenterInput = this.presenter;
            courseData = this.course;
            if (courseData != null && (episodes = courseData.getEpisodes()) != null) {
                i3 = episodes.size();
            }
            episodesPresenterInput.presentOscarModal(z, i, i3, this.hasOscar, z2);
        }
        z2 = oscarUnlockedShown;
        EpisodesPresenterInput episodesPresenterInput2 = this.presenter;
        courseData = this.course;
        if (courseData != null) {
            i3 = episodes.size();
        }
        episodesPresenterInput2.presentOscarModal(z, i, i3, this.hasOscar, z2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void requestCloseActivity() {
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void requestOpenEpisodeInfo(int position) {
        EpisodePreview episodePreview;
        CourseData courseData = this.course;
        if (courseData == null || (episodePreview = (EpisodePreview) CollectionsKt.getOrNull(courseData.getEpisodes(), position)) == null) {
            return;
        }
        this.presenter.presentEpisodeInfo(episodePreview.getId());
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void requestPaywall(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        PaywallInfo currentPaywallInfo = this.paywallService.getCurrentPaywallInfo();
        PaywallType paywallType = currentPaywallInfo != null ? currentPaywallInfo.getPaywallType() : null;
        if (paywallType == null || paywallType == PaywallType.NONE) {
            return;
        }
        if (paywallType == PaywallType.WINBACK_OFFER) {
            this.presenter.presentWinbackOffer(source, episodeName);
        } else {
            this.presenter.presentPaywall(source, episodeName);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void showMoreAboutCourseIfNeeded() {
        if (!this.localStorage.getMoreAboutCourseShown(this.user.getId(), String.valueOf(this.courseId))) {
            this.localStorage.setMoreAboutCourseShown(this.user.getId(), String.valueOf(this.courseId), true);
            requestMoreAboutCourseActivity();
            BuildersKt.launch(this, Dispatchers.getMain(), null, new EpisodesInteractor$showMoreAboutCourseIfNeeded$1(this, null), 2, null);
            return;
        }
        this.presenter.presentLoaderState(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void requestMoreAboutCourseActivity() {
        CourseData courseData = this.course;
        if (courseData != null) {
            EpisodesPresenterInput episodesPresenterInput = this.presenter;
            Intrinsics.checkNotNull(courseData);
            episodesPresenterInput.presentMoreAboutCourseActivity(courseData);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput
    public void requestLoscarAward() {
        if (this.course != null) {
            AchievementKind achievementKind = AchievementKind.LOSCAR_AWARDS;
            CourseData courseData = this.course;
            Intrinsics.checkNotNull(courseData);
            String courseTitleImage_190_80 = courseData.getCourseTitleImage_190_80();
            String str = courseTitleImage_190_80 == null ? "" : courseTitleImage_190_80;
            CourseData courseData2 = this.course;
            Intrinsics.checkNotNull(courseData2);
            String shareImage = courseData2.getShareImage();
            String str2 = shareImage == null ? "" : shareImage;
            CourseData courseData3 = this.course;
            Intrinsics.checkNotNull(courseData3);
            this.presenter.presentLoscarAward(new AchievementItem(achievementKind, null, str, null, str2, 0, 0, 0, 0, 0, courseData3.getId(), false, 3050, null));
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            Source source = Source.EPISODE_LIST;
            CourseData courseData4 = this.course;
            Intrinsics.checkNotNull(courseData4);
            mixpanelAnalyticsInput.ACHIEVEMENTS_VIEW_LOSCAR(source, courseData4.getTitle());
        }
    }
}
