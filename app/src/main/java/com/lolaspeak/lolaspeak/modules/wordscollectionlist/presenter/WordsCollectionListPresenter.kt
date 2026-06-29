package com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter;

import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionListPresenter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J@\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/presenter/WordsCollectionListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/presenter/WordsCollectionListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/activity/WordsCollectionListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentWordsCollectionsList", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem;", "presentWordsCollectionAdd", "presentWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "presentActivityResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionListPresenter implements WordsCollectionListPresenterInput {
    private final WeakReference<WordsCollectionListActivityInput> activity;

    public WordsCollectionListPresenter(WeakReference<WordsCollectionListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void close() {
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void presentLoaderState(boolean visible) {
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void presentWordsCollectionsList(List<WordsCollectionListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.displayWordsCollectionsList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void presentWordsCollectionAdd() {
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.displayWordsCollectionAdd();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void presentWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.displayWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenterInput
    public void presentActivityResult(WordsCollectionKind wordsCollectionKind, int packId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        WordsCollectionListActivityInput wordsCollectionListActivityInput = this.activity.get();
        if (wordsCollectionListActivityInput != null) {
            wordsCollectionListActivityInput.displayActivityResult(wordsCollectionKind, packId);
        }
    }
}
