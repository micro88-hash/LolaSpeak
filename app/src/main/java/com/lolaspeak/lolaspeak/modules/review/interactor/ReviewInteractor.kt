package com.lolaspeak.lolaspeak.modules.review.interactor;

import androidx.media3.extractor.AacUtil;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworkingInput;
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoProgress;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: ReviewInteractor.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DBI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010$\u001a\u00020%2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010&\u001a\u00020%H\u0016J\u0016\u0010'\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020%H\u0002J\b\u0010,\u001a\u00020%H\u0016J\b\u0010-\u001a\u00020%H\u0016J\b\u0010.\u001a\u00020%H\u0016J\b\u0010/\u001a\u00020%H\u0016J\b\u00100\u001a\u00020%H\u0016J \u00101\u001a\u00020%2\u0006\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001bH\u0016J\u0018\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001bH\u0016J\b\u00107\u001a\u00020%H\u0016J\u0018\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001bH\u0016J\b\u0010:\u001a\u00020%H\u0016J\u0010\u0010;\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020\u0018H\u0016J\u0010\u0010>\u001a\u00020%2\u0006\u0010=\u001a\u00020\u0018H\u0016J\b\u0010?\u001a\u00020%H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u00020AX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/interactor/ReviewInteractor;", "Lcom/lolaspeak/lolaspeak/modules/review/interactor/ReviewInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/review/presenter/ReviewPresenterInput;", "networking", "Lcom/lolaspeak/lolaspeak/modules/review/networking/ReviewNetworkingInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "episodeInfoData", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeMode", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/EpisodeMode;", "downloaderService", "Lcom/lolaspeak/lolaspeak/services/downloader/DownloaderServiceInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/review/presenter/ReviewPresenterInput;Lcom/lolaspeak/lolaspeak/modules/review/networking/ReviewNetworkingInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/EpisodeMode;Lcom/lolaspeak/lolaspeak/services/downloader/DownloaderServiceInput;)V", "episodeData", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "isSeeking", "", "isNative", "lastPosition", "", "needToSeek", "settingMenuOpened", "subtitlesService", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService;", "filePath", "", "ffmpegSession", "Lcom/arthenica/ffmpegkit/FFmpegSession;", "initialize", "", "reportIssue", "addAudioTracks", "(Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findSegmentIndex", "milliseconds", "setEmptySegment", "requestClose", "requestSettingMenu", "notifySettingMenuDismissed", "requestPlay", "requestWatchAgain", "requestSeekOn", "millis", "currentPosition", "duration", "requestSeekTo", "percent", "requestPause", "notifyProgressWasUpdated", "progress", "notifySeekingWasCompleted", "requestToChangeVideo", "switchPhrases", "active", "switchTranslations", "notifyVideoFinished", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReviewInteractor implements ReviewInteractorInput, CoroutineScope {
    public static final String TAG = "ReviewV2Interactor";
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final DownloaderServiceInput downloaderService;
    private EpisodeData episodeData;
    private final EpisodeInfoData episodeInfoData;
    private final EpisodeMode episodeMode;
    private FFmpegSession ffmpegSession;
    private String filePath;
    private boolean isNative;
    private boolean isSeeking;
    private int lastPosition;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private boolean needToSeek;
    private final ReviewNetworkingInput networking;
    private final ReviewPresenterInput presenter;
    private boolean settingMenuOpened;
    private final Source source;
    private final SubtitlesService subtitlesService;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestWatchAgain() {
    }

    public ReviewInteractor(final ReviewPresenterInput presenter, ReviewNetworkingInput networking, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, EpisodeInfoData episodeInfoData, Source source, EpisodeMode episodeMode, DownloaderServiceInput downloaderService) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeMode, "episodeMode");
        Intrinsics.checkNotNullParameter(downloaderService, "downloaderService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.networking = networking;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.episodeInfoData = episodeInfoData;
        this.source = source;
        this.episodeMode = episodeMode;
        this.downloaderService = downloaderService;
        this.subtitlesService = new SubtitlesService(localStorage.getCurrentLanguage(), new SubtitlesService.Callback() { // from class: com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor$$ExternalSyntheticLambda0
            @Override // com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Callback
            public final void onVisibleSubtitlesUpdate(SubtitlesService.Subtitles subtitles) {
                ReviewPresenterInput.this.presentSubtitles(subtitles);
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void initialize(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ReviewInteractor$initialize$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void reportIssue() {
        ReviewPresenterInput reviewPresenterInput = this.presenter;
        EpisodeInfoData episodeInfoData = this.episodeInfoData;
        reviewPresenterInput.presentIssueReportModal(episodeInfoData != null ? episodeInfoData.getId() : -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object addAudioTracks(EpisodeData episodeData, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ReviewInteractor$addAudioTracks$2(this, episodeData, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    private final int findSegmentIndex(int milliseconds) {
        List<SegmentData> timeline;
        EpisodeData episodeData = this.episodeData;
        if (episodeData != null && (timeline = episodeData.getTimeline()) != null) {
            int size = timeline.size();
            for (int i = 0; i < size; i++) {
                SegmentData segmentData = timeline.get(i);
                if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
                    return i;
                }
            }
        }
        return -1;
    }

    private final void setEmptySegment() {
        this.subtitlesService.setSubtitles(new SubtitlesService.Subtitles("", "", false, "", new ArrayList()));
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestClose() {
        FFmpegKitConfig.enableStatisticsCallback(null);
        FFmpegSession fFmpegSession = this.ffmpegSession;
        if (fFmpegSession != null) {
            fFmpegSession.cancel();
        }
        this.downloaderService.cleanup();
        this.presenter.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestSettingMenu() {
        requestPause();
        boolean z = this.settingMenuOpened;
        this.settingMenuOpened = !z;
        if (!z) {
            requestPause();
        }
        this.presenter.presentSettingMenu(this.settingMenuOpened, this.subtitlesService.isTranslationSubtitlesEnabled(), this.subtitlesService.isSubtitlesEnabled(), !Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE));
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void notifySettingMenuDismissed() {
        this.settingMenuOpened = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestPlay() {
        this.presenter.play();
        if (this.needToSeek) {
            requestPause();
            this.presenter.seekTo(this.lastPosition);
            this.needToSeek = false;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestSeekOn(int millis, int currentPosition, int duration) {
        if (this.isSeeking) {
            return;
        }
        this.isSeeking = true;
        int i = currentPosition + millis;
        if (i > duration) {
            this.presenter.seekTo(duration);
        } else {
            this.presenter.seekTo(RangesKt.coerceAtLeast(i, 0));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestSeekTo(int percent, int duration) {
        if (this.isSeeking) {
            return;
        }
        this.isSeeking = true;
        this.presenter.seekTo((duration * percent) / 100);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestPause() {
        this.presenter.pause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void notifyProgressWasUpdated(int progress, int duration) {
        List<SegmentData> timeline;
        SegmentData segmentData;
        EpisodeInfoProgress progress2;
        List<SegmentProgress> segmentsProgress;
        Object obj;
        this.lastPosition = progress;
        this.presenter.presentProgress((int) ((progress / duration) * AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND));
        int findSegmentIndex = findSegmentIndex(progress);
        if (findSegmentIndex < 0) {
            setEmptySegment();
            return;
        }
        EpisodeData episodeData = this.episodeData;
        if (episodeData == null || (timeline = episodeData.getTimeline()) == null || (segmentData = timeline.get(findSegmentIndex)) == null) {
            return;
        }
        this.subtitlesService.setSubtitles(new SubtitlesService.Subtitles(segmentData.getSubtitlesSource(), segmentData.getSubtitlesTarget(), segmentData.getRecognition(), segmentData.getSubtitlesAudio(), CollectionsKt.emptyList()));
        EpisodeInfoData episodeInfoData = this.episodeInfoData;
        if (episodeInfoData == null || (progress2 = episodeInfoData.getProgress()) == null || (segmentsProgress = progress2.getSegmentsProgress()) == null) {
            return;
        }
        Iterator<T> it = segmentsProgress.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((SegmentProgress) obj).getSegmentId() == segmentData.getId()) {
                    break;
                }
            }
        }
        SegmentProgress segmentProgress = (SegmentProgress) obj;
        if (!segmentData.getRecognition() || segmentProgress == null) {
            return;
        }
        this.presenter.presentRecognitionPhrase(segmentData.getSubtitlesSource(), StringExtKt.getRecognizedWordsIndices$default(segmentData.getSubtitlesSource(), segmentProgress.getRecognizedText(), null, 2, null));
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void notifySeekingWasCompleted() {
        this.isSeeking = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void requestToChangeVideo(boolean isNative) {
        String str;
        this.isNative = isNative;
        this.needToSeek = true;
        if (isNative) {
            ReviewPresenterInput reviewPresenterInput = this.presenter;
            EpisodeData episodeData = this.episodeData;
            if (episodeData == null || (str = episodeData.getNativeVideo()) == null) {
                str = "";
            }
            reviewPresenterInput.presentVideo(str, isNative);
            return;
        }
        ReviewPresenterInput reviewPresenterInput2 = this.presenter;
        String str2 = this.filePath;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filePath");
            str2 = null;
        }
        reviewPresenterInput2.presentVideo(str2, isNative);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void switchPhrases(boolean active) {
        this.subtitlesService.setActorSubtitlesEnabledSetting(active);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void switchTranslations(boolean active) {
        this.subtitlesService.setTranslationSubtitlesEnabledSetting(active);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
    public void notifyVideoFinished() {
        this.presenter.close();
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        EpisodeInfoData episodeInfoData = this.episodeInfoData;
        String name = episodeInfoData != null ? episodeInfoData.getName() : null;
        EpisodeInfoData episodeInfoData2 = this.episodeInfoData;
        mixpanelAnalyticsInput.REVIEW_FINISHED(name, episodeInfoData2 != null ? episodeInfoData2.getCourseTitle() : null, this.episodeMode, this.source);
    }
}
