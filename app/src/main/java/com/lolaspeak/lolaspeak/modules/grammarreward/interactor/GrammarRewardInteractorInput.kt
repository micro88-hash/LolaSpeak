package com.lolaspeak.lolaspeak.modules.grammarreward.interactor;

import kotlin.Metadata;

/* compiled from: GrammarRewardInteractorInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarreward/interactor/GrammarRewardInteractorInput;", "", "notifyProgressAnimationEnd", "", "x", "", "y", "notifyPronunciationProgressAnimationEnd", "requestInitialData", "requestToCloseActivity", "requestToRepeat", "requestToContinue", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarRewardInteractorInput {
    void notifyProgressAnimationEnd(double x, double y);

    void notifyPronunciationProgressAnimationEnd(double x, double y);

    void requestInitialData();

    void requestToCloseActivity();

    void requestToContinue();

    void requestToRepeat();
}
