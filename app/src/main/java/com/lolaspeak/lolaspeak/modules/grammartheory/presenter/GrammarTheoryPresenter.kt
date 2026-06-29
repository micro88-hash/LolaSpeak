package com.lolaspeak.lolaspeak.modules.grammartheory.presenter;

import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTheoryPresenter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/presenter/GrammarTheoryPresenter;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/presenter/GrammarTheoryPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/activity/GrammarTheoryActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentGrammarTheory", "data", "", "presentActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "presentIssueReportModal", "contentId", "", "presentNextButtonState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTheoryPresenter implements GrammarTheoryPresenterInput {
    private final WeakReference<GrammarTheoryActivityInput> activity;

    public GrammarTheoryPresenter(WeakReference<GrammarTheoryActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void close() {
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void presentLoaderState(boolean visible) {
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void presentGrammarTheory(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.displayGrammarTheory(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void presentActivityResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.displayActivityResult(nextPractice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void presentIssueReportModal(int contentId) {
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.displayIssueReportModal(contentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.presenter.GrammarTheoryPresenterInput
    public void presentNextButtonState(boolean visible) {
        GrammarTheoryActivityInput grammarTheoryActivityInput = this.activity.get();
        if (grammarTheoryActivityInput != null) {
            grammarTheoryActivityInput.displayNextButtonState(visible);
        }
    }
}
