package com.lolaspeak.lolaspeak.modules.custompractice.presenter;

import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPracticePresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\u0016\u0010\u0019\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001eH\u0016J\u0018\u0010#\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u0010*\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u000bH\u0016J\u0016\u0010-\u001a\u00020\b2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u000bH\u0016J\u0010\u0010.\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0013H\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0013H\u0016J\b\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0010\u00105\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00107\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00109\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010:\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010;\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/presenter/CustomPracticePresenter;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/presenter/CustomPracticePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentHistoryItems", "historyItems", "", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "presentPaywall", "presentWinbackOffer", "presentChatPractice", "chatId", "", "chatDifficulty", "", "presentGrammarExercise", "aiContentId", "presentGrammarSpeaking", "presentPhrasePack", "packId", "presentWordsPractice", "selectedWords", "presentWordsToLearn", "presentSkeletonVisibility", "show", "", "presentGeneratedAiContentData", "data", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "presentGeneratedAiContentVisibility", "animate", "presentSendButtonVisibility", "presentSearchTypeIcon", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "presentSearchTypeTab", "presentTopPromptItems", "items", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "presentBottomPromptItems", "presentNotFoundVisibility", "presentSearchText", "text", "presentSearchNotFoundText", "searchTerm", "presentShowKeyboard", "presentHideKeyboard", "presentHistoryButtonVisibility", "presentHistoryItemsVisibility", "presentTopPromptsVisibility", "presentBottomPromptsVisibility", "presentSearchTypeVisibility", "presentSearchErrorState", "presentClearButtonVisibility", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticePresenter implements CustomPracticePresenterInput {
    private final WeakReference<CustomPracticeActivityInput> activity;

    public CustomPracticePresenter(WeakReference<CustomPracticeActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void close() {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentHistoryItems(List<SearchHistoryItem> historyItems) {
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayHistoryItems(historyItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentPaywall() {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentWinbackOffer() {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayChatPractice(chatId, chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentGrammarExercise(int aiContentId) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayGrammarExercise(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentGrammarSpeaking(int aiContentId) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayGrammarSpeaking(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentPhrasePack(int packId) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayPhrasePack(packId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentWordsPractice(List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayWordsPractice(selectedWords);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentWordsToLearn(int aiContentId) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayWordsToLearn(aiContentId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSkeletonVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySkeletonVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentGeneratedAiContentData(AiContentDisplayData data, boolean available) {
        Intrinsics.checkNotNullParameter(data, "data");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayGeneratedAiContentData(data, available);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentGeneratedAiContentVisibility(boolean show, boolean animate) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayGeneratedAiContentVisibility(show, animate);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSendButtonVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySendButtonVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchTypeIcon(AiTabLayoutItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchTypeIcon(type);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchTypeTab(AiTabLayoutItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchTypeTab(type);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentTopPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayTopPromptItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentBottomPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayBottomPromptItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentNotFoundVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayNotFoundVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchText(text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchNotFoundText(String searchTerm) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchNotFoundText(searchTerm);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentShowKeyboard() {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayShowKeyboard();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentHideKeyboard() {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayHideKeyboard();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentHistoryButtonVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayHistoryButtonVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentHistoryItemsVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayHistoryItemsVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentTopPromptsVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayTopPromptsVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentBottomPromptsVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayBottomPromptsVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchTypeVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchTypeVisibility(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentSearchErrorState(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displaySearchErrorState(show);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenterInput
    public void presentClearButtonVisibility(boolean show) {
        CustomPracticeActivityInput customPracticeActivityInput = this.activity.get();
        if (customPracticeActivityInput != null) {
            customPracticeActivityInput.displayClearButtonVisibility(show);
        }
    }
}
