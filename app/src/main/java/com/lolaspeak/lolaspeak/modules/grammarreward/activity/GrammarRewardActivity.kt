package com.lolaspeak.lolaspeak.modules.grammarreward.activity;

import android.animation.ObjectAnimator;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.widget.TextView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarRewardBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammarreward.GrammarRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouterInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarRewardActivity.kt */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u000f\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\b\u0010!\u001a\u00020\u0012H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0012H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/interactor/GrammarRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/router/GrammarRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGrammarRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "progressAnimationListener", "com/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivity$progressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivity$progressAnimationListener$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "displayQuality", "quality", "", "displayButtons", "nextPracticeAvailable", "", "displayTitle", "title", "", "closeActivity", "displayTryAgain", "displayNextPractice", "stopProgressAudio", "playProgressCompletedAudio", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarRewardActivity extends LocalizedActivity implements GrammarRewardActivityInput {
    public static final String NEXT_PRACTICE_AVAILABLE_EXTRA = "NEXT_PRACTICE_AVAILABLE_EXTRA";
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    public static final String QUALITY_EXTRA = "QUALITY_EXTRA";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    private ActivityGrammarRewardBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private GrammarRewardInteractorInput interactor;
    private final GrammarRewardActivity$progressAnimationListener$1 progressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity$progressAnimationListener$1
        @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
        public void onProgressAnimationEnd(double x, double y) {
            GrammarRewardInteractorInput grammarRewardInteractorInput;
            grammarRewardInteractorInput = GrammarRewardActivity.this.interactor;
            if (grammarRewardInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                grammarRewardInteractorInput = null;
            }
            grammarRewardInteractorInput.notifyProgressAnimationEnd(x, y);
        }
    };
    private GrammarRewardRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGrammarRewardBinding inflate = ActivityGrammarRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GrammarRewardInteractorInput grammarRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GrammarRewardConfigurator.INSTANCE.configure(this);
        configureView();
        GrammarRewardInteractorInput grammarRewardInteractorInput2 = this.interactor;
        if (grammarRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarRewardInteractorInput = grammarRewardInteractorInput2;
        }
        grammarRewardInteractorInput.requestInitialData();
    }

    public final void configure(GrammarRewardInteractorInput interactor, GrammarRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGrammarRewardBinding activityGrammarRewardBinding = this.binding;
        ActivityGrammarRewardBinding activityGrammarRewardBinding2 = null;
        if (activityGrammarRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding = null;
        }
        activityGrammarRewardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarRewardActivity.configureView$lambda$0(GrammarRewardActivity.this, view);
            }
        });
        ActivityGrammarRewardBinding activityGrammarRewardBinding3 = this.binding;
        if (activityGrammarRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding3 = null;
        }
        activityGrammarRewardBinding3.tryAgain.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarRewardActivity.configureView$lambda$1(GrammarRewardActivity.this, view);
            }
        });
        ActivityGrammarRewardBinding activityGrammarRewardBinding4 = this.binding;
        if (activityGrammarRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding4 = null;
        }
        GrammarRewardActivity grammarRewardActivity = this;
        activityGrammarRewardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, grammarRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityGrammarRewardBinding activityGrammarRewardBinding5 = this.binding;
        if (activityGrammarRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding5 = null;
        }
        activityGrammarRewardBinding5.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarRewardActivity.configureView$lambda$2(GrammarRewardActivity.this, view);
            }
        });
        ActivityGrammarRewardBinding activityGrammarRewardBinding6 = this.binding;
        if (activityGrammarRewardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarRewardBinding2 = activityGrammarRewardBinding6;
        }
        activityGrammarRewardBinding2.finishTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarRewardActivity.configureView$lambda$3(GrammarRewardActivity.this, view);
            }
        });
        this.fillingProgressAudioPlayer = MediaPlayer.create(grammarRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(grammarRewardActivity, R.raw.success);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(GrammarRewardActivity grammarRewardActivity, View view) {
        GrammarRewardInteractorInput grammarRewardInteractorInput = grammarRewardActivity.interactor;
        if (grammarRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarRewardInteractorInput = null;
        }
        grammarRewardInteractorInput.requestToCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(GrammarRewardActivity grammarRewardActivity, View view) {
        GrammarRewardInteractorInput grammarRewardInteractorInput = grammarRewardActivity.interactor;
        if (grammarRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarRewardInteractorInput = null;
        }
        grammarRewardInteractorInput.requestToRepeat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(GrammarRewardActivity grammarRewardActivity, View view) {
        GrammarRewardInteractorInput grammarRewardInteractorInput = grammarRewardActivity.interactor;
        if (grammarRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarRewardInteractorInput = null;
        }
        grammarRewardInteractorInput.requestToContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(GrammarRewardActivity grammarRewardActivity, View view) {
        GrammarRewardInteractorInput grammarRewardInteractorInput = grammarRewardActivity.interactor;
        if (grammarRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarRewardInteractorInput = null;
        }
        grammarRewardInteractorInput.requestToCloseActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void displayQuality(int quality) {
        ActivityGrammarRewardBinding activityGrammarRewardBinding = this.binding;
        ActivityGrammarRewardBinding activityGrammarRewardBinding2 = null;
        if (activityGrammarRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding = null;
        }
        activityGrammarRewardBinding.progressBar.setListener(this.progressAnimationListener);
        ActivityGrammarRewardBinding activityGrammarRewardBinding3 = this.binding;
        if (activityGrammarRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding3 = null;
        }
        activityGrammarRewardBinding3.progressBar.setDuration(2100);
        ActivityGrammarRewardBinding activityGrammarRewardBinding4 = this.binding;
        if (activityGrammarRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarRewardBinding2 = activityGrammarRewardBinding4;
        }
        activityGrammarRewardBinding2.progressBar.setProgress(quality);
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void displayButtons(boolean nextPracticeAvailable) {
        ActivityGrammarRewardBinding activityGrammarRewardBinding = this.binding;
        if (activityGrammarRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding = null;
        }
        TextView finishTextView = activityGrammarRewardBinding.finishTextView;
        Intrinsics.checkNotNullExpressionValue(finishTextView, "finishTextView");
        finishTextView.setVisibility(nextPracticeAvailable ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void displayTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityGrammarRewardBinding activityGrammarRewardBinding = this.binding;
        if (activityGrammarRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding = null;
        }
        activityGrammarRewardBinding.titleLabel.setText(title);
        activityGrammarRewardBinding.titleLabel.setVisibility(0);
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1000L).start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void closeActivity() {
        GrammarRewardRouterInput grammarRewardRouterInput = this.router;
        if (grammarRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRewardRouterInput = null;
        }
        grammarRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void displayTryAgain() {
        GrammarRewardRouterInput grammarRewardRouterInput = this.router;
        if (grammarRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRewardRouterInput = null;
        }
        grammarRewardRouterInput.closeAndTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void displayNextPractice() {
        GrammarRewardRouterInput grammarRewardRouterInput = this.router;
        if (grammarRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRewardRouterInput = null;
        }
        grammarRewardRouterInput.closeAndNextPractice();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
    public void stopProgressAudio() {
        ActivityGrammarRewardBinding activityGrammarRewardBinding = this.binding;
        if (activityGrammarRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarRewardBinding = null;
        }
        activityGrammarRewardBinding.progressBar.setListener(null);
        try {
            MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        try {
            MediaPlayer mediaPlayer2 = this.fillingProgressCompletedAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
        } catch (Exception unused2) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput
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
    }
}
