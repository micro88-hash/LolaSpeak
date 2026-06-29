package com.lolaspeak.lolaspeak.modules.leaderboarduser.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardUserBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.LeaderboardUserConfigurator;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUserActivity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0019H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/activity/LeaderboardUserActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/activity/LeaderboardUserActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/interactor/LeaderboardUserInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/leaderboarduser/router/LeaderboardUserRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityLeaderboardUserBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayOnboardingMode", "displayEditMode", "displayGenerateScreen", "displayInvitationScreen", "displayLeaderboardScreen", "displayAvatar", "avatarUrl", "", "displayUsername", "username", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardUserActivity extends LocalizedActivity implements LeaderboardUserActivityInput {
    public static final String AVATAR_URL_EXTRA = "AVATAR_URL_EXTRA";
    public static final String IS_EDIT_MODE_EXTRA = "IS_EDIT_MODE_EXTRA";
    public static final String USERNAME_EXTRA = "USERNAME_EXTRA";
    private ActivityLeaderboardUserBinding binding;
    private LeaderboardUserInteractorInput interactor;
    private LeaderboardUserRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLeaderboardUserBinding inflate = ActivityLeaderboardUserBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        LeaderboardUserConfigurator.INSTANCE.configure(this);
        configureView();
        LeaderboardUserInteractorInput leaderboardUserInteractorInput2 = this.interactor;
        if (leaderboardUserInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardUserInteractorInput = leaderboardUserInteractorInput2;
        }
        leaderboardUserInteractorInput.initialize();
    }

    public final void configure(LeaderboardUserInteractorInput interactor, LeaderboardUserRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding2 = null;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.editBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.configureView$lambda$0(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding3 = this.binding;
        if (activityLeaderboardUserBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding3 = null;
        }
        activityLeaderboardUserBinding3.editCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.configureView$lambda$1(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding4 = this.binding;
        if (activityLeaderboardUserBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding4 = null;
        }
        activityLeaderboardUserBinding4.avatarUpdateButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.configureView$lambda$2(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding5 = this.binding;
        if (activityLeaderboardUserBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding5 = null;
        }
        activityLeaderboardUserBinding5.usernameUpdateButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.configureView$lambda$3(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding6 = this.binding;
        if (activityLeaderboardUserBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding6 = null;
        }
        LeaderboardUserActivity leaderboardUserActivity = this;
        activityLeaderboardUserBinding6.invitationNextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding7 = this.binding;
        if (activityLeaderboardUserBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding7 = null;
        }
        activityLeaderboardUserBinding7.editContinueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding8 = this.binding;
        if (activityLeaderboardUserBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding8 = null;
        }
        activityLeaderboardUserBinding8.usernameUpdateButton.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding9 = this.binding;
        if (activityLeaderboardUserBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding9 = null;
        }
        activityLeaderboardUserBinding9.generateUsernameText.setBackground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding10 = this.binding;
        if (activityLeaderboardUserBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding10 = null;
        }
        activityLeaderboardUserBinding10.avatarUpdateButton.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding11 = this.binding;
        if (activityLeaderboardUserBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardUserBinding2 = activityLeaderboardUserBinding11;
        }
        activityLeaderboardUserBinding2.generateAvatarText.setBackground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        LeaderboardUserInteractorInput leaderboardUserInteractorInput2 = null;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.trackLeaderboardUserInfoCloseEvent();
        LeaderboardUserInteractorInput leaderboardUserInteractorInput3 = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardUserInteractorInput2 = leaderboardUserInteractorInput3;
        }
        leaderboardUserInteractorInput2.requestInvitationScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(LeaderboardUserActivity leaderboardUserActivity, View view) {
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        LeaderboardUserInteractorInput leaderboardUserInteractorInput2 = null;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.trackLeaderboardUserInfoCloseEvent();
        LeaderboardUserInteractorInput leaderboardUserInteractorInput3 = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardUserInteractorInput2 = leaderboardUserInteractorInput3;
        }
        leaderboardUserInteractorInput2.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.requestGenerateAvatar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.requestGenerateUsername();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void close() {
        LeaderboardUserRouterInput leaderboardUserRouterInput = this.router;
        if (leaderboardUserRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            leaderboardUserRouterInput = null;
        }
        leaderboardUserRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayOnboardingMode() {
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding2 = null;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.invitationCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.displayOnboardingMode$lambda$0(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding3 = this.binding;
        if (activityLeaderboardUserBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding3 = null;
        }
        activityLeaderboardUserBinding3.invitationNoThanks.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.displayOnboardingMode$lambda$1(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding4 = this.binding;
        if (activityLeaderboardUserBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding4 = null;
        }
        activityLeaderboardUserBinding4.invitationNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.displayOnboardingMode$lambda$2(LeaderboardUserActivity.this, view);
            }
        });
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding5 = this.binding;
        if (activityLeaderboardUserBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding5 = null;
        }
        activityLeaderboardUserBinding5.editBackButton.setVisibility(0);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding6 = this.binding;
        if (activityLeaderboardUserBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding6 = null;
        }
        activityLeaderboardUserBinding6.editCloseButton.setVisibility(8);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding7 = this.binding;
        if (activityLeaderboardUserBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding7 = null;
        }
        activityLeaderboardUserBinding7.editContinueButton.setText(R.string.screen_leaderboard_join_weekly_tournaments);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding8 = this.binding;
        if (activityLeaderboardUserBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardUserBinding2 = activityLeaderboardUserBinding8;
        }
        activityLeaderboardUserBinding2.editContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.displayOnboardingMode$lambda$3(LeaderboardUserActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayOnboardingMode$lambda$0(LeaderboardUserActivity leaderboardUserActivity, View view) {
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        LeaderboardUserInteractorInput leaderboardUserInteractorInput2 = null;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.trackLeaderboardJoinCloseEvent();
        LeaderboardUserInteractorInput leaderboardUserInteractorInput3 = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardUserInteractorInput2 = leaderboardUserInteractorInput3;
        }
        leaderboardUserInteractorInput2.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayOnboardingMode$lambda$1(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        LeaderboardUserInteractorInput leaderboardUserInteractorInput2 = null;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.trackLeaderboardJoinCloseEvent();
        LeaderboardUserInteractorInput leaderboardUserInteractorInput3 = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardUserInteractorInput2 = leaderboardUserInteractorInput3;
        }
        leaderboardUserInteractorInput2.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayOnboardingMode$lambda$2(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.requestGenerateScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayOnboardingMode$lambda$3(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.requestCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayEditMode() {
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding2 = null;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.mainPager.removeViewAt(0);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding3 = this.binding;
        if (activityLeaderboardUserBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding3 = null;
        }
        activityLeaderboardUserBinding3.editBackButton.setVisibility(8);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding4 = this.binding;
        if (activityLeaderboardUserBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding4 = null;
        }
        activityLeaderboardUserBinding4.editCloseButton.setVisibility(0);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding5 = this.binding;
        if (activityLeaderboardUserBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding5 = null;
        }
        activityLeaderboardUserBinding5.editContinueButton.setText(R.string.common_save);
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding6 = this.binding;
        if (activityLeaderboardUserBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardUserBinding2 = activityLeaderboardUserBinding6;
        }
        activityLeaderboardUserBinding2.editContinueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardUserActivity.displayEditMode$lambda$0(LeaderboardUserActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayEditMode$lambda$0(LeaderboardUserActivity leaderboardUserActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardUserInteractorInput leaderboardUserInteractorInput = leaderboardUserActivity.interactor;
        if (leaderboardUserInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardUserInteractorInput = null;
        }
        leaderboardUserInteractorInput.requestSaveChanges();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayGenerateScreen() {
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.mainPager.setCurrentItem(1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayInvitationScreen() {
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.mainPager.setCurrentItem(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayLeaderboardScreen() {
        LeaderboardUserRouterInput leaderboardUserRouterInput = this.router;
        if (leaderboardUserRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            leaderboardUserRouterInput = null;
        }
        leaderboardUserRouterInput.openLeaderboardScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayAvatar(String avatarUrl) {
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        ImageView avatarImage = activityLeaderboardUserBinding.avatarImage;
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage");
        DownloadImageTask.execute$default(new DownloadImageTask(avatarImage), avatarUrl, null, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
    public void displayUsername(String username) {
        Intrinsics.checkNotNullParameter(username, "username");
        ActivityLeaderboardUserBinding activityLeaderboardUserBinding = this.binding;
        if (activityLeaderboardUserBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardUserBinding = null;
        }
        activityLeaderboardUserBinding.usernameTextView.setText(username);
    }
}
