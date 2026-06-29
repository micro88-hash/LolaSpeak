package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGuidedSpeakingRewardBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.GuidedSpeakingRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouterInput;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GuidedSpeakingRewardActivity.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J(\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\u0011H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/activity/GuidedSpeakingRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/activity/GuidedSpeakingRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/interactor/GuidedSpeakingRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/guidedspeakingreward/router/GuidedSpeakingRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGuidedSpeakingRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "progressAnimation", "Landroid/animation/ValueAnimator;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayTryAgain", "displayInitialData", "phrasesCount", "", "displayScore", "score", "correctMeaning", "correctGrammar", "stopProgressAudio", "playProgressCompletedAudio", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GuidedSpeakingRewardActivity extends LocalizedActivity implements GuidedSpeakingRewardActivityInput {
    public static final String CORRECT_GRAMMAR_EXTRA = "CORRECT_GRAMMAR_EXTRA";
    public static final String CORRECT_MEANING_EXTRA = "CORRECT_MEANING_EXTRA";
    public static final String PHRASES_COUNT_EXTRA = "PHRASES_COUNT_EXTRA";
    public static final String SCORE_EXTRA = "SCORE_EXTRA";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    private ActivityGuidedSpeakingRewardBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private GuidedSpeakingRewardInteractorInput interactor;
    private ValueAnimator progressAnimation;
    private GuidedSpeakingRewardRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGuidedSpeakingRewardBinding inflate = ActivityGuidedSpeakingRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GuidedSpeakingRewardConfigurator.INSTANCE.configure(this);
        configureView();
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput2 = this.interactor;
        if (guidedSpeakingRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            guidedSpeakingRewardInteractorInput = guidedSpeakingRewardInteractorInput2;
        }
        guidedSpeakingRewardInteractorInput.initialize();
    }

    public final void configure(GuidedSpeakingRewardInteractorInput interactor, GuidedSpeakingRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = this.binding;
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding2 = null;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        activityGuidedSpeakingRewardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuidedSpeakingRewardActivity.configureView$lambda$0(GuidedSpeakingRewardActivity.this, view);
            }
        });
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding3 = this.binding;
        if (activityGuidedSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding3 = null;
        }
        GuidedSpeakingRewardActivity guidedSpeakingRewardActivity = this;
        activityGuidedSpeakingRewardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, guidedSpeakingRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding4 = this.binding;
        if (activityGuidedSpeakingRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding4 = null;
        }
        activityGuidedSpeakingRewardBinding4.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuidedSpeakingRewardActivity.configureView$lambda$1(GuidedSpeakingRewardActivity.this, view);
            }
        });
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding5 = this.binding;
        if (activityGuidedSpeakingRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding5;
        }
        activityGuidedSpeakingRewardBinding2.tryAgain.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuidedSpeakingRewardActivity.configureView$lambda$2(GuidedSpeakingRewardActivity.this, view);
            }
        });
        this.fillingProgressAudioPlayer = MediaPlayer.create(guidedSpeakingRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(guidedSpeakingRewardActivity, R.raw.success);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, View view) {
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput = guidedSpeakingRewardActivity.interactor;
        if (guidedSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            guidedSpeakingRewardInteractorInput = null;
        }
        guidedSpeakingRewardInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, View view) {
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput = guidedSpeakingRewardActivity.interactor;
        if (guidedSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            guidedSpeakingRewardInteractorInput = null;
        }
        guidedSpeakingRewardInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, View view) {
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput = guidedSpeakingRewardActivity.interactor;
        if (guidedSpeakingRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            guidedSpeakingRewardInteractorInput = null;
        }
        guidedSpeakingRewardInteractorInput.requestToRepeat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void close() {
        GuidedSpeakingRewardRouterInput guidedSpeakingRewardRouterInput = this.router;
        if (guidedSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            guidedSpeakingRewardRouterInput = null;
        }
        guidedSpeakingRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void displayTryAgain() {
        GuidedSpeakingRewardRouterInput guidedSpeakingRewardRouterInput = this.router;
        if (guidedSpeakingRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            guidedSpeakingRewardRouterInput = null;
        }
        guidedSpeakingRewardRouterInput.closeAndTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void displayInitialData(int phrasesCount) {
        String str;
        String str2;
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = this.binding;
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding2 = null;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        BitmapShaderTextView bitmapShaderTextView = activityGuidedSpeakingRewardBinding.meaningScore;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            str = phrasesCount + "/0";
        } else {
            str = "0/" + phrasesCount;
        }
        bitmapShaderTextView.setText(str);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding3 = this.binding;
        if (activityGuidedSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding3 = null;
        }
        BitmapShaderTextView bitmapShaderTextView2 = activityGuidedSpeakingRewardBinding3.grammarScore;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources2)) {
            str2 = phrasesCount + "/0";
        } else {
            str2 = "0/" + phrasesCount;
        }
        bitmapShaderTextView2.setText(str2);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding4 = this.binding;
        if (activityGuidedSpeakingRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding4;
        }
        BitmapShaderTextView bitmapShaderTextView3 = activityGuidedSpeakingRewardBinding2.totalScore;
        Resources resources3 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
        bitmapShaderTextView3.setText(ResourcesExtKt.isRtl(resources3) ? "%0" : "0%");
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void displayScore(int score, final int phrasesCount, int correctMeaning, int correctGrammar) {
        long roundToLong = MathKt.roundToLong((score * 2100) / 100.0f);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = this.binding;
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding2 = null;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        float f = phrasesCount;
        activityGuidedSpeakingRewardBinding.meaningProgress.setProgress((correctMeaning / f) * 100.0f, roundToLong, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayScore$lambda$0;
                displayScore$lambda$0 = GuidedSpeakingRewardActivity.displayScore$lambda$0(phrasesCount, this, ((Integer) obj).intValue());
                return displayScore$lambda$0;
            }
        });
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding3 = this.binding;
        if (activityGuidedSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding3;
        }
        activityGuidedSpeakingRewardBinding2.grammarProgress.setProgress((correctGrammar / f) * 100.0f, roundToLong, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayScore$lambda$1;
                displayScore$lambda$1 = GuidedSpeakingRewardActivity.displayScore$lambda$1(phrasesCount, this, ((Integer) obj).intValue());
                return displayScore$lambda$1;
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, score);
        this.progressAnimation = ofFloat;
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimator = this.progressAnimation;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                GuidedSpeakingRewardActivity.displayScore$lambda$2(GuidedSpeakingRewardActivity.this, valueAnimator2);
            }
        });
        ValueAnimator valueAnimator2 = this.progressAnimation;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.setDuration(roundToLong);
        ValueAnimator valueAnimator3 = this.progressAnimation;
        Intrinsics.checkNotNull(valueAnimator3);
        valueAnimator3.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity$displayScore$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput;
                guidedSpeakingRewardInteractorInput = GuidedSpeakingRewardActivity.this.interactor;
                if (guidedSpeakingRewardInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    guidedSpeakingRewardInteractorInput = null;
                }
                guidedSpeakingRewardInteractorInput.notifyProgressAnimationEnd();
            }
        });
        ValueAnimator valueAnimator4 = this.progressAnimation;
        Intrinsics.checkNotNull(valueAnimator4);
        valueAnimator4.start();
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayScore$lambda$0(int i, GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, int i2) {
        String str;
        int roundToInt = MathKt.roundToInt((i2 * i) / 100.0f);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = guidedSpeakingRewardActivity.binding;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        BitmapShaderTextView bitmapShaderTextView = activityGuidedSpeakingRewardBinding.meaningScore;
        Resources resources = guidedSpeakingRewardActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            str = i + DomExceptionUtils.SEPARATOR + roundToInt;
        } else {
            str = roundToInt + DomExceptionUtils.SEPARATOR + i;
        }
        bitmapShaderTextView.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayScore$lambda$1(int i, GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, int i2) {
        String str;
        int roundToInt = MathKt.roundToInt((i2 * i) / 100.0f);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = guidedSpeakingRewardActivity.binding;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        BitmapShaderTextView bitmapShaderTextView = activityGuidedSpeakingRewardBinding.grammarScore;
        Resources resources = guidedSpeakingRewardActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            str = i + DomExceptionUtils.SEPARATOR + roundToInt;
        } else {
            str = roundToInt + DomExceptionUtils.SEPARATOR + i;
        }
        bitmapShaderTextView.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayScore$lambda$2(GuidedSpeakingRewardActivity guidedSpeakingRewardActivity, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding = guidedSpeakingRewardActivity.binding;
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding2 = null;
        if (activityGuidedSpeakingRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuidedSpeakingRewardBinding = null;
        }
        activityGuidedSpeakingRewardBinding.totalProgress.setProgress(floatValue);
        int roundToInt = MathKt.roundToInt(floatValue);
        ActivityGuidedSpeakingRewardBinding activityGuidedSpeakingRewardBinding3 = guidedSpeakingRewardActivity.binding;
        if (activityGuidedSpeakingRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding3;
        }
        BitmapShaderTextView bitmapShaderTextView = activityGuidedSpeakingRewardBinding2.totalScore;
        Resources resources = guidedSpeakingRewardActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        bitmapShaderTextView.setText((ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(roundToInt) : new StringBuilder().append(roundToInt).append("%")).toString());
    }

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void stopProgressAudio() {
        ValueAnimator valueAnimator = this.progressAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.progressAnimation = null;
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

    @Override // com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        if (create != null) {
            create.start();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
    }
}
