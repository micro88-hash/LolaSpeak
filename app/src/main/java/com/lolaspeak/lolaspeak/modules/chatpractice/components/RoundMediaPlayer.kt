package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.RoundMediaPlayerBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: RoundMediaPlayer.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 =2\u00020\u0001:\u0002<=B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016J\u0014\u0010\u001f\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010!\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0014\u0010\"\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ+\u0010#\u001a\u00020\u00102#\u0010 \u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014J(\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0014J \u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u0006\u0010-\u001a\u00020\u0010J\u0016\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u001cJ\u0006\u00104\u001a\u00020\u0010J\u0006\u00105\u001a\u00020\u0010J\u000e\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0015J\u0006\u00108\u001a\u00020\u0010J\u0006\u00109\u001a\u00020\u0010J\u0006\u0010:\u001a\u00020\u0010J\b\u0010;\u001a\u00020\u0010H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00101\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b1\u00103¨\u0006>"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/RoundMediaPlayer;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/RoundMediaPlayerBinding;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "onPlayListener", "Lkotlin/Function0;", "", "onPauseListener", "onCompleteListener", "onPositionListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "onClickListener", "Landroid/view/View$OnClickListener;", "currentMediaType", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/RoundMediaPlayer$MediaType;", "setOnClickListener", "l", "setOnPlayListener", "listener", "setOnPauseListener", "setOnCompleteListener", "setOnPositionListener", "onSizeChanged", "w", "h", "oldw", "oldh", "setCoverImage", "cover", "", "complete", "setAudioCoverImage", "setMediaItem", "source", "mediaType", "isPlaying", "", "()Z", "play", "pause", "setPlaybackSpeed", "speed", "showCoverImage", "showPauseOverlay", "stop", "getCurrentPlayerPosition", "MediaType", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RoundMediaPlayer extends CardView {
    private static final long POLL_INTERVAL_MS = 40;
    private final RoundMediaPlayerBinding binding;
    private MediaType currentMediaType;
    private View.OnClickListener onClickListener;
    private Function0<Unit> onCompleteListener;
    private Function0<Unit> onPauseListener;
    private Function0<Unit> onPlayListener;
    private Function1<? super Float, Unit> onPositionListener;
    private ExoPlayer player;

    /* compiled from: RoundMediaPlayer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundMediaPlayer(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundMediaPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundMediaPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final RoundMediaPlayerBinding inflate = RoundMediaPlayerBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.currentMediaType = MediaType.VIDEO;
        setCardElevation(0.0f);
        setRadius(UIHelper.dip2px(context, 2000.0f));
        setCardBackgroundColor(0);
        inflate.playerTextureView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RoundMediaPlayer.lambda$0$0(RoundMediaPlayer.this, inflate, view);
            }
        });
        CircularProgressIndicator circularProgressIndicator = inflate.playerProgress;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        circularProgressIndicator.setIndicatorDirection(ResourcesExtKt.isRtl(resources) ? 1 : 0);
        inflate.pauseOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RoundMediaPlayer.lambda$0$1(RoundMediaPlayerBinding.this, this, view);
            }
        });
        inflate.audioAnimation.setAnimation("ChatAudioWave.json");
        inflate.audioAnimation.setRepeatMode(1);
        inflate.audioAnimation.setRepeatCount(-1);
        if (isInEditMode()) {
            return;
        }
        ExoPlayer build = new ExoPlayer.Builder(context).build();
        this.player = build;
        Intrinsics.checkNotNull(build);
        build.setVideoTextureView(inflate.playerTextureView);
        ExoPlayer exoPlayer = this.player;
        Intrinsics.checkNotNull(exoPlayer);
        exoPlayer.addListener(new RoundMediaPlayer$1$3(this, inflate));
    }

    public /* synthetic */ RoundMediaPlayer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    static final void lambda$0$0(RoundMediaPlayer roundMediaPlayer, RoundMediaPlayerBinding roundMediaPlayerBinding, View view) {
        ExoPlayer exoPlayer = roundMediaPlayer.player;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            TextureView playerTextureView = roundMediaPlayerBinding.playerTextureView;
            Intrinsics.checkNotNullExpressionValue(playerTextureView, "playerTextureView");
            ViewExtKt.performHapticFeedback(playerTextureView);
            roundMediaPlayer.pause();
            return;
        }
        View.OnClickListener onClickListener = roundMediaPlayer.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(roundMediaPlayer);
        }
    }

    static final void lambda$0$1(RoundMediaPlayerBinding roundMediaPlayerBinding, RoundMediaPlayer roundMediaPlayer, View view) {
        FrameLayout pauseOverlay = roundMediaPlayerBinding.pauseOverlay;
        Intrinsics.checkNotNullExpressionValue(pauseOverlay, "pauseOverlay");
        ViewExtKt.performHapticFeedback(pauseOverlay);
        roundMediaPlayer.play();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        this.onClickListener = l;
    }

    public final void setOnPlayListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPlayListener = listener;
    }

    public final void setOnPauseListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPauseListener = listener;
    }

    public final void setOnCompleteListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onCompleteListener = listener;
    }

    public final void setOnPositionListener(Function1<? super Float, Unit> listener) {
        this.onPositionListener = listener;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.binding.playerProgress.setIndicatorSize(w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setCoverImage$default(RoundMediaPlayer roundMediaPlayer, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        roundMediaPlayer.setCoverImage(str, function0);
    }

    public final void setCoverImage(String cover, Function0<Unit> complete) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        ImageView coverImage = this.binding.coverImage;
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
        new DownloadImageTask(coverImage).execute(cover, complete);
        this.binding.audioAnimation.setVisibility(4);
        this.binding.audioAnimation.pauseAnimation();
    }

    public final void setAudioCoverImage() {
        this.binding.coverImage.setImageResource(R.drawable.chat_user_audio_cover);
        this.binding.audioAnimation.setVisibility(4);
        this.binding.audioAnimation.pauseAnimation();
    }

    public final void setMediaItem(String source, MediaType mediaType) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.currentMediaType = mediaType;
        int i = WhenMappings.$EnumSwitchMapping$0[mediaType.ordinal()];
        if (i == 1) {
            this.binding.pauseOverlayBackground.setVisibility(8);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.pauseOverlayBackground.setVisibility(0);
        }
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(source));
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
    }

    public final boolean isPlaying() {
        ExoPlayer exoPlayer = this.player;
        return exoPlayer != null && exoPlayer.isPlaying();
    }

    public final void play() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 == null || !exoPlayer2.isPlaying()) {
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null && exoPlayer3.getPlaybackState() == 4 && (exoPlayer = this.player) != null) {
                exoPlayer.seekTo(0L);
            }
            ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 != null) {
                exoPlayer4.play();
            }
            FrameLayout pauseOverlay = this.binding.pauseOverlay;
            Intrinsics.checkNotNullExpressionValue(pauseOverlay, "pauseOverlay");
            ViewExtKt.gone$default(pauseOverlay, false, 0L, 3, null);
            CircularProgressIndicator playerProgress = this.binding.playerProgress;
            Intrinsics.checkNotNullExpressionValue(playerProgress, "playerProgress");
            ViewExtKt.visible$default(playerProgress, false, 0L, 3, null);
            if (this.currentMediaType == MediaType.AUDIO) {
                this.binding.audioAnimation.setVisibility(0);
                this.binding.audioAnimation.playAnimation();
            }
        }
    }

    public final void pause() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null || !exoPlayer.isPlaying()) {
            return;
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.pause();
        }
        FrameLayout pauseOverlay = this.binding.pauseOverlay;
        Intrinsics.checkNotNullExpressionValue(pauseOverlay, "pauseOverlay");
        ViewExtKt.visible$default(pauseOverlay, false, 0L, 3, null);
        this.binding.audioAnimation.pauseAnimation();
    }

    public final void setPlaybackSpeed(float speed) {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlaybackSpeed(speed);
        }
    }

    public final void showCoverImage() {
        this.binding.coverImage.setVisibility(0);
    }

    public final void showPauseOverlay() {
        FrameLayout pauseOverlay = this.binding.pauseOverlay;
        Intrinsics.checkNotNullExpressionValue(pauseOverlay, "pauseOverlay");
        ViewExtKt.visible$default(pauseOverlay, false, 0L, 3, null);
    }

    public final void stop() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        RoundMediaPlayerBinding roundMediaPlayerBinding = this.binding;
        roundMediaPlayerBinding.audioAnimation.setVisibility(4);
        roundMediaPlayerBinding.audioAnimation.pauseAnimation();
        FrameLayout pauseOverlay = roundMediaPlayerBinding.pauseOverlay;
        Intrinsics.checkNotNullExpressionValue(pauseOverlay, "pauseOverlay");
        ViewExtKt.gone$default(pauseOverlay, false, 0L, 2, null);
        CircularProgressIndicator playerProgress = roundMediaPlayerBinding.playerProgress;
        Intrinsics.checkNotNullExpressionValue(playerProgress, "playerProgress");
        ViewExtKt.gone$default(playerProgress, false, 0L, 2, null);
        roundMediaPlayerBinding.playerProgress.setProgress(0);
        showCoverImage();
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
                    CircularProgressIndicator circularProgressIndicator = this.binding.playerProgress;
                    ExoPlayer exoPlayer3 = this.player;
                    Intrinsics.checkNotNull(exoPlayer3);
                    float currentPosition = exoPlayer3.getCurrentPosition();
                    Intrinsics.checkNotNull(this.player);
                    circularProgressIndicator.setProgress(MathKt.roundToInt((currentPosition / r2.getDuration()) * 10000), true);
                    Function1<? super Float, Unit> function1 = this.onPositionListener;
                    if (function1 != null) {
                        Intrinsics.checkNotNull(this.player);
                        function1.invoke(Float.valueOf(r1.getCurrentPosition() / 1000.0f));
                    }
                    postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            RoundMediaPlayer.this.getCurrentPlayerPosition();
                        }
                    }, POLL_INTERVAL_MS);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RoundMediaPlayer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/RoundMediaPlayer$MediaType;", "", "<init>", "(Ljava/lang/String;I)V", "AUDIO", "VIDEO_URL", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MediaType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MediaType[] $VALUES;
        public static final MediaType AUDIO = new MediaType("AUDIO", 0);
        public static final MediaType VIDEO = new MediaType(ShareConstants.VIDEO_URL, 1);

        private static final /* synthetic */ MediaType[] $values() {
            return new MediaType[]{AUDIO, VIDEO};
        }

        public static EnumEntries<MediaType> getEntries() {
            return $ENTRIES;
        }

        public static MediaType valueOf(String str) {
            return (MediaType) Enum.valueOf(MediaType.class, str);
        }

        public static MediaType[] values() {
            return (MediaType[]) $VALUES.clone();
        }

        private MediaType(String str, int i) {
        }

        static {
            MediaType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
