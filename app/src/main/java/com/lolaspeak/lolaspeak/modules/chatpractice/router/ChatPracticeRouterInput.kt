package com.lolaspeak.lolaspeak.modules.chatpractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ChatPracticeRouterInput.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J=\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH&¢\u0006\u0002\u0010\u000eJN\u0010\u000f\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\rH&J6\u0010\u0018\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH&J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\rH&J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\rH&JH\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\tH&J4\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/H&J\u0016\u00102\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0016\u00103\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u00064À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/router/ChatPracticeRouterInput;", "", "close", "", "openReadingChatRewardScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "quality", "", "chatId", "challengeId", "showGuidedSpeakingButton", "", "(Landroidx/activity/result/ActivityResultLauncher;IILjava/lang/Integer;Z)V", "openFreeSpeakingRewardScreen", "score", "totalTasks", "completedTasks", "wordsSpoken", "nativeness", "level", "", "available", "openGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "openIssueReportModal", "chatDifficulty", "isFreeSpeaking", "openWatchVideo", "watchVideoId", "showFavorites", "openFavoritesScreen", "phraseId", "phraseText", "translation", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "openGrammarSuggestions", "recognizedText", "correctedText", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "openWordsCollectionSelector", "openLanguagesScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChatPracticeRouterInput {
    void close();

    void openFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void openFreeSpeakingRewardScreen(ActivityResultLauncher<Intent> launcher, int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available);

    void openGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices);

    void openGuidedSpeakingRewardScreen(ActivityResultLauncher<Intent> launcher, int score, int phrasesCount, int correctMeaning, int correctGrammar);

    void openIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking);

    void openLanguagesScreen(ActivityResultLauncher<Intent> launcher);

    void openReadingChatRewardScreen(ActivityResultLauncher<Intent> launcher, int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton);

    void openWatchVideo(int watchVideoId, boolean showFavorites);

    void openWordsCollectionSelector(ActivityResultLauncher<Intent> launcher);
}
