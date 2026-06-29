package com.lolaspeak.lolaspeak.modules.wordscollectionlist.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionListRouter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J@\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/router/WordsCollectionListRouter;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/router/WordsCollectionListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/activity/WordsCollectionListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openWordsCollectionAdd", "openWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionListRouter implements WordsCollectionListRouterInput {
    private final WeakReference<WordsCollectionListActivity> activity;

    public WordsCollectionListRouter(WeakReference<WordsCollectionListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput
    public void close() {
        WordsCollectionListActivity wordsCollectionListActivity = this.activity.get();
        if (wordsCollectionListActivity != null) {
            wordsCollectionListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput
    public void openWordsCollectionAdd() {
        WordsCollectionListActivity wordsCollectionListActivity = this.activity.get();
        if (wordsCollectionListActivity != null) {
            wordsCollectionListActivity.startActivity(new Intent(wordsCollectionListActivity, (Class<?>) WordsCollectionDataActivity.class));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput
    public void openWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsCollectionListActivity wordsCollectionListActivity = this.activity.get();
        if (wordsCollectionListActivity != null) {
            Intent intent = new Intent(wordsCollectionListActivity, (Class<?>) WordsListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS_COLLECTIONS);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("PACK_TITLE_EXTRA", packTitle);
            intent.putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover);
            intent.putExtra("PACK_EMOJI_EXTRA", packEmoji);
            intent.putExtra("DIFFICULTY_EXTRA", difficulty);
            intent.putExtra("WORDS_COUNT_EXTRA", wordsCount);
            wordsCollectionListActivity.startActivity(intent);
        }
    }
}
