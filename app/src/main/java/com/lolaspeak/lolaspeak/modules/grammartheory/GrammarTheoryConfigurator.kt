package com.lolaspeak.lolaspeak.modules.grammartheory;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity;
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractor;
import com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking;
import com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenter;
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTheoryConfigurator.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/GrammarTheoryConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/activity/GrammarTheoryActivity;", "getGrammarTheoryId", "", "getGrammarProgramId", "getShowNextButton", "", "getIsAiContent", "getExerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTheoryConfigurator {
    public static final GrammarTheoryConfigurator INSTANCE = new GrammarTheoryConfigurator();

    private GrammarTheoryConfigurator() {
    }

    public final void configure(GrammarTheoryActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GrammarTheoryRouter grammarTheoryRouter = new GrammarTheoryRouter(new WeakReference(activity));
        GrammarTheoryPresenter grammarTheoryPresenter = new GrammarTheoryPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GrammarTheoryInteractor(grammarTheoryPresenter, new GrammarTheoryNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getGrammarTheoryId(activity), getGrammarProgramId(activity), getShowNextButton(activity), getExerciseSource(activity), getIsAiContent(activity)), grammarTheoryRouter);
    }

    private final int getGrammarTheoryId(GrammarTheoryActivity activity) {
        return activity.getIntent().getIntExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, 0);
    }

    private final int getGrammarProgramId(GrammarTheoryActivity activity) {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0);
    }

    private final boolean getShowNextButton(GrammarTheoryActivity activity) {
        return activity.getIntent().getBooleanExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false);
    }

    private final boolean getIsAiContent(GrammarTheoryActivity activity) {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false);
    }

    private final GrammarExerciseSource getExerciseSource(GrammarTheoryActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource");
        return (GrammarExerciseSource) serializableExtra;
    }
}
