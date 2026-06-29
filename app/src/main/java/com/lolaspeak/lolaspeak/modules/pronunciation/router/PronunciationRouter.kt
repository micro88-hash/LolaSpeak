package com.lolaspeak.lolaspeak.modules.pronunciation.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationRouter.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016JN\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017H\u0016JH\u0010\u0018\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000bH\u0016J\u0016\u0010!\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/router/PronunciationRouter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/router/PronunciationRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openIssueReportModal", "phraseId", "", "openPronunciationDetails", "phraseText", "", "phraseTranscription", "pronunciationResults", "", "", "sensitivity", "transcriptionElements", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Lkotlin/collections/ArrayList;", "openFavoritesAdd", "translation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "packId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "openWordsCollectionSelector", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationRouter implements PronunciationRouterInput {
    private final WeakReference<PronunciationActivity> activity;

    public PronunciationRouter(WeakReference<PronunciationActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
    public void close() {
        PronunciationActivity pronunciationActivity = this.activity.get();
        if (pronunciationActivity != null) {
            pronunciationActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
    public void openIssueReportModal(int phraseId) {
        PronunciationActivity pronunciationActivity = this.activity.get();
        if (pronunciationActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.PHRASES, Integer.valueOf(phraseId), null, null, null, null, null, null, 4046, null).show(pronunciationActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
    public void openPronunciationDetails(String phraseText, int phraseId, String phraseTranscription, List<Float> pronunciationResults, int sensitivity, ArrayList<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranscription, "phraseTranscription");
        Intrinsics.checkNotNullParameter(pronunciationResults, "pronunciationResults");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        PronunciationActivity pronunciationActivity = this.activity.get();
        if (pronunciationActivity != null) {
            Intent intent = new Intent(pronunciationActivity, (Class<?>) PronunciationDetailsActivity.class);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra("PHRASE_ID_EXTRA", phraseId);
            intent.putExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA, phraseTranscription);
            intent.putExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA, CollectionsKt.toFloatArray(pronunciationResults));
            intent.putExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, sensitivity);
            intent.putParcelableArrayListExtra(PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA, transcriptionElements);
            pronunciationActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
    public void openFavoritesAdd(int phraseId, String phraseText, String translation, FavoritesWordsAddedSource wordsAddedSource, int packId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        PronunciationActivity pronunciationActivity = this.activity.get();
        if (pronunciationActivity != null) {
            Intent intent = new Intent(pronunciationActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_ID_EXTRA", phraseId);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, translation);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, wordsAddedSource);
            intent.putExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, packId);
            intent.putExtra("EPISODE_ID_EXTRA", episodeId);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            pronunciationActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        PronunciationActivity pronunciationActivity = this.activity.get();
        if (pronunciationActivity != null) {
            Intent intent = new Intent(pronunciationActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PRONUNCIATION);
            launcher.launch(intent);
        }
    }
}
