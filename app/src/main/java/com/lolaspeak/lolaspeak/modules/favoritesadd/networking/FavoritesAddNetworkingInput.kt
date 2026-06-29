package com.lolaspeak.lolaspeak.modules.favoritesadd.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: FavoritesAddNetworkingInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\nJ,\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/networking/FavoritesAddNetworkingInput;", "", "addWordToFavorites", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWordToCollection", "packId", "wordId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromFavorites", "deleteWordFromCollection", "sentenceToWords", "Lcom/lolaspeak/lolaspeak/networking/model/favorites/SentenceToWordsResponse;", "sentence", "", "phraseId", "englishLevel", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FavoritesAddNetworkingInput {
    Object addWordToCollection(int i, int i2, Continuation<? super OkResponse> continuation);

    Object addWordToFavorites(int i, Continuation<? super OkResponse> continuation);

    Object deleteWordFromCollection(int i, int i2, Continuation<? super OkResponse> continuation);

    Object deleteWordFromFavorites(int i, Continuation<? super OkResponse> continuation);

    Object sentenceToWords(String str, Integer num, String str2, Continuation<? super SentenceToWordsResponse> continuation);
}
