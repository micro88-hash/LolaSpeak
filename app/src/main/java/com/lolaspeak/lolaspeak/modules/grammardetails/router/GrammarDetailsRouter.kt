package com.lolaspeak.lolaspeak.modules.grammardetails.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsRouter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/router/GrammarDetailsRouter;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/router/GrammarDetailsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/activity/GrammarDetailsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openWordsCollectionSelector", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsRouter implements GrammarDetailsRouterInput {
    private final WeakReference<GrammarDetailsActivity> activity;

    public GrammarDetailsRouter(WeakReference<GrammarDetailsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouterInput
    public void close() {
        GrammarDetailsActivity grammarDetailsActivity = this.activity.get();
        if (grammarDetailsActivity != null) {
            grammarDetailsActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        GrammarDetailsActivity grammarDetailsActivity = this.activity.get();
        if (grammarDetailsActivity != null) {
            Intent intent = new Intent(grammarDetailsActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR_DETAILS);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouterInput
    public void openFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarDetailsActivity grammarDetailsActivity = this.activity.get();
        if (grammarDetailsActivity != null) {
            Intent intent = new Intent(grammarDetailsActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.BUDDY);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            grammarDetailsActivity.startActivity(intent);
        }
    }
}
