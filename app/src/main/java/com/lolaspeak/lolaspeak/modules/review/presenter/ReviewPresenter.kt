package com.lolaspeak.lolaspeak.modules.review.presenter;

import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewPresenter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J(\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\r2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\nH\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/presenter/ReviewPresenter;", "Lcom/lolaspeak/lolaspeak/modules/review/presenter/ReviewPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentLoadingProgress", "", "progress", "", "presentVideo", "src", "", "isNative", "", "presentProgress", "play", "pause", "seekTo", "millis", "close", "presentSettingMenu", "active", "translation", "parentPhrases", "translationIsNeeded", "presentSubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "presentRecognitionPhrase", "text", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "presentIssueReportModal", "episodeId", "getProgressDescription", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReviewPresenter implements ReviewPresenterInput {
    private final WeakReference<ReviewActivityInput> activity;

    public ReviewPresenter(WeakReference<ReviewActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentLoadingProgress(int progress) {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            int i = progress / 1000;
            reviewActivityInput.displayLoadingProgress(progress, i + "%", getProgressDescription(i));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentVideo(String src, boolean isNative) {
        Intrinsics.checkNotNullParameter(src, "src");
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.displayVideo(Uri.parse(src), isNative);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentProgress(int progress) {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.displayProgress(progress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void play() {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void pause() {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.pause();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void seekTo(int millis) {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.seekTo(millis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void close() {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentSettingMenu(boolean active, boolean translation, boolean parentPhrases, boolean translationIsNeeded) {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.displaySettingMenu(active, translation, parentPhrases, translationIsNeeded);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentSubtitles(SubtitlesService.Subtitles subtitles) {
        ReviewActivityInput reviewActivityInput;
        if (subtitles == null || (reviewActivityInput = this.activity.get()) == null) {
            return;
        }
        reviewActivityInput.displaySubtitles(subtitles);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentRecognitionPhrase(String text, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(indices, "indices");
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput == 0) {
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        for (WordIndex wordIndex : indices) {
            if (wordIndex.getEnd() > text.length()) {
                return;
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor((Activity) reviewActivityInput, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33);
            }
        }
        reviewActivityInput.displayRecognitionPhrase(spannableString);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenterInput
    public void presentIssueReportModal(int episodeId) {
        ReviewActivityInput reviewActivityInput = this.activity.get();
        if (reviewActivityInput != null) {
            reviewActivityInput.displayIssueReportModal(episodeId);
        }
    }

    private final String getProgressDescription(int progress) {
        int i;
        Object obj = (ReviewActivityInput) this.activity.get();
        if (obj == null) {
            return "";
        }
        Resources resources = ((Activity) obj).getResources();
        if (progress < 25) {
            i = R.string.screen_practice_review_processing_label_0;
        } else if (progress < 50) {
            i = R.string.screen_practice_review_processing_label_25;
        } else if (progress < 75) {
            i = R.string.screen_practice_review_processing_label_50;
        } else if (progress < 100) {
            i = R.string.screen_practice_review_processing_label_75;
        } else {
            i = R.string.screen_practice_review_processing_label_100;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
