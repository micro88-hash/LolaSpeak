package com.lolaspeak.lolaspeak.modules.review.presenter;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ReviewPresenterInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H&J\b\u0010\u0010\u001a\u00020\u0003H&J(\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH&J\u0012\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\u001e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0005H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/presenter/ReviewPresenterInput;", "", "presentLoadingProgress", "", "progress", "", "presentVideo", "src", "", "isNative", "", "presentProgress", "play", "pause", "seekTo", "millis", "close", "presentSettingMenu", "active", "translation", "parentPhrases", "translationIsNeeded", "presentSubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "presentRecognitionPhrase", "text", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentIssueReportModal", "episodeId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReviewPresenterInput {
    void close();

    void pause();

    void play();

    void presentIssueReportModal(int episodeId);

    void presentLoadingProgress(int progress);

    void presentProgress(int progress);

    void presentRecognitionPhrase(String text, List<WordIndex> indices);

    void presentSettingMenu(boolean active, boolean translation, boolean parentPhrases, boolean translationIsNeeded);

    void presentSubtitles(SubtitlesService.Subtitles subtitles);

    void presentVideo(String src, boolean isNative);

    void seekTo(int millis);
}
