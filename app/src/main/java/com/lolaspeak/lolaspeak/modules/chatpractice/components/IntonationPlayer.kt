package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.IntonationPlayerBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: IntonationPlayer.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u000eJ\b\u0010\u001e\u001a\u00020\u000eH\u0014J\u0014\u0010\u001f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/IntonationPlayer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/IntonationPlayerBinding;", "onAudioPlayListener", "Lkotlin/Function0;", "", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "valueAnimator", "Landroid/animation/ValueAnimator;", "progressHandler", "Landroid/os/Handler;", "getCurrentPlayerPosition", "toggleAudio", "playAudio", "stopAudio", "setData", "audioSource", "", "imageSource", "clear", "onDetachedFromWindow", "onAudioPlay", "listener", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class IntonationPlayer extends ConstraintLayout {
    private static final long POLL_INTERVAL_MS = 20;
    private final IntonationPlayerBinding binding;
    private Function0<Unit> onAudioPlayListener;
    private ExoPlayer player;
    private final Handler progressHandler;
    private ValueAnimator valueAnimator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntonationPlayer(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntonationPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntonationPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        IntonationPlayerBinding inflate = IntonationPlayerBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.progressHandler = new Handler(Looper.getMainLooper());
        inflate.playButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IntonationPlayer.this.toggleAudio();
            }
        });
        int[] IntonationPlayer = R.styleable.IntonationPlayer;
        Intrinsics.checkNotNullExpressionValue(IntonationPlayer, "IntonationPlayer");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IntonationPlayer, i, 0);
        inflate.progressIndicatorView.setBackground(obtainStyledAttributes.getDrawable(R.styleable.IntonationPlayer_indicatorDrawable));
        obtainStyledAttributes.recycle();
        if (isInEditMode()) {
            return;
        }
        ExoPlayer build = new ExoPlayer.Builder(context).build();
        this.player = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer.3
            @Override // androidx.media3.common.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                if (isPlaying) {
                    IntonationPlayer.this.getCurrentPlayerPosition();
                    return;
                }
                IntonationPlayer.this.progressHandler.removeCallbacksAndMessages(null);
                ValueAnimator valueAnimator = IntonationPlayer.this.valueAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                IntonationPlayer.this.valueAnimator = null;
                IntonationPlayer.this.binding.playButton.setImageResource(R.drawable.ic_play_intonation);
                IntonationPlayer.this.binding.intonationImageProgress.setImageLevel(0);
                IntonationPlayer.this.binding.progressIndicatorView.setScaleX(0.0f);
            }
        });
    }

    public /* synthetic */ IntonationPlayer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getCurrentPlayerPosition() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            Intrinsics.checkNotNull(exoPlayer);
            if (exoPlayer.isPlaying()) {
                ExoPlayer exoPlayer2 = this.player;
                Intrinsics.checkNotNull(exoPlayer2);
                if (exoPlayer2.getDuration() > 0) {
                    ExoPlayer exoPlayer3 = this.player;
                    Intrinsics.checkNotNull(exoPlayer3);
                    if (exoPlayer3.getCurrentPosition() > 0 && this.valueAnimator == null) {
                        ExoPlayer exoPlayer4 = this.player;
                        Intrinsics.checkNotNull(exoPlayer4);
                        long duration = exoPlayer4.getDuration();
                        ExoPlayer exoPlayer5 = this.player;
                        Intrinsics.checkNotNull(exoPlayer5);
                        long currentPosition = duration - exoPlayer5.getCurrentPosition();
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        this.valueAnimator = ofFloat;
                        Intrinsics.checkNotNull(ofFloat);
                        ofFloat.setInterpolator(new LinearInterpolator());
                        ValueAnimator valueAnimator = this.valueAnimator;
                        Intrinsics.checkNotNull(valueAnimator);
                        valueAnimator.setDuration(currentPosition);
                        ValueAnimator valueAnimator2 = this.valueAnimator;
                        Intrinsics.checkNotNull(valueAnimator2);
                        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer$$ExternalSyntheticLambda0
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                                IntonationPlayer.getCurrentPlayerPosition$lambda$0(IntonationPlayer.this, valueAnimator3);
                            }
                        });
                        ValueAnimator valueAnimator3 = this.valueAnimator;
                        Intrinsics.checkNotNull(valueAnimator3);
                        valueAnimator3.start();
                        return;
                    }
                    this.progressHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            IntonationPlayer.this.getCurrentPlayerPosition();
                        }
                    }, 20L);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentPlayerPosition$lambda$0(IntonationPlayer intonationPlayer, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        int roundToInt = MathKt.roundToInt(10000 * floatValue);
        intonationPlayer.binding.progressIndicatorView.setScaleX(floatValue);
        intonationPlayer.binding.intonationImageProgress.setImageLevel(roundToInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleAudio() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            stopAudio();
        } else {
            playAudio();
        }
    }

    private final void playAudio() {
        Function0<Unit> function0 = this.onAudioPlayListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.binding.playButton.setImageResource(R.drawable.ic_stop_intonation);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.seekTo(0L);
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.play();
        }
    }

    public final void stopAudio() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    public final void clear() {
        this.binding.intonationImage.setImageResource(R.color.transparent);
        this.binding.intonationImageProgress.setImageResource(R.color.transparent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.valueAnimator = null;
    }

    public final void onAudioPlay(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAudioPlayListener = listener;
    }

    public final void setData(String audioSource, String imageSource) {
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(audioSource));
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.prepare();
        }
        Glide.with(this).load(imageSource).into((RequestBuilder<Drawable>) new CustomTarget<Drawable>() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer$setData$1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                IntonationPlayer.this.binding.intonationImage.setImageDrawable(resource);
                IntonationPlayer.this.binding.intonationImageProgress.setImageDrawable(new ClipDrawable(resource, GravityCompat.START, 1));
            }
        });
    }
}
