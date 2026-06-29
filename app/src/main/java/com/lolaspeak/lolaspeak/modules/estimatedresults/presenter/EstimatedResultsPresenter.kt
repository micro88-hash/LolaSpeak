package com.lolaspeak.lolaspeak.modules.estimatedresults.presenter;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput;
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultsPresenter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/presenter/EstimatedResultsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/presenter/EstimatedResultsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentPaywall", "", "closeActivity", "presentEstimatedResults", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "presentNext", "presentPrevious", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultsPresenter implements EstimatedResultsPresenterInput {
    private final WeakReference<EstimatedResultsActivityInput> activity;

    public EstimatedResultsPresenter(WeakReference<EstimatedResultsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
    public void presentPaywall() {
        EstimatedResultsActivityInput estimatedResultsActivityInput = this.activity.get();
        if (estimatedResultsActivityInput != null) {
            estimatedResultsActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
    public void closeActivity() {
        EstimatedResultsActivityInput estimatedResultsActivityInput = this.activity.get();
        if (estimatedResultsActivityInput != null) {
            estimatedResultsActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
    public void presentEstimatedResults(PracticeGoal practiceGoal) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        List<EstimatedResultItem> listOf = CollectionsKt.listOf((Object[]) new EstimatedResultItem[]{new EstimatedResultItem(0, R.string.onboarding_estimated_results_header_week, 1, "#52A4FF", practiceGoal.getWordsOneWeek(), R.drawable.estimated_results_week_1, R.plurals.common_plural_new_words_without_digits, R.string.onboarding_estimated_results_learn_to_meet), new EstimatedResultItem(1, R.string.onboarding_estimated_results_header_week, 4, "#46FFAA", practiceGoal.getPhrasesFourWeeks(), R.drawable.estimated_results_week_4, R.plurals.common_plural_new_phrases_without_digits, R.string.onboarding_estimated_results_learn_to_order), new EstimatedResultItem(2, R.string.onboarding_estimated_results_header_week, 12, "#F389FF", practiceGoal.getMinutesTwelveWeeks(), R.drawable.estimated_results_week_12, R.plurals.common_plural_minutes_of_speaking_without_digits, R.string.onboarding_estimated_results_learn_to_talk), new EstimatedResultItem(3, R.string.onboarding_estimated_results_header_month, 12, "#D7FF19", 0, R.drawable.estimated_results_month_12, 0, R.string.onboarding_estimated_results_learn_to_speak)});
        EstimatedResultsActivityInput estimatedResultsActivityInput = this.activity.get();
        if (estimatedResultsActivityInput != null) {
            estimatedResultsActivityInput.displayEstimatedResults(listOf);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
    public void presentNext() {
        EstimatedResultsActivityInput estimatedResultsActivityInput = this.activity.get();
        if (estimatedResultsActivityInput != null) {
            estimatedResultsActivityInput.displayNext();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenterInput
    public void presentPrevious() {
        EstimatedResultsActivityInput estimatedResultsActivityInput = this.activity.get();
        if (estimatedResultsActivityInput != null) {
            estimatedResultsActivityInput.displayPrevious();
        }
    }
}
