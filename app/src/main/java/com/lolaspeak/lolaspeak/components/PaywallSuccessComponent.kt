package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.databinding.PaywallSuccessLayoutBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallSuccessComponent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0003J\b\u0010\u0017\u001a\u00020\u000eH\u0002J\u0014\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0014\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u000eH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PaywallSuccessComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallSuccessLayoutBinding;", "onStartButtonClickListener", "Lkotlin/Function0;", "", "onVideoCompletionListener", "exoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "setupListeners", "setupExoPlayer", "videoUri", "Landroid/net/Uri;", "scaleVideoToFit", "releasePlayer", "setOnStartButtonClickListener", "listener", "setOnVideoCompletionListener", "showSuccessScreen", "successVideoUrl", "", "onDetachedFromWindow", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaywallSuccessComponent extends ConstraintLayout {
    private final PaywallSuccessLayoutBinding binding;
    private ExoPlayer exoPlayer;
    private Function0<Unit> onStartButtonClickListener;
    private Function0<Unit> onVideoCompletionListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallSuccessComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaywallSuccessComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallSuccessComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PaywallSuccessLayoutBinding inflate = PaywallSuccessLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setupListeners();
    }

    public /* synthetic */ PaywallSuccessComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void setupListeners() {
        Button button = this.binding.startButton;
        BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        button.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        this.binding.startButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.PaywallSuccessComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallSuccessComponent.setupListeners$lambda$0(PaywallSuccessComponent.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$0(PaywallSuccessComponent paywallSuccessComponent, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        paywallSuccessComponent.releasePlayer();
        paywallSuccessComponent.setVisibility(8);
        Function0<Unit> function0 = paywallSuccessComponent.onStartButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void setupExoPlayer(Uri videoUri) {
        releasePlayer();
        ExoPlayerFactory exoPlayerFactory = ExoPlayerFactory.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ExoPlayer create = exoPlayerFactory.create(context);
        create.setVideoSurfaceView(this.binding.successVideoView);
        create.setRepeatMode(0);
        create.setPlayWhenReady(true);
        create.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.components.PaywallSuccessComponent$setupExoPlayer$1$1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                PaywallSuccessLayoutBinding paywallSuccessLayoutBinding;
                Function0 function0;
                if (playbackState == 3) {
                    PaywallSuccessComponent.this.scaleVideoToFit();
                    paywallSuccessLayoutBinding = PaywallSuccessComponent.this.binding;
                    FrameLayout successLoader = paywallSuccessLayoutBinding.successLoader;
                    Intrinsics.checkNotNullExpressionValue(successLoader, "successLoader");
                    successLoader.setVisibility(8);
                    return;
                }
                if (playbackState != 4) {
                    return;
                }
                PaywallSuccessComponent.this.setVisibility(8);
                function0 = PaywallSuccessComponent.this.onVideoCompletionListener;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlayerError(PlaybackException error) {
                PaywallSuccessLayoutBinding paywallSuccessLayoutBinding;
                PaywallSuccessLayoutBinding paywallSuccessLayoutBinding2;
                Intrinsics.checkNotNullParameter(error, "error");
                paywallSuccessLayoutBinding = PaywallSuccessComponent.this.binding;
                SurfaceView successVideoView = paywallSuccessLayoutBinding.successVideoView;
                Intrinsics.checkNotNullExpressionValue(successVideoView, "successVideoView");
                successVideoView.setVisibility(8);
                paywallSuccessLayoutBinding2 = PaywallSuccessComponent.this.binding;
                FrameLayout successLoader = paywallSuccessLayoutBinding2.successLoader;
                Intrinsics.checkNotNullExpressionValue(successLoader, "successLoader");
                successLoader.setVisibility(8);
            }

            @Override // androidx.media3.common.Player.Listener
            public void onVideoSizeChanged(VideoSize videoSize) {
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                PaywallSuccessComponent.this.scaleVideoToFit();
            }
        });
        create.setMediaItem(MediaItem.fromUri(videoUri));
        create.prepare();
        this.exoPlayer = create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scaleVideoToFit() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer == null) {
            return;
        }
        Format videoFormat = exoPlayer.getVideoFormat();
        int i = videoFormat != null ? videoFormat.width : 1080;
        Format videoFormat2 = exoPlayer.getVideoFormat();
        int i2 = videoFormat2 != null ? videoFormat2.height : 1920;
        if (this.binding.successVideoView.getWidth() <= 0 || this.binding.successVideoView.getHeight() <= 0) {
            return;
        }
        float width = (i / i2) / (this.binding.successVideoView.getWidth() / this.binding.successVideoView.getHeight());
        if (width >= 1.0f) {
            this.binding.successVideoView.setScaleX(width);
            this.binding.successVideoView.setScaleY(1.0f);
        } else {
            this.binding.successVideoView.setScaleX(1.0f);
            this.binding.successVideoView.setScaleY(1.0f / width);
        }
    }

    private final void releasePlayer() {
        ExoPlayer exoPlayer = this.exoPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
            exoPlayer.release();
        }
        this.exoPlayer = null;
    }

    public final void setOnStartButtonClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onStartButtonClickListener = listener;
    }

    public final void setOnVideoCompletionListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onVideoCompletionListener = listener;
    }

    public final void showSuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        setVisibility(0);
        if (successVideoUrl.length() > 0) {
            this.binding.successLoaderProgress.setIndeterminate(true);
            FrameLayout successLoader = this.binding.successLoader;
            Intrinsics.checkNotNullExpressionValue(successLoader, "successLoader");
            successLoader.setVisibility(0);
            SurfaceView successVideoView = this.binding.successVideoView;
            Intrinsics.checkNotNullExpressionValue(successVideoView, "successVideoView");
            successVideoView.setVisibility(0);
            setupExoPlayer(Uri.parse(successVideoUrl));
            return;
        }
        FrameLayout successLoader2 = this.binding.successLoader;
        Intrinsics.checkNotNullExpressionValue(successLoader2, "successLoader");
        successLoader2.setVisibility(8);
        this.binding.successLoaderProgress.setIndeterminate(false);
        SurfaceView successVideoView2 = this.binding.successVideoView;
        Intrinsics.checkNotNullExpressionValue(successVideoView2, "successVideoView");
        successVideoView2.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        releasePlayer();
    }
}
