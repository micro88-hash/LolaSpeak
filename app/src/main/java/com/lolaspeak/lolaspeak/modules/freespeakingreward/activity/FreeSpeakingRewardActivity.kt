package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity;

import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingRewardBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.FreeSpeakingRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: FreeSpeakingRewardActivity.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001aH\u0016J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u001aH\u0016J\b\u0010%\u001a\u00020\u0011H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u0011H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/interactor/FreeSpeakingRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/router/FreeSpeakingRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFreeSpeakingRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "mainHandler", "Landroid/os/Handler;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayTryAgain", "displayScores", "score", "", "nativeness", "level", "", "stopProgressAudio", "playProgressCompletedAudio", "displayTasks", "totalTasks", "completedTasks", "displayWordsSpoken", "wordsCount", "displayPaywall", "displayWinbackOffer", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingRewardActivity extends LocalizedActivity implements FreeSpeakingRewardActivityInput {
    public static final String AVAILABLE_EXTRA = "AVAILABLE_EXTRA";
    public static final String COMPLETED_TASKS_EXTRA = "COMPLETED_TASKS_EXTRA";
    public static final String LEVEL_EXTRA = "LEVEL_EXTRA";
    public static final String NATIVENESS_EXTRA = "NATIVENESS_EXTRA";
    public static final String SCORE_EXTRA = "SCORE_EXTRA";
    public static final String TOTAL_TASKS_EXTRA = "TOTAL_TASKS_EXTRA";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    public static final String WORDS_SPOKEN_EXTRA = "WORDS_SPOKEN_EXTRA";
    private ActivityFreeSpeakingRewardBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private FreeSpeakingRewardInteractorInput interactor;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private FreeSpeakingRewardRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFreeSpeakingRewardBinding inflate = ActivityFreeSpeakingRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        FreeSpeakingRewardConfigurator.INSTANCE.configure(this);
        configureView();
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput2 = this.interactor;
        if (freeSpeakingRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            freeSpeakingRewardInteractorInput = freeSpeakingRewardInteractorInput2;
        }
        freeSpeakingRewardInteractorInput.initialize();
    }

    public final void configure(FreeSpeakingRewardInteractorInput interactor, FreeSpeakingRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding = this.binding;
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding2 = null;
        if (activityFreeSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding = null;
        }
        activityFreeSpeakingRewardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingRewardActivity.configureView$lambda$0(FreeSpeakingRewardActivity.this, view);
            }
        });
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding3 = this.binding;
        if (activityFreeSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding3 = null;
        }
        FreeSpeakingRewardActivity freeSpeakingRewardActivity = this;
        activityFreeSpeakingRewardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding4 = this.binding;
        if (activityFreeSpeakingRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding4 = null;
        }
        activityFreeSpeakingRewardBinding4.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingRewardActivity.configureView$lambda$1(FreeSpeakingRewardActivity.this, view);
            }
        });
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding5 = this.binding;
        if (activityFreeSpeakingRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding5 = null;
        }
        activityFreeSpeakingRewardBinding5.startOverButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding6 = this.binding;
        if (activityFreeSpeakingRewardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFreeSpeakingRewardBinding2 = activityFreeSpeakingRewardBinding6;
        }
        activityFreeSpeakingRewardBinding2.startOverButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingRewardActivity.configureView$lambda$2(FreeSpeakingRewardActivity.this, view);
            }
        });
        this.fillingProgressAudioPlayer = MediaPlayer.create(freeSpeakingRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(freeSpeakingRewardActivity, R.raw.success);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(FreeSpeakingRewardActivity freeSpeakingRewardActivity, View view) {
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput = freeSpeakingRewardActivity.interactor;
        if (freeSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingRewardInteractorInput = null;
        }
        freeSpeakingRewardInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(FreeSpeakingRewardActivity freeSpeakingRewardActivity, View view) {
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput = freeSpeakingRewardActivity.interactor;
        if (freeSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingRewardInteractorInput = null;
        }
        freeSpeakingRewardInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(FreeSpeakingRewardActivity freeSpeakingRewardActivity, View view) {
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput = freeSpeakingRewardActivity.interactor;
        if (freeSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingRewardInteractorInput = null;
        }
        freeSpeakingRewardInteractorInput.requestToRepeat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void close() {
        FreeSpeakingRewardRouterInput freeSpeakingRewardRouterInput = this.router;
        if (freeSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRewardRouterInput = null;
        }
        freeSpeakingRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayTryAgain() {
        FreeSpeakingRewardRouterInput freeSpeakingRewardRouterInput = this.router;
        if (freeSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRewardRouterInput = null;
        }
        freeSpeakingRewardRouterInput.closeAndTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayScores(final int score, final int nativeness, String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        final ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding = this.binding;
        if (activityFreeSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding = null;
        }
        TextView textView = activityFreeSpeakingRewardBinding.grammarTextView;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText(ResourcesExtKt.isRtl(resources) ? "%0" : "0%");
        TextView textView2 = activityFreeSpeakingRewardBinding.nativenessTextView;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        textView2.setText(ResourcesExtKt.isRtl(resources2) ? "%0" : "0%");
        activityFreeSpeakingRewardBinding.levelTextView.setText(level);
        if (score > 0 || nativeness > 0) {
            this.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    FreeSpeakingRewardActivity.displayScores$lambda$0$0(FreeSpeakingRewardActivity.this, score, nativeness, activityFreeSpeakingRewardBinding);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayScores$lambda$0$0(final FreeSpeakingRewardActivity freeSpeakingRewardActivity, int i, int i2, final ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding) {
        MediaPlayer mediaPlayer = freeSpeakingRewardActivity.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        long roundToLong = MathKt.roundToLong((Math.max(i, i2) * 2100) / 100.0f);
        activityFreeSpeakingRewardBinding.grammarProgress.setProgress(i, roundToLong, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayScores$lambda$0$0$0;
                displayScores$lambda$0$0$0 = FreeSpeakingRewardActivity.displayScores$lambda$0$0$0(ActivityFreeSpeakingRewardBinding.this, freeSpeakingRewardActivity, ((Integer) obj).intValue());
                return displayScores$lambda$0$0$0;
            }
        });
        activityFreeSpeakingRewardBinding.nativenessProgress.setProgress(i2, roundToLong, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayScores$lambda$0$0$1;
                displayScores$lambda$0$0$1 = FreeSpeakingRewardActivity.displayScores$lambda$0$0$1(ActivityFreeSpeakingRewardBinding.this, freeSpeakingRewardActivity, ((Integer) obj).intValue());
                return displayScores$lambda$0$0$1;
            }
        });
        freeSpeakingRewardActivity.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingRewardActivity.displayScores$lambda$0$0$2(FreeSpeakingRewardActivity.this);
            }
        }, roundToLong);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayScores$lambda$0$0$0(ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding, FreeSpeakingRewardActivity freeSpeakingRewardActivity, int i) {
        TextView textView = activityFreeSpeakingRewardBinding.grammarTextView;
        Resources resources = freeSpeakingRewardActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText((ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(i) : new StringBuilder().append(i).append("%")).toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayScores$lambda$0$0$1(ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding, FreeSpeakingRewardActivity freeSpeakingRewardActivity, int i) {
        TextView textView = activityFreeSpeakingRewardBinding.nativenessTextView;
        Resources resources = freeSpeakingRewardActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        textView.setText((ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(i) : new StringBuilder().append(i).append("%")).toString());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayScores$lambda$0$0$2(FreeSpeakingRewardActivity freeSpeakingRewardActivity) {
        FreeSpeakingRewardInteractorInput freeSpeakingRewardInteractorInput = freeSpeakingRewardActivity.interactor;
        if (freeSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingRewardInteractorInput = null;
        }
        freeSpeakingRewardInteractorInput.notifyProgressAnimationEnd();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void stopProgressAudio() {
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

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        if (create != null) {
            create.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayTasks(int totalTasks, int completedTasks) {
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding = this.binding;
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding2 = null;
        if (activityFreeSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding = null;
        }
        activityFreeSpeakingRewardBinding.goalsCompletedTextView.setText(getString(R.string.screen_chats_free_speaking_goals_completed, new Object[]{Integer.valueOf(completedTasks), Integer.valueOf(totalTasks)}));
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding3 = this.binding;
        if (activityFreeSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFreeSpeakingRewardBinding2 = activityFreeSpeakingRewardBinding3;
        }
        activityFreeSpeakingRewardBinding2.tasksProgressComponent.setData(totalTasks, completedTasks);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayWordsSpoken(int wordsCount) {
        ActivityFreeSpeakingRewardBinding activityFreeSpeakingRewardBinding = this.binding;
        if (activityFreeSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingRewardBinding = null;
        }
        activityFreeSpeakingRewardBinding.wordsSpoken.setData(String.valueOf(wordsCount));
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayPaywall() {
        FreeSpeakingRewardRouterInput freeSpeakingRewardRouterInput = this.router;
        if (freeSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRewardRouterInput = null;
        }
        freeSpeakingRewardRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivityInput
    public void displayWinbackOffer() {
        FreeSpeakingRewardRouterInput freeSpeakingRewardRouterInput = this.router;
        if (freeSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRewardRouterInput = null;
        }
        freeSpeakingRewardRouterInput.openWinbackOffer();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mainHandler.removeCallbacksAndMessages(null);
        stopProgressAudio();
    }
}
