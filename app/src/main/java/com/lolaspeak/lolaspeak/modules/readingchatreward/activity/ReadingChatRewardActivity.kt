package com.lolaspeak.lolaspeak.modules.readingchatreward.activity;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.FragmentResultListener;
import com.facebook.login.widget.ToolTipPopup;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.databinding.ActivityChatRewardBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.readingchatreward.ReadingChatRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.readingchatreward.components.GuidedSpeakingBalloon;
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.skydoves.balloon.Balloon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatRewardActivity.kt */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u001e\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0016\u0010$\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010%\u001a\u00020!H\u0002J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020!H\u0016J\b\u00100\u001a\u00020!H\u0016J=\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u00010(2\u0006\u00105\u001a\u0002062\f\u00107\u001a\b\u0012\u0004\u0012\u00020908H\u0016¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020!H\u0016J\b\u0010<\u001a\u00020!H\u0016J\b\u0010=\u001a\u00020!H\u0016J\b\u0010>\u001a\u00020!H\u0016J\b\u0010?\u001a\u00020!H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006A"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/interactor/ReadingChatRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/router/ReadingChatRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityChatRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "guidedSpeakingBalloon", "Lcom/skydoves/balloon/Balloon;", "getGuidedSpeakingBalloon", "()Lcom/skydoves/balloon/Balloon;", "guidedSpeakingBalloon$delegate", "Lkotlin/Lazy;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "feedbackResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "progressAnimationListener", "com/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity$progressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity$progressAnimationListener$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "displayQuality", "quality", "", "displayTitle", "title", "", "closeActivity", "displayTryAgain", "stopProgressAudio", "playProgressCompletedAudio", "displayFiveStarRateModal", "displayFeedbackScreen", "rate", "itemId", "containerId", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "(IILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;[Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;)V", "displayGratitudeBanner", "displayRepeatWithGuidedSpeaking", "displayGuidedSpeakingButtons", "displayContinueButton", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatRewardActivity extends LocalizedActivity implements ReadingChatRewardActivityInput {
    public static final String CHALLENGE_ID_EXTRA = "CHALLENGE_ID_EXTRA";
    public static final String CHAT_ID_EXTRA = "CHAT_ID_EXTRA";
    public static final String QUALITY_EXTRA = "QUALITY_EXTRA";
    public static final String SHOW_GUIDED_SPEAKING_BUTTONS_EXTRA = "CHALLENGE_ID_EXTRA";
    public static final String TAG = "RewardActivity";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    public static final String TRY_GUIDED_EXTRA = "TRY_GUIDED_EXTRA";
    private ActivityChatRewardBinding binding;
    private final ActivityResultLauncher<Intent> feedbackResultLauncher;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private ReadingChatRewardInteractorInput interactor;
    private final ReadingChatRewardActivity$progressAnimationListener$1 progressAnimationListener;
    private ReadingChatRewardRouterInput router;

    /* renamed from: guidedSpeakingBalloon$delegate, reason: from kotlin metadata */
    private final Lazy guidedSpeakingBalloon = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Balloon guidedSpeakingBalloon_delegate$lambda$0;
            guidedSpeakingBalloon_delegate$lambda$0 = ReadingChatRewardActivity.guidedSpeakingBalloon_delegate$lambda$0(ReadingChatRewardActivity.this);
            return guidedSpeakingBalloon_delegate$lambda$0;
        }
    });

    /* renamed from: mainHandler$delegate, reason: from kotlin metadata */
    private final Lazy mainHandler = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Handler mainHandler_delegate$lambda$0;
            mainHandler_delegate$lambda$0 = ReadingChatRewardActivity.mainHandler_delegate$lambda$0();
            return mainHandler_delegate$lambda$0;
        }
    });

    /* JADX WARN: Type inference failed for: r0v7, types: [com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$progressAnimationListener$1] */
    public ReadingChatRewardActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ReadingChatRewardActivity.feedbackResultLauncher$lambda$0(ReadingChatRewardActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.feedbackResultLauncher = registerForActivityResult;
        this.progressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$progressAnimationListener$1
            @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
            public void onProgressAnimationEnd(double x, double y) {
                ReadingChatRewardInteractorInput readingChatRewardInteractorInput;
                readingChatRewardInteractorInput = ReadingChatRewardActivity.this.interactor;
                if (readingChatRewardInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    readingChatRewardInteractorInput = null;
                }
                readingChatRewardInteractorInput.notifyProgressAnimationEnd(x, y);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Balloon getGuidedSpeakingBalloon() {
        return (Balloon) this.guidedSpeakingBalloon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Balloon guidedSpeakingBalloon_delegate$lambda$0(ReadingChatRewardActivity readingChatRewardActivity) {
        return GuidedSpeakingBalloon.INSTANCE.create(readingChatRewardActivity, readingChatRewardActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getMainHandler() {
        return (Handler) this.mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void feedbackResultLauncher$lambda$0(ReadingChatRewardActivity readingChatRewardActivity, ActivityResult activityResult) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = null;
        if (activityResult.getResultCode() == -1) {
            ReadingChatRewardInteractorInput readingChatRewardInteractorInput2 = readingChatRewardActivity.interactor;
            if (readingChatRewardInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                readingChatRewardInteractorInput2 = null;
            }
            readingChatRewardInteractorInput2.requestGratitudeBanner();
        }
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput3 = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            readingChatRewardInteractorInput = readingChatRewardInteractorInput3;
        }
        readingChatRewardInteractorInput.requestContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityChatRewardBinding inflate = ActivityChatRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ReadingChatRewardConfigurator.INSTANCE.configure(this);
        configureView();
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput2 = this.interactor;
        if (readingChatRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            readingChatRewardInteractorInput = readingChatRewardInteractorInput2;
        }
        readingChatRewardInteractorInput.requestInitialData();
    }

    public final void configure(ReadingChatRewardInteractorInput interactor, ReadingChatRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        ActivityChatRewardBinding activityChatRewardBinding2 = null;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatRewardActivity.configureView$lambda$0(ReadingChatRewardActivity.this, view);
            }
        });
        ActivityChatRewardBinding activityChatRewardBinding3 = this.binding;
        if (activityChatRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding3 = null;
        }
        activityChatRewardBinding3.tryAgain.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatRewardActivity.configureView$lambda$1(ReadingChatRewardActivity.this, view);
            }
        });
        ActivityChatRewardBinding activityChatRewardBinding4 = this.binding;
        if (activityChatRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding4 = null;
        }
        ReadingChatRewardActivity readingChatRewardActivity = this;
        activityChatRewardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, readingChatRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityChatRewardBinding activityChatRewardBinding5 = this.binding;
        if (activityChatRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding5 = null;
        }
        activityChatRewardBinding5.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatRewardActivity.configureView$lambda$2(ReadingChatRewardActivity.this, view);
            }
        });
        ActivityChatRewardBinding activityChatRewardBinding6 = this.binding;
        if (activityChatRewardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding6 = null;
        }
        activityChatRewardBinding6.skipTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatRewardActivity.configureView$lambda$3(ReadingChatRewardActivity.this, view);
            }
        });
        ActivityChatRewardBinding activityChatRewardBinding7 = this.binding;
        if (activityChatRewardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding7 = null;
        }
        activityChatRewardBinding7.guidedChatButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, readingChatRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityChatRewardBinding activityChatRewardBinding8 = this.binding;
        if (activityChatRewardBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatRewardBinding2 = activityChatRewardBinding8;
        }
        activityChatRewardBinding2.guidedChatButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatRewardActivity.configureView$lambda$4(ReadingChatRewardActivity.this, view);
            }
        });
        this.fillingProgressAudioPlayer = MediaPlayer.create(readingChatRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(readingChatRewardActivity, R.raw.success);
        getSupportFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$$ExternalSyntheticLambda5
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                ReadingChatRewardActivity.configureView$lambda$5(ReadingChatRewardActivity.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(ReadingChatRewardActivity readingChatRewardActivity, View view) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.requestToCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(ReadingChatRewardActivity readingChatRewardActivity, View view) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.requestToRepeat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(ReadingChatRewardActivity readingChatRewardActivity, View view) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.requestToCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(ReadingChatRewardActivity readingChatRewardActivity, View view) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.requestToCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$4(ReadingChatRewardActivity readingChatRewardActivity, View view) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.requestToRepeatWithGuidedSpeaking();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$5(ReadingChatRewardActivity readingChatRewardActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1);
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput = readingChatRewardActivity.interactor;
        if (readingChatRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatRewardInteractorInput = null;
        }
        readingChatRewardInteractorInput.processFiveStarRateResult(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayQuality(int quality) {
        ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        ActivityChatRewardBinding activityChatRewardBinding2 = null;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.progressBar.setListener(this.progressAnimationListener);
        ActivityChatRewardBinding activityChatRewardBinding3 = this.binding;
        if (activityChatRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding3 = null;
        }
        activityChatRewardBinding3.progressBar.setDuration(2100);
        ActivityChatRewardBinding activityChatRewardBinding4 = this.binding;
        if (activityChatRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatRewardBinding2 = activityChatRewardBinding4;
        }
        activityChatRewardBinding2.progressBar.setProgress(quality);
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.titleLabel.setText(title);
        activityChatRewardBinding.titleLabel.setVisibility(0);
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start();
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1000L).start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void closeActivity() {
        ReadingChatRewardRouterInput readingChatRewardRouterInput = null;
        getMainHandler().removeCallbacksAndMessages(null);
        if (getGuidedSpeakingBalloon().getIsShowing()) {
            getGuidedSpeakingBalloon().dismiss();
        }
        ReadingChatRewardRouterInput readingChatRewardRouterInput2 = this.router;
        if (readingChatRewardRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            readingChatRewardRouterInput = readingChatRewardRouterInput2;
        }
        readingChatRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayTryAgain() {
        ReadingChatRewardRouterInput readingChatRewardRouterInput = null;
        getMainHandler().removeCallbacksAndMessages(null);
        if (getGuidedSpeakingBalloon().getIsShowing()) {
            getGuidedSpeakingBalloon().dismiss();
        }
        ReadingChatRewardRouterInput readingChatRewardRouterInput2 = this.router;
        if (readingChatRewardRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            readingChatRewardRouterInput = readingChatRewardRouterInput2;
        }
        readingChatRewardRouterInput.closeAndTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void stopProgressAudio() {
        ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.progressBar.setListener(null);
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

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        Intrinsics.checkNotNull(create);
        create.start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayFiveStarRateModal() {
        FiveStarRateModal.INSTANCE.newInstance(false, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(getSupportFragmentManager(), FiveStarRateModal.TAG);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayFeedbackScreen(int rate, int itemId, Integer containerId, FeedbackKind feedbackKind, UserComplaintReason[] reasons) {
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        ReadingChatRewardRouterInput readingChatRewardRouterInput = this.router;
        if (readingChatRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatRewardRouterInput = null;
        }
        readingChatRewardRouterInput.openFeedbackScreen(this.feedbackResultLauncher, rate, itemId, containerId, feedbackKind, reasons);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayGratitudeBanner() {
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
        String string = getString(R.string.screen_winback_gratitude_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InnerNotificationBanner.Builder title = duration.title(string);
        String string2 = getString(R.string.screen_winback_gratitude_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        title.message(string2).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayRepeatWithGuidedSpeaking() {
        ReadingChatRewardRouterInput readingChatRewardRouterInput = null;
        getMainHandler().removeCallbacksAndMessages(null);
        if (getGuidedSpeakingBalloon().getIsShowing()) {
            getGuidedSpeakingBalloon().dismiss();
        }
        ReadingChatRewardRouterInput readingChatRewardRouterInput2 = this.router;
        if (readingChatRewardRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            readingChatRewardRouterInput = readingChatRewardRouterInput2;
        }
        readingChatRewardRouterInput.closeRepeatWithGuidedSpeaking();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayGuidedSpeakingButtons() {
        final ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.guidedChatButton.setVisibility(0);
        activityChatRewardBinding.skipTextView.setVisibility(0);
        LinearLayout guidedChatButton = activityChatRewardBinding.guidedChatButton;
        Intrinsics.checkNotNullExpressionValue(guidedChatButton, "guidedChatButton");
        LinearLayout linearLayout = guidedChatButton;
        if (linearLayout.isLaidOut() && !linearLayout.isLayoutRequested()) {
            getMainHandler().postDelayed(new ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1(this, activityChatRewardBinding), 750L);
        } else {
            linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity$displayGuidedSpeakingButtons$lambda$0$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    ReadingChatRewardActivity.this.getMainHandler().postDelayed(new ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1(ReadingChatRewardActivity.this, activityChatRewardBinding), 750L);
                }
            });
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput
    public void displayContinueButton() {
        ActivityChatRewardBinding activityChatRewardBinding = this.binding;
        if (activityChatRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatRewardBinding = null;
        }
        activityChatRewardBinding.continueButton.setVisibility(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
    }
}
