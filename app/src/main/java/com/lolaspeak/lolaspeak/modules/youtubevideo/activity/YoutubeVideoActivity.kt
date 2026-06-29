package com.lolaspeak.lolaspeak.modules.youtubevideo.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeVideoBinding;
import com.lolaspeak.lolaspeak.modules.youtubevideo.YoutubeVideoConfigurator;
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractorInput;
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeVideoActivity.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubevideo/activity/YoutubeVideoActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/activity/YoutubeVideoActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/interactor/YoutubeVideoInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/youtubevideo/router/YoutubeVideoRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityYoutubeVideoBinding;", "youTubePlayerView", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "closeButton", "Landroid/widget/ImageButton;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "updateUIByOrientation", "orientation", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "close", "displayVideo", "videoId", "", "videoCover", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeVideoActivity extends LocalizedActivity implements YoutubeVideoActivityInput {
    public static final String VIDEO_COVER_EXTRA = "VIDEO_COVER_EXTRA";
    public static final String VIDEO_ID_EXTRA = "VIDEO_ID_EXTRA";
    private ActivityYoutubeVideoBinding binding;
    private ImageButton closeButton;
    private YoutubeVideoInteractorInput interactor;
    private YoutubeVideoRouterInput router;
    private YouTubePlayerView youTubePlayerView;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityYoutubeVideoBinding inflate = ActivityYoutubeVideoBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        YoutubeVideoInteractorInput youtubeVideoInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        YoutubeVideoConfigurator.INSTANCE.configure(this);
        configureView();
        YoutubeVideoInteractorInput youtubeVideoInteractorInput2 = this.interactor;
        if (youtubeVideoInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            youtubeVideoInteractorInput = youtubeVideoInteractorInput2;
        }
        youtubeVideoInteractorInput.initialize();
    }

    public final void configure(YoutubeVideoInteractorInput interactor, YoutubeVideoRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityYoutubeVideoBinding activityYoutubeVideoBinding = this.binding;
        ActivityYoutubeVideoBinding activityYoutubeVideoBinding2 = null;
        if (activityYoutubeVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeVideoBinding = null;
        }
        ImageButton imageButton = activityYoutubeVideoBinding.closeButton;
        this.closeButton = imageButton;
        Intrinsics.checkNotNull(imageButton);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YoutubeVideoActivity.configureView$lambda$0(YoutubeVideoActivity.this, view);
            }
        });
        ActivityYoutubeVideoBinding activityYoutubeVideoBinding3 = this.binding;
        if (activityYoutubeVideoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityYoutubeVideoBinding2 = activityYoutubeVideoBinding3;
        }
        this.youTubePlayerView = activityYoutubeVideoBinding2.youtubePlayerView;
        Lifecycle lifecycle = getLifecycle();
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        Intrinsics.checkNotNull(youTubePlayerView);
        lifecycle.addObserver(youTubePlayerView);
        updateUIByOrientation(getResources().getConfiguration().orientation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(YoutubeVideoActivity youtubeVideoActivity, View view) {
        YoutubeVideoInteractorInput youtubeVideoInteractorInput = youtubeVideoActivity.interactor;
        if (youtubeVideoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            youtubeVideoInteractorInput = null;
        }
        youtubeVideoInteractorInput.close();
    }

    private final void updateUIByOrientation(int orientation) {
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        if (orientation == 1) {
            ImageButton imageButton = this.closeButton;
            if (imageButton != null) {
                imageButton.setVisibility(0);
            }
            YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
            if (youTubePlayerView != null) {
                youTubePlayerView.wrapContent();
            }
            windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars());
            windowInsetsControllerCompat.show(WindowInsetsCompat.Type.navigationBars());
            return;
        }
        if (orientation != 2) {
            return;
        }
        ImageButton imageButton2 = this.closeButton;
        if (imageButton2 != null) {
            imageButton2.setVisibility(8);
        }
        YouTubePlayerView youTubePlayerView2 = this.youTubePlayerView;
        if (youTubePlayerView2 != null) {
            youTubePlayerView2.matchParent();
        }
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.navigationBars());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        updateUIByOrientation(newConfig.orientation);
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivityInput
    public void close() {
        YoutubeVideoRouterInput youtubeVideoRouterInput = this.router;
        if (youtubeVideoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            youtubeVideoRouterInput = null;
        }
        youtubeVideoRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivityInput
    public void displayVideo(final String videoId, String videoCover) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        ActivityYoutubeVideoBinding activityYoutubeVideoBinding = this.binding;
        if (activityYoutubeVideoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeVideoBinding = null;
        }
        ShapeableImageView videoCoverImage = activityYoutubeVideoBinding.videoCoverImage;
        Intrinsics.checkNotNullExpressionValue(videoCoverImage, "videoCoverImage");
        DownloadImageTask.execute$default(new DownloadImageTask(videoCoverImage), videoCover, false, null, 4, null);
        YouTubePlayerView youTubePlayerView = this.youTubePlayerView;
        if (youTubePlayerView != null) {
            youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() { // from class: com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity$displayVideo$1
                @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
                public void onReady(YouTubePlayer youTubePlayer) {
                    Intrinsics.checkNotNullParameter(youTubePlayer, "youTubePlayer");
                    youTubePlayer.loadVideo(videoId, 0.0f);
                }

                @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
                public void onStateChange(YouTubePlayer youTubePlayer, PlayerConstants.PlayerState state) {
                    ActivityYoutubeVideoBinding activityYoutubeVideoBinding2;
                    YouTubePlayerView youTubePlayerView2;
                    Intrinsics.checkNotNullParameter(youTubePlayer, "youTubePlayer");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onStateChange(youTubePlayer, state);
                    if (state == PlayerConstants.PlayerState.PLAYING) {
                        activityYoutubeVideoBinding2 = this.binding;
                        if (activityYoutubeVideoBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityYoutubeVideoBinding2 = null;
                        }
                        activityYoutubeVideoBinding2.loader.setVisibility(8);
                        youTubePlayerView2 = this.youTubePlayerView;
                        if (youTubePlayerView2 != null) {
                            youTubePlayerView2.setVisibility(0);
                        }
                    }
                }
            });
        }
    }
}
