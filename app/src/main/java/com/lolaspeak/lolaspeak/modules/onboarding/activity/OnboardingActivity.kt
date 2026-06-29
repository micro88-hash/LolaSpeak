package com.lolaspeak.lolaspeak.modules.onboarding.activity;

import android.animation.Animator;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityOnboardingBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.onboarding.OnboardingConfigurator;
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput;
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouterInput;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: OnboardingActivity.kt */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0002J\b\u0010&\u001a\u00020\u001fH\u0002J\u0012\u0010'\u001a\u00020\u001f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J \u0010(\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0016J \u0010+\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0016J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u0017H\u0016J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u0017H\u0016J\b\u00103\u001a\u00020\u001fH\u0016J\b\u00104\u001a\u00020\u001fH\u0016J\b\u00105\u001a\u00020\u001fH\u0016J\b\u00106\u001a\u00020\u001fH\u0016J\u0010\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001bH\u0016J\u000e\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0017J\u0010\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010D\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020\u0017H\u0016J\u0016\u0010F\u001a\u00020\u001f2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020I0HH\u0016J\u0010\u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020\u001bH\u0016J\b\u0010L\u001a\u00020\u001fH\u0016J\b\u0010M\u001a\u00020\u001fH\u0016J\b\u0010N\u001a\u00020\u001fH\u0016J\u0010\u0010O\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001bH\u0016J-\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u00172\u000e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190S2\u0006\u0010T\u001a\u00020UH\u0016¢\u0006\u0002\u0010VR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/activity/OnboardingActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/onboarding/activity/OnboardingActivityInput;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnInfoListener;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/onboarding/interactor/OnboardingInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/onboarding/router/OnboardingRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityOnboardingBinding;", "congratulateSound", "Landroid/media/MediaPlayer;", "mediaPlayer", "progressUpdateRunnable", "Ljava/lang/Runnable;", "progressUpdateHandler", "Landroid/os/Handler;", "progressUpdateInterval", "", "lastText", "", "speakAnimate", "", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "play", "pause", "onCompletion", "onError", "i", "i1", "onInfo", "onPrepared", "displayVideo", "rawId", "MEDIA_URI", "Landroid/net/Uri;", "displayCurrentProgress", "percents", "congratulate", "hideRewindForwardButton", "displayFirstLaunchScreen", "displayPermissionsRequest", "displayPressToSpeakTooltip", "visible", "getVideoFilePath", "name", "displaySubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "displayCurrentState", "state", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "displaySegmentProgress", "percent", "", "seekVideoTo", "milliseconds", "displayRecognitionPhrase", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displaySpeakAnimation", "active", "mute", "unMute", "stop", "toggleWatchingReviewLabel", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnboardingActivity extends LocalizedActivity implements OnboardingActivityInput, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener {
    private AlertDialog alertDialog;
    private ActivityOnboardingBinding binding;
    private MediaPlayer congratulateSound;
    private OnboardingInteractorInput interactor;
    private MediaPlayer mediaPlayer;
    private Runnable progressUpdateRunnable;
    private OnboardingRouterInput router;
    private boolean speakAnimate;
    private Handler progressUpdateHandler = new Handler(Looper.getMainLooper());
    private final int progressUpdateInterval = 40;
    private String lastText = "";

    /* compiled from: OnboardingActivity.kt */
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
                iArr[PracticeState.WAITING_FOR_RECOGNITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PracticeState.RECOGNITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PracticeState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i1) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i1) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        return false;
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityOnboardingBinding inflate = ActivityOnboardingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        OnboardingInteractorInput onboardingInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        OnboardingConfigurator.INSTANCE.configure(this);
        configureView();
        this.progressUpdateRunnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OnboardingActivity.onCreate$lambda$0(OnboardingActivity.this);
            }
        };
        OnboardingInteractorInput onboardingInteractorInput2 = this.interactor;
        if (onboardingInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            onboardingInteractorInput = onboardingInteractorInput2;
        }
        onboardingInteractorInput.initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(OnboardingActivity onboardingActivity) {
        OnboardingInteractorInput onboardingInteractorInput = onboardingActivity.interactor;
        ActivityOnboardingBinding activityOnboardingBinding = null;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        ActivityOnboardingBinding activityOnboardingBinding2 = onboardingActivity.binding;
        if (activityOnboardingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding2 = null;
        }
        int currentPosition = activityOnboardingBinding2.videoView.getCurrentPosition();
        ActivityOnboardingBinding activityOnboardingBinding3 = onboardingActivity.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding = activityOnboardingBinding3;
        }
        onboardingInteractorInput.setVideoProgress(currentPosition, activityOnboardingBinding.videoView.getDuration());
        Handler handler = onboardingActivity.progressUpdateHandler;
        Runnable runnable = onboardingActivity.progressUpdateRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, onboardingActivity.progressUpdateInterval);
    }

    public final void configure(OnboardingInteractorInput interactor, OnboardingRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        final ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityOnboardingBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = OnboardingActivity.configureView$lambda$0(OnboardingActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        this.progressUpdateHandler = new Handler(Looper.getMainLooper());
        ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding2 = activityOnboardingBinding3;
        }
        activityOnboardingBinding2.rewindForward.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingActivity.configureView$lambda$1$0(OnboardingActivity.this, view);
            }
        });
        activityOnboardingBinding2.pressToSpeakWizardText.setText(getResources().getString(R.string.wizard_practice_press_and_speak, "Let’s go!"));
        activityOnboardingBinding2.videoView.setOnErrorListener(this);
        activityOnboardingBinding2.videoView.setOnPreparedListener(this);
        activityOnboardingBinding2.videoView.setOnCompletionListener(this);
        activityOnboardingBinding2.videoView.setOnInfoListener(this);
        activityOnboardingBinding2.mic.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingActivity.configureView$lambda$1$1(OnboardingActivity.this, view);
            }
        });
        activityOnboardingBinding2.videoView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingActivity.configureView$lambda$1$2(ActivityOnboardingBinding.this, this, view);
            }
        });
        activityOnboardingBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnboardingActivity.configureView$lambda$1$3(OnboardingActivity.this, view);
            }
        });
        activityOnboardingBinding2.micAnimation.setAnimation("DancingDots.json");
        activityOnboardingBinding2.micAnimation.setRepeatMode(1);
        activityOnboardingBinding2.micAnimation.setRepeatCount(-1);
        activityOnboardingBinding2.micAnimation.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$configureView$2$5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                boolean z;
                Intrinsics.checkNotNullParameter(animator, "animator");
                z = OnboardingActivity.this.speakAnimate;
                if (z) {
                    activityOnboardingBinding2.micAnimation.setAnimation("Amplitude.json");
                } else {
                    activityOnboardingBinding2.micAnimation.setAnimation("DancingDots.json");
                }
                activityOnboardingBinding2.micAnimation.playAnimation();
            }
        });
        activityOnboardingBinding2.micAnimation.playAnimation();
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityOnboardingBinding2.fire);
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(OnboardingActivity onboardingActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityOnboardingBinding activityOnboardingBinding = onboardingActivity.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        ImageButton closeButton = activityOnboardingBinding.closeButton;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        ImageButton imageButton = closeButton;
        ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            OnboardingActivity onboardingActivity2 = onboardingActivity;
            marginLayoutParams.topMargin = insets2.top + UIHelper.dip2px(onboardingActivity2, 24.0f);
            imageButton.setLayoutParams(marginLayoutParams);
            ActivityOnboardingBinding activityOnboardingBinding3 = onboardingActivity.binding;
            if (activityOnboardingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityOnboardingBinding3 = null;
            }
            ImageButton rewindForward = activityOnboardingBinding3.rewindForward;
            Intrinsics.checkNotNullExpressionValue(rewindForward, "rewindForward");
            ImageButton imageButton2 = rewindForward;
            ViewGroup.LayoutParams layoutParams2 = imageButton2.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = insets2.bottom + UIHelper.dip2px(onboardingActivity2, 8.0f);
                imageButton2.setLayoutParams(marginLayoutParams2);
                ActivityOnboardingBinding activityOnboardingBinding4 = onboardingActivity.binding;
                if (activityOnboardingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityOnboardingBinding2 = activityOnboardingBinding4;
                }
                LottieAnimationView pressToSpeakWizardAnimation = activityOnboardingBinding2.pressToSpeakWizardAnimation;
                Intrinsics.checkNotNullExpressionValue(pressToSpeakWizardAnimation, "pressToSpeakWizardAnimation");
                LottieAnimationView lottieAnimationView = pressToSpeakWizardAnimation;
                ViewGroup.LayoutParams layoutParams3 = lottieAnimationView.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.bottomMargin = insets2.bottom + UIHelper.dip2px(onboardingActivity2, 110.0f);
                    lottieAnimationView.setLayoutParams(marginLayoutParams3);
                    return insets;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(OnboardingActivity onboardingActivity, View view) {
        OnboardingInteractorInput onboardingInteractorInput = onboardingActivity.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.requestRewindForward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$1(OnboardingActivity onboardingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        OnboardingInteractorInput onboardingInteractorInput = onboardingActivity.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.requestRecognition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(ActivityOnboardingBinding activityOnboardingBinding, OnboardingActivity onboardingActivity, View view) {
        OnboardingInteractorInput onboardingInteractorInput = null;
        if (activityOnboardingBinding.videoView.isPlaying()) {
            OnboardingInteractorInput onboardingInteractorInput2 = onboardingActivity.interactor;
            if (onboardingInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                onboardingInteractorInput = onboardingInteractorInput2;
            }
            onboardingInteractorInput.requestPause();
            return;
        }
        OnboardingInteractorInput onboardingInteractorInput3 = onboardingActivity.interactor;
        if (onboardingInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            onboardingInteractorInput = onboardingInteractorInput3;
        }
        onboardingInteractorInput.requestPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$3(OnboardingActivity onboardingActivity, View view) {
        OnboardingInteractorInput onboardingInteractorInput = onboardingActivity.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.requestClose();
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$setupBackPressedHandler$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        });
    }

    private final void play() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        if (activityOnboardingBinding.videoView.isPlaying()) {
            return;
        }
        ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding2 = activityOnboardingBinding3;
        }
        activityOnboardingBinding2.videoView.start();
        Handler handler = this.progressUpdateHandler;
        Runnable runnable = this.progressUpdateRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.post(runnable);
    }

    private final void pause() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        if (activityOnboardingBinding.videoView.isPlaying()) {
            ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
            if (activityOnboardingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityOnboardingBinding2 = activityOnboardingBinding3;
            }
            activityOnboardingBinding2.videoView.pause();
            Handler handler = this.progressUpdateHandler;
            Runnable runnable = this.progressUpdateRunnable;
            Intrinsics.checkNotNull(runnable);
            handler.removeCallbacks(runnable);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.videoView.pause();
        Handler handler = this.progressUpdateHandler;
        Runnable runnable = this.progressUpdateRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.removeCallbacks(runnable);
        OnboardingInteractorInput onboardingInteractorInput = this.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.setVideoCompleted();
        ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding2 = activityOnboardingBinding3;
        }
        activityOnboardingBinding2.loader.setVisibility(0);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(mediaPlayer, "mediaPlayer");
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        OnboardingInteractorInput onboardingInteractorInput = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        float videoWidth = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / (activityOnboardingBinding.videoView.getWidth() / activityOnboardingBinding.videoView.getHeight());
        if (videoWidth >= 1.0f) {
            activityOnboardingBinding.videoView.setScaleX(videoWidth);
        } else {
            activityOnboardingBinding.videoView.setScaleY(1.0f / videoWidth);
        }
        this.mediaPlayer = mediaPlayer;
        OnboardingInteractorInput onboardingInteractorInput2 = this.interactor;
        if (onboardingInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            onboardingInteractorInput = onboardingInteractorInput2;
        }
        onboardingInteractorInput.requestPlay();
        activityOnboardingBinding.loader.setVisibility(8);
        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda7
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                OnboardingActivity.onPrepared$lambda$0$0(OnboardingActivity.this, mediaPlayer2);
            }
        });
        activityOnboardingBinding.rewindForward.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPrepared$lambda$0$0(OnboardingActivity onboardingActivity, MediaPlayer mediaPlayer) {
        OnboardingInteractorInput onboardingInteractorInput = onboardingActivity.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.notifySeekingCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayVideo(int rawId) {
        String str = "android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + rawId;
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.videoView.setVideoURI(Uri.parse(str));
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayVideo(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.videoView.setVideoURI(uri);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayCurrentProgress(int percents) {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.progressHorizontal.setProgress(percents);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void congratulate() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.fire.setVisibility(0);
        ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding2 = activityOnboardingBinding3;
        }
        ImageView fire = activityOnboardingBinding2.fire;
        Intrinsics.checkNotNullExpressionValue(fire, "fire");
        ViewExtKt.performHapticFeedback(fire);
        if (this.congratulateSound == null) {
            this.congratulateSound = MediaPlayer.create(this, R.raw.fire_sound);
        }
        MediaPlayer mediaPlayer = this.congratulateSound;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        MediaPlayer mediaPlayer2 = this.congratulateSound;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    OnboardingActivity.congratulate$lambda$0(OnboardingActivity.this, mediaPlayer3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void congratulate$lambda$0(OnboardingActivity onboardingActivity, MediaPlayer mediaPlayer) {
        ActivityOnboardingBinding activityOnboardingBinding = onboardingActivity.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.fire.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void hideRewindForwardButton() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.rewindForward.setVisibility(4);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayFirstLaunchScreen() {
        OnboardingRouterInput onboardingRouterInput = this.router;
        if (onboardingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            onboardingRouterInput = null;
        }
        onboardingRouterInput.openFirstLaunchScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayPermissionsRequest() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.RECORD_AUDIO"}, 1);
            return;
        }
        OnboardingInteractorInput onboardingInteractorInput = this.interactor;
        if (onboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            onboardingInteractorInput = null;
        }
        onboardingInteractorInput.requestPlay();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayPressToSpeakTooltip(boolean visible) {
        final ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        if (visible) {
            ConstraintLayout pressToSpeakWizard = activityOnboardingBinding.pressToSpeakWizard;
            Intrinsics.checkNotNullExpressionValue(pressToSpeakWizard, "pressToSpeakWizard");
            ViewExtKt.visible$default(pressToSpeakWizard, false, 0L, 3, null);
            activityOnboardingBinding.pressToSpeakWizardAnimation.setAnimation("PressButtonArrow.json");
            activityOnboardingBinding.recognitionProgressContainer.setElevation(10.0f);
            activityOnboardingBinding.subtitle.setElevation(10.0f);
            activityOnboardingBinding.pressToSpeakWizard.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    OnboardingActivity.displayPressToSpeakTooltip$lambda$0$0(ActivityOnboardingBinding.this);
                }
            }, 200L);
            return;
        }
        ConstraintLayout pressToSpeakWizard2 = activityOnboardingBinding.pressToSpeakWizard;
        Intrinsics.checkNotNullExpressionValue(pressToSpeakWizard2, "pressToSpeakWizard");
        ViewExtKt.gone$default(pressToSpeakWizard2, false, 0L, 3, null);
        activityOnboardingBinding.pressToSpeakWizard.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                OnboardingActivity.displayPressToSpeakTooltip$lambda$0$1(ActivityOnboardingBinding.this);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPressToSpeakTooltip$lambda$0$0(ActivityOnboardingBinding activityOnboardingBinding) {
        activityOnboardingBinding.pressToSpeakWizardAnimation.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPressToSpeakTooltip$lambda$0$1(ActivityOnboardingBinding activityOnboardingBinding) {
        activityOnboardingBinding.recognitionProgressContainer.setElevation(0.0f);
        activityOnboardingBinding.subtitle.setElevation(0.0f);
    }

    public final String getVideoFilePath(int name) {
        FileOutputStream fileOutputStream;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            File externalCacheDir = getExternalCacheDir();
            Intrinsics.checkNotNull(externalCacheDir);
            String str = externalCacheDir.getAbsolutePath() + "/review-onboard.mp4";
            inputStream = getResources().openRawResource(name);
            try {
                fileOutputStream = new FileOutputStream(str);
                try {
                    byte[] bArr = new byte[1024];
                    Ref.IntRef intRef = new Ref.IntRef();
                    while (true) {
                        int read = inputStream.read(bArr);
                        intRef.element = read;
                        if (read <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, intRef.element);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                    return str;
                } catch (Exception unused3) {
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            return "";
                        } catch (IOException unused5) {
                            return "";
                        }
                    }
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused6) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException unused7) {
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception unused8) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception unused9) {
            fileOutputStream = null;
        } catch (Throwable th4) {
            fileOutputStream = null;
            th = th4;
            inputStream = null;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displaySubtitles(SubtitlesService.Subtitles subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        String original = subtitles.original;
        Intrinsics.checkNotNullExpressionValue(original, "original");
        this.lastText = original;
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.subtitle.setText(subtitles.original);
        String original2 = subtitles.original;
        Intrinsics.checkNotNullExpressionValue(original2, "original");
        if (original2.length() == 0) {
            activityOnboardingBinding.subtitle.setVisibility(8);
            return;
        }
        if (subtitles.isInteractive) {
            activityOnboardingBinding.subtitle.setBackgroundResource(R.drawable.subtitles_background_white);
            activityOnboardingBinding.subtitle.setTextColor(Color.parseColor("#121212"));
        } else {
            activityOnboardingBinding.subtitle.setBackgroundResource(R.drawable.subtitles_background_black);
            activityOnboardingBinding.subtitle.setTextColor(-1);
        }
        activityOnboardingBinding.subtitle.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayCurrentState(PracticeState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            activityOnboardingBinding.arcProgress.setVisibility(8);
            activityOnboardingBinding.micAnimationContainer.setVisibility(8);
            activityOnboardingBinding.mic.setVisibility(8);
            play();
            return;
        }
        if (i == 2) {
            activityOnboardingBinding.arcProgress.setVisibility(8);
            activityOnboardingBinding.micAnimationContainer.setVisibility(8);
            activityOnboardingBinding.mic.setVisibility(0);
            pause();
            return;
        }
        if (i == 3) {
            activityOnboardingBinding.arcProgress.setVisibility(0);
            activityOnboardingBinding.micAnimationContainer.setVisibility(0);
            activityOnboardingBinding.mic.setVisibility(8);
            play();
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        activityOnboardingBinding.arcProgress.setVisibility(8);
        activityOnboardingBinding.micAnimationContainer.setVisibility(8);
        activityOnboardingBinding.mic.setVisibility(8);
        pause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displaySegmentProgress(float percent) {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.arcProgress.setProgress(percent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void seekVideoTo(int milliseconds) {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                Intrinsics.checkNotNull(mediaPlayer);
                mediaPlayer.seekTo(milliseconds, 3);
                return;
            }
            ActivityOnboardingBinding activityOnboardingBinding = this.binding;
            if (activityOnboardingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityOnboardingBinding = null;
            }
            activityOnboardingBinding.videoView.seekTo(milliseconds);
        } catch (Exception unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displayRecognitionPhrase(List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(indices, "indices");
        SpannableString spannableString = new SpannableString(this.lastText);
        for (WordIndex wordIndex : indices) {
            if (wordIndex.getEnd() > this.lastText.length()) {
                return;
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33);
            }
        }
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.subtitle.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void displaySpeakAnimation(boolean active) {
        this.speakAnimate = active;
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void mute() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setVolume(0.0f, 0.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void unMute() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setVolume(1.0f, 1.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void stop() {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        ActivityOnboardingBinding activityOnboardingBinding2 = null;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        activityOnboardingBinding.closeButton.setEnabled(false);
        ActivityOnboardingBinding activityOnboardingBinding3 = this.binding;
        if (activityOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityOnboardingBinding2 = activityOnboardingBinding3;
        }
        activityOnboardingBinding2.videoView.pause();
        Handler handler = this.progressUpdateHandler;
        Runnable runnable = this.progressUpdateRunnable;
        Intrinsics.checkNotNull(runnable);
        handler.removeCallbacks(runnable);
    }

    @Override // com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivityInput
    public void toggleWatchingReviewLabel(boolean visible) {
        ActivityOnboardingBinding activityOnboardingBinding = this.binding;
        if (activityOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityOnboardingBinding = null;
        }
        TextView watchingReviewLabel = activityOnboardingBinding.watchingReviewLabel;
        Intrinsics.checkNotNullExpressionValue(watchingReviewLabel, "watchingReviewLabel");
        watchingReviewLabel.setVisibility(visible ? 0 : 8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 1) {
            return;
        }
        int length = permissions.length;
        int i = 0;
        while (true) {
            OnboardingInteractorInput onboardingInteractorInput = null;
            if (i < length) {
                if (grantResults[i] != 0) {
                    OnboardingInteractorInput onboardingInteractorInput2 = this.interactor;
                    if (onboardingInteractorInput2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        onboardingInteractorInput2 = null;
                    }
                    onboardingInteractorInput2.trackMicrophonePermissionsResult(PermissionsResult.DENIED);
                    OnboardingInteractorInput onboardingInteractorInput3 = this.interactor;
                    if (onboardingInteractorInput3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    } else {
                        onboardingInteractorInput = onboardingInteractorInput3;
                    }
                    onboardingInteractorInput.requestClose();
                    return;
                }
                i++;
            } else {
                OnboardingInteractorInput onboardingInteractorInput4 = this.interactor;
                if (onboardingInteractorInput4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    onboardingInteractorInput4 = null;
                }
                onboardingInteractorInput4.trackMicrophonePermissionsResult(PermissionsResult.GRANTED);
                OnboardingInteractorInput onboardingInteractorInput5 = this.interactor;
                if (onboardingInteractorInput5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    onboardingInteractorInput = onboardingInteractorInput5;
                }
                onboardingInteractorInput.requestPlay();
                return;
            }
        }
    }
}
