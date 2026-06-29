package com.lolaspeak.lolaspeak.modules.grammarspeaking;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenter;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.grammar.GrammarService;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/GrammarSpeakingConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/activity/GrammarSpeakingActivity;", "getGrammarSpeakingId", "", "getGrammarProgramId", "getIsAiContent", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingConfigurator {
    public static final GrammarSpeakingConfigurator INSTANCE = new GrammarSpeakingConfigurator();

    private GrammarSpeakingConfigurator() {
    }

    public final void configure(GrammarSpeakingActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GrammarSpeakingRouter grammarSpeakingRouter = new GrammarSpeakingRouter(new WeakReference(activity));
        GrammarSpeakingPresenter grammarSpeakingPresenter = new GrammarSpeakingPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new GrammarSpeakingInteractor(grammarSpeakingPresenter, new GrammarSpeakingNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), new Recognizer(activity, true), new GrammarService(), new RemoteConfigService(), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getGrammarSpeakingId(activity), getGrammarProgramId(activity), getIsAiContent(activity)), grammarSpeakingRouter);
    }

    private final int getGrammarSpeakingId(GrammarSpeakingActivity activity) {
        return activity.getIntent().getIntExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, 0);
    }

    private final int getGrammarProgramId(GrammarSpeakingActivity activity) {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0);
    }

    private final boolean getIsAiContent(GrammarSpeakingActivity activity) {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false);
    }
}
