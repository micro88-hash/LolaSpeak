package com.lolaspeak.lolaspeak.modules.review.activity;

import android.net.Uri;
import android.text.Spannable;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import kotlin.Metadata;

/* compiled from: ReviewActivityInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0005H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivityInput;", "", "displayLoadingProgress", "", "progress", "", "label", "", "description", "displayVideo", "MEDIA_URI", "Landroid/net/Uri;", "isNative", "", "play", "pause", "close", "seekTo", "millis", "displayProgress", "displaySettingMenu", "active", "translation", "parentPhrases", "translationIsNeeded", "displaySubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "displayRecognitionPhrase", "spannable", "Landroid/text/Spannable;", "displayIssueReportModal", "episodeId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReviewActivityInput {
    void close();

    void displayIssueReportModal(int episodeId);

    void displayLoadingProgress(int progress, String label, String description);

    void displayProgress(int progress);

    void displayRecognitionPhrase(Spannable spannable);

    void displaySettingMenu(boolean active, boolean translation, boolean parentPhrases, boolean translationIsNeeded);

    void displaySubtitles(SubtitlesService.Subtitles subtitles);

    void displayVideo(Uri uri, boolean isNative);

    void pause();

    void play();

    void seekTo(int millis);
}
