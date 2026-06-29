package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter;

import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionDataPresenter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016J \u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/presenter/WordsCollectionDataPresenter;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/presenter/WordsCollectionDataPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/activity/WordsCollectionDataActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentSaveButtonLoadingState", "loading", "", "presentSaveButtonEnabledState", "enabled", "presentCollectionEmoji", "emoji", "", "presentCollectionTitle", "title", "presentEmojiPicker", "presentEditMode", "editMode", "presentActivityResult", "packId", "", "packTitle", "packEmoji", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataPresenter implements WordsCollectionDataPresenterInput {
    private final WeakReference<WordsCollectionDataActivityInput> activity;

    public WordsCollectionDataPresenter(WeakReference<WordsCollectionDataActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void close() {
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentSaveButtonLoadingState(boolean loading) {
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displaySaveButtonLoadingState(loading);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentSaveButtonEnabledState(boolean enabled) {
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displaySaveButtonEnabledState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentCollectionEmoji(String emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displayCollectionEmoji(emoji);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentCollectionTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displayCollectionTitle(title);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentEmojiPicker() {
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displayEmojiPicker();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentEditMode(boolean editMode) {
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displayEditMode(editMode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenterInput
    public void presentActivityResult(int packId, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        WordsCollectionDataActivityInput wordsCollectionDataActivityInput = this.activity.get();
        if (wordsCollectionDataActivityInput != null) {
            wordsCollectionDataActivityInput.displayActivityResult(packId, packTitle, packEmoji);
        }
    }
}
