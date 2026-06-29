package com.lolaspeak.lolaspeak.modules.freespeaking.presenter;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingPresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u001e\u0010\u001f\u001a\u00020\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000e2\u0006\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\u001e\u0010%\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u000e2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/presenter/FreeSpeakingPresenter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/presenter/FreeSpeakingPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/activity/FreeSpeakingActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentCategoryItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "presentCategoryTopicItemsList", "category", "presentMyTopicItemsList", "presentFeedbackModal", "topicId", "", "presentStartTopicItemButton", "available", "started", "presentChatPractice", "chatId", "chatDifficulty", "", "presentPaywall", "presentWinbackOffer", "presentSelectedTopicItems", "topics", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "currentPosition", "presentFreeSpeakingProgram", "presentFreeSpeakingTopics", "presentProgramSections", "sections", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "scrollingParams", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/ProgramSectionsScrollingParams;", "presentLockedContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingPresenter implements FreeSpeakingPresenterInput {
    private final WeakReference<FreeSpeakingActivityInput> activity;

    public FreeSpeakingPresenter(WeakReference<FreeSpeakingActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void close() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentLoaderState(boolean visible) {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentCategoryItems(List<FreeSpeakingCategoryItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayCategoryItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentCategoryTopicItemsList(FreeSpeakingCategoryItem category) {
        Intrinsics.checkNotNullParameter(category, "category");
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayCategoryTopicItemsList(category);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentMyTopicItemsList() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayMyTopicItemsList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentFeedbackModal(int topicId) {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayFeedbackModal(topicId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentStartTopicItemButton(boolean available, boolean started) {
        int i;
        if (!available) {
            i = R.string.screen_journey_unlock;
        } else if (started) {
            i = R.string.common_continue;
        } else {
            i = R.string.personalizing_button_start;
        }
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayStartTopicItemButton(i, available);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayChatPractice(chatId, chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentPaywall() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentWinbackOffer() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentSelectedTopicItems(List<FreeSpeakingSelectedTopicItem> topics, int currentPosition) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displaySelectedTopicItems(topics, currentPosition);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentFreeSpeakingProgram() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayFreeSpeakingProgram();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentFreeSpeakingTopics() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayFreeSpeakingTopics();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentProgramSections(List<FreeSpeakingProgramSection> sections, ProgramSectionsScrollingParams scrollingParams) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(scrollingParams, "scrollingParams");
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayProgramSections(sections, scrollingParams);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenterInput
    public void presentLockedContentHint() {
        FreeSpeakingActivityInput freeSpeakingActivityInput = this.activity.get();
        if (freeSpeakingActivityInput != null) {
            freeSpeakingActivityInput.displayLockedContentHint();
        }
    }
}
