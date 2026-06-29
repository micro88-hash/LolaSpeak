package com.lolaspeak.lolaspeak.modules.episodeinfo.interactor;

import kotlin.Metadata;

/* compiled from: EpisodeInfoInteractorInput.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/interactor/EpisodeInfoInteractorInput;", "", "onPracticeRequested", "", "onOscarRequested", "onTipsRequested", "onPronunciationRequested", "onRecordingRequested", "onResume", "requestCloseActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodeInfoInteractorInput {
    void onOscarRequested();

    void onPracticeRequested();

    void onPronunciationRequested();

    void onRecordingRequested();

    void onResume();

    void onTipsRequested();

    void requestCloseActivity();
}
