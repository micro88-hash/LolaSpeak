package com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter;

import kotlin.Metadata;

/* compiled from: WordsCollectionDataPresenterInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0006H&J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/presenter/WordsCollectionDataPresenterInput;", "", "close", "", "presentSaveButtonLoadingState", "loading", "", "presentSaveButtonEnabledState", "enabled", "presentCollectionEmoji", "emoji", "", "presentCollectionTitle", "title", "presentEmojiPicker", "presentEditMode", "editMode", "presentActivityResult", "packId", "", "packTitle", "packEmoji", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsCollectionDataPresenterInput {
    void close();

    void presentActivityResult(int packId, String packTitle, String packEmoji);

    void presentCollectionEmoji(String emoji);

    void presentCollectionTitle(String title);

    void presentEditMode(boolean editMode);

    void presentEmojiPicker();

    void presentSaveButtonEnabledState(boolean enabled);

    void presentSaveButtonLoadingState(boolean loading);
}
