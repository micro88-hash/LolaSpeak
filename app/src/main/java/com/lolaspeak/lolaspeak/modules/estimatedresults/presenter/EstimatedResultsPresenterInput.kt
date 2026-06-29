package com.lolaspeak.lolaspeak.modules.estimatedresults.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import kotlin.Metadata;

/* compiled from: EstimatedResultsPresenterInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/presenter/EstimatedResultsPresenterInput;", "", "presentPaywall", "", "closeActivity", "presentEstimatedResults", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "presentNext", "presentPrevious", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EstimatedResultsPresenterInput {
    void closeActivity();

    void presentEstimatedResults(PracticeGoal practiceGoal);

    void presentNext();

    void presentPaywall();

    void presentPrevious();
}
