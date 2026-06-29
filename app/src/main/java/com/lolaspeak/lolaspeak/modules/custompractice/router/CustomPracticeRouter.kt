package com.lolaspeak.lolaspeak.modules.custompractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPracticeRouter.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0016\u0010\r\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J&\u0010\u000e\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010\u0013\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\u001e\u0010\u0015\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\u001e\u0010\u0016\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J$\u0010\u0018\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH\u0016J\u001e\u0010\u001b\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/router/CustomPracticeRouter;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/router/CustomPracticeRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openPaywall", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openWinbackOffer", "openChatPractice", "chatId", "", "chatDifficulty", "", "openGrammarExercise", "aiContentId", "openGrammarSpeaking", "openPhrasePack", "packId", "openWordsPractice", "selectedWords", "", "openWordsToLearn", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticeRouter implements CustomPracticeRouterInput {
    private final WeakReference<CustomPracticeActivity> activity;

    public CustomPracticeRouter(WeakReference<CustomPracticeActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void close() {
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            customPracticeActivity.finishAfterTransition();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openPaywall(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openWinbackOffer(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openChatPractice(ActivityResultLauncher<Intent> launcher, int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) ChatPracticeActivity.class);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty);
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true);
            intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, true);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openGrammarExercise(ActivityResultLauncher<Intent> launcher, int aiContentId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openGrammarSpeaking(ActivityResultLauncher<Intent> launcher, int aiContentId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) GrammarSpeakingActivity.class);
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId);
            intent.putExtra("IS_AI_CONTENT_EXTRA", true);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openPhrasePack(ActivityResultLauncher<Intent> launcher, int packId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) PronunciationActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("IS_AI_CONTENT_EXTRA", true);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openWordsPractice(ActivityResultLauncher<Intent> launcher, List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(selectedWords));
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
    public void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int aiContentId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        CustomPracticeActivity customPracticeActivity = this.activity.get();
        if (customPracticeActivity != null) {
            Intent intent = new Intent(customPracticeActivity, (Class<?>) WordsToLearnActivity.class);
            intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId);
            launcher.launch(intent);
        }
    }
}
