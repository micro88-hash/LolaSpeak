package com.lolaspeak.lolaspeak.modules.tips.presenter;

import android.app.Activity;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsPresenter.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\"\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001fH\u0016JH\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\fH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\nH\u0016J\u0010\u00100\u001a\u00020\n2\u0006\u0010\u0011\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u001fH\u0016J\u0016\u00104\u001a\u00020\n2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0016J\u0010\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\fH\u0016J\u0010\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020<H\u0016J \u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001fH\u0016J\b\u0010A\u001a\u00020\nH\u0016J\u0010\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020\u001fH\u0016J\u0010\u0010D\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u001fH\u0016J\u0010\u0010E\u001a\u00020\n2\u0006\u0010F\u001a\u00020\bH\u0016J\u0010\u0010G\u001a\u00020\n2\u0006\u0010H\u001a\u00020\u001fH\u0016J\u0018\u0010I\u001a\u00020\n2\u0006\u0010)\u001a\u00020\f2\u0006\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020\nH\u0016J\u0010\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u001fH\u0016J\u0010\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u001fH\u0016J\u0010\u0010P\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010Q\u001a\u00020\nH\u0016J\b\u0010R\u001a\u00020\nH\u0016J\u0010\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020UH\u0016J\b\u0010V\u001a\u00020\nH\u0016J\b\u0010W\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/presenter/TipsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/tips/presenter/TipsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "lastText", "", "presentTipsCount", "", "count", "", "presentVideo", "src", "presentProgress", "idx", "progress", "presentTitle", "title", "play", "pause", "closeModule", "presentState", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "hideSubtitles", "presentSubtitles", "segmentData", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "subtitlesEnabled", "", "translationsEnabled", "presentFavoritesButtonState", "enabled", "presentFavoritesScreen", "phraseId", "phraseText", "phraseTranslation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "tipId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "presentSlowDownTooltip", "presentWordsCollectionSelector", "presentRecognitionProgress", "", "presentRecognitionAnimation", "isHear", "presentRecognitionPhrases", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "seekVideoTo", "millis", "presentRateState", "playbackSpeed", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "presentSettingsMenu", "subtitles", "translations", "translationIsNeeded", "congratulate", "presentLoaderState", "showLoader", "setSeekByTouchingScreenSides", "presentTextToSpeech", "word", "presentTextToSpeechEnabled", "value", "presentIssueReportModal", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "presentPermissionsRequest", "presentSettingsButton", "visible", "presentFavoritesButton", "setFinishedTipsCountResult", "showNextVideoModal", "hideNextVideoModal", "bindNextVideoModalData", "nextVideo", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "startNextVideoTimer", "stopNextVideoTimer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsPresenter implements TipsPresenterInput {
    private final WeakReference<TipsActivityInput> activity;
    private String lastText;

    /* compiled from: TipsPresenter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PracticeState.values().length];
            try {
                iArr[PracticeState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PracticeState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PracticeState.WAITING_FOR_RECOGNITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PracticeState.RECOGNITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TipsPresenter(WeakReference<TipsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.lastText = "";
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentTipsCount(int count) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayTipsCount(count);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentVideo(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayVideo(src);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentProgress(int idx, int progress) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayProgress(idx, progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayTitle(title);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void play() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void pause() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.pause();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void closeModule() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.closeModule();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentState(PracticeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            TipsActivityInput tipsActivityInput = this.activity.get();
            if (tipsActivityInput != null) {
                tipsActivityInput.displayMicButtonState(8);
            }
            TipsActivityInput tipsActivityInput2 = this.activity.get();
            if (tipsActivityInput2 != null) {
                tipsActivityInput2.displayRecognitionProgressState(8);
                return;
            }
            return;
        }
        if (i == 2) {
            TipsActivityInput tipsActivityInput3 = this.activity.get();
            if (tipsActivityInput3 != null) {
                tipsActivityInput3.displayMicButtonState(8);
            }
            TipsActivityInput tipsActivityInput4 = this.activity.get();
            if (tipsActivityInput4 != null) {
                tipsActivityInput4.displayRecognitionProgressState(8);
                return;
            }
            return;
        }
        if (i == 3) {
            TipsActivityInput tipsActivityInput5 = this.activity.get();
            if (tipsActivityInput5 != null) {
                tipsActivityInput5.displayMicButtonState(0);
            }
            TipsActivityInput tipsActivityInput6 = this.activity.get();
            if (tipsActivityInput6 != null) {
                tipsActivityInput6.displayRecognitionProgressState(4);
                return;
            }
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        TipsActivityInput tipsActivityInput7 = this.activity.get();
        if (tipsActivityInput7 != null) {
            tipsActivityInput7.displayMicButtonState(8);
        }
        TipsActivityInput tipsActivityInput8 = this.activity.get();
        if (tipsActivityInput8 != null) {
            tipsActivityInput8.displayRecognitionProgressState(0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void hideSubtitles() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displaySubtitleState(8);
        }
        TipsActivityInput tipsActivityInput2 = this.activity.get();
        if (tipsActivityInput2 != null) {
            tipsActivityInput2.displayTranslationState(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentSubtitles(SegmentData segmentData, boolean subtitlesEnabled, boolean translationsEnabled) {
        int i = 8;
        if (segmentData == null) {
            TipsActivityInput tipsActivityInput = this.activity.get();
            if (tipsActivityInput != null) {
                tipsActivityInput.displaySubtitleState(8);
            }
            TipsActivityInput tipsActivityInput2 = this.activity.get();
            if (tipsActivityInput2 != null) {
                tipsActivityInput2.displayTranslationState(8);
                return;
            }
            return;
        }
        int i2 = (segmentData.getSubtitlesSource().length() != 0 && (subtitlesEnabled || segmentData.getRecognition())) ? 0 : 8;
        if (segmentData.getSubtitlesTarget().length() != 0 && translationsEnabled) {
            i = 0;
        }
        TipsActivityInput tipsActivityInput3 = this.activity.get();
        if (tipsActivityInput3 != null) {
            tipsActivityInput3.displaySubtitleText(segmentData.getSubtitlesSource());
        }
        TipsActivityInput tipsActivityInput4 = this.activity.get();
        if (tipsActivityInput4 != null) {
            tipsActivityInput4.displaySubtitleState(i2);
        }
        TipsActivityInput tipsActivityInput5 = this.activity.get();
        if (tipsActivityInput5 != null) {
            tipsActivityInput5.displayTranslationText(segmentData.getSubtitlesTarget());
        }
        TipsActivityInput tipsActivityInput6 = this.activity.get();
        if (tipsActivityInput6 != null) {
            tipsActivityInput6.displayTranslationState(i);
        }
        presentFavoritesButtonState(true);
        if (segmentData.getRecognition()) {
            TipsActivityInput tipsActivityInput7 = this.activity.get();
            if (tipsActivityInput7 != null) {
                tipsActivityInput7.displaySubtitleStyles(Color.parseColor("#121212"), R.drawable.subtitles_background_white, R.drawable.ic_favorites_add_practice_black_24);
            }
        } else {
            TipsActivityInput tipsActivityInput8 = this.activity.get();
            if (tipsActivityInput8 != null) {
                tipsActivityInput8.displaySubtitleStyles(-1, R.drawable.subtitles_background_black, R.drawable.ic_favorites_add_practice_white_24);
            }
        }
        this.lastText = segmentData.getSubtitlesSource();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentFavoritesButtonState(boolean enabled) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayFavoritesButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentFavoritesScreen(int phraseId, String phraseText, String phraseTranslation, FavoritesWordsAddedSource wordsAddedSource, int tipId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranslation, "phraseTranslation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayFavoritesScreen(phraseId, phraseText, phraseTranslation, wordsAddedSource, tipId, episodeId, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentSlowDownTooltip() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displaySlowDownTooltip();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentWordsCollectionSelector() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentRecognitionProgress(float progress) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayRecognitionProgress(progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentRecognitionAnimation(boolean isHear) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayRecognitionAnimation(isHear);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentRecognitionPhrases(List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(indices, "indices");
        Object obj = this.activity.get();
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null || this.lastText.length() == 0) {
            return;
        }
        SpannableString spannableString = new SpannableString(this.lastText);
        for (WordIndex wordIndex : indices) {
            if (wordIndex.getEnd() > this.lastText.length()) {
                return;
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(activity, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33);
            }
        }
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayRecognitionPhrases(spannableString);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void seekVideoTo(int millis) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.seekVideoTo(millis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentRateState(TipsPlaybackSpeed playbackSpeed) {
        Intrinsics.checkNotNullParameter(playbackSpeed, "playbackSpeed");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayRateState(playbackSpeed);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentSettingsMenu(boolean subtitles, boolean translations, boolean translationIsNeeded) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displaySettingsMenu(subtitles, translations, translationIsNeeded);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void congratulate() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.congratulate();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentLoaderState(boolean showLoader) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayLoaderState(showLoader);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void setSeekByTouchingScreenSides(boolean enabled) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.setSeekByTouchingScreenSides(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentTextToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.textToSpeech(word);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentTextToSpeechEnabled(boolean value) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.setTextToSpeechEnabled(value);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentIssueReportModal(int tipId, IssueReportSource contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayIssueReportModal(tipId, contentType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentPermissionsRequest() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayPermissionsRequest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentSettingsButton(boolean visible) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displaySettingsButton(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void presentFavoritesButton(boolean visible) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.displayFavoritesButton(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void setFinishedTipsCountResult(int count) {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.setFinishedTipsCountResult(count);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void showNextVideoModal() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.showNextVideoModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void hideNextVideoModal() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.hideNextVideoModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void bindNextVideoModalData(TipsNextVideo nextVideo) {
        Intrinsics.checkNotNullParameter(nextVideo, "nextVideo");
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.bindNextVideoModalData(nextVideo);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void startNextVideoTimer() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.startNextVideoTimer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.presenter.TipsPresenterInput
    public void stopNextVideoTimer() {
        TipsActivityInput tipsActivityInput = this.activity.get();
        if (tipsActivityInput != null) {
            tipsActivityInput.stopNextVideoTimer();
        }
    }
}
