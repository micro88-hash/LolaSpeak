package com.lolaspeak.lolaspeak.modules.getstarted.activity;

import android.net.Uri;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGetStartedBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.getstarted.GetStartedConfigurator;
import com.lolaspeak.lolaspeak.modules.getstarted.adapters.AppAchievementsAdapter;
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput;
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetStartedActivity.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u001a\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J \u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0017H\u0016J\b\u0010!\u001a\u00020\u000eH\u0014J\b\u0010\"\u001a\u00020\u000eH\u0014J\b\u0010#\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/activity/GetStartedActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/activity/GetStartedActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/getstarted/interactor/GetStartedInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/getstarted/router/GetStartedRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGetStartedBinding;", "videoPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupVideoPlayer", "surfaceView", "Landroid/view/SurfaceView;", "videoResource", "", "displayLoaderState", "visible", "", "displayLanguagesActivity", "displayUserLoginModal", "displayShortOnboardingActivity", "isSubscribed", "freeTrialAvailable", "freeTrialDays", "onResume", "onPause", "onDestroy", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetStartedActivity extends LocalizedActivity implements GetStartedActivityInput {
    private ActivityGetStartedBinding binding;
    private GetStartedInteractorInput interactor;
    private GetStartedRouterInput router;
    private ExoPlayer videoPlayer;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGetStartedBinding inflate = ActivityGetStartedBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GetStartedInteractorInput getStartedInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GetStartedConfigurator.INSTANCE.configure(this);
        configureView();
        GetStartedInteractorInput getStartedInteractorInput2 = this.interactor;
        if (getStartedInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            getStartedInteractorInput = getStartedInteractorInput2;
        }
        getStartedInteractorInput.initialize();
    }

    public final void configure(GetStartedInteractorInput interactor, GetStartedRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGetStartedBinding activityGetStartedBinding = this.binding;
        if (activityGetStartedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGetStartedBinding = null;
        }
        activityGetStartedBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GetStartedActivity.configureView$lambda$0$0(GetStartedActivity.this, view);
            }
        });
        GetStartedActivity getStartedActivity = this;
        activityGetStartedBinding.getStartedButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, getStartedActivity, 0.0f, 0.0f, 6, null));
        activityGetStartedBinding.getStartedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GetStartedActivity.configureView$lambda$0$1(GetStartedActivity.this, view);
            }
        });
        activityGetStartedBinding.haveAccountButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, getStartedActivity, 0.0f, 0.0f, 6, null));
        activityGetStartedBinding.haveAccountButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GetStartedActivity.configureView$lambda$0$2(GetStartedActivity.this, view);
            }
        });
        SurfaceView backgroundVideoSurfaceView = activityGetStartedBinding.backgroundVideoSurfaceView;
        Intrinsics.checkNotNullExpressionValue(backgroundVideoSurfaceView, "backgroundVideoSurfaceView");
        setupVideoPlayer(backgroundVideoSurfaceView, R.raw.paywall_background_video);
        activityGetStartedBinding.achievementsPager.setOffscreenPageLimit(2);
        activityGetStartedBinding.achievementsPager.setAdapter(new AppAchievementsAdapter(CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.average_app_rating), Integer.valueOf(R.drawable.amount_of_app_users), Integer.valueOf(R.drawable.amount_of_app_ratings)})));
        activityGetStartedBinding.achievementsPager.setCurrentItem(1);
        activityGetStartedBinding.achievementsPageIndicator.setupWithViewPager(activityGetStartedBinding.achievementsPager);
        int tabCount = activityGetStartedBinding.achievementsPageIndicator.getTabCount() - 1;
        for (int i = 1; i < tabCount; i++) {
            int dip2px = UIHelper.dip2px(getStartedActivity, 8.0f);
            ImageView imageView = new ImageView(getStartedActivity);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
            imageView.setImageResource(R.drawable.tab_selector);
            TabLayout.Tab tabAt = activityGetStartedBinding.achievementsPageIndicator.getTabAt(i);
            if (tabAt != null) {
                tabAt.setCustomView(imageView);
            }
        }
        ArrayList touchables = activityGetStartedBinding.achievementsPageIndicator.getTouchables();
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)");
        Iterator it = touchables.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(GetStartedActivity getStartedActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GetStartedInteractorInput getStartedInteractorInput = getStartedActivity.interactor;
        GetStartedInteractorInput getStartedInteractorInput2 = null;
        if (getStartedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            getStartedInteractorInput = null;
        }
        getStartedInteractorInput.trackCloseClicked();
        GetStartedInteractorInput getStartedInteractorInput3 = getStartedActivity.interactor;
        if (getStartedInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            getStartedInteractorInput2 = getStartedInteractorInput3;
        }
        getStartedInteractorInput2.requestOnboardingStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(GetStartedActivity getStartedActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GetStartedInteractorInput getStartedInteractorInput = getStartedActivity.interactor;
        GetStartedInteractorInput getStartedInteractorInput2 = null;
        if (getStartedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            getStartedInteractorInput = null;
        }
        getStartedInteractorInput.trackGetStartedClicked();
        GetStartedInteractorInput getStartedInteractorInput3 = getStartedActivity.interactor;
        if (getStartedInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            getStartedInteractorInput2 = getStartedInteractorInput3;
        }
        getStartedInteractorInput2.requestOnboardingStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(GetStartedActivity getStartedActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GetStartedInteractorInput getStartedInteractorInput = getStartedActivity.interactor;
        if (getStartedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            getStartedInteractorInput = null;
        }
        getStartedInteractorInput.requestUserLoginModal();
    }

    private final void setupVideoPlayer(SurfaceView surfaceView, int videoResource) {
        MediaItem fromUri = MediaItem.fromUri(new Uri.Builder().scheme("android.resource").path(String.valueOf(videoResource)).build());
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer build = new ExoPlayer.Builder(this).build();
        this.videoPlayer = build;
        if (build != null) {
            build.setVideoSurfaceView(surfaceView);
        }
        ExoPlayer exoPlayer = this.videoPlayer;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(1);
        }
        ExoPlayer exoPlayer2 = this.videoPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setVolume(0.0f);
        }
        ExoPlayer exoPlayer3 = this.videoPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity$setupVideoPlayer$1
                @Override // androidx.media3.common.Player.Listener
                public void onIsPlayingChanged(boolean isPlaying) {
                    GetStartedInteractorInput getStartedInteractorInput;
                    if (isPlaying) {
                        getStartedInteractorInput = GetStartedActivity.this.interactor;
                        if (getStartedInteractorInput == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("interactor");
                            getStartedInteractorInput = null;
                        }
                        getStartedInteractorInput.onVideoIsPlaying();
                    }
                }
            });
        }
        ExoPlayer exoPlayer4 = this.videoPlayer;
        if (exoPlayer4 != null) {
            exoPlayer4.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer5 = this.videoPlayer;
        if (exoPlayer5 != null) {
            exoPlayer5.prepare();
        }
        ExoPlayer exoPlayer6 = this.videoPlayer;
        if (exoPlayer6 != null) {
            exoPlayer6.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityGetStartedBinding activityGetStartedBinding = this.binding;
        if (activityGetStartedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGetStartedBinding = null;
        }
        FrameLayout loader = activityGetStartedBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
    public void displayLanguagesActivity() {
        GetStartedRouterInput getStartedRouterInput = this.router;
        if (getStartedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            getStartedRouterInput = null;
        }
        getStartedRouterInput.openLanguagesActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
    public void displayUserLoginModal() {
        GetStartedRouterInput getStartedRouterInput = this.router;
        if (getStartedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            getStartedRouterInput = null;
        }
        getStartedRouterInput.openUserLoginModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput
    public void displayShortOnboardingActivity(boolean isSubscribed, boolean freeTrialAvailable, int freeTrialDays) {
        GetStartedRouterInput getStartedRouterInput = this.router;
        if (getStartedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            getStartedRouterInput = null;
        }
        getStartedRouterInput.openShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ExoPlayer exoPlayer = this.videoPlayer;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.videoPlayer;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExoPlayer exoPlayer = this.videoPlayer;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        this.videoPlayer = null;
    }
}
