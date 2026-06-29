package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.VideoButtonViewBinding;
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: VideoButtonView.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014J\u000e\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/components/VideoButtonView;", "Landroidx/cardview/widget/CardView;", "Landroidx/lifecycle/LifecycleEventObserver;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/VideoButtonViewBinding;", "exoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "isReleased", "", "onAttachedToWindow", "", "onDetachedFromWindow", "onStateChanged", "source", "event", "Landroidx/lifecycle/Lifecycle$Event;", "setLifecycleOwner", "owner", "play", "pause", "setText", "text", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VideoButtonView extends CardView implements LifecycleEventObserver {
    private static final String TAG = "VideoButtonView";
    private final VideoButtonViewBinding binding;
    private final ExoPlayer exoPlayer;
    private boolean isReleased;
    private LifecycleOwner lifecycleOwner;

    /* compiled from: VideoButtonView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoButtonView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        VideoButtonViewBinding inflate = VideoButtonViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ExoPlayer create = ExoPlayerFactory.INSTANCE.create(context);
        create.setVolume(0.0f);
        create.setRepeatMode(1);
        create.setPlayWhenReady(true);
        this.exoPlayer = create;
        setClipToOutline(true);
        create.setVideoTextureView(inflate.textureView);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.VideoButtonView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.VideoButtonView_fallbackImageResId, 0);
        if (resourceId != 0) {
            try {
                inflate.fallbackImageView.setImageResource(resourceId);
            } catch (Exception e) {
                Log.e(TAG, "Error setting up fallback image for resource " + resourceId, e);
            }
        }
        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.VideoButtonView_videoRawResId, 0);
        if (resourceId2 != 0) {
            try {
                this.exoPlayer.setMediaItem(MediaItem.fromUri(Uri.parse("android.resource://" + context.getPackageName() + DomExceptionUtils.SEPARATOR + resourceId2)));
                this.exoPlayer.prepare();
            } catch (Exception e2) {
                Log.e(TAG, "Error setting up video for resource " + resourceId2, e2);
            }
        }
        String string = obtainStyledAttributes.getString(R.styleable.VideoButtonView_buttonText);
        if (string != null && !StringsKt.isBlank(string)) {
            this.binding.textView.setText(string);
        }
        Unit unit = Unit.INSTANCE;
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ VideoButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.lifecycleOwner == null) {
            try {
                Object context = getContext();
                LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
                if (lifecycleOwner != null) {
                    setLifecycleOwner(lifecycleOwner);
                }
            } catch (Exception e) {
                Log.e(TAG, "Error attaching lifecycle observer", e);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Lifecycle lifecycle;
        super.onDetachedFromWindow();
        try {
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            this.exoPlayer.release();
            this.isReleased = true;
        } catch (Exception e) {
            Log.e(TAG, "Error releasing resources", e);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isReleased) {
            return;
        }
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
            if (i == 1) {
                this.exoPlayer.pause();
            } else {
                if (i != 2) {
                    return;
                }
                this.exoPlayer.play();
            }
        } catch (Exception e) {
            Log.e(TAG, "Error handling lifecycle event: " + event, e);
        }
    }

    public final void setLifecycleOwner(LifecycleOwner owner) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        try {
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
                lifecycle2.removeObserver(this);
            }
            this.lifecycleOwner = owner;
            if (owner == null || (lifecycle = owner.getLifecycle()) == null) {
                return;
            }
            lifecycle.addObserver(this);
        } catch (Exception e) {
            Log.e(TAG, "Error setting lifecycle owner", e);
        }
    }

    public final void play() {
        if (this.isReleased) {
            return;
        }
        this.exoPlayer.play();
    }

    public final void pause() {
        if (this.isReleased) {
            return;
        }
        this.exoPlayer.pause();
    }

    public final void setText(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.binding.textView.setText(text);
    }
}
