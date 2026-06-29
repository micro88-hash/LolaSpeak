package com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter;

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryPresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J&\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0016\u0010\u0013\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/presenter/FreeSpeakingCategoryPresenter;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/presenter/FreeSpeakingCategoryPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentTopicsList", "categoryImage", "", "categoryName", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "presentMyTopicsList", "presentTopic", "topicId", "", "difficulty", "isUserGenerated", "presentFeedbackModal", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryPresenter implements FreeSpeakingCategoryPresenterInput {
    private final WeakReference<FreeSpeakingCategoryActivityInput> activity;

    public FreeSpeakingCategoryPresenter(WeakReference<FreeSpeakingCategoryActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void close() {
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentLoaderState(boolean visible) {
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentTopicsList(String categoryImage, String categoryName, List<FreeSpeakingCategoryTopicItem> items) {
        Intrinsics.checkNotNullParameter(categoryImage, "categoryImage");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayCategoryList(categoryImage, categoryName, items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentMyTopicsList(List<FreeSpeakingCategoryTopicItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayMyTopicsList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentTopic(int topicId, String difficulty, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayTopic(topicId, difficulty, isUserGenerated);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentFeedbackModal(int topicId) {
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayFeedbackModal(topicId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentPaywall() {
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
    public void presentWinbackOffer() {
        FreeSpeakingCategoryActivityInput freeSpeakingCategoryActivityInput = this.activity.get();
        if (freeSpeakingCategoryActivityInput != null) {
            freeSpeakingCategoryActivityInput.displayWinbackOffer();
        }
    }
}
