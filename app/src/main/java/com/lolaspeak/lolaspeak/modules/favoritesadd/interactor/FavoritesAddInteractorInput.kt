package com.lolaspeak.lolaspeak.modules.favoritesadd.interactor;

import kotlin.Metadata;

/* compiled from: FavoritesAddInteractorInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractorInput;", "", "initialize", "", "close", "requestPlay", "requestStop", "requestSpeechFinished", "requestAdd", "requestRemove", "setCurrentWordIndex", "index", "", "setCurrentWordByTextClick", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FavoritesAddInteractorInput {
    void close();

    void initialize();

    void requestAdd();

    void requestPlay();

    void requestRemove();

    void requestSpeechFinished();

    void requestStop();

    void setCurrentWordByTextClick(int index);

    void setCurrentWordIndex(int index);
}
