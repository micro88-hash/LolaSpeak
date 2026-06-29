package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.ArcProgress;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.databinding.ChatAnswerComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent;
import com.sun.jna.Callback;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatAnswerComponent.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001:\u0001AB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u0014J\b\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020\u0019H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002J\u0018\u0010/\u001a\u00020\u00192\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002J\b\u00101\u001a\u00020\u0019H\u0002J\b\u00102\u001a\u00020\u0019H\u0002J\u0006\u00103\u001a\u00020\u0019J\u0014\u00104\u001a\u00020\u00192\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0014\u00106\u001a\u00020\u00192\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0014\u00107\u001a\u00020\u00192\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0014\u00108\u001a\u00020\u00192\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0006\u00109\u001a\u00020\u0019J\u0006\u0010:\u001a\u00020\u0019J\u0006\u0010;\u001a\u00020\u0019J\u000e\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020!J\u000e\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u0007J\u000e\u0010@\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u001eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006B"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/ChatAnswerComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatAnswerComponentBinding;", "yellowButtonBackground", "Landroid/graphics/drawable/Drawable;", "gradientButtonBackground", "actionButton", "Landroid/view/View;", "getActionButton", "()Landroid/view/View;", "scalingAmplitudeCirclesView", "Lcom/lolaspeak/lolaspeak/components/ScalingAmplitudeCirclesView;", "currentState", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/ChatAnswerComponent$State;", "onRecordingStartListener", "Lkotlin/Function0;", "", "onRecordingEndListener", "onSendListener", "onCancelListener", "dp24ToPx", "", "dp30ToPx", "actionAnimationActive", "", "actionAnimationAmplitude", "sendButtonRadiusDp", "showProgress", "getShowProgress", "()Z", "setShowProgress", "(Z)V", "setAmplitudeVisualizerView", "view", "actionButtonClicked", "setRecordingState", "setRecordedState", "setPreparingResultsState", "setIdleState", Callback.METHOD_NAME, "setSentState", "setWaitingState", "recordingIsReadyToSend", "onStart", "listener", "onEnd", "onSend", "onCancel", "setRecordingFinished", "resetInitialState", "showWaitingState", "onUserIsSpeaking", "isSpeaking", "updateUserSpeechAmplitude", "value", "updateArcProgress", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatAnswerComponent extends ConstraintLayout {
    private boolean actionAnimationActive;
    private boolean actionAnimationAmplitude;
    private final ChatAnswerComponentBinding binding;
    private State currentState;
    private final float dp24ToPx;
    private final float dp30ToPx;
    private final Drawable gradientButtonBackground;
    private Function0<Unit> onCancelListener;
    private Function0<Unit> onRecordingEndListener;
    private Function0<Unit> onRecordingStartListener;
    private Function0<Unit> onSendListener;
    private ScalingAmplitudeCirclesView scalingAmplitudeCirclesView;
    private float sendButtonRadiusDp;
    private boolean showProgress;
    private final Drawable yellowButtonBackground;

    /* compiled from: ChatAnswerComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.RECORDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.PREPARING_RESULTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.RECORDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.SENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[State.WAITING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatAnswerComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatAnswerComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAnswerComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final ChatAnswerComponentBinding inflate = ChatAnswerComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.yellowButtonBackground = BackgroundFactory.INSTANCE.primaryButton(context, 40.0f, 2.0f);
        this.gradientButtonBackground = BackgroundFactory.INSTANCE.gradientButton(context, 40.0f, 1.0f);
        this.currentState = State.IDLE;
        this.sendButtonRadiusDp = 24.0f;
        setClipChildren(false);
        setClipToPadding(false);
        this.dp24ToPx = UIHelper.dip2px(context, 24.0f);
        this.dp30ToPx = UIHelper.dip2px(context, 30.0f);
        int dip2px = UIHelper.dip2px(context, 48.0f);
        int[] ChatAnswerComponent = R.styleable.ChatAnswerComponent;
        Intrinsics.checkNotNullExpressionValue(ChatAnswerComponent, "ChatAnswerComponent");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ChatAnswerComponent, 0, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ChatAnswerComponent_sendButtonSize, dip2px);
        this.sendButtonRadiusDp = UIHelper.px2dip(context, dimensionPixelSize) / 2.0f;
        obtainStyledAttributes.recycle();
        View view = inflate.sendButton;
        ViewGroup.LayoutParams layoutParams = inflate.sendButton.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        view.setLayoutParams(layoutParams);
        inflate.sendButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(context, this.sendButtonRadiusDp, 2.0f));
        inflate.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatAnswerComponent.this.setSentState();
            }
        });
        inflate.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatAnswerComponent.this.actionButtonClicked();
            }
        });
        inflate.actionButton.setOnTouchListener(new LongTapAndReleaseListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent$2$4
            @Override // com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
            public void onActionStart() {
                ChatAnswerComponent.State state;
                state = ChatAnswerComponent.this.currentState;
                if (state == ChatAnswerComponent.State.IDLE) {
                    ChatAnswerComponent.this.setRecordingState();
                }
            }

            @Override // com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
            public void onActionEnd() {
                ChatAnswerComponent.State state;
                state = ChatAnswerComponent.this.currentState;
                if (state == ChatAnswerComponent.State.RECORDING) {
                    ChatAnswerComponent.this.setPreparingResultsState();
                }
            }
        });
        inflate.actionAnimation.setAnimation("DancingDots_Black.json");
        inflate.actionAnimation.setRepeatMode(1);
        inflate.actionAnimation.setRepeatCount(-1);
        inflate.actionAnimation.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent$2$5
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
                boolean z2;
                Intrinsics.checkNotNullParameter(animator, "animator");
                z = ChatAnswerComponent.this.actionAnimationActive;
                if (z) {
                    inflate.actionAnimation.setAnimation("Amplitude_Black.json");
                } else {
                    inflate.actionAnimation.setAnimation("DancingDots_Black.json");
                }
                ChatAnswerComponent chatAnswerComponent = ChatAnswerComponent.this;
                z2 = chatAnswerComponent.actionAnimationActive;
                chatAnswerComponent.actionAnimationAmplitude = z2;
                inflate.actionAnimation.playAnimation();
            }
        });
        inflate.actionAnimation.playAnimation();
    }

    public /* synthetic */ ChatAnswerComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final View getActionButton() {
        ConstraintLayout actionButton = this.binding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        return actionButton;
    }

    public final boolean getShowProgress() {
        return this.showProgress;
    }

    public final void setShowProgress(boolean z) {
        this.showProgress = z;
    }

    public final void setAmplitudeVisualizerView(ScalingAmplitudeCirclesView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.scalingAmplitudeCirclesView = view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void actionButtonClicked() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()]) {
            case 1:
                setRecordingState();
                return;
            case 2:
                setPreparingResultsState();
                return;
            case 3:
            case 5:
            case 6:
                return;
            case 4:
                setIdleState(this.onCancelListener);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRecordingState() {
        this.currentState = State.RECORDING;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        ViewExtKt.performHapticFeedback(actionButton);
        chatAnswerComponentBinding.actionButton.setBackground(this.gradientButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(8);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(8);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(8);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(0);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(8);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.startAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(this.showProgress ? 0 : 8);
        Function0<Unit> function0 = this.onRecordingStartListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setRecordedState() {
        this.currentState = State.RECORDED;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        ViewExtKt.performHapticFeedback(actionButton);
        chatAnswerComponentBinding.actionButton.setBackground(this.gradientButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(8);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(8);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(0);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(4);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(0);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.stopAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(8);
        Function0<Unit> function0 = this.onRecordingEndListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPreparingResultsState() {
        this.currentState = State.PREPARING_RESULTS;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        ViewExtKt.performHapticFeedback(actionButton);
        chatAnswerComponentBinding.actionButton.setBackground(this.gradientButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(8);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(0);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(8);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(4);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(8);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.stopAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(8);
        Function0<Unit> function0 = this.onRecordingEndListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setIdleState(Function0<Unit> callback) {
        this.currentState = State.IDLE;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        if (callback != null) {
            ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
            Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
            ViewExtKt.performHapticFeedback(actionButton);
        }
        chatAnswerComponentBinding.actionButton.setBackground(this.yellowButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(0);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(8);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(8);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(4);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(8);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.stopAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(8);
        if (callback != null) {
            callback.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSentState() {
        this.currentState = State.SENT;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        ViewExtKt.performHapticFeedback(actionButton);
        chatAnswerComponentBinding.actionButton.setBackground(this.yellowButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(0);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(8);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(8);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(4);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(8);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.stopAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(8);
        Function0<Unit> function0 = this.onSendListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setWaitingState() {
        this.currentState = State.WAITING;
        ChatAnswerComponentBinding chatAnswerComponentBinding = this.binding;
        ConstraintLayout actionButton = chatAnswerComponentBinding.actionButton;
        Intrinsics.checkNotNullExpressionValue(actionButton, "actionButton");
        ViewExtKt.performHapticFeedback(actionButton);
        chatAnswerComponentBinding.actionButton.setBackground(this.gradientButtonBackground);
        ImageView actionIconMic = chatAnswerComponentBinding.actionIconMic;
        Intrinsics.checkNotNullExpressionValue(actionIconMic, "actionIconMic");
        actionIconMic.setVisibility(8);
        ProgressBar actionIconProgress = chatAnswerComponentBinding.actionIconProgress;
        Intrinsics.checkNotNullExpressionValue(actionIconProgress, "actionIconProgress");
        actionIconProgress.setVisibility(0);
        ImageView actionIconCancel = chatAnswerComponentBinding.actionIconCancel;
        Intrinsics.checkNotNullExpressionValue(actionIconCancel, "actionIconCancel");
        actionIconCancel.setVisibility(8);
        LottieAnimationView actionAnimation = chatAnswerComponentBinding.actionAnimation;
        Intrinsics.checkNotNullExpressionValue(actionAnimation, "actionAnimation");
        actionAnimation.setVisibility(4);
        View sendButton = chatAnswerComponentBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        sendButton.setVisibility(8);
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.stopAnimation();
        }
        chatAnswerComponentBinding.arcProgress.setProgress(0.0f);
        ArcProgress arcProgress = chatAnswerComponentBinding.arcProgress;
        Intrinsics.checkNotNullExpressionValue(arcProgress, "arcProgress");
        arcProgress.setVisibility(8);
    }

    public final void recordingIsReadyToSend() {
        setRecordedState();
    }

    public final void onStart(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRecordingStartListener = listener;
    }

    public final void onEnd(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onRecordingEndListener = listener;
    }

    public final void onSend(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSendListener = listener;
    }

    public final void onCancel(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCancelListener = listener;
    }

    public final void setRecordingFinished() {
        if (this.currentState == State.RECORDING) {
            setPreparingResultsState();
        }
    }

    public final void resetInitialState() {
        setIdleState(null);
    }

    public final void showWaitingState() {
        setWaitingState();
    }

    public final void onUserIsSpeaking(boolean isSpeaking) {
        if (!isSpeaking || this.actionAnimationAmplitude) {
            return;
        }
        this.actionAnimationAmplitude = true;
        this.binding.actionAnimation.setAnimation("Amplitude_Black.json");
        this.binding.actionAnimation.playAnimation();
    }

    public final void updateUserSpeechAmplitude(int value) {
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this.scalingAmplitudeCirclesView;
        if (scalingAmplitudeCirclesView != null) {
            scalingAmplitudeCirclesView.setAmplitude(value);
        }
    }

    public final void updateArcProgress(float value) {
        this.binding.arcProgress.setProgress(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ChatAnswerComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/ChatAnswerComponent$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "RECORDING", "PREPARING_RESULTS", "RECORDED", "SENT", "WAITING", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State RECORDING = new State("RECORDING", 1);
        public static final State PREPARING_RESULTS = new State("PREPARING_RESULTS", 2);
        public static final State RECORDED = new State("RECORDED", 3);
        public static final State SENT = new State("SENT", 4);
        public static final State WAITING = new State("WAITING", 5);

        private static final /* synthetic */ State[] $values() {
            return new State[]{IDLE, RECORDING, PREPARING_RESULTS, RECORDED, SENT, WAITING};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
