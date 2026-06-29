package com.lolaspeak.lolaspeak.modules.chatpractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity;
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPracticeRouter.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J=\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u0013JN\u0010\u0014\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J6\u0010\u001d\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000eH\u0016J \u0010!\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0018\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u0012H\u0016JH\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000eH\u0016J4\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u000205042\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0016J\u0016\u00107\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0016\u00108\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/router/ChatPracticeRouter;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/router/ChatPracticeRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openReadingChatRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "quality", "", "chatId", "challengeId", "showGuidedSpeakingButton", "", "(Landroidx/activity/result/ActivityResultLauncher;IILjava/lang/Integer;Z)V", "openFreeSpeakingRewardScreen", "score", "totalTasks", "completedTasks", "wordsSpoken", "nativeness", "level", "", "available", "openGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "openIssueReportModal", "chatDifficulty", "isFreeSpeaking", "openWatchVideo", "watchVideoId", "showFavorites", "openFavoritesScreen", "phraseId", "phraseText", "translation", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "openGrammarSuggestions", "recognizedText", "correctedText", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "openWordsCollectionSelector", "openLanguagesScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPracticeRouter implements ChatPracticeRouterInput {
    private final WeakReference<ChatPracticeActivity> activity;

    public ChatPracticeRouter(WeakReference<ChatPracticeActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void close() {
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            chatPracticeActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openReadingChatRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) ReadingChatRewardActivity.class);
            intent.putExtra("QUALITY_EXTRA", quality);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra("CHALLENGE_ID_EXTRA", showGuidedSpeakingButton);
            if (challengeId != null) {
                intent.putExtra("CHALLENGE_ID_EXTRA", challengeId.intValue());
            }
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openFreeSpeakingRewardScreen(ActivityResultLauncher<Intent> launcher, int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(level, "level");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) FreeSpeakingRewardActivity.class);
            intent.putExtra("SCORE_EXTRA", score);
            intent.putExtra(FreeSpeakingRewardActivity.TOTAL_TASKS_EXTRA, totalTasks);
            intent.putExtra(FreeSpeakingRewardActivity.COMPLETED_TASKS_EXTRA, completedTasks);
            intent.putExtra(FreeSpeakingRewardActivity.WORDS_SPOKEN_EXTRA, wordsSpoken);
            intent.putExtra(FreeSpeakingRewardActivity.NATIVENESS_EXTRA, nativeness);
            intent.putExtra(FreeSpeakingRewardActivity.LEVEL_EXTRA, level);
            intent.putExtra(FreeSpeakingRewardActivity.AVAILABLE_EXTRA, available);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openGuidedSpeakingRewardScreen(ActivityResultLauncher<Intent> launcher, int score, int phrasesCount, int correctMeaning, int correctGrammar) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) GuidedSpeakingRewardActivity.class);
            intent.putExtra("SCORE_EXTRA", score);
            intent.putExtra(GuidedSpeakingRewardActivity.PHRASES_COUNT_EXTRA, phrasesCount);
            intent.putExtra(GuidedSpeakingRewardActivity.CORRECT_MEANING_EXTRA, correctMeaning);
            intent.putExtra(GuidedSpeakingRewardActivity.CORRECT_GRAMMAR_EXTRA, correctGrammar);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, isFreeSpeaking ? IssueReportSource.FREE_SPEAKING : IssueReportSource.CHATS, Integer.valueOf(chatId), chatDifficulty, null, null, null, null, null, 3982, null).show(chatPracticeActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openWatchVideo(int watchVideoId, boolean showFavorites) {
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) TipsActivity.class);
            intent.putExtra("TIP_ID_EXTRA", watchVideoId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO);
            intent.putExtra(TipsActivity.SHOW_FAVORITES_EXTRA, showFavorites);
            chatPracticeActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) FavoritesAddActivity.class);
            intent.putExtra("PHRASE_ID_EXTRA", phraseId);
            intent.putExtra("PHRASE_TEXT_EXTRA", phraseText);
            intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, translation);
            intent.putExtra(FavoritesAddActivity.ENGLISH_LEVEL_EXTRA, chatDifficulty);
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.CHAT);
            intent.putExtra(FavoritesAddActivity.TOPIC_ID_EXTRA, topicId);
            intent.putExtra(FavoritesAddActivity.SPEAKER_NAME_EXTRA, speakerName);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
            intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId);
            chatPracticeActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) GrammarDetailsActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, recognizedText);
            intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, correctedText);
            intent.putParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA, new ArrayList<>(mistakeIndices));
            intent.putParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA, new ArrayList<>(improvedIndices));
            chatPracticeActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) WordsCollectionListActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
    public void openLanguagesScreen(ActivityResultLauncher<Intent> launcher) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        ChatPracticeActivity chatPracticeActivity = this.activity.get();
        if (chatPracticeActivity != null) {
            Intent intent = new Intent(chatPracticeActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE);
            intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true);
            launcher.launch(intent);
        }
    }
}
