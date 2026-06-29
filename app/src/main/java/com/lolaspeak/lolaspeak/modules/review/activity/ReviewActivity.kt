package com.lolaspeak.lolaspeak.modules.review.activity;

import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.messaging.Constants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityReviewBinding;
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding;
import com.lolaspeak.lolaspeak.databinding.TabLayoutBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.review.ReviewConfiguration;
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput;
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouterInput;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewActivity.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001UB\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0016\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\b\u0010 \u001a\u00020\u001cH\u0002J \u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016J\u0018\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\b\u0010-\u001a\u00020\u001cH\u0016J\b\u0010.\u001a\u00020\u001cH\u0016J\u0010\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020#H\u0016J\u0010\u00101\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#H\u0016J(\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020+2\u0006\u00106\u001a\u00020+H\u0016J\u0010\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020#H\u0016J\u0012\u0010?\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010A\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010B\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010C\u001a\u00020\u001c2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010F\u001a\u00020\u001c2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010G\u001a\u00020\u001c2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\"\u0010H\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020#2\u0006\u0010L\u001a\u00020+H\u0016J\u0012\u0010M\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u0012\u0010N\u001a\u00020\u001c2\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\b\u0010O\u001a\u00020\u001cH\u0014J\b\u0010P\u001a\u00020\u001cH\u0014J\u0018\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020+H\u0002J \u0010T\u001a\u00020\u001c2\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u00020+2\u0006\u00106\u001a\u00020+H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/review/activity/ReviewActivityInput;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnSeekCompleteListener;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/review/interactor/ReviewInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/review/router/ReviewRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityReviewBinding;", "mediaPlayer", "Landroid/media/MediaPlayer;", "settingAlertDialog", "Landroidx/appcompat/app/AlertDialog;", "progressUpdateRunnable", "Ljava/lang/Runnable;", "progressUpdateHandler", "Landroid/os/Handler;", "mainHandler", "reviewOutputFile", "Ljava/io/File;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "displayLoadingProgress", "progress", "", "label", "", "description", "displayVideo", "MEDIA_URI", "Landroid/net/Uri;", "isNative", "", "play", "pause", "close", "seekTo", "millis", "displayProgress", "displaySettingMenu", "active", "translation", "parentPhrases", "translationIsNeeded", "displaySubtitles", "subtitles", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService$Subtitles;", "displayRecognitionPhrase", "spannable", "Landroid/text/Spannable;", "displayIssueReportModal", "episodeId", "onPrepared", "mp", "onCompletion", "onSeekComplete", "onTabSelected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabUnselected", "onTabReselected", "onProgressChanged", "p0", "Landroid/widget/SeekBar;", "p1", "p2", "onStartTrackingTouch", "onStopTrackingTouch", "onDestroy", "onPause", "setActiveTabItem", "isNativeSpeaker", "needInitializeText", "showSettingDialog", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReviewActivity extends LocalizedActivity implements ReviewActivityInput, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnSeekCompleteListener, TabLayout.OnTabSelectedListener, SeekBar.OnSeekBarChangeListener {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_EXTRA = "EPISODE_EXTRA";
    public static final String EPISODE_MODE_EXTRA = "EPISODE_MODE_EXTRA";
    private ActivityReviewBinding binding;
    private ReviewInteractorInput interactor;
    private MediaPlayer mediaPlayer;
    private Runnable progressUpdateRunnable;
    private File reviewOutputFile;
    private ReviewRouterInput router;
    private AlertDialog settingAlertDialog;
    private Handler progressUpdateHandler = new Handler(Looper.getMainLooper());
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar p0, int p1, boolean p2) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(TabLayout.Tab tab) {
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityReviewBinding inflate = ActivityReviewBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        File file = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        configureView();
        ReviewConfiguration.INSTANCE.configure(this);
        this.reviewOutputFile = new File(getFilesDir().getAbsolutePath() + "/review_output.mp4");
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        File file2 = this.reviewOutputFile;
        if (file2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reviewOutputFile");
        } else {
            file = file2;
        }
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        reviewInteractorInput.initialize(absolutePath);
    }

    public final void configure(ReviewInteractorInput interactor, ReviewRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityReviewBinding activityReviewBinding = this.binding;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.progressLoaderAnimation.setAnimation("logo-loader.json");
        activityReviewBinding.progressLoaderAnimation.setRepeatMode(1);
        activityReviewBinding.progressLoaderAnimation.setRepeatCount(-1);
        activityReviewBinding.progressLoaderAnimation.playAnimation();
        setActiveTabItem(false, true);
        activityReviewBinding.videoView.setOnPreparedListener(this);
        activityReviewBinding.videoView.setOnCompletionListener(this);
        activityReviewBinding.videoView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$0(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
        activityReviewBinding.seekBar.setOnSeekBarChangeListener(this);
        activityReviewBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$1(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.settingButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$2(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.playButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$3(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.playAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$4(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.forward.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$5(ReviewActivity.this, view);
            }
        });
        activityReviewBinding.backward.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.configureView$lambda$0$6(ReviewActivity.this, view);
            }
        });
        this.progressUpdateRunnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                ReviewActivity.configureView$lambda$1(ReviewActivity.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ReviewActivity reviewActivity, View view) {
        try {
            MediaPlayer mediaPlayer = reviewActivity.mediaPlayer;
            ReviewInteractorInput reviewInteractorInput = null;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                ReviewInteractorInput reviewInteractorInput2 = reviewActivity.interactor;
                if (reviewInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    reviewInteractorInput = reviewInteractorInput2;
                }
                reviewInteractorInput.requestPause();
                return;
            }
            ReviewInteractorInput reviewInteractorInput3 = reviewActivity.interactor;
            if (reviewInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                reviewInteractorInput = reviewInteractorInput3;
            }
            reviewInteractorInput.requestPlay();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(ReviewActivity reviewActivity, View view) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(ReviewActivity reviewActivity, View view) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestSettingMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(ReviewActivity reviewActivity, View view) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(ReviewActivity reviewActivity, View view) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestWatchAgain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(ReviewActivity reviewActivity, View view) {
        MediaPlayer mediaPlayer = reviewActivity.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestSeekOn(10000, mediaPlayer.getCurrentPosition(), mediaPlayer.getDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(ReviewActivity reviewActivity, View view) {
        MediaPlayer mediaPlayer = reviewActivity.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestSeekOn(-10000, mediaPlayer.getCurrentPosition(), mediaPlayer.getDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void configureView$lambda$1(com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity r3) {
        /*
            r0 = 0
            android.media.MediaPlayer r1 = r3.mediaPlayer     // Catch: java.lang.Exception -> La
            if (r1 == 0) goto La
            boolean r1 = r1.isPlaying()     // Catch: java.lang.Exception -> La
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r1 != 0) goto L18
            android.os.Handler r0 = r3.progressUpdateHandler
            java.lang.Runnable r3 = r3.progressUpdateRunnable
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r0.removeCallbacks(r3)
            return
        L18:
            com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput r1 = r3.interactor
            if (r1 != 0) goto L22
            java.lang.String r1 = "interactor"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = 0
        L22:
            android.media.MediaPlayer r2 = r3.mediaPlayer
            if (r2 == 0) goto L2a
            int r0 = r2.getCurrentPosition()
        L2a:
            android.media.MediaPlayer r2 = r3.mediaPlayer
            if (r2 == 0) goto L33
            int r2 = r2.getDuration()
            goto L34
        L33:
            r2 = -1
        L34:
            r1.notifyProgressWasUpdated(r0, r2)
            android.os.Handler r0 = r3.progressUpdateHandler
            java.lang.Runnable r3 = r3.progressUpdateRunnable
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r1 = 40
            r0.postDelayed(r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity.configureView$lambda$1(com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displayLoadingProgress(final int progress, final String label, final String description) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(description, "description");
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ReviewActivity.displayLoadingProgress$lambda$0(ReviewActivity.this, progress, label, description);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLoadingProgress$lambda$0(ReviewActivity reviewActivity, int i, String str, String str2) {
        ActivityReviewBinding activityReviewBinding = reviewActivity.binding;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        RelativeLayout progressLoaderContainer = activityReviewBinding.progressLoaderContainer;
        Intrinsics.checkNotNullExpressionValue(progressLoaderContainer, "progressLoaderContainer");
        if (progressLoaderContainer.getVisibility() == 8) {
            activityReviewBinding.progressLoaderContainer.setVisibility(0);
            activityReviewBinding.progressLoaderAnimation.pauseAnimation();
            activityReviewBinding.progressLoaderAnimation.setVisibility(8);
        }
        activityReviewBinding.progressBar.setProgress(i);
        activityReviewBinding.progressBarLabel.setText(str);
        activityReviewBinding.progressBarDescription.setText(str2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displayVideo(Uri uri, boolean isNative) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        ActivityReviewBinding activityReviewBinding = null;
        this.mediaPlayer = null;
        ActivityReviewBinding activityReviewBinding2 = this.binding;
        if (activityReviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding2 = null;
        }
        activityReviewBinding2.loader.setVisibility(8);
        try {
            ActivityReviewBinding activityReviewBinding3 = this.binding;
            if (activityReviewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReviewBinding = activityReviewBinding3;
            }
            activityReviewBinding.videoView.setVideoURI(uri);
        } catch (Exception unused) {
        }
        setActiveTabItem(isNative, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void play() {
        Runnable runnable = this.progressUpdateRunnable;
        if (runnable != null) {
            this.progressUpdateHandler.post(runnable);
        }
        ActivityReviewBinding activityReviewBinding = this.binding;
        ActivityReviewBinding activityReviewBinding2 = null;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.videoView.start();
        ActivityReviewBinding activityReviewBinding3 = this.binding;
        if (activityReviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding3 = null;
        }
        activityReviewBinding3.playButton.setVisibility(8);
        ActivityReviewBinding activityReviewBinding4 = this.binding;
        if (activityReviewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding4 = null;
        }
        LinearLayout playAgainContainer = activityReviewBinding4.playAgainContainer;
        Intrinsics.checkNotNullExpressionValue(playAgainContainer, "playAgainContainer");
        if (playAgainContainer.getVisibility() == 0) {
            ActivityReviewBinding activityReviewBinding5 = this.binding;
            if (activityReviewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReviewBinding2 = activityReviewBinding5;
            }
            activityReviewBinding2.playAgainContainer.setVisibility(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void pause() {
        Runnable runnable = this.progressUpdateRunnable;
        if (runnable != null) {
            this.progressUpdateHandler.removeCallbacks(runnable);
        }
        ActivityReviewBinding activityReviewBinding = this.binding;
        ActivityReviewBinding activityReviewBinding2 = null;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.videoView.pause();
        ActivityReviewBinding activityReviewBinding3 = this.binding;
        if (activityReviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding3 = null;
        }
        activityReviewBinding3.playButton.setVisibility(0);
        ActivityReviewBinding activityReviewBinding4 = this.binding;
        if (activityReviewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding4 = null;
        }
        LinearLayout playAgainContainer = activityReviewBinding4.playAgainContainer;
        Intrinsics.checkNotNullExpressionValue(playAgainContainer, "playAgainContainer");
        if (playAgainContainer.getVisibility() == 0) {
            ActivityReviewBinding activityReviewBinding5 = this.binding;
            if (activityReviewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReviewBinding2 = activityReviewBinding5;
            }
            activityReviewBinding2.playAgainContainer.setVisibility(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void close() {
        ReviewRouterInput reviewRouterInput = this.router;
        if (reviewRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            reviewRouterInput = null;
        }
        reviewRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void seekTo(int millis) {
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestPause();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.seekTo(millis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displayProgress(int progress) {
        ActivityReviewBinding activityReviewBinding = this.binding;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.seekBar.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displaySettingMenu(boolean active, boolean translation, boolean parentPhrases, boolean translationIsNeeded) {
        if (active) {
            showSettingDialog(translation, parentPhrases, translationIsNeeded);
            return;
        }
        AlertDialog alertDialog = this.settingAlertDialog;
        if (alertDialog != null) {
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            this.settingAlertDialog = null;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displaySubtitles(SubtitlesService.Subtitles subtitles) {
        Intrinsics.checkNotNullParameter(subtitles, "subtitles");
        ActivityReviewBinding activityReviewBinding = this.binding;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.subtitle.setText(subtitles.original);
        activityReviewBinding.subtitleTranslation.setText(subtitles.translation);
        String original = subtitles.original;
        Intrinsics.checkNotNullExpressionValue(original, "original");
        if (original.length() == 0) {
            activityReviewBinding.subtitle.setVisibility(8);
        } else {
            activityReviewBinding.subtitle.setVisibility(0);
        }
        String translation = subtitles.translation;
        Intrinsics.checkNotNullExpressionValue(translation, "translation");
        if (translation.length() == 0) {
            activityReviewBinding.subtitleTranslation.setVisibility(8);
        } else {
            activityReviewBinding.subtitleTranslation.setVisibility(0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displayRecognitionPhrase(Spannable spannable) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        ActivityReviewBinding activityReviewBinding = this.binding;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        activityReviewBinding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivityInput
    public void displayIssueReportModal(int episodeId) {
        ReviewRouterInput reviewRouterInput = this.router;
        if (reviewRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            reviewRouterInput = null;
        }
        reviewRouterInput.openIssueReportModal(episodeId);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        if (mp == null) {
            return;
        }
        this.mediaPlayer = mp;
        Intrinsics.checkNotNull(mp);
        mp.setOnSeekCompleteListener(this);
        MediaPlayer mediaPlayer = this.mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        float videoWidth = mediaPlayer.getVideoWidth();
        Intrinsics.checkNotNull(this.mediaPlayer);
        float videoHeight = videoWidth / r0.getVideoHeight();
        ActivityReviewBinding activityReviewBinding = this.binding;
        ReviewInteractorInput reviewInteractorInput = null;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        float width = activityReviewBinding.videoView.getWidth();
        ActivityReviewBinding activityReviewBinding2 = this.binding;
        if (activityReviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding2 = null;
        }
        float height = videoHeight / (width / activityReviewBinding2.videoView.getHeight());
        if (height >= 1.0f) {
            ActivityReviewBinding activityReviewBinding3 = this.binding;
            if (activityReviewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReviewBinding3 = null;
            }
            activityReviewBinding3.videoView.setScaleX(height);
        } else {
            ActivityReviewBinding activityReviewBinding4 = this.binding;
            if (activityReviewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReviewBinding4 = null;
            }
            activityReviewBinding4.videoView.setScaleY(1.0f / height);
        }
        ReviewInteractorInput reviewInteractorInput2 = this.interactor;
        if (reviewInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            reviewInteractorInput = reviewInteractorInput2;
        }
        reviewInteractorInput.requestPlay();
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.notifyVideoFinished();
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mp) {
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        ReviewInteractorInput reviewInteractorInput2 = null;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.notifySeekingWasCompleted();
        ReviewInteractorInput reviewInteractorInput3 = this.interactor;
        if (reviewInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            reviewInteractorInput2 = reviewInteractorInput3;
        }
        reviewInteractorInput2.requestPlay();
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(TabLayout.Tab tab) {
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        ActivityReviewBinding activityReviewBinding = null;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        ActivityReviewBinding activityReviewBinding2 = this.binding;
        if (activityReviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReviewBinding = activityReviewBinding2;
        }
        reviewInteractorInput.requestToChangeVideo(Intrinsics.areEqual(tab, activityReviewBinding.tabLayout.getTabAt(1)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar p0) {
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestPause();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar p0) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        try {
            ReviewInteractorInput reviewInteractorInput = this.interactor;
            ActivityReviewBinding activityReviewBinding = null;
            if (reviewInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                reviewInteractorInput = null;
            }
            ActivityReviewBinding activityReviewBinding2 = this.binding;
            if (activityReviewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReviewBinding = activityReviewBinding2;
            }
            reviewInteractorInput.requestSeekTo(activityReviewBinding.seekBar.getProgress() / 1000, mediaPlayer.getDuration());
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        File file = null;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestPause();
        this.mediaPlayer = null;
        try {
            File file2 = this.reviewOutputFile;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reviewOutputFile");
            } else {
                file = file2;
            }
            file.delete();
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        ReviewInteractorInput reviewInteractorInput = this.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.requestPause();
    }

    private final void setActiveTabItem(boolean isNativeSpeaker, boolean needInitializeText) {
        ActivityReviewBinding activityReviewBinding = this.binding;
        ActivityReviewBinding activityReviewBinding2 = null;
        if (activityReviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReviewBinding = null;
        }
        TabLayout.Tab tabAt = activityReviewBinding.tabLayout.getTabAt(0);
        Intrinsics.checkNotNull(tabAt);
        View customView = tabAt.getCustomView();
        Intrinsics.checkNotNull(customView);
        TabLayoutBinding bind = TabLayoutBinding.bind(customView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        ActivityReviewBinding activityReviewBinding3 = this.binding;
        if (activityReviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReviewBinding2 = activityReviewBinding3;
        }
        TabLayout.Tab tabAt2 = activityReviewBinding2.tabLayout.getTabAt(1);
        Intrinsics.checkNotNull(tabAt2);
        View customView2 = tabAt2.getCustomView();
        Intrinsics.checkNotNull(customView2);
        TabLayoutBinding bind2 = TabLayoutBinding.bind(customView2);
        Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)");
        if (needInitializeText) {
            bind2.label.setText(getResources().getString(R.string.screen_practice_review_voice_actor));
            bind.label.setText(getResources().getString(R.string.screen_practice_review_voice_my));
        }
        if (isNativeSpeaker) {
            bind.container.setBackgroundResource(R.drawable.change_speeker_left);
            bind2.container.setBackgroundResource(R.drawable.change_speeker_right_active);
            bind.label.setTextColor(getResources().getColor(R.color.text_label01));
            bind2.label.setTextColor(getResources().getColor(R.color.text_label07));
            return;
        }
        bind.container.setBackgroundResource(R.drawable.change_speeker_left_active);
        bind2.container.setBackgroundResource(R.drawable.change_speeker_right);
        bind.label.setTextColor(getResources().getColor(R.color.text_label07));
        bind2.label.setTextColor(getResources().getColor(R.color.text_label01));
    }

    private final void showSettingDialog(boolean translation, boolean parentPhrases, boolean translationIsNeeded) {
        Window window;
        Window window2;
        Window window3;
        ReviewActivity reviewActivity = this;
        AlertDialog.Builder builder = new AlertDialog.Builder(reviewActivity, R.style.SettingAlertDialog);
        MenuEpisodeSettingBinding inflate = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(reviewActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(reviewActivity).getWidth());
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ConstraintLayout constraintLayout = root;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), ContextExtKt.getSystemInsets(reviewActivity).bottom);
        inflate.switchParentPhrases.setChecked(parentPhrases);
        inflate.switchTranslations.setChecked(translation);
        inflate.switchParentPhrases.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda11
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ReviewActivity.showSettingDialog$lambda$0(ReviewActivity.this, compoundButton, z);
            }
        });
        inflate.switchTranslations.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ReviewActivity.showSettingDialog$lambda$1(ReviewActivity.this, compoundButton, z);
            }
        });
        if (!translationIsNeeded) {
            inflate.translationContainer.setVisibility(8);
            inflate.dividerTop.setVisibility(8);
        }
        inflate.issueContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReviewActivity.showSettingDialog$lambda$2(ReviewActivity.this, view);
            }
        });
        builder.setView(inflate.getRoot());
        AlertDialog create = builder.create();
        this.settingAlertDialog = create;
        if (create != null && (window3 = create.getWindow()) != null) {
            WindowCompat.enableEdgeToEdge(window3);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window3, window3.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            window3.setNavigationBarContrastEnforced(false);
        }
        AlertDialog alertDialog = this.settingAlertDialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ReviewActivity.showSettingDialog$lambda$4(ReviewActivity.this, dialogInterface);
            }
        });
        AlertDialog alertDialog2 = this.settingAlertDialog;
        if (alertDialog2 != null) {
            alertDialog2.show();
        }
        AlertDialog alertDialog3 = this.settingAlertDialog;
        if (alertDialog3 != null && (window2 = alertDialog3.getWindow()) != null) {
            window2.setGravity(80);
        }
        AlertDialog alertDialog4 = this.settingAlertDialog;
        if (alertDialog4 == null || (window = alertDialog4.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSettingDialog$lambda$0(ReviewActivity reviewActivity, CompoundButton compoundButton, boolean z) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.switchPhrases(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSettingDialog$lambda$1(ReviewActivity reviewActivity, CompoundButton compoundButton, boolean z) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.switchTranslations(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSettingDialog$lambda$2(ReviewActivity reviewActivity, View view) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showSettingDialog$lambda$4(ReviewActivity reviewActivity, DialogInterface dialogInterface) {
        ReviewInteractorInput reviewInteractorInput = reviewActivity.interactor;
        if (reviewInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            reviewInteractorInput = null;
        }
        reviewInteractorInput.notifySettingMenuDismissed();
    }
}
