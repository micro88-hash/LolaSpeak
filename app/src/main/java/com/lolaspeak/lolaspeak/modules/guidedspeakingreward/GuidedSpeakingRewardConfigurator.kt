package com.lolaspeak.lolaspeak.modules.guidedspeakingreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractor;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenter;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuidedSpeakingRewardConfigurator.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/GuidedSpeakingRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/activity/GuidedSpeakingRewardActivity;", "getScore", "", "getPhrasesCount", "getCorrectMeaning", "getCorrectGrammar", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GuidedSpeakingRewardConfigurator {
    public static final GuidedSpeakingRewardConfigurator INSTANCE = new GuidedSpeakingRewardConfigurator();

    private GuidedSpeakingRewardConfigurator() {
    }

    public final void configure(GuidedSpeakingRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GuidedSpeakingRewardRouter guidedSpeakingRewardRouter = new GuidedSpeakingRewardRouter(new WeakReference(activity));
        GuidedSpeakingRewardPresenter guidedSpeakingRewardPresenter = new GuidedSpeakingRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GuidedSpeakingRewardInteractor(guidedSpeakingRewardPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getScore(activity), getPhrasesCount(activity), getCorrectMeaning(activity), getCorrectGrammar(activity)), guidedSpeakingRewardRouter);
    }

    private final int getScore(GuidedSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra("SCORE_EXTRA", 0);
    }

    private final int getPhrasesCount(GuidedSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.PHRASES_COUNT_EXTRA, 0);
    }

    private final int getCorrectMeaning(GuidedSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.CORRECT_MEANING_EXTRA, 0);
    }

    private final int getCorrectGrammar(GuidedSpeakingRewardActivity activity) {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.CORRECT_GRAMMAR_EXTRA, 0);
    }
}
