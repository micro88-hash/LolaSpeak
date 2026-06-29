package com.lolaspeak.lolaspeak.modules.wordslist.networking;

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: WordsListNetworkingInput.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0019¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;", "", "getInProgressWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsInProgressPackResponse;", "sortKind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "(Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsCompletedPackResponse;", "getBuiltInWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackResponse;", "packId", "", "(ILcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavoriteWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackResponse;", "getUserWordsPack", "sendUnspeakableItemFeedback", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromFavorites", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "wordId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromCollection", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCollection", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsListNetworkingInput {
    Object deleteCollection(int i, Continuation<? super OkResponse> continuation);

    Object deleteWordFromCollection(int i, int i2, Continuation<? super OkResponse> continuation);

    Object deleteWordFromFavorites(int i, Continuation<? super OkResponse> continuation);

    Object getBuiltInWordsPack(int i, SortKind sortKind, Continuation<? super WordsBuiltInPackResponse> continuation);

    Object getCompletedWords(SortKind sortKind, Continuation<? super WordsCompletedPackResponse> continuation);

    Object getFavoriteWordsPack(SortKind sortKind, Continuation<? super WordsUserPackResponse> continuation);

    Object getInProgressWords(SortKind sortKind, Continuation<? super WordsInProgressPackResponse> continuation);

    Object getUserWordsPack(int i, SortKind sortKind, Continuation<? super WordsUserPackResponse> continuation);

    Object sendUnspeakableItemFeedback(UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData, Continuation<? super Unit> continuation);
}
