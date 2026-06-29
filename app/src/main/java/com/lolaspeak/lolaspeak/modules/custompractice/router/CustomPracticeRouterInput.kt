package com.lolaspeak.lolaspeak.modules.custompractice.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CustomPracticeRouterInput.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J&\u0010\t\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u001e\u0010\u000e\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000bH&J\u001e\u0010\u0010\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000bH&J\u001e\u0010\u0011\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0012\u001a\u00020\u000bH&J$\u0010\u0013\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015H&J\u001e\u0010\u0016\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000bH&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/router/CustomPracticeRouterInput;", "", "close", "", "openPaywall", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openWinbackOffer", "openChatPractice", "chatId", "", "chatDifficulty", "", "openGrammarExercise", "aiContentId", "openGrammarSpeaking", "openPhrasePack", "packId", "openWordsPractice", "selectedWords", "", "openWordsToLearn", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CustomPracticeRouterInput {
    void close();

    void openChatPractice(ActivityResultLauncher<Intent> launcher, int chatId, String chatDifficulty);

    void openGrammarExercise(ActivityResultLauncher<Intent> launcher, int aiContentId);

    void openGrammarSpeaking(ActivityResultLauncher<Intent> launcher, int aiContentId);

    void openPaywall(ActivityResultLauncher<Intent> launcher);

    void openPhrasePack(ActivityResultLauncher<Intent> launcher, int packId);

    void openWinbackOffer(ActivityResultLauncher<Intent> launcher);

    void openWordsPractice(ActivityResultLauncher<Intent> launcher, List<Integer> selectedWords);

    void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int aiContentId);
}
