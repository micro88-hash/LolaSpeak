package com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor;

import kotlin.Metadata;

/* compiled from: WordsCollectionDataInteractorInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/interactor/WordsCollectionDataInteractorInput;", "", "initialize", "", "requestClose", "requestWordsUserPackCreateOrUpdate", "title", "", "emoji", "collectionTitleChanged", "emojiSelected", "requestEmojiPicker", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsCollectionDataInteractorInput {
    void collectionTitleChanged(String title);

    void emojiSelected(String emoji);

    void initialize();

    void requestClose();

    void requestEmojiPicker();

    void requestWordsUserPackCreateOrUpdate(String title, String emoji);
}
