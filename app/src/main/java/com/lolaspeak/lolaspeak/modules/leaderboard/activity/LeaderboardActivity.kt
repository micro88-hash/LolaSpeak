package com.lolaspeak.lolaspeak.modules.leaderboard.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.leaderboard.LeaderboardConfigurator;
import com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent;
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractorInput;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouterInput;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardActivity.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0014J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J,\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001aH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/activity/LeaderboardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/activity/LeaderboardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/interactor/LeaderboardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/router/LeaderboardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityLeaderboardBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayLoaderState", "visible", "", "displayLeaderboard", "end_timestamp", "", "leagues", "", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardLeagueItem;", "users", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardActivity extends LocalizedActivity implements LeaderboardActivityInput {
    private ActivityLeaderboardBinding binding;
    private LeaderboardInteractorInput interactor;
    private LeaderboardRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLeaderboardBinding inflate = ActivityLeaderboardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        LeaderboardConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(LeaderboardInteractorInput interactor, LeaderboardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityLeaderboardBinding activityLeaderboardBinding = this.binding;
        ActivityLeaderboardBinding activityLeaderboardBinding2 = null;
        if (activityLeaderboardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityLeaderboardBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = LeaderboardActivity.configureView$lambda$0(LeaderboardActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityLeaderboardBinding activityLeaderboardBinding3 = this.binding;
        if (activityLeaderboardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding3 = null;
        }
        activityLeaderboardBinding3.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardActivity.configureView$lambda$1(LeaderboardActivity.this, view);
            }
        });
        ActivityLeaderboardBinding activityLeaderboardBinding4 = this.binding;
        if (activityLeaderboardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding4 = null;
        }
        activityLeaderboardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardBinding activityLeaderboardBinding5 = this.binding;
        if (activityLeaderboardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardBinding2 = activityLeaderboardBinding5;
        }
        activityLeaderboardBinding2.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardActivity.configureView$lambda$2(LeaderboardActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(LeaderboardActivity leaderboardActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityLeaderboardBinding activityLeaderboardBinding = leaderboardActivity.binding;
        ActivityLeaderboardBinding activityLeaderboardBinding2 = null;
        if (activityLeaderboardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding = null;
        }
        LeaderboardComponent leaderboardComponent = activityLeaderboardBinding.leaderboardComponent;
        Intrinsics.checkNotNullExpressionValue(leaderboardComponent, "leaderboardComponent");
        LeaderboardComponent leaderboardComponent2 = leaderboardComponent;
        leaderboardComponent2.setPadding(leaderboardComponent2.getPaddingLeft(), leaderboardComponent2.getPaddingTop(), leaderboardComponent2.getPaddingRight(), insets2.bottom);
        ActivityLeaderboardBinding activityLeaderboardBinding3 = leaderboardActivity.binding;
        if (activityLeaderboardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding3 = null;
        }
        activityLeaderboardBinding3.leaderboardComponent.setTopPadding(insets2.top);
        ActivityLeaderboardBinding activityLeaderboardBinding4 = leaderboardActivity.binding;
        if (activityLeaderboardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardBinding2 = activityLeaderboardBinding4;
        }
        activityLeaderboardBinding2.leaderboardComponent.initCollapsableHeader();
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(LeaderboardActivity leaderboardActivity, View view) {
        LeaderboardInteractorInput leaderboardInteractorInput = leaderboardActivity.interactor;
        if (leaderboardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardInteractorInput = null;
        }
        leaderboardInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(LeaderboardActivity leaderboardActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardInteractorInput leaderboardInteractorInput = leaderboardActivity.interactor;
        if (leaderboardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardInteractorInput = null;
        }
        leaderboardInteractorInput.requestClose();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        LeaderboardInteractorInput leaderboardInteractorInput = this.interactor;
        if (leaderboardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardInteractorInput = null;
        }
        leaderboardInteractorInput.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivityInput
    public void close() {
        LeaderboardRouterInput leaderboardRouterInput = this.router;
        if (leaderboardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            leaderboardRouterInput = null;
        }
        leaderboardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityLeaderboardBinding activityLeaderboardBinding = this.binding;
        if (activityLeaderboardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding = null;
        }
        FrameLayout loader = activityLeaderboardBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivityInput
    public void displayLeaderboard(long endTimestamp, List<LeaderboardLeagueItem> leagues, List<LeaderboardUserItem> users) {
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(users, "users");
        ActivityLeaderboardBinding activityLeaderboardBinding = this.binding;
        if (activityLeaderboardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardBinding = null;
        }
        activityLeaderboardBinding.leaderboardComponent.setData(endTimestamp, leagues, users);
    }
}
