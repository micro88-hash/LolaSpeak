package com.lolaspeak.lolaspeak.modules.reward.activity;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.gms.common.ConnectionResult;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DiscreteArcProgress;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.OscarProgressComponent;
import com.lolaspeak.lolaspeak.components.OscarReflectionProgressComponent;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.databinding.ActivityRewardBinding;
import com.lolaspeak.lolaspeak.databinding.ActivityRewardCorrectWordsScreenBinding;
import com.lolaspeak.lolaspeak.databinding.ActivityRewardPronunciationScoreBinding;
import com.lolaspeak.lolaspeak.databinding.ActivityRewardSmoothnessAndIntonationScreenBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.reward.RewardConfigurator;
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio;
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RewardActivity.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0017*\u0002*-\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0002VWB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u0019H\u0003J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002J\u0018\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020'H\u0016J\u0010\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0011H\u0016J\u0010\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0011H\u0016J\b\u00106\u001a\u00020\u0019H\u0016J\u0010\u00107\u001a\u00020\u00192\u0006\u00108\u001a\u000209H\u0016J\u0018\u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020>H\u0016J \u0010?\u001a\u00020\u00192\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0016J\b\u0010C\u001a\u00020\u0019H\u0016J\b\u0010D\u001a\u00020\u0019H\u0016J\b\u0010E\u001a\u00020\u0019H\u0016J\u0018\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u0011H\u0016J\b\u0010I\u001a\u00020\u0019H\u0016J\b\u0010J\u001a\u00020\u0019H\u0016J\b\u0010K\u001a\u00020\u0019H\u0016J\b\u0010L\u001a\u00020\u0019H\u0016J\b\u0010M\u001a\u00020\u0019H\u0016J\b\u0010N\u001a\u00020\u0019H\u0016J\b\u0010O\u001a\u00020\u0019H\u0016J\u0010\u0010P\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u0011H\u0016J\b\u0010S\u001a\u00020\u0019H\u0016J\b\u0010T\u001a\u00020\u0019H\u0016J\b\u0010U\u001a\u00020\u0019H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0004\n\u0002\u0010+R\u0010\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010.¨\u0006X"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/reward/interactor/RewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/reward/router/RewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityRewardBinding;", "exampleMediaPlayer", "Landroid/media/MediaPlayer;", "oscarProgressAudioPlayer", "fillingProgressAudioPlayer", "fillingProgressCompletedAudioPlayer", "windowWidth", "", "getWindowWidth", "()I", "pronunciationResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onAudioButtonClick", "button", "Landroid/view/View;", "audio", "Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "animateTexts", "setOscarProgress", "percent", "withAnimation", "", "calculateVideoBackgroundPosition", "progressAnimationListener", "com/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity$progressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity$progressAnimationListener$1;", "pronunciationProgressAnimationListener", "com/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity$pronunciationProgressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity$pronunciationProgressAnimationListener$1;", "displayQuality", "quality", "isOscarMode", "displayPronunciationScore", "score", "displayNewPronunciationScore", "newScore", "displayModuleAsPracticeReward", "displayTitle", "title", "", "displayOscarProgress", "progress", "animateNegativeScript", "spannable", "Landroid/text/Spannable;", "animatePositiveScript", "animationPositionX", "", "animationPositionY", "closeActivity", "displayTryAgain", "displayCongratulationVideo", "displaySmoothnessIntonationScreen", "smoothness", "intonation", "displayPronunciationScoreScreen", "displayUpdatedPronunciationScoreScreen", "displayStopExampleAudio", "displayPlayingChoppyState", "displayPlayingFluentState", "displayPlayingMonotoneState", "displayPlayingExpressiveState", "playExampleAudio", "displayPronunciation", "episodeId", "stopProgressAudio", "playProgressCompletedAudio", "onDestroy", "RewardScreen", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RewardActivity extends LocalizedActivity implements RewardActivityInput {
    public static final String COURSE_TITLE_EXTRA = "COURSE_TITLE_EXTRA";
    public static final String EPISODES_COUNT_EXTRA = "EPISODES_COUNT_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    public static final String EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA";
    public static final String FINISHED_EPISODES_COUNT_EXTRA = "FINISHED_EPISODES_COUNT_EXTRA";
    public static final String IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA";
    public static final String INTONATION_EXTRA = "INTONATION_EXTRA";
    public static final String IS_OSCAR_MODE_EXTRA = "IS_OSCAR_MODE_EXTRA";
    public static final String PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA";
    public static final String QUALITY_EXTRA = "QUALITY_EXTRA";
    public static final String SMOOTHNESS_EXTRA = "SMOOTHNESS_EXTRA";
    public static final String TAG = "RewardActivity";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    private ActivityRewardBinding binding;
    private MediaPlayer exampleMediaPlayer;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private RewardInteractorInput interactor;
    private MediaPlayer oscarProgressAudioPlayer;
    private final RewardActivity$progressAnimationListener$1 progressAnimationListener;
    private final RewardActivity$pronunciationProgressAnimationListener$1 pronunciationProgressAnimationListener;
    private final ActivityResultLauncher<Intent> pronunciationResultLauncher;
    private RewardRouterInput router;

    /* JADX WARN: Type inference failed for: r0v3, types: [com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$progressAnimationListener$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$pronunciationProgressAnimationListener$1] */
    public RewardActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda11
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RewardActivity.pronunciationResultLauncher$lambda$0(RewardActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.pronunciationResultLauncher = registerForActivityResult;
        this.progressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$progressAnimationListener$1
            @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
            public void onProgressAnimationEnd(double x, double y) {
                RewardInteractorInput rewardInteractorInput;
                rewardInteractorInput = RewardActivity.this.interactor;
                if (rewardInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    rewardInteractorInput = null;
                }
                rewardInteractorInput.notifyProgressAnimationEnd(x, y);
            }
        };
        this.pronunciationProgressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$pronunciationProgressAnimationListener$1
            @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
            public void onProgressAnimationEnd(double x, double y) {
                RewardInteractorInput rewardInteractorInput;
                rewardInteractorInput = RewardActivity.this.interactor;
                if (rewardInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    rewardInteractorInput = null;
                }
                rewardInteractorInput.notifyPronunciationProgressAnimationEnd(x, y);
            }
        };
    }

    private final int getWindowWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pronunciationResultLauncher$lambda$0(RewardActivity rewardActivity, ActivityResult activityResult) {
        RewardInteractorInput rewardInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            int intExtra = data.getIntExtra("PRONUNCIATION_SCORE_EXTRA", 0);
            RewardInteractorInput rewardInteractorInput2 = rewardActivity.interactor;
            if (rewardInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                rewardInteractorInput2 = null;
            }
            rewardInteractorInput2.requestNewPronunciationScore(intExtra);
        }
        RewardInteractorInput rewardInteractorInput3 = rewardActivity.interactor;
        if (rewardInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            rewardInteractorInput = rewardInteractorInput3;
        }
        rewardInteractorInput.requestUpdatedPronunciationScoreScreen();
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRewardBinding inflate = ActivityRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        configureView();
        RewardConfigurator.INSTANCE.configure(this);
    }

    public final void configure(RewardInteractorInput interactor, RewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
        interactor.requestInitialData();
    }

    private final void configureView() {
        RewardActivity rewardActivity = this;
        this.oscarProgressAudioPlayer = MediaPlayer.create(rewardActivity, R.raw.drums);
        this.fillingProgressAudioPlayer = MediaPlayer.create(rewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(rewardActivity, R.raw.success);
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardBinding activityRewardBinding2 = activityRewardBinding;
        activityRewardBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$0(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.tryAgain.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$1(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.correctWordsScreen.negativeVideoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.smoke_black));
        activityRewardBinding2.correctWordsScreen.videoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.explosion_with_audio));
        activityRewardBinding2.correctWordsScreen.oscarProgress.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                RewardActivity.this.calculateVideoBackgroundPosition();
            }
        });
        activityRewardBinding2.correctWordsScreen.correctWordsContinueArrow.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$3(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.smoothnessIntonationScreen.smoothnessIntonationContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$4(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.smoothnessIntonationScreen.choppyButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$5(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.smoothnessIntonationScreen.fluentButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$6(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.smoothnessIntonationScreen.monotoneButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$7(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.smoothnessIntonationScreen.expressiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$8(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.pronunciationScoreScreen.skipPronunciationTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$9(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.pronunciationScoreScreen.improvePronunciationButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, rewardActivity, 0.0f, 0.0f, 6, null));
        activityRewardBinding2.pronunciationScoreScreen.improvePronunciationButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$10(RewardActivity.this, view);
            }
        });
        activityRewardBinding2.pronunciationScoreScreen.pronunciationScoreContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewardActivity.configureView$lambda$0$11(RewardActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestToCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestToRepeat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestSmoothnessIntonationScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestPronunciationScoreScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(RewardActivity rewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        rewardActivity.onAudioButtonClick(view, SmoothnessIntonationAudio.CHOPPY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(RewardActivity rewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        rewardActivity.onAudioButtonClick(view, SmoothnessIntonationAudio.FLUENT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(RewardActivity rewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        rewardActivity.onAudioButtonClick(view, SmoothnessIntonationAudio.MONOTONE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$8(RewardActivity rewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        rewardActivity.onAudioButtonClick(view, SmoothnessIntonationAudio.EXPRESSIVE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$9(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestToSkipPronunciation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$10(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.openPronunciation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$11(RewardActivity rewardActivity, View view) {
        RewardInteractorInput rewardInteractorInput = rewardActivity.interactor;
        if (rewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            rewardInteractorInput = null;
        }
        rewardInteractorInput.requestToCloseActivity();
    }

    private final void onAudioButtonClick(View button, SmoothnessIntonationAudio audio) {
        RewardInteractorInput rewardInteractorInput = null;
        if (button.isSelected()) {
            RewardInteractorInput rewardInteractorInput2 = this.interactor;
            if (rewardInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                rewardInteractorInput = rewardInteractorInput2;
            }
            rewardInteractorInput.requestStopExampleAudio();
            return;
        }
        RewardInteractorInput rewardInteractorInput3 = this.interactor;
        if (rewardInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            rewardInteractorInput = rewardInteractorInput3;
        }
        rewardInteractorInput.requestPlayExampleAudio(audio);
    }

    private final void animateTexts() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.description.setVisibility(0);
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.description, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1500L).start();
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.description, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1500L).start();
    }

    private final void setOscarProgress(int percent, boolean withAnimation) {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        if (withAnimation) {
            activityRewardCorrectWordsScreenBinding.oscarProgress.setProgress(percent, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
            activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setProgress(percent, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        } else {
            activityRewardCorrectWordsScreenBinding.oscarProgress.setProgress(percent);
            activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setProgress(percent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateVideoBackgroundPosition() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        ViewGroup.LayoutParams layoutParams = activityRewardCorrectWordsScreenBinding.negativeVideoView.getLayoutParams();
        OscarProgressComponent oscarProgress = activityRewardCorrectWordsScreenBinding.oscarProgress;
        Intrinsics.checkNotNullExpressionValue(oscarProgress, "oscarProgress");
        ViewGroup.LayoutParams layoutParams2 = oscarProgress.getLayoutParams();
        int windowWidth = getWindowWidth() - ((activityRewardCorrectWordsScreenBinding.oscarProgress.getWidth() / 2) - (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart() : 0));
        layoutParams.width = windowWidth * 2;
        layoutParams.height = (windowWidth * 20) / 12;
        activityRewardCorrectWordsScreenBinding.negativeVideoView.setLayoutParams(layoutParams);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayQuality(int quality, boolean isOscarMode) {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.progressBar.setListener(this.progressAnimationListener);
        activityRewardCorrectWordsScreenBinding.progressBar.setDuration(2100);
        activityRewardCorrectWordsScreenBinding.progressBar.setProgress(quality);
        if (isOscarMode) {
            MediaPlayer mediaPlayer = this.oscarProgressAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
        } else {
            MediaPlayer mediaPlayer2 = this.fillingProgressAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.start();
            }
        }
        if (!isOscarMode || quality >= 80) {
            return;
        }
        activityRewardCorrectWordsScreenBinding.titleLabel.setTextAppearance(R.style.heading01);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPronunciationScore(int score) {
        MediaPlayer create = MediaPlayer.create(this, R.raw.filling_progress);
        this.fillingProgressAudioPlayer = create;
        Intrinsics.checkNotNull(create);
        create.start();
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardPronunciationScoreBinding activityRewardPronunciationScoreBinding = activityRewardBinding.pronunciationScoreScreen;
        activityRewardPronunciationScoreBinding.pronunciationScore.setListener(this.pronunciationProgressAnimationListener);
        activityRewardPronunciationScoreBinding.pronunciationScore.setDuration(2100);
        activityRewardPronunciationScoreBinding.pronunciationScore.setProgress(score);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayNewPronunciationScore(int newScore) {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardPronunciationScoreBinding activityRewardPronunciationScoreBinding = activityRewardBinding.pronunciationScoreScreen;
        int abs = Math.abs(activityRewardPronunciationScoreBinding.pronunciationScore.get_progress() - newScore);
        int max = Integer.max((int) (2000 * (abs / 100)), 1000);
        if (abs > 0) {
            MediaPlayer create = MediaPlayer.create(this, R.raw.filling_progress);
            this.fillingProgressAudioPlayer = create;
            Intrinsics.checkNotNull(create);
            create.start();
            activityRewardPronunciationScoreBinding.pronunciationScore.setDuration(max);
            activityRewardPronunciationScoreBinding.pronunciationScore.setProgress(newScore);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayModuleAsPracticeReward() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.getRoot().setBackgroundResource(R.drawable.background_radial_gradient_bottom_right_black);
        RewardProgress progressBar = activityRewardCorrectWordsScreenBinding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        RewardProgress rewardProgress = progressBar;
        ViewGroup.LayoutParams layoutParams = rewardProgress.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
        layoutParams3.topMargin = 0;
        layoutParams3.bottomToBottom = 0;
        activityRewardCorrectWordsScreenBinding.videoView.setLayoutParams(layoutParams3);
        rewardProgress.setLayoutParams(layoutParams2);
        activityRewardCorrectWordsScreenBinding.oscarProgress.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.description.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.titleLabel.setText(title);
        activityRewardCorrectWordsScreenBinding.titleLabel.setVisibility(0);
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.titleLabel, (Property<TextView, Float>) View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.titleLabel, (Property<TextView, Float>) View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.titleLabel, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.titleLabel, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1000L).start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayOscarProgress(int progress, boolean withAnimation) {
        setOscarProgress(progress, withAnimation);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void animateNegativeScript(Spannable spannable) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        final ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.description.setText(spannable, TextView.BufferType.SPANNABLE);
        activityRewardCorrectWordsScreenBinding.negativeVideoView.setVisibility(0);
        activityRewardCorrectWordsScreenBinding.videoView.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.negativeVideoView.start();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                RewardActivity.animateNegativeScript$lambda$0$0(ActivityRewardCorrectWordsScreenBinding.this);
            }
        }, 200L);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                RewardActivity.animateNegativeScript$lambda$0$1(ActivityRewardCorrectWordsScreenBinding.this);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        animateTexts();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNegativeScript$lambda$0$0(ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding) {
        activityRewardCorrectWordsScreenBinding.oscarProgress.setVisibility(4);
        activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateNegativeScript$lambda$0$1(ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding) {
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.oscarProgress, (Property<OscarProgressComponent, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityRewardCorrectWordsScreenBinding.reflectionProgressComponent, (Property<OscarReflectionProgressComponent, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start();
        activityRewardCorrectWordsScreenBinding.oscarProgress.setVisibility(0);
        activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void animatePositiveScript(Spannable spannable, double animationPositionX, double animationPositionY) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.description.setText(spannable, TextView.BufferType.SPANNABLE);
        ViewGroup.LayoutParams layoutParams = activityRewardCorrectWordsScreenBinding.videoView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) ((activityRewardCorrectWordsScreenBinding.progressBar.getX() - (activityRewardCorrectWordsScreenBinding.videoView.getWidth() / 2)) + animationPositionX), (int) ((activityRewardCorrectWordsScreenBinding.progressBar.getY() - (activityRewardCorrectWordsScreenBinding.videoView.getHeight() / 2)) + animationPositionY), 0, 0);
        activityRewardCorrectWordsScreenBinding.videoView.setLayoutParams(marginLayoutParams);
        activityRewardCorrectWordsScreenBinding.videoView.setVisibility(0);
        activityRewardCorrectWordsScreenBinding.videoView.start();
        animateTexts();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void closeActivity() {
        RewardRouterInput rewardRouterInput = this.router;
        if (rewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            rewardRouterInput = null;
        }
        rewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayTryAgain() {
        RewardRouterInput rewardRouterInput = this.router;
        if (rewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            rewardRouterInput = null;
        }
        rewardRouterInput.closeAndTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayCongratulationVideo() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        final ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding = activityRewardBinding.correctWordsScreen;
        activityRewardCorrectWordsScreenBinding.progressBar.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.videoView.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.negativeVideoView.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.oscarProgress.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.reflectionProgressComponent.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.description.setVisibility(8);
        activityRewardCorrectWordsScreenBinding.congratulationVideoView.setVisibility(0);
        activityRewardCorrectWordsScreenBinding.congratulationVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda7
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                RewardActivity.displayCongratulationVideo$lambda$0$0(ActivityRewardCorrectWordsScreenBinding.this, mediaPlayer);
            }
        });
        activityRewardCorrectWordsScreenBinding.congratulationVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda8
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                RewardActivity.displayCongratulationVideo$lambda$0$1(mediaPlayer);
            }
        });
        activityRewardCorrectWordsScreenBinding.congratulationVideoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.oscar_congratulation_v1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulationVideo$lambda$0$0(ActivityRewardCorrectWordsScreenBinding activityRewardCorrectWordsScreenBinding, MediaPlayer mediaPlayer) {
        float videoWidth = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / (activityRewardCorrectWordsScreenBinding.congratulationVideoView.getWidth() / activityRewardCorrectWordsScreenBinding.congratulationVideoView.getHeight());
        if (videoWidth >= 1.0f) {
            activityRewardCorrectWordsScreenBinding.congratulationVideoView.setScaleX(videoWidth);
        } else {
            activityRewardCorrectWordsScreenBinding.congratulationVideoView.setScaleY(1.0f / videoWidth);
        }
        mediaPlayer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulationVideo$lambda$0$1(MediaPlayer mediaPlayer) {
        mediaPlayer.setVolume(0.0f, 0.0f);
        mediaPlayer.start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displaySmoothnessIntonationScreen(int smoothness, final int intonation) {
        ActivityRewardBinding activityRewardBinding = this.binding;
        ActivityRewardBinding activityRewardBinding2 = null;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.viewPager.setCurrentItem(RewardScreen.SMOOTHNESS_INTONATION.getPosition());
        ActivityRewardBinding activityRewardBinding3 = this.binding;
        if (activityRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRewardBinding2 = activityRewardBinding3;
        }
        activityRewardBinding2.smoothnessIntonationScreen.smoothnessProgress.setProgress(smoothness, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displaySmoothnessIntonationScreen$lambda$0;
                displaySmoothnessIntonationScreen$lambda$0 = RewardActivity.displaySmoothnessIntonationScreen$lambda$0(RewardActivity.this, intonation);
                return displaySmoothnessIntonationScreen$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displaySmoothnessIntonationScreen$lambda$0(RewardActivity rewardActivity, int i) {
        ActivityRewardBinding activityRewardBinding = rewardActivity.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        DiscreteArcProgress intonationProgress = activityRewardBinding.smoothnessIntonationScreen.intonationProgress;
        Intrinsics.checkNotNullExpressionValue(intonationProgress, "intonationProgress");
        DiscreteArcProgress.setProgress$default(intonationProgress, i, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPronunciationScoreScreen() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.viewPager.setCurrentItem(RewardScreen.PRONUNCIATION_SCORE.getPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayUpdatedPronunciationScoreScreen() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardPronunciationScoreBinding activityRewardPronunciationScoreBinding = activityRewardBinding.pronunciationScoreScreen;
        activityRewardPronunciationScoreBinding.skipPronunciationTextView.setVisibility(8);
        activityRewardPronunciationScoreBinding.improvePronunciationButton.setVisibility(8);
        activityRewardPronunciationScoreBinding.pronunciationScoreContinueButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayStopExampleAudio() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        ActivityRewardSmoothnessAndIntonationScreenBinding activityRewardSmoothnessAndIntonationScreenBinding = activityRewardBinding.smoothnessIntonationScreen;
        activityRewardSmoothnessAndIntonationScreenBinding.choppyButton.setSelected(false);
        activityRewardSmoothnessAndIntonationScreenBinding.fluentButton.setSelected(false);
        activityRewardSmoothnessAndIntonationScreenBinding.monotoneButton.setSelected(false);
        activityRewardSmoothnessAndIntonationScreenBinding.expressiveButton.setSelected(false);
        try {
            MediaPlayer mediaPlayer = this.exampleMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                MediaPlayer mediaPlayer2 = this.exampleMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer2);
                mediaPlayer2.stop();
            }
            MediaPlayer mediaPlayer3 = this.exampleMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer3);
            mediaPlayer3.reset();
            MediaPlayer mediaPlayer4 = this.exampleMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer4);
            mediaPlayer4.release();
            this.exampleMediaPlayer = null;
        } catch (Exception unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPlayingChoppyState() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.smoothnessIntonationScreen.choppyButton.setSelected(true);
        playExampleAudio(SmoothnessIntonationAudio.CHOPPY);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPlayingFluentState() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.smoothnessIntonationScreen.fluentButton.setSelected(true);
        playExampleAudio(SmoothnessIntonationAudio.FLUENT);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPlayingMonotoneState() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.smoothnessIntonationScreen.monotoneButton.setSelected(true);
        playExampleAudio(SmoothnessIntonationAudio.MONOTONE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPlayingExpressiveState() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.smoothnessIntonationScreen.expressiveButton.setSelected(true);
        playExampleAudio(SmoothnessIntonationAudio.EXPRESSIVE);
    }

    private final void playExampleAudio(SmoothnessIntonationAudio audio) {
        MediaPlayer create = MediaPlayer.create(this, audio.getResId());
        this.exampleMediaPlayer = create;
        Intrinsics.checkNotNull(create);
        create.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                RewardActivity.this.displayStopExampleAudio();
            }
        });
        MediaPlayer mediaPlayer = this.exampleMediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity$$ExternalSyntheticLambda6
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                boolean playExampleAudio$lambda$1;
                playExampleAudio$lambda$1 = RewardActivity.playExampleAudio$lambda$1(RewardActivity.this, mediaPlayer2, i, i2);
                return playExampleAudio$lambda$1;
            }
        });
        try {
            MediaPlayer mediaPlayer2 = this.exampleMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer2);
            mediaPlayer2.start();
        } catch (IOException unused) {
            displayStopExampleAudio();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playExampleAudio$lambda$1(RewardActivity rewardActivity, MediaPlayer mediaPlayer, int i, int i2) {
        rewardActivity.displayStopExampleAudio();
        return false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void displayPronunciation(int episodeId) {
        RewardRouterInput rewardRouterInput = this.router;
        if (rewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            rewardRouterInput = null;
        }
        rewardRouterInput.openPronunciation(this.pronunciationResultLauncher, episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void stopProgressAudio() {
        ActivityRewardBinding activityRewardBinding = this.binding;
        if (activityRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding = null;
        }
        activityRewardBinding.correctWordsScreen.progressBar.setListener(null);
        try {
            MediaPlayer mediaPlayer = this.oscarProgressAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        ActivityRewardBinding activityRewardBinding2 = this.binding;
        if (activityRewardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRewardBinding2 = null;
        }
        activityRewardBinding2.pronunciationScoreScreen.pronunciationScore.setListener(null);
        try {
            MediaPlayer mediaPlayer2 = this.fillingProgressAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
        } catch (Exception unused2) {
        }
        try {
            MediaPlayer mediaPlayer3 = this.fillingProgressCompletedAudioPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.stop();
            }
        } catch (Exception unused3) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        Intrinsics.checkNotNull(create);
        create.start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
        displayStopExampleAudio();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RewardActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/activity/RewardActivity$RewardScreen;", "", "position", "", "<init>", "(Ljava/lang/String;II)V", "getPosition", "()I", "CORRECT_WORDS", "SMOOTHNESS_INTONATION", "PRONUNCIATION_SCORE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RewardScreen {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RewardScreen[] $VALUES;
        private final int position;
        public static final RewardScreen CORRECT_WORDS = new RewardScreen("CORRECT_WORDS", 0, 0);
        public static final RewardScreen SMOOTHNESS_INTONATION = new RewardScreen("SMOOTHNESS_INTONATION", 1, 1);
        public static final RewardScreen PRONUNCIATION_SCORE = new RewardScreen("PRONUNCIATION_SCORE", 2, 2);

        private static final /* synthetic */ RewardScreen[] $values() {
            return new RewardScreen[]{CORRECT_WORDS, SMOOTHNESS_INTONATION, PRONUNCIATION_SCORE};
        }

        public static EnumEntries<RewardScreen> getEntries() {
            return $ENTRIES;
        }

        public static RewardScreen valueOf(String str) {
            return (RewardScreen) Enum.valueOf(RewardScreen.class, str);
        }

        public static RewardScreen[] values() {
            return (RewardScreen[]) $VALUES.clone();
        }

        private RewardScreen(String str, int i, int i2) {
            this.position = i2;
        }

        public final int getPosition() {
            return this.position;
        }

        static {
            RewardScreen[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
