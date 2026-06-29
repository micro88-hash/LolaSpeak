package com.lolaspeak.lolaspeak.modules.grammardetails;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity;
import com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor;
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenter;
import com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouter;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsConfigurator.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/GrammarDetailsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/activity/GrammarDetailsActivity;", "getOriginalText", "", "getOriginalTextEnglish", "getRecognizedText", "getTargetText", "getIncorrectMeaning", "", "getMistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "getImprovedIndices", "getGrammarTask", "getAssignmentText", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsConfigurator {
    public static final GrammarDetailsConfigurator INSTANCE = new GrammarDetailsConfigurator();

    private GrammarDetailsConfigurator() {
    }

    public final void configure(GrammarDetailsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GrammarDetailsRouter grammarDetailsRouter = new GrammarDetailsRouter(new WeakReference(activity));
        GrammarDetailsPresenter grammarDetailsPresenter = new GrammarDetailsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new GrammarDetailsInteractor(grammarDetailsPresenter, application2.getMixpanelAnalytics(), new GrammarDetailsService(), application2.getLocalStorage(), getOriginalText(activity), getOriginalTextEnglish(activity), getRecognizedText(activity), getTargetText(activity), getMistakeIndices(activity), getImprovedIndices(activity), getIncorrectMeaning(activity), getGrammarTask(activity), getAssignmentText(activity), getSource(activity)), grammarDetailsRouter);
    }

    private final String getOriginalText(GrammarDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getOriginalTextEnglish(GrammarDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getRecognizedText(GrammarDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getTargetText(GrammarDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final boolean getIncorrectMeaning(GrammarDetailsActivity activity) {
        return activity.getIntent().getBooleanExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, false);
    }

    private final List<WordIndex> getMistakeIndices(GrammarDetailsActivity activity) {
        ArrayList parcelableArrayListExtra = activity.getIntent().getParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA);
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : CollectionsKt.emptyList();
    }

    private final List<WordIndex> getImprovedIndices(GrammarDetailsActivity activity) {
        ArrayList parcelableArrayListExtra = activity.getIntent().getParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA);
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : CollectionsKt.emptyList();
    }

    private final String getGrammarTask(GrammarDetailsActivity activity) {
        return activity.getIntent().getStringExtra(GrammarDetailsActivity.GRAMMAR_TASK);
    }

    private final String getAssignmentText(GrammarDetailsActivity activity) {
        return activity.getIntent().getStringExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT);
    }

    private final Source getSource(GrammarDetailsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
