package com.lolaspeak.lolaspeak.modules.tips.presenter;

import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;

/* compiled from: TipsPresenterInput.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&J\"\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0019H&J\u0016\u0010\u001f\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J \u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H&J\b\u0010,\u001a\u00020\u0003H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0019H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0019H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\bH&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0019H&J\u0018\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u000208H&J\b\u00109\u001a\u00020\u0003H&J\u0010\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0019H&J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u0019H&J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&J\u0010\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020BH&J\b\u0010C\u001a\u00020\u0003H&J\b\u0010D\u001a\u00020\u0003H&J\u0010\u0010E\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0019H&JH\u0010F\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020K2\u0006\u00106\u001a\u00020\u00052\u0006\u0010L\u001a\u00020\u00052\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0005H&J\b\u0010P\u001a\u00020\u0003H&J\b\u0010Q\u001a\u00020\u0003H&¨\u0006RÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/presenter/TipsPresenterInput;", "", "presentTipsCount", "", "count", "", "presentVideo", "src", "", "presentProgress", "idx", "progress", "presentTitle", "title", "play", "pause", "closeModule", "presentState", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "hideSubtitles", "presentSubtitles", "segment", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "subtitlesEnabled", "", "translationsEnabled", "presentRecognitionProgress", "", "presentRecognitionAnimation", "isHear", "presentRecognitionPhrases", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "seekVideoTo", "millis", "presentRateState", "playbackSpeed", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "presentSettingsMenu", "subtitles", "translations", "translationIsNeeded", "congratulate", "presentLoaderState", "showLoader", "setSeekByTouchingScreenSides", "enabled", "presentTextToSpeech", "word", "presentTextToSpeechEnabled", "value", "presentIssueReportModal", "tipId", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "presentPermissionsRequest", "presentSettingsButton", "visible", "presentFavoritesButton", "setFinishedTipsCountResult", "showNextVideoModal", "hideNextVideoModal", "bindNextVideoModalData", "nextVideo", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "startNextVideoTimer", "stopNextVideoTimer", "presentFavoritesButtonState", "presentFavoritesScreen", "phraseId", "phraseText", "phraseTranslation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentSlowDownTooltip", "presentWordsCollectionSelector", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface TipsPresenterInput {
    void bindNextVideoModalData(TipsNextVideo nextVideo);

    void closeModule();

    void congratulate();

    void hideNextVideoModal();

    void hideSubtitles();

    void pause();

    void play();

    void presentFavoritesButton(boolean visible);

    void presentFavoritesButtonState(boolean enabled);

    void presentFavoritesScreen(int phraseId, String phraseText, String phraseTranslation, FavoritesWordsAddedSource wordsAddedSource, int tipId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId);

    void presentIssueReportModal(int tipId, IssueReportSource contentType);

    void presentLoaderState(boolean showLoader);

    void presentPermissionsRequest();

    void presentProgress(int idx, int progress);

    void presentRateState(TipsPlaybackSpeed playbackSpeed);

    void presentRecognitionAnimation(boolean isHear);

    void presentRecognitionPhrases(List<WordIndex> indices);

    void presentRecognitionProgress(float progress);

    void presentSettingsButton(boolean visible);

    void presentSettingsMenu(boolean subtitles, boolean translations, boolean translationIsNeeded);

    void presentSlowDownTooltip();

    void presentState(PracticeState state);

    void presentSubtitles(SegmentData segment, boolean subtitlesEnabled, boolean translationsEnabled);

    void presentTextToSpeech(String word);

    void presentTextToSpeechEnabled(boolean value);

    void presentTipsCount(int count);

    void presentTitle(String title);

    void presentVideo(String src);

    void presentWordsCollectionSelector();

    void seekVideoTo(int millis);

    void setFinishedTipsCountResult(int count);

    void setSeekByTouchingScreenSides(boolean enabled);

    void showNextVideoModal();

    void startNextVideoTimer();

    void stopNextVideoTimer();
}
