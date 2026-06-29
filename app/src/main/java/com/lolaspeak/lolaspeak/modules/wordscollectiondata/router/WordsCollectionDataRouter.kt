package com.lolaspeak.lolaspeak.modules.wordscollectiondata.router;

import com.lolaspeak.lolaspeak.components.EmojiPickerModal;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionDataRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/router/WordsCollectionDataRouter;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/router/WordsCollectionDataRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/activity/WordsCollectionDataActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openEmojiPicker", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataRouter implements WordsCollectionDataRouterInput {
    private final WeakReference<WordsCollectionDataActivity> activity;

    public WordsCollectionDataRouter(WeakReference<WordsCollectionDataActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouterInput
    public void close() {
        WordsCollectionDataActivity wordsCollectionDataActivity = this.activity.get();
        if (wordsCollectionDataActivity != null) {
            wordsCollectionDataActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouterInput
    public void openEmojiPicker() {
        WordsCollectionDataActivity wordsCollectionDataActivity = this.activity.get();
        if (wordsCollectionDataActivity != null) {
            EmojiPickerModal.INSTANCE.newInstance().show(wordsCollectionDataActivity.getSupportFragmentManager(), EmojiPickerModal.TAG);
        }
    }
}
