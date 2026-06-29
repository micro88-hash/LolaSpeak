package com.lolaspeak.lolaspeak.modules.wordslist.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity;
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity;
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordInReviewHint;
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordsUserPackMenuModal;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListRouter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016JD\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J.\u0010\u001e\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/router/WordsListRouter;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/router/WordsListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/activity/WordsListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openSortModal", "sortOptions", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "openWordsPractice", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "selectedWords", "", "packId", "difficulty", "", "wordsCount", "openFiveStarRateModal", "openFirstWordsFeedbackModal", "openDailyWordsWidgetModal", "openWordInReviewHint", "openWordsUserPackMenuModal", "openRenameCollection", "packTitle", "packEmoji", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListRouter implements WordsListRouterInput {
    private final WeakReference<WordsListActivity> activity;

    public WordsListRouter(WeakReference<WordsListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void close() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            wordsListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openSortModal(List<SortKindItem> sortOptions) {
        Intrinsics.checkNotNullParameter(sortOptions, "sortOptions");
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            SortKindSelectorFragment.INSTANCE.newInstance(sortOptions).show(wordsListActivity.getSupportFragmentManager(), SortKindSelectorFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openWordsPractice(ActivityResultLauncher<Intent> launcher, WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, int packId, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            Intent intent = new Intent(wordsListActivity, (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(selectedWords));
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("DIFFICULTY_EXTRA", difficulty);
            intent.putExtra("WORDS_COUNT_EXTRA", wordsCount);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openFiveStarRateModal() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            FiveStarRateModal.INSTANCE.newInstance(true, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(wordsListActivity.getSupportFragmentManager(), FiveStarRateModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openFirstWordsFeedbackModal(int packId) {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_WORDS, null, null, null, null, Integer.valueOf(packId), null, null, null, null, null, null, 4062, null).show(wordsListActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openDailyWordsWidgetModal() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(wordsListActivity.getSupportFragmentManager(), DailyWordsWidgetModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openWordInReviewHint() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            WordInReviewHint.INSTANCE.newInstance().show(wordsListActivity.getSupportFragmentManager(), WordInReviewHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openWordsUserPackMenuModal() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            WordsUserPackMenuModal.INSTANCE.newInstance().show(wordsListActivity.getSupportFragmentManager(), WordsUserPackMenuModal.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openRenameCollection(ActivityResultLauncher<Intent> launcher, int packId, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            Intent intent = new Intent(wordsListActivity, (Class<?>) WordsCollectionDataActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("PACK_TITLE_EXTRA", packTitle);
            intent.putExtra("PACK_EMOJI_EXTRA", packEmoji);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openPaywall() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            Intent intent = new Intent(wordsListActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            wordsListActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
    public void openWinbackOffer() {
        WordsListActivity wordsListActivity = this.activity.get();
        if (wordsListActivity != null) {
            Intent intent = new Intent(wordsListActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
            wordsListActivity.startActivity(intent);
        }
    }
}
