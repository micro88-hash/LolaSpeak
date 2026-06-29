package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyRewardBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.StudyBuddyRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyRewardActivity.kt */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u000f\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\u0016\u0010 \u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020\u0012H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/interactor/StudyBuddyRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/router/StudyBuddyRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityStudyBuddyRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "progressAnimationListener", "com/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivity$progressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivity$progressAnimationListener$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayTryAgainResult", "displayNextPracticeResult", "displayScore", "score", "", "stopProgressAudio", "onDestroy", "playProgressCompletedAudio", "displayResultGroups", "groups", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "displayPaywall", "displayWinbackOffer", "displayIssueReportModal", "displayFeedbackModal", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRewardActivity extends LocalizedActivity implements StudyBuddyRewardActivityInput {
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    public static final String RESULT_ITEMS_EXTRA = "RESULT_ITEMS_EXTRA";
    public static final String TRY_AGAIN_EXTRA = "TRY_AGAIN_EXTRA";
    private ActivityStudyBuddyRewardBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private StudyBuddyRewardInteractorInput interactor;
    private final StudyBuddyRewardActivity$progressAnimationListener$1 progressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$progressAnimationListener$1
        @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
        public void onProgressAnimationEnd(double x, double y) {
            StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput;
            studyBuddyRewardInteractorInput = StudyBuddyRewardActivity.this.interactor;
            if (studyBuddyRewardInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                studyBuddyRewardInteractorInput = null;
            }
            studyBuddyRewardInteractorInput.notifyProgressAnimationEnd(x, y);
        }
    };
    private StudyBuddyRewardRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStudyBuddyRewardBinding inflate = ActivityStudyBuddyRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        StudyBuddyRewardConfigurator.INSTANCE.configure(this);
        configureView();
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput2 = this.interactor;
        if (studyBuddyRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyRewardInteractorInput = studyBuddyRewardInteractorInput2;
        }
        studyBuddyRewardInteractorInput.initialize();
    }

    public final void configure(StudyBuddyRewardInteractorInput interactor, StudyBuddyRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        StudyBuddyRewardActivity studyBuddyRewardActivity = this;
        this.fillingProgressAudioPlayer = MediaPlayer.create(studyBuddyRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(studyBuddyRewardActivity, R.raw.success);
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding = this.binding;
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding2 = null;
        if (activityStudyBuddyRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding = null;
        }
        activityStudyBuddyRewardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyRewardActivity.configureView$lambda$0(StudyBuddyRewardActivity.this, view);
            }
        });
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding3 = this.binding;
        if (activityStudyBuddyRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding3 = null;
        }
        activityStudyBuddyRewardBinding3.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyRewardActivity.configureView$lambda$1(StudyBuddyRewardActivity.this, view);
            }
        });
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding4 = this.binding;
        if (activityStudyBuddyRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding4 = null;
        }
        activityStudyBuddyRewardBinding4.nextPracticeButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, studyBuddyRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding5 = this.binding;
        if (activityStudyBuddyRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding5 = null;
        }
        activityStudyBuddyRewardBinding5.nextPracticeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyRewardActivity.configureView$lambda$2(StudyBuddyRewardActivity.this, view);
            }
        });
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding6 = this.binding;
        if (activityStudyBuddyRewardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding6 = null;
        }
        activityStudyBuddyRewardBinding6.tryAgainButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding7 = this.binding;
        if (activityStudyBuddyRewardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding7 = null;
        }
        activityStudyBuddyRewardBinding7.tryAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyRewardActivity.configureView$lambda$3(StudyBuddyRewardActivity.this, view);
            }
        });
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding8 = this.binding;
        if (activityStudyBuddyRewardBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding8 = null;
        }
        activityStudyBuddyRewardBinding8.recyclerView.setLayoutManager(new LinearLayoutManager(studyBuddyRewardActivity));
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding9 = this.binding;
        if (activityStudyBuddyRewardBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding9 = null;
        }
        activityStudyBuddyRewardBinding9.recyclerView.setItemAnimator(null);
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding10 = this.binding;
        if (activityStudyBuddyRewardBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding10 = null;
        }
        activityStudyBuddyRewardBinding10.recyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(UIHelper.dip2px(studyBuddyRewardActivity, 24.0f), 0, false, 6, null));
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding11 = this.binding;
        if (activityStudyBuddyRewardBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding11 = null;
        }
        NestedScrollView scrollContainer = activityStudyBuddyRewardBinding11.scrollContainer;
        Intrinsics.checkNotNullExpressionValue(scrollContainer, "scrollContainer");
        NestedScrollView nestedScrollView = scrollContainer;
        if (nestedScrollView.isLaidOut() && !nestedScrollView.isLayoutRequested()) {
            ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding12 = this.binding;
            if (activityStudyBuddyRewardBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityStudyBuddyRewardBinding12 = null;
            }
            EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = activityStudyBuddyRewardBinding12.nestedContainer;
            ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding13 = this.binding;
            if (activityStudyBuddyRewardBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStudyBuddyRewardBinding2 = activityStudyBuddyRewardBinding13;
            }
            edgeToEdgeConstraintLayout.setMinHeight(activityStudyBuddyRewardBinding2.scrollContainer.getHeight());
            return;
        }
        nestedScrollView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$configureView$$inlined$doOnLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                view.removeOnLayoutChangeListener(this);
                ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding14 = StudyBuddyRewardActivity.this.binding;
                ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding15 = null;
                if (activityStudyBuddyRewardBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityStudyBuddyRewardBinding14 = null;
                }
                EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout2 = activityStudyBuddyRewardBinding14.nestedContainer;
                ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding16 = StudyBuddyRewardActivity.this.binding;
                if (activityStudyBuddyRewardBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityStudyBuddyRewardBinding15 = activityStudyBuddyRewardBinding16;
                }
                edgeToEdgeConstraintLayout2.setMinHeight(activityStudyBuddyRewardBinding15.scrollContainer.getHeight());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(StudyBuddyRewardActivity studyBuddyRewardActivity, View view) {
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput = studyBuddyRewardActivity.interactor;
        if (studyBuddyRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyRewardInteractorInput = null;
        }
        studyBuddyRewardInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(StudyBuddyRewardActivity studyBuddyRewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput = studyBuddyRewardActivity.interactor;
        if (studyBuddyRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyRewardInteractorInput = null;
        }
        studyBuddyRewardInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(StudyBuddyRewardActivity studyBuddyRewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput = studyBuddyRewardActivity.interactor;
        if (studyBuddyRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyRewardInteractorInput = null;
        }
        studyBuddyRewardInteractorInput.requestNextPractice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(StudyBuddyRewardActivity studyBuddyRewardActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyRewardInteractorInput studyBuddyRewardInteractorInput = studyBuddyRewardActivity.interactor;
        if (studyBuddyRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyRewardInteractorInput = null;
        }
        studyBuddyRewardInteractorInput.requestTryAgain();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void close() {
        StudyBuddyRewardRouterInput studyBuddyRewardRouterInput = this.router;
        if (studyBuddyRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRewardRouterInput = null;
        }
        studyBuddyRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayTryAgainResult() {
        Intent intent = new Intent();
        intent.putExtra("TRY_AGAIN_EXTRA", true);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayNextPracticeResult() {
        Intent intent = new Intent();
        intent.putExtra("NEXT_PRACTICE_EXTRA", true);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayScore(int score) {
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding = this.binding;
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding2 = null;
        if (activityStudyBuddyRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding = null;
        }
        activityStudyBuddyRewardBinding.progressBar.setListener(this.progressAnimationListener);
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding3 = this.binding;
        if (activityStudyBuddyRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding3 = null;
        }
        activityStudyBuddyRewardBinding3.progressBar.setDuration(2100);
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding4 = this.binding;
        if (activityStudyBuddyRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyBuddyRewardBinding2 = activityStudyBuddyRewardBinding4;
        }
        activityStudyBuddyRewardBinding2.progressBar.setProgress(score);
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void stopProgressAudio() {
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding = this.binding;
        if (activityStudyBuddyRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding = null;
        }
        activityStudyBuddyRewardBinding.progressBar.setListener(null);
        try {
            MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        try {
            MediaPlayer mediaPlayer2 = this.fillingProgressCompletedAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
        } catch (Exception unused2) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        if (create != null) {
            create.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayResultGroups(List<StudyBuddyResultGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        ActivityStudyBuddyRewardBinding activityStudyBuddyRewardBinding = this.binding;
        if (activityStudyBuddyRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyRewardBinding = null;
        }
        activityStudyBuddyRewardBinding.recyclerView.setAdapter(new StudyBuddyResultGroupAdapter(groups));
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayPaywall() {
        StudyBuddyRewardRouterInput studyBuddyRewardRouterInput = this.router;
        if (studyBuddyRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRewardRouterInput = null;
        }
        studyBuddyRewardRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayWinbackOffer() {
        StudyBuddyRewardRouterInput studyBuddyRewardRouterInput = this.router;
        if (studyBuddyRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRewardRouterInput = null;
        }
        studyBuddyRewardRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayIssueReportModal() {
        StudyBuddyRewardRouterInput studyBuddyRewardRouterInput = this.router;
        if (studyBuddyRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRewardRouterInput = null;
        }
        studyBuddyRewardRouterInput.openIssueReportModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput
    public void displayFeedbackModal() {
        new Handler(getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                StudyBuddyRewardActivity.displayFeedbackModal$lambda$0(StudyBuddyRewardActivity.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFeedbackModal$lambda$0(StudyBuddyRewardActivity studyBuddyRewardActivity) {
        if (studyBuddyRewardActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            StudyBuddyRewardRouterInput studyBuddyRewardRouterInput = studyBuddyRewardActivity.router;
            if (studyBuddyRewardRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                studyBuddyRewardRouterInput = null;
            }
            studyBuddyRewardRouterInput.openFeedbackModal();
        }
    }
}
