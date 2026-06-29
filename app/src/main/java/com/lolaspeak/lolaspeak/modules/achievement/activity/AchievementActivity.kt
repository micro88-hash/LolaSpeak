package com.lolaspeak.lolaspeak.modules.achievement.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.achievement.AchievementConfigurator;
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouterInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementActivity.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0019H\u0016J\u0012\u0010 \u001a\u00020\f2\b\b\u0001\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/activity/AchievementActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/achievement/activity/AchievementActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/achievement/interactor/AchievementInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/achievement/router/AchievementRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityAchievementBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayTitle", "isNewAchievement", "", "displayLogo", "image", "", "resId", "", "displayKind", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "displayLevel", "level", "displayCourseLogo", "displayResult", "totalAmount", "shareAchievement", "shareImage", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementActivity extends LocalizedActivity implements AchievementActivityInput {
    public static final String ACHIEVEMENT_ITEM_EXTRA = "ACHIEVEMENT_ITEM_EXTRA";
    public static final String IS_NEW_ACHIEVEMENT_EXTRA = "IS_NEW_ACHIEVEMENT_EXTRA";
    private ActivityAchievementBinding binding;
    private AchievementInteractorInput interactor;
    private AchievementRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAchievementBinding inflate = ActivityAchievementBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        AchievementInteractorInput achievementInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        AchievementConfigurator.INSTANCE.configure(this);
        configureView();
        AchievementInteractorInput achievementInteractorInput2 = this.interactor;
        if (achievementInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            achievementInteractorInput = achievementInteractorInput2;
        }
        achievementInteractorInput.initialize();
    }

    public final void configure(AchievementInteractorInput interactor, AchievementRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        ActivityAchievementBinding activityAchievementBinding2 = null;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AchievementActivity.configureView$lambda$0(AchievementActivity.this, view);
            }
        });
        ActivityAchievementBinding activityAchievementBinding3 = this.binding;
        if (activityAchievementBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding3 = null;
        }
        activityAchievementBinding3.noThanksTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AchievementActivity.configureView$lambda$1(AchievementActivity.this, view);
            }
        });
        ActivityAchievementBinding activityAchievementBinding4 = this.binding;
        if (activityAchievementBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding4 = null;
        }
        activityAchievementBinding4.shareButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityAchievementBinding activityAchievementBinding5 = this.binding;
        if (activityAchievementBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding5 = null;
        }
        activityAchievementBinding5.shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AchievementActivity.configureView$lambda$2(AchievementActivity.this, view);
            }
        });
        ActivityAchievementBinding activityAchievementBinding6 = this.binding;
        if (activityAchievementBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAchievementBinding2 = activityAchievementBinding6;
        }
        activityAchievementBinding2.achievementComponent.showShareButton(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(AchievementActivity achievementActivity, View view) {
        AchievementInteractorInput achievementInteractorInput = achievementActivity.interactor;
        if (achievementInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            achievementInteractorInput = null;
        }
        achievementInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(AchievementActivity achievementActivity, View view) {
        ActivityAchievementBinding activityAchievementBinding = achievementActivity.binding;
        AchievementInteractorInput achievementInteractorInput = null;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        TextView noThanksTextView = activityAchievementBinding.noThanksTextView;
        Intrinsics.checkNotNullExpressionValue(noThanksTextView, "noThanksTextView");
        ViewExtKt.performHapticFeedback(noThanksTextView);
        AchievementInteractorInput achievementInteractorInput2 = achievementActivity.interactor;
        if (achievementInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            achievementInteractorInput = achievementInteractorInput2;
        }
        achievementInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(AchievementActivity achievementActivity, View view) {
        ActivityAchievementBinding activityAchievementBinding = achievementActivity.binding;
        AchievementInteractorInput achievementInteractorInput = null;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        LinearLayout shareButton = activityAchievementBinding.shareButton;
        Intrinsics.checkNotNullExpressionValue(shareButton, "shareButton");
        ViewExtKt.performHapticFeedback(shareButton);
        AchievementInteractorInput achievementInteractorInput2 = achievementActivity.interactor;
        if (achievementInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            achievementInteractorInput = achievementInteractorInput2;
        }
        achievementInteractorInput.share();
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void close() {
        AchievementRouterInput achievementRouterInput = this.router;
        if (achievementRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            achievementRouterInput = null;
        }
        achievementRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayTitle(boolean isNewAchievement) {
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.showTitle(isNewAchievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setLogo(image);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayLogo(int resId) {
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setLogo(resId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayKind(AchievementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setKind(kind);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayLevel(int level) {
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setLevel(level);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayCourseLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setCourseLogo(image);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayResult(AchievementKind kind, int totalAmount) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setResult(kind, totalAmount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void displayResult(int resId) {
        ActivityAchievementBinding activityAchievementBinding = this.binding;
        if (activityAchievementBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementBinding = null;
        }
        activityAchievementBinding.achievementComponent.setResult(resId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput
    public void shareAchievement(String shareImage) {
        Intrinsics.checkNotNullParameter(shareImage, "shareImage");
        AchievementRouterInput achievementRouterInput = this.router;
        if (achievementRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            achievementRouterInput = null;
        }
        achievementRouterInput.openShareAchievement(shareImage);
    }
}
