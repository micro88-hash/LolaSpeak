package com.lolaspeak.lolaspeak.modules.tips.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsRouter.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016JV\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016J\u0016\u0010\u001c\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/router/TipsRouter;", "Lcom/lolaspeak/lolaspeak/modules/tips/router/TipsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "closeModule", "", "openIssueReportModal", "tipId", "", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "openFavoritesScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "phraseId", "phraseText", "", "phraseTranslation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "openWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsRouter implements TipsRouterInput {
    private final WeakReference<TipsActivity> activity;

    public TipsRouter(WeakReference<TipsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
    public void closeModule() {
        TipsActivity tipsActivity = this.activity.get();
        if (tipsActivity != null) {
            tipsActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
    public void openIssueReportModal(int tipId, IssueReportSource contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        TipsActivity tipsActivity = this.activity.get();
        if (tipsActivity != null) {
            FeedbackFragment newInstance$default = FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, contentType, Integer.valueOf(tipId), null, null, null, null, null, null, 4046, null);
            newInstance$default.setOnDismissListener(tipsActivity);
            newInstance$default.show(tipsActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
    public void openFavoritesScreen(ActivityResultLauncher<Intent> launcher, int phraseId, String phraseText, String phraseTranslation, FavoritesWordsAddedSource wordsAddedSource, int tipId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranslation, "phraseTranslation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        TipsActivity tipsActivity = this.activity.get();
        if (tipsActivity != null) {
            Intent intent = new Intent(tipsActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_ID_EXTRA", phraseId);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, phraseTranslation);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource);
            intent.putExtra("TIP_ID_EXTRA", tipId);
            intent.putExtra("EPISODE_ID_EXTRA", episodeId);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        TipsActivity tipsActivity = this.activity.get();
        if (tipsActivity != null) {
            Intent intent = new Intent(tipsActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH);
            launcher.launch(intent);
        }
    }
}
