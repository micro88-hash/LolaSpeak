package com.lolaspeak.lolaspeak.modules.tips.activity;

import android.text.Spannable;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo;
import kotlin.Metadata;

/* compiled from: TipsActivityInput.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H&J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\"H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0010H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0005H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,H&J \u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0010H&J\b\u00101\u001a\u00020\u0003H&J\u0010\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0010H&J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bH&J\u0010\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0010H&J\u0018\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;H&J\b\u0010<\u001a\u00020\u0003H&J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0010H&J\u0010\u0010?\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0010H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010A\u001a\u00020\u0003H&J\b\u0010B\u001a\u00020\u0003H&J\u0010\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\b\u0010F\u001a\u00020\u0003H&J\b\u0010G\u001a\u00020\u0003H&JH\u0010H\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u00052\u0006\u0010J\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020M2\u0006\u00109\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0005H&J\b\u0010R\u001a\u00020\u0003H&J\b\u0010S\u001a\u00020\u0003H&¨\u0006TÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivityInput;", "", "displayTipsCount", "", "count", "", "displayVideo", "src", "", "displayProgress", "idx", "progress", "displayTitle", "title", "setSeekByTouchingScreenSides", "enabled", "", "play", "pause", "closeModule", "displayMicButtonState", "visibility", "displayRecognitionProgressState", "displaySubtitleText", "text", "displaySubtitleState", "displayTranslationText", "displayTranslationState", "displaySubtitleStyles", "color", "background", "favoritesButtonRes", "displayFavoritesButtonState", "displayRecognitionProgress", "", "displayRecognitionAnimation", "isHear", "displayRecognitionPhrases", "spannable", "Landroid/text/Spannable;", "seekVideoTo", "millis", "displayRateState", "playbackSpeed", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "displaySettingsMenu", "subtitles", "translations", "translationIsNeeded", "congratulate", "displayLoaderState", "showLoader", "textToSpeech", "word", "setTextToSpeechEnabled", "value", "displayIssueReportModal", "tipId", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "displayPermissionsRequest", "displaySettingsButton", "visible", "displayFavoritesButton", "setFinishedTipsCountResult", "showNextVideoModal", "hideNextVideoModal", "bindNextVideoModalData", "nextVideo", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "startNextVideoTimer", "stopNextVideoTimer", "displayFavoritesScreen", "phraseId", "phraseText", "phraseTranslation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displaySlowDownTooltip", "displayWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface TipsActivityInput {
    void bindNextVideoModalData(TipsNextVideo nextVideo);

    void closeModule();

    void congratulate();

    void displayFavoritesButton(boolean visible);

    void displayFavoritesButtonState(boolean enabled);

    void displayFavoritesScreen(int phraseId, String phraseText, String phraseTranslation, FavoritesWordsAddedSource wordsAddedSource, int tipId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void displayIssueReportModal(int tipId, IssueReportSource contentType);

    void displayLoaderState(boolean showLoader);

    void displayMicButtonState(int visibility);

    void displayPermissionsRequest();

    void displayProgress(int idx, int progress);

    void displayRateState(TipsPlaybackSpeed playbackSpeed);

    void displayRecognitionAnimation(boolean isHear);

    void displayRecognitionPhrases(Spannable spannable);

    void displayRecognitionProgress(float progress);

    void displayRecognitionProgressState(int visibility);

    void displaySettingsButton(boolean visible);

    void displaySettingsMenu(boolean subtitles, boolean translations, boolean translationIsNeeded);

    void displaySlowDownTooltip();

    void displaySubtitleState(int visibility);

    void displaySubtitleStyles(int color, int background, int favoritesButtonRes);

    void displaySubtitleText(String text);

    void displayTipsCount(int count);

    void displayTitle(String title);

    void displayTranslationState(int visibility);

    void displayTranslationText(String text);

    void displayVideo(String src);

    void displayWordsCollectionSelector();

    void hideNextVideoModal();

    void pause();

    void play();

    void seekVideoTo(int millis);

    void setFinishedTipsCountResult(int count);

    void setSeekByTouchingScreenSides(boolean enabled);

    void setTextToSpeechEnabled(boolean value);

    void showNextVideoModal();

    void startNextVideoTimer();

    void stopNextVideoTimer();

    void textToSpeech(String word);
}
