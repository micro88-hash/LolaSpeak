package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent;
import com.lolaspeak.lolaspeak.databinding.PracticeCounterComponentBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PracticeCounterComponent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PracticeCounterComponent;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PracticeCounterComponentBinding;", "start", "", "title", "", "subtitle", "filepath", "callback", "Lcom/lolaspeak/lolaspeak/components/PracticeCounterComponent$Callback;", "Callback", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PracticeCounterComponent extends LinearLayout {
    private final PracticeCounterComponentBinding binding;

    /* compiled from: PracticeCounterComponent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PracticeCounterComponent$Callback;", "", "onSkipClicked", "", "onCloseClicked", "onCompleted", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Callback {
        void onCloseClicked();

        void onCompleted();

        void onSkipClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PracticeCounterComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PracticeCounterComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PracticeCounterComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PracticeCounterComponentBinding inflate = PracticeCounterComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.counterVideoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.components.PracticeCounterComponent$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                PracticeCounterComponent._init_$lambda$0(PracticeCounterComponent.this, mediaPlayer);
            }
        });
    }

    public /* synthetic */ PracticeCounterComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(PracticeCounterComponent practiceCounterComponent, MediaPlayer mediaPlayer) {
        float videoWidth = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / (practiceCounterComponent.binding.counterVideoView.getWidth() / practiceCounterComponent.binding.counterVideoView.getHeight());
        if (videoWidth >= 1.0f) {
            practiceCounterComponent.binding.counterVideoView.setScaleX(videoWidth);
        } else {
            practiceCounterComponent.binding.counterVideoView.setScaleY(1.0f / videoWidth);
        }
        practiceCounterComponent.binding.counterVideoView.start();
    }

    public final void start(String title, String subtitle, String filepath, final Callback callback) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final PracticeCounterComponentBinding practiceCounterComponentBinding = this.binding;
        practiceCounterComponentBinding.counterTitle.setText(title);
        practiceCounterComponentBinding.counterSubtitle.setText(subtitle);
        practiceCounterComponentBinding.counterVideoView.setVideoURI(Uri.parse(filepath));
        practiceCounterComponentBinding.counterVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.components.PracticeCounterComponent$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                PracticeCounterComponent.start$lambda$0$0(PracticeCounterComponent.Callback.this, practiceCounterComponentBinding, mediaPlayer);
            }
        });
        practiceCounterComponentBinding.counterCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.PracticeCounterComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeCounterComponent.start$lambda$0$1(PracticeCounterComponentBinding.this, callback, view);
            }
        });
        practiceCounterComponentBinding.counterSkipButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.PracticeCounterComponent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PracticeCounterComponent.start$lambda$0$2(PracticeCounterComponentBinding.this, callback, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0$0(Callback callback, PracticeCounterComponentBinding practiceCounterComponentBinding, MediaPlayer mediaPlayer) {
        callback.onCompleted();
        practiceCounterComponentBinding.counterVideoView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0$1(PracticeCounterComponentBinding practiceCounterComponentBinding, Callback callback, View view) {
        practiceCounterComponentBinding.counterVideoView.stopPlayback();
        callback.onCloseClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0$2(PracticeCounterComponentBinding practiceCounterComponentBinding, Callback callback, View view) {
        practiceCounterComponentBinding.counterVideoView.stopPlayback();
        callback.onSkipClicked();
        practiceCounterComponentBinding.counterVideoView.setVisibility(8);
    }
}
