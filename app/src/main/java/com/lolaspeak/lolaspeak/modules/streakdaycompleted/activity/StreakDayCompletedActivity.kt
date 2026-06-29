package com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity;

import android.os.Bundle;
import android.view.View;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityStreakDayCompletedBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.StreakDayCompletedConfigurator;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakDayCompletedActivity.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J4\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00172\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/activity/StreakDayCompletedActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/activity/StreakDayCompletedActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/interactor/StreakDayCompletedInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/router/StreakDayCompletedRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityStreakDayCompletedBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayShareStreak", "currentStreaksCount", "", "displayUserStreak", "lastWeek", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "displayStreakAward", "reachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakDayCompletedActivity extends LocalizedActivity implements StreakDayCompletedActivityInput {
    public static final String STREAK_PROGRESS_EXTRA = "STREAK_PROGRESS_EXTRA";
    private ActivityStreakDayCompletedBinding binding;
    private StreakDayCompletedInteractorInput interactor;
    private StreakDayCompletedRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStreakDayCompletedBinding inflate = ActivityStreakDayCompletedBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        StreakDayCompletedInteractorInput streakDayCompletedInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        StreakDayCompletedConfigurator.INSTANCE.configure(this);
        configureView();
        StreakDayCompletedInteractorInput streakDayCompletedInteractorInput2 = this.interactor;
        if (streakDayCompletedInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            streakDayCompletedInteractorInput = streakDayCompletedInteractorInput2;
        }
        streakDayCompletedInteractorInput.initialize();
    }

    public final void configure(StreakDayCompletedInteractorInput interactor, StreakDayCompletedRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding = this.binding;
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding2 = null;
        if (activityStreakDayCompletedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakDayCompletedBinding = null;
        }
        activityStreakDayCompletedBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StreakDayCompletedActivity.configureView$lambda$0(StreakDayCompletedActivity.this, view);
            }
        });
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding3 = this.binding;
        if (activityStreakDayCompletedBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakDayCompletedBinding3 = null;
        }
        activityStreakDayCompletedBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding4 = this.binding;
        if (activityStreakDayCompletedBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakDayCompletedBinding4 = null;
        }
        activityStreakDayCompletedBinding4.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StreakDayCompletedActivity.configureView$lambda$1(StreakDayCompletedActivity.this, view);
            }
        });
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding5 = this.binding;
        if (activityStreakDayCompletedBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakDayCompletedBinding5 = null;
        }
        activityStreakDayCompletedBinding5.usersStreakComponent.hideIconButton();
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding6 = this.binding;
        if (activityStreakDayCompletedBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStreakDayCompletedBinding2 = activityStreakDayCompletedBinding6;
        }
        activityStreakDayCompletedBinding2.usersStreakComponent.setOnShareClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = StreakDayCompletedActivity.configureView$lambda$2(StreakDayCompletedActivity.this);
                return configureView$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(StreakDayCompletedActivity streakDayCompletedActivity, View view) {
        StreakDayCompletedInteractorInput streakDayCompletedInteractorInput = streakDayCompletedActivity.interactor;
        if (streakDayCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            streakDayCompletedInteractorInput = null;
        }
        streakDayCompletedInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(StreakDayCompletedActivity streakDayCompletedActivity, View view) {
        StreakDayCompletedInteractorInput streakDayCompletedInteractorInput = streakDayCompletedActivity.interactor;
        if (streakDayCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            streakDayCompletedInteractorInput = null;
        }
        streakDayCompletedInteractorInput.requestContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(StreakDayCompletedActivity streakDayCompletedActivity) {
        StreakDayCompletedInteractorInput streakDayCompletedInteractorInput = streakDayCompletedActivity.interactor;
        if (streakDayCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            streakDayCompletedInteractorInput = null;
        }
        streakDayCompletedInteractorInput.requestShareStreak();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
    public void close() {
        StreakDayCompletedRouterInput streakDayCompletedRouterInput = this.router;
        if (streakDayCompletedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            streakDayCompletedRouterInput = null;
        }
        streakDayCompletedRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
    public void displayShareStreak(int currentStreaksCount) {
        StreakDayCompletedRouterInput streakDayCompletedRouterInput = this.router;
        if (streakDayCompletedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            streakDayCompletedRouterInput = null;
        }
        streakDayCompletedRouterInput.openShareStreak(currentStreaksCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
    public void displayUserStreak(int currentStreaksCount, List<StreakData> lastWeek, List<Integer> challengeStreaksDays, int challengeStreaksProgress) {
        Intrinsics.checkNotNullParameter(lastWeek, "lastWeek");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding = this.binding;
        ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding2 = null;
        if (activityStreakDayCompletedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakDayCompletedBinding = null;
        }
        activityStreakDayCompletedBinding.usersStreakComponent.setData(currentStreaksCount, 0, lastWeek, challengeStreaksDays, challengeStreaksProgress);
        if (currentStreaksCount == 1) {
            ActivityStreakDayCompletedBinding activityStreakDayCompletedBinding3 = this.binding;
            if (activityStreakDayCompletedBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakDayCompletedBinding2 = activityStreakDayCompletedBinding3;
            }
            activityStreakDayCompletedBinding2.usersStreakComponent.showChallengeStartedText();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivityInput
    public void displayStreakAward(StreaksReachedGoal reachedGoal) {
        Intrinsics.checkNotNullParameter(reachedGoal, "reachedGoal");
        StreakDayCompletedRouterInput streakDayCompletedRouterInput = this.router;
        if (streakDayCompletedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            streakDayCompletedRouterInput = null;
        }
        streakDayCompletedRouterInput.openStreakAward(reachedGoal);
    }
}
