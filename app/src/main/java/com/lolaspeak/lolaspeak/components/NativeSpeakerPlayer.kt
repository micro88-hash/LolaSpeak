package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.databinding.NativeSpeakerPlayerBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader;
import io.sentry.Session;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import rm.com.audiowave.AudioWaveView;

/* compiled from: NativeSpeakerPlayer.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001:\u0001EB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010 \u001a\u00020\u001a2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018J\"\u0010\"\u001a\u00020\u001a2\b\b\u0001\u0010#\u001a\u00020\u00072\b\b\u0001\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\rJ\"\u0010&\u001a\u00020\u001a2\b\b\u0001\u0010#\u001a\u00020\u00072\b\b\u0001\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\rJ4\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\b\b\u0001\u0010#\u001a\u00020\u00072\b\b\u0001\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\rH\u0002J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0016J\u000e\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u0010J\u0016\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0010J\b\u00103\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020\u001aH\u0002J\b\u00105\u001a\u00020\u001aH\u0002J\b\u00106\u001a\u00020\u001aH\u0002J\b\u0010;\u001a\u00020\u001aH\u0002J\b\u0010<\u001a\u00020\u001aH\u0002J\b\u0010=\u001a\u00020\u001aH\u0002J\b\u0010>\u001a\u00020\u001aH\u0002J\u0006\u0010?\u001a\u00020\u001aJ\u0006\u0010@\u001a\u00020\u001aJ\b\u0010A\u001a\u00020\u001aH\u0002J\b\u0010B\u001a\u00020\u001aH\u0002J\b\u0010C\u001a\u00020\u001aH\u0002J\u0006\u0010D\u001a\u00020\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0019@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b9\u0010:¨\u0006F"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/NativeSpeakerPlayer;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/NativeSpeakerPlayerBinding;", "requestedProgress", "", "Ljava/lang/Float;", "localAudioPath", "", "audioBytes", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "progressTimer", "Ljava/util/Timer;", "onPlayerStateChanged", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/components/NativeSpeakerPlayer$PlayerState;", "", "isReady", "Ljava/util/concurrent/atomic/AtomicBoolean;", "playRequested", "scope", "Lkotlinx/coroutines/CoroutineScope;", "setOnPlayerStateChanged", "listener", "setNormalPlaybackButtonIcons", "playResId", "stopResId", "alpha", "setSlowPlaybackButtonIcons", "setPlaybackButtonIcons", "buttonPlay", "Landroid/widget/ImageButton;", "buttonStop", "setEnabled", "enabled", "", "setAudioUrl", "audioUrl", "setTtsData", "text", "voice", "onAudioReady", "setupWaveView", "setupButtons", "setupMediaPlayer", "value", "currentState", "setCurrentState", "(Lcom/lolaspeak/lolaspeak/components/NativeSpeakerPlayer$PlayerState;)V", "applyPlayingNormallyState", "applyPlayingSlowlyState", "applyRequestedProgress", "applyPausedState", "play", "stop", "applyStoppedState", "startReportingProgress", "stopReportingProgress", "releaseResources", "PlayerState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NativeSpeakerPlayer extends ConstraintLayout {
    private byte[] audioBytes;
    private final NativeSpeakerPlayerBinding binding;
    private PlayerState currentState;
    private final AtomicBoolean isReady;
    private String localAudioPath;
    private MediaPlayer mediaPlayer;
    private Function1<? super PlayerState, Unit> onPlayerStateChanged;
    private final AtomicBoolean playRequested;
    private Timer progressTimer;
    private Float requestedProgress;
    private final CoroutineScope scope;

    /* compiled from: NativeSpeakerPlayer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerState.values().length];
            try {
                iArr[PlayerState.PLAYING_NORMALLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerState.PLAYING_SLOWLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerState.PAUSED_IN_NORMAL_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerState.PAUSED_IN_SLOW_MODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlayerState.STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeSpeakerPlayer(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeSpeakerPlayer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupMediaPlayer$lambda$1(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeSpeakerPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        NativeSpeakerPlayerBinding inflate = NativeSpeakerPlayerBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.localAudioPath = "";
        this.progressTimer = new Timer();
        this.isReady = new AtomicBoolean(false);
        this.playRequested = new AtomicBoolean(false);
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        inflate.waveView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda10
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean _init_$lambda$0;
                _init_$lambda$0 = NativeSpeakerPlayer._init_$lambda$0(NativeSpeakerPlayer.this, view, motionEvent);
                return _init_$lambda$0;
            }
        });
        this.currentState = PlayerState.STOPPED;
    }

    public /* synthetic */ NativeSpeakerPlayer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(NativeSpeakerPlayer nativeSpeakerPlayer, View view, MotionEvent motionEvent) {
        nativeSpeakerPlayer.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public final void setOnPlayerStateChanged(Function1<? super PlayerState, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onPlayerStateChanged = listener;
    }

    public final void setNormalPlaybackButtonIcons(int playResId, int stopResId, float alpha) {
        ImageButton normalPlaybackButtonPlay = this.binding.normalPlaybackButtonPlay;
        Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonPlay, "normalPlaybackButtonPlay");
        ImageButton normalPlaybackButtonStop = this.binding.normalPlaybackButtonStop;
        Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonStop, "normalPlaybackButtonStop");
        setPlaybackButtonIcons(normalPlaybackButtonPlay, normalPlaybackButtonStop, playResId, stopResId, alpha);
    }

    public final void setSlowPlaybackButtonIcons(int playResId, int stopResId, float alpha) {
        ImageButton slowPlaybackButtonPlay = this.binding.slowPlaybackButtonPlay;
        Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonPlay, "slowPlaybackButtonPlay");
        ImageButton slowPlaybackButtonStop = this.binding.slowPlaybackButtonStop;
        Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonStop, "slowPlaybackButtonStop");
        setPlaybackButtonIcons(slowPlaybackButtonPlay, slowPlaybackButtonStop, playResId, stopResId, alpha);
    }

    private final void setPlaybackButtonIcons(ImageButton buttonPlay, ImageButton buttonStop, int playResId, int stopResId, float alpha) {
        buttonPlay.setAlpha(alpha);
        buttonPlay.setImageResource(playResId);
        buttonStop.setAlpha(alpha);
        buttonStop.setImageResource(stopResId);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setAlpha(enabled ? 1.0f : 0.5f);
        this.binding.waveView.setEnabled(enabled);
        this.binding.normalPlaybackButtonPlay.setEnabled(enabled);
        this.binding.normalPlaybackButtonStop.setEnabled(enabled);
        this.binding.slowPlaybackButtonPlay.setEnabled(enabled);
        this.binding.slowPlaybackButtonStop.setEnabled(enabled);
    }

    public final void setAudioUrl(final String audioUrl) {
        Intrinsics.checkNotNullParameter(audioUrl, "audioUrl");
        this.isReady.set(false);
        new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NativeSpeakerPlayer.setAudioUrl$lambda$0(audioUrl, this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAudioUrl$lambda$0(String str, final NativeSpeakerPlayer nativeSpeakerPlayer) {
        try {
            byte[] bytesFromUrl = SimpleFileDownloader.getBytesFromUrl(str);
            nativeSpeakerPlayer.audioBytes = bytesFromUrl;
            File createTempFile = File.createTempFile("pronunciation", ".wav");
            createTempFile.deleteOnExit();
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(bytesFromUrl);
            fileOutputStream.close();
            String absolutePath = createTempFile.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            nativeSpeakerPlayer.localAudioPath = absolutePath;
            nativeSpeakerPlayer.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    NativeSpeakerPlayer.this.onAudioReady();
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void setTtsData(String text, String voice) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        this.isReady.set(false);
        BuildersKt.launch(this.scope, null, null, new NativeSpeakerPlayer$setTtsData$1(this, text, voice, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAudioReady() {
        byte[] bArr = this.audioBytes;
        if (bArr != null) {
            AudioWaveView waveView = this.binding.waveView;
            Intrinsics.checkNotNullExpressionValue(waveView, "waveView");
            AudioWaveView.setRawData$default(waveView, bArr, null, 2, null);
        }
        if (this.localAudioPath.length() > 0) {
            setupMediaPlayer();
            setupButtons();
            setupWaveView();
        }
        this.isReady.set(true);
        if (this.playRequested.get()) {
            play();
        }
    }

    private final void setupWaveView() {
        this.binding.waveView.setOnStopTracking(new Function1() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = NativeSpeakerPlayer.setupWaveView$lambda$0(NativeSpeakerPlayer.this, ((Float) obj).floatValue());
                return unit;
            }
        });
        this.binding.waveView.setOnStartTracking(new Function1() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = NativeSpeakerPlayer.setupWaveView$lambda$1(NativeSpeakerPlayer.this, ((Float) obj).floatValue());
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupWaveView$lambda$0(NativeSpeakerPlayer nativeSpeakerPlayer, float f) {
        nativeSpeakerPlayer.requestedProgress = Float.valueOf(f);
        if (nativeSpeakerPlayer.currentState == PlayerState.PAUSED_IN_NORMAL_MODE) {
            nativeSpeakerPlayer.setCurrentState(PlayerState.PLAYING_NORMALLY);
        } else if (nativeSpeakerPlayer.currentState == PlayerState.PAUSED_IN_SLOW_MODE) {
            nativeSpeakerPlayer.setCurrentState(PlayerState.PLAYING_SLOWLY);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupWaveView$lambda$1(NativeSpeakerPlayer nativeSpeakerPlayer, float f) {
        if (nativeSpeakerPlayer.currentState == PlayerState.PLAYING_NORMALLY) {
            nativeSpeakerPlayer.setCurrentState(PlayerState.PAUSED_IN_NORMAL_MODE);
        } else if (nativeSpeakerPlayer.currentState == PlayerState.PLAYING_SLOWLY) {
            nativeSpeakerPlayer.setCurrentState(PlayerState.PAUSED_IN_SLOW_MODE);
        }
        return Unit.INSTANCE;
    }

    private final void setupButtons() {
        this.binding.normalPlaybackButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeSpeakerPlayer.setupButtons$lambda$0(NativeSpeakerPlayer.this, view);
            }
        });
        this.binding.normalPlaybackButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeSpeakerPlayer.setupButtons$lambda$1(NativeSpeakerPlayer.this, view);
            }
        });
        this.binding.slowPlaybackButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeSpeakerPlayer.setupButtons$lambda$2(NativeSpeakerPlayer.this, view);
            }
        });
        this.binding.slowPlaybackButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeSpeakerPlayer.setupButtons$lambda$3(NativeSpeakerPlayer.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$0(NativeSpeakerPlayer nativeSpeakerPlayer, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        nativeSpeakerPlayer.setCurrentState(PlayerState.PLAYING_NORMALLY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$1(NativeSpeakerPlayer nativeSpeakerPlayer, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        nativeSpeakerPlayer.setCurrentState(PlayerState.STOPPED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$2(NativeSpeakerPlayer nativeSpeakerPlayer, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        nativeSpeakerPlayer.setCurrentState(PlayerState.PLAYING_SLOWLY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupButtons$lambda$3(NativeSpeakerPlayer nativeSpeakerPlayer, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        nativeSpeakerPlayer.setCurrentState(PlayerState.STOPPED);
    }

    private final void setupMediaPlayer() {
        if (this.mediaPlayer == null) {
            this.mediaPlayer = new MediaPlayer();
        }
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda7
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    NativeSpeakerPlayer.setupMediaPlayer$lambda$0(NativeSpeakerPlayer.this, mediaPlayer2);
                }
            });
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$$ExternalSyntheticLambda8
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    boolean z;
                    z = NativeSpeakerPlayer.setupMediaPlayer$lambda$1(mediaPlayer3, i, i2);
                    return z;
                }
            });
        }
        MediaPlayer mediaPlayer3 = this.mediaPlayer;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        }
        try {
            MediaPlayer mediaPlayer4 = this.mediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setDataSource(this.localAudioPath);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMediaPlayer$lambda$0(NativeSpeakerPlayer nativeSpeakerPlayer, MediaPlayer mediaPlayer) {
        try {
            MediaPlayer mediaPlayer2 = nativeSpeakerPlayer.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
            }
            MediaPlayer mediaPlayer3 = nativeSpeakerPlayer.mediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setDataSource(nativeSpeakerPlayer.localAudioPath);
            }
        } catch (Exception unused) {
        }
        nativeSpeakerPlayer.setCurrentState(PlayerState.STOPPED);
    }

    private final void setCurrentState(PlayerState playerState) {
        int i = WhenMappings.$EnumSwitchMapping$0[playerState.ordinal()];
        if (i == 1) {
            applyPlayingNormallyState();
        } else if (i == 2) {
            applyPlayingSlowlyState();
        } else if (i == 3) {
            applyPausedState();
        } else if (i == 4) {
            applyPausedState();
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            applyStoppedState();
        }
        this.currentState = playerState;
        Function1<? super PlayerState, Unit> function1 = this.onPlayerStateChanged;
        if (function1 != null) {
            function1.invoke(playerState);
        }
    }

    private final void applyPlayingNormallyState() {
        applyStoppedState();
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.prepare();
            }
            applyRequestedProgress();
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                Intrinsics.checkNotNull(mediaPlayer2);
                mediaPlayer2.start();
                MediaPlayer mediaPlayer3 = this.mediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer3);
                MediaPlayer mediaPlayer4 = this.mediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer4);
                mediaPlayer3.setPlaybackParams(mediaPlayer4.getPlaybackParams().setSpeed(1.0f));
            }
            ImageButton normalPlaybackButtonPlay = this.binding.normalPlaybackButtonPlay;
            Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonPlay, "normalPlaybackButtonPlay");
            normalPlaybackButtonPlay.setVisibility(8);
            ImageButton normalPlaybackButtonStop = this.binding.normalPlaybackButtonStop;
            Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonStop, "normalPlaybackButtonStop");
            normalPlaybackButtonStop.setVisibility(0);
            ImageButton slowPlaybackButtonPlay = this.binding.slowPlaybackButtonPlay;
            Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonPlay, "slowPlaybackButtonPlay");
            slowPlaybackButtonPlay.setVisibility(0);
            ImageButton slowPlaybackButtonStop = this.binding.slowPlaybackButtonStop;
            Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonStop, "slowPlaybackButtonStop");
            slowPlaybackButtonStop.setVisibility(8);
            startReportingProgress();
        } catch (Exception unused) {
        }
    }

    private final void applyPlayingSlowlyState() {
        applyStoppedState();
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.prepare();
            }
            applyRequestedProgress();
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                Intrinsics.checkNotNull(mediaPlayer2);
                mediaPlayer2.start();
                MediaPlayer mediaPlayer3 = this.mediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer3);
                MediaPlayer mediaPlayer4 = this.mediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer4);
                mediaPlayer3.setPlaybackParams(mediaPlayer4.getPlaybackParams().setSpeed(0.5f));
            }
            ImageButton slowPlaybackButtonPlay = this.binding.slowPlaybackButtonPlay;
            Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonPlay, "slowPlaybackButtonPlay");
            slowPlaybackButtonPlay.setVisibility(8);
            ImageButton slowPlaybackButtonStop = this.binding.slowPlaybackButtonStop;
            Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonStop, "slowPlaybackButtonStop");
            slowPlaybackButtonStop.setVisibility(0);
            ImageButton normalPlaybackButtonPlay = this.binding.normalPlaybackButtonPlay;
            Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonPlay, "normalPlaybackButtonPlay");
            normalPlaybackButtonPlay.setVisibility(0);
            ImageButton normalPlaybackButtonStop = this.binding.normalPlaybackButtonStop;
            Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonStop, "normalPlaybackButtonStop");
            normalPlaybackButtonStop.setVisibility(8);
            startReportingProgress();
        } catch (Exception unused) {
        }
    }

    private final void applyRequestedProgress() {
        MediaPlayer mediaPlayer;
        if (this.requestedProgress == null || (mediaPlayer = this.mediaPlayer) == null) {
            return;
        }
        Intrinsics.checkNotNull(mediaPlayer);
        Float f = this.requestedProgress;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue() / 100;
        Intrinsics.checkNotNull(this.mediaPlayer);
        mediaPlayer.seekTo((int) (floatValue * r2.getDuration()));
        this.requestedProgress = null;
    }

    private final void applyPausedState() {
        stopReportingProgress();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public final void play() {
        if (this.isReady.get()) {
            this.playRequested.set(false);
            setCurrentState(PlayerState.PLAYING_NORMALLY);
        } else {
            this.playRequested.set(true);
        }
    }

    public final void stop() {
        this.requestedProgress = Float.valueOf(0.0f);
        applyStoppedState();
    }

    private final void applyStoppedState() {
        MediaPlayer mediaPlayer;
        stopReportingProgress();
        if (this.currentState != PlayerState.STOPPED && (mediaPlayer = this.mediaPlayer) != null) {
            mediaPlayer.stop();
        }
        this.binding.waveView.setProgress(0.0f);
        ImageButton slowPlaybackButtonPlay = this.binding.slowPlaybackButtonPlay;
        Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonPlay, "slowPlaybackButtonPlay");
        slowPlaybackButtonPlay.setVisibility(0);
        ImageButton slowPlaybackButtonStop = this.binding.slowPlaybackButtonStop;
        Intrinsics.checkNotNullExpressionValue(slowPlaybackButtonStop, "slowPlaybackButtonStop");
        slowPlaybackButtonStop.setVisibility(8);
        ImageButton normalPlaybackButtonPlay = this.binding.normalPlaybackButtonPlay;
        Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonPlay, "normalPlaybackButtonPlay");
        normalPlaybackButtonPlay.setVisibility(0);
        ImageButton normalPlaybackButtonStop = this.binding.normalPlaybackButtonStop;
        Intrinsics.checkNotNullExpressionValue(normalPlaybackButtonStop, "normalPlaybackButtonStop");
        normalPlaybackButtonStop.setVisibility(8);
    }

    private final void startReportingProgress() {
        stopReportingProgress();
        Timer timer = new Timer();
        this.progressTimer = timer;
        timer.schedule(new TimerTask() { // from class: com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer$startReportingProgress$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                MediaPlayer mediaPlayer;
                MediaPlayer mediaPlayer2;
                MediaPlayer mediaPlayer3;
                MediaPlayer mediaPlayer4;
                MediaPlayer mediaPlayer5;
                NativeSpeakerPlayerBinding nativeSpeakerPlayerBinding;
                mediaPlayer = NativeSpeakerPlayer.this.mediaPlayer;
                if (mediaPlayer != null) {
                    mediaPlayer2 = NativeSpeakerPlayer.this.mediaPlayer;
                    Intrinsics.checkNotNull(mediaPlayer2);
                    if (mediaPlayer2.isPlaying()) {
                        mediaPlayer3 = NativeSpeakerPlayer.this.mediaPlayer;
                        Intrinsics.checkNotNull(mediaPlayer3);
                        if (mediaPlayer3.getDuration() != 0) {
                            mediaPlayer4 = NativeSpeakerPlayer.this.mediaPlayer;
                            Intrinsics.checkNotNull(mediaPlayer4);
                            float currentPosition = mediaPlayer4.getCurrentPosition() * 100.0f;
                            mediaPlayer5 = NativeSpeakerPlayer.this.mediaPlayer;
                            Intrinsics.checkNotNull(mediaPlayer5);
                            float ceil = (float) Math.ceil(currentPosition / mediaPlayer5.getDuration());
                            if (ceil < 0.0f) {
                                ceil = 0.0f;
                            }
                            float f = ceil <= 100.0f ? ceil : 100.0f;
                            try {
                                nativeSpeakerPlayerBinding = NativeSpeakerPlayer.this.binding;
                                nativeSpeakerPlayerBinding.waveView.setProgress(f);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        }, 0L, 100L);
    }

    private final void stopReportingProgress() {
        this.progressTimer.cancel();
    }

    public final void releaseResources() {
        this.audioBytes = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            this.mediaPlayer = null;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: NativeSpeakerPlayer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/NativeSpeakerPlayer$PlayerState;", "", "<init>", "(Ljava/lang/String;I)V", "PLAYING_NORMALLY", "PLAYING_SLOWLY", "PAUSED_IN_NORMAL_MODE", "PAUSED_IN_SLOW_MODE", "STOPPED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PlayerState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PlayerState[] $VALUES;
        public static final PlayerState PLAYING_NORMALLY = new PlayerState("PLAYING_NORMALLY", 0);
        public static final PlayerState PLAYING_SLOWLY = new PlayerState("PLAYING_SLOWLY", 1);
        public static final PlayerState PAUSED_IN_NORMAL_MODE = new PlayerState("PAUSED_IN_NORMAL_MODE", 2);
        public static final PlayerState PAUSED_IN_SLOW_MODE = new PlayerState("PAUSED_IN_SLOW_MODE", 3);
        public static final PlayerState STOPPED = new PlayerState("STOPPED", 4);

        private static final /* synthetic */ PlayerState[] $values() {
            return new PlayerState[]{PLAYING_NORMALLY, PLAYING_SLOWLY, PAUSED_IN_NORMAL_MODE, PAUSED_IN_SLOW_MODE, STOPPED};
        }

        public static EnumEntries<PlayerState> getEntries() {
            return $ENTRIES;
        }

        public static PlayerState valueOf(String str) {
            return (PlayerState) Enum.valueOf(PlayerState.class, str);
        }

        public static PlayerState[] values() {
            return (PlayerState[]) $VALUES.clone();
        }

        private PlayerState(String str, int i) {
        }

        static {
            PlayerState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
