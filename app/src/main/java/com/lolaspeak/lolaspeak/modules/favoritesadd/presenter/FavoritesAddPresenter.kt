package com.lolaspeak.lolaspeak.modules.favoritesadd.presenter;

import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesAddPresenter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u001e\u0010\u0012\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000bH\u0016J\u001e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/presenter/FavoritesAddPresenter;", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/presenter/FavoritesAddPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/activity/FavoritesAddActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentPlay", "text", "", "presentStop", "presentAddRemoveButtons", "isAdded", "presentWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "showTranslation", "presentPhraseText", "phraseText", "selectableWordItems", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem;", "presentWordCard", "position", "", "presentPlayButtons", "presentWordStopButton", "presentWordByIndex", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesAddPresenter implements FavoritesAddPresenterInput {
    private final WeakReference<FavoritesAddActivityInput> activity;

    public FavoritesAddPresenter(WeakReference<FavoritesAddActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void close() {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentLoaderState(boolean visible) {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentPlay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayPlay(text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentStop() {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayStop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentAddRemoveButtons(boolean isAdded) {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayAddRemoveButtons(isAdded);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentWords(List<SentenceToWordsItem> words, boolean showTranslation) {
        Intrinsics.checkNotNullParameter(words, "words");
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayWords(words, showTranslation);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentPhraseText(String phraseText, List<SelectableWordItem> selectableWordItems) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(selectableWordItems, "selectableWordItems");
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayPhraseText(phraseText, selectableWordItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentWordCard(int position, boolean isAdded) {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayWordCard(position, isAdded);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentPlayButtons() {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayPlayButtons();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentWordStopButton(int position) {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayWordStopButton(position);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenterInput
    public void presentWordByIndex(int position) {
        FavoritesAddActivityInput favoritesAddActivityInput = this.activity.get();
        if (favoritesAddActivityInput != null) {
            favoritesAddActivityInput.displayWordByIndex(position);
        }
    }
}
