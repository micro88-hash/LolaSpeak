package com.lolaspeak.lolaspeak.modules.reward.presenter;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.StringRandomizer;
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput;
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: RewardPresenter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J0\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0018\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\nH\u0016J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\nH\u0016J\b\u0010(\u001a\u00020\bH\u0016J\b\u0010)\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/presenter/RewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/reward/presenter/RewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentTitle", "", "quality", "", "isOscarMode", "", "presentDescription", "episodesCount", "finishedEpisodesCount", "animationPositionX", "", "animationPositionY", "presentModuleAsPracticeReward", "presentOscarProgress", "presentQuality", "presentPronunciationScore", "score", "closeActivity", "presentTryAgain", "presentCongratulationVideo", "presentSmoothnessIntonationScreen", "smoothness", "intonation", "presentPronunciationScoreScreen", "presentPlayExampleAudio", "audio", "Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "presentStopExampleAudio", "presentUpdatedPronunciationScoreScreen", "presentNewPronunciationScore", "newScore", "presentPronunciation", "episodeId", "stopProgressAudio", "presentProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardPresenter implements RewardPresenterInput {
    private final WeakReference<RewardActivityInput> activity;

    /* compiled from: RewardPresenter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SmoothnessIntonationAudio.values().length];
            try {
                iArr[SmoothnessIntonationAudio.CHOPPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmoothnessIntonationAudio.FLUENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmoothnessIntonationAudio.MONOTONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmoothnessIntonationAudio.EXPRESSIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RewardPresenter(WeakReference<RewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentTitle(int quality, boolean isOscarMode) {
        int i;
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput == 0) {
            return;
        }
        Resources resources = ((Activity) rewardActivityInput).getResources();
        if (quality >= 80 && isOscarMode) {
            i = R.array.episode_info_oscar_success;
        } else if (quality >= 80 && !isOscarMode) {
            i = R.array.episode_info_practice_success;
        } else if (isOscarMode) {
            i = R.array.episode_info_oscar_failure;
        } else {
            i = R.array.episode_info_practice_failure;
        }
        String[] stringArray = resources.getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String random = StringRandomizer.getRandom(stringArray);
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)");
        rewardActivityInput.displayTitle(random);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentDescription(int quality, int episodesCount, int finishedEpisodesCount, double animationPositionX, double animationPositionY) {
        String string;
        String string2;
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput == 0) {
            return;
        }
        if (quality >= 80) {
            string = ((Activity) rewardActivityInput).getResources().getQuantityString(R.plurals.episode_reward_oscar_success_higlighted, episodesCount, Integer.valueOf(finishedEpisodesCount), Integer.valueOf(episodesCount));
        } else {
            string = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_failure_higlighted);
        }
        String str = string;
        Intrinsics.checkNotNull(str);
        if (quality >= 80) {
            string2 = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_success_description, str);
        } else {
            string2 = ((Activity) rewardActivityInput).getResources().getString(R.string.episode_reward_oscar_failure_description, str);
        }
        Intrinsics.checkNotNull(string2);
        String str2 = string2;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str2, str, 0, false, 6, (Object) null);
        int length = str.length() + indexOf$default;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor((Activity) rewardActivityInput, R.color.interface_int01)), indexOf$default, length, 33);
        if (quality < 80) {
            rewardActivityInput.animateNegativeScript(spannableString);
        } else {
            if (episodesCount == 0) {
                return;
            }
            rewardActivityInput.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, true);
            rewardActivityInput.animatePositiveScript(spannableString, animationPositionX, animationPositionY);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentModuleAsPracticeReward() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayModuleAsPracticeReward();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentOscarProgress(int episodesCount, int finishedEpisodesCount) {
        RewardActivityInput rewardActivityInput;
        if (episodesCount == 0 || (rewardActivityInput = this.activity.get()) == null) {
            return;
        }
        rewardActivityInput.displayOscarProgress((finishedEpisodesCount * 100) / episodesCount, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentQuality(int quality, boolean isOscarMode) {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayQuality(quality, isOscarMode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentPronunciationScore(int score) {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayPronunciationScore(score);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void closeActivity() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentTryAgain() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayTryAgain();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentCongratulationVideo() {
        Object obj = this.activity.get();
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null) {
            return;
        }
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            String string = activity.getResources().getString(R.string.episode_reward_congratulation_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            rewardActivityInput.displayTitle(string);
        }
        RewardActivityInput rewardActivityInput2 = this.activity.get();
        if (rewardActivityInput2 != null) {
            rewardActivityInput2.displayCongratulationVideo();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentSmoothnessIntonationScreen(int smoothness, int intonation) {
        int ceil = (int) Math.ceil(smoothness / 25.0f);
        int ceil2 = (int) Math.ceil(intonation / 25.0f);
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displaySmoothnessIntonationScreen(ceil, ceil2);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentPronunciationScoreScreen() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayPronunciationScoreScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentPlayExampleAudio(SmoothnessIntonationAudio audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        int i = WhenMappings.$EnumSwitchMapping$0[audio.ordinal()];
        if (i == 1) {
            RewardActivityInput rewardActivityInput = this.activity.get();
            if (rewardActivityInput != null) {
                rewardActivityInput.displayPlayingChoppyState();
                return;
            }
            return;
        }
        if (i == 2) {
            RewardActivityInput rewardActivityInput2 = this.activity.get();
            if (rewardActivityInput2 != null) {
                rewardActivityInput2.displayPlayingFluentState();
                return;
            }
            return;
        }
        if (i == 3) {
            RewardActivityInput rewardActivityInput3 = this.activity.get();
            if (rewardActivityInput3 != null) {
                rewardActivityInput3.displayPlayingMonotoneState();
                return;
            }
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        RewardActivityInput rewardActivityInput4 = this.activity.get();
        if (rewardActivityInput4 != null) {
            rewardActivityInput4.displayPlayingExpressiveState();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentStopExampleAudio() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayStopExampleAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentUpdatedPronunciationScoreScreen() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayUpdatedPronunciationScoreScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentNewPronunciationScore(int newScore) {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayNewPronunciationScore(newScore);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentPronunciation(int episodeId) {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.displayPronunciation(episodeId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void stopProgressAudio() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenterInput
    public void presentProgressCompletedAudio() {
        RewardActivityInput rewardActivityInput = this.activity.get();
        if (rewardActivityInput != null) {
            rewardActivityInput.playProgressCompletedAudio();
        }
    }
}
