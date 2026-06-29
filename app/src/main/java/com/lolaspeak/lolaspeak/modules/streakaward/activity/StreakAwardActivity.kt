package com.lolaspeak.lolaspeak.modules.streakaward.activity;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityStreakAwardBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.modules.streakaward.StreakAwardConfigurator;
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput;
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType;
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouterInput;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakAwardActivity.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0016H\u0016J \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakaward/activity/StreakAwardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/streakaward/activity/StreakAwardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/streakaward/interactor/StreakAwardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/streakaward/router/StreakAwardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityStreakAwardBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayStreakDay", "goal", "", "displayStarImage", "visible", "", "displayGiftText", "type", "Lcom/lolaspeak/lolaspeak/modules/streakaward/model/StreaksReachedGoalType;", "count", "displayGiftImage", "iconId", "displayContinueButton", "displayContinueBroadcast", "displayUpdateModal", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakAwardActivity extends LocalizedActivity implements StreakAwardActivityInput {
    public static final String REACHED_GOAL_EXTRA = "REACHED_GOAL_EXTRA";
    public static final String STREAK_AWARD_CONTINUE_ACTION = "STREAK_AWARD_CONTINUE_ACTION";
    public static final String STREAK_AWARD_TYPE = "STREAK_AWARD_TYPE";
    private ActivityStreakAwardBinding binding;
    private StreakAwardInteractorInput interactor;
    private StreakAwardRouterInput router;
    private ObjectAnimator starImageAnimator;

    /* compiled from: StreakAwardActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StreaksReachedGoalType.values().length];
            try {
                iArr[StreaksReachedGoalType.VIDEOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StreaksReachedGoalType.ICONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StreaksReachedGoalType.FREEZES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStreakAwardBinding inflate = ActivityStreakAwardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        StreakAwardInteractorInput streakAwardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        StreakAwardConfigurator.INSTANCE.configure(this);
        configureView();
        StreakAwardInteractorInput streakAwardInteractorInput2 = this.interactor;
        if (streakAwardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            streakAwardInteractorInput = streakAwardInteractorInput2;
        }
        streakAwardInteractorInput.initialize();
    }

    public final void configure(StreakAwardInteractorInput interactor, StreakAwardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityStreakAwardBinding activityStreakAwardBinding = this.binding;
        ActivityStreakAwardBinding activityStreakAwardBinding2 = null;
        if (activityStreakAwardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakAwardBinding = null;
        }
        activityStreakAwardBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StreakAwardActivity.configureView$lambda$0(StreakAwardActivity.this, view);
            }
        });
        ActivityStreakAwardBinding activityStreakAwardBinding3 = this.binding;
        if (activityStreakAwardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakAwardBinding3 = null;
        }
        activityStreakAwardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityStreakAwardBinding activityStreakAwardBinding4 = this.binding;
        if (activityStreakAwardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStreakAwardBinding2 = activityStreakAwardBinding4;
        }
        activityStreakAwardBinding2.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StreakAwardActivity.configureView$lambda$1(StreakAwardActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(StreakAwardActivity streakAwardActivity, View view) {
        StreakAwardInteractorInput streakAwardInteractorInput = streakAwardActivity.interactor;
        if (streakAwardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            streakAwardInteractorInput = null;
        }
        streakAwardInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(StreakAwardActivity streakAwardActivity, View view) {
        StreakAwardInteractorInput streakAwardInteractorInput = streakAwardActivity.interactor;
        if (streakAwardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            streakAwardInteractorInput = null;
        }
        streakAwardInteractorInput.requestContinue();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void close() {
        StreakAwardRouterInput streakAwardRouterInput = this.router;
        if (streakAwardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            streakAwardRouterInput = null;
        }
        streakAwardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayStreakDay(int goal) {
        ActivityStreakAwardBinding activityStreakAwardBinding = this.binding;
        if (activityStreakAwardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakAwardBinding = null;
        }
        activityStreakAwardBinding.streakDayText.setText(String.valueOf(goal));
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayStarImage(boolean visible) {
        ActivityStreakAwardBinding activityStreakAwardBinding = null;
        if (visible) {
            ActivityStreakAwardBinding activityStreakAwardBinding2 = this.binding;
            if (activityStreakAwardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityStreakAwardBinding2 = null;
            }
            activityStreakAwardBinding2.starImage.setVisibility(0);
            ActivityStreakAwardBinding activityStreakAwardBinding3 = this.binding;
            if (activityStreakAwardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakAwardBinding = activityStreakAwardBinding3;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(activityStreakAwardBinding.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
            ofFloat.setDuration(30000L);
            ofFloat.setRepeatCount(-1);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.start();
            this.starImageAnimator = ofFloat;
            return;
        }
        ActivityStreakAwardBinding activityStreakAwardBinding4 = this.binding;
        if (activityStreakAwardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStreakAwardBinding = activityStreakAwardBinding4;
        }
        activityStreakAwardBinding.starImage.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayGiftText(StreaksReachedGoalType type, int count) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        ActivityStreakAwardBinding activityStreakAwardBinding = null;
        if (i == 1) {
            ActivityStreakAwardBinding activityStreakAwardBinding2 = this.binding;
            if (activityStreakAwardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakAwardBinding = activityStreakAwardBinding2;
            }
            activityStreakAwardBinding.giftTextView.setText(R.string.achievements_streak_exclusive_content_unlocked);
            return;
        }
        if (i == 2) {
            ActivityStreakAwardBinding activityStreakAwardBinding3 = this.binding;
            if (activityStreakAwardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakAwardBinding = activityStreakAwardBinding3;
            }
            activityStreakAwardBinding.giftTextView.setText(R.string.achievements_streak_new_icon_unlocked);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String quantityString = getResources().getQuantityString(R.plurals.achievements_plural_streak_freezes, count, Integer.valueOf(count));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        ActivityStreakAwardBinding activityStreakAwardBinding4 = this.binding;
        if (activityStreakAwardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStreakAwardBinding = activityStreakAwardBinding4;
        }
        activityStreakAwardBinding.giftTextView.setText(quantityString);
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayGiftImage(StreaksReachedGoalType type, int count, int iconId) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(type, "type");
        int i3 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        ActivityStreakAwardBinding activityStreakAwardBinding = null;
        if (i3 == 1) {
            ActivityStreakAwardBinding activityStreakAwardBinding2 = this.binding;
            if (activityStreakAwardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityStreakAwardBinding2 = null;
            }
            activityStreakAwardBinding2.giftImageView.setImageResource(R.drawable.ic_gift_video);
            ActivityStreakAwardBinding activityStreakAwardBinding3 = this.binding;
            if (activityStreakAwardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakAwardBinding = activityStreakAwardBinding3;
            }
            ShapeableImageView giftImageView = activityStreakAwardBinding.giftImageView;
            Intrinsics.checkNotNullExpressionValue(giftImageView, "giftImageView");
            ShapeableImageView shapeableImageView = giftImageView;
            ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
            if (layoutParams != null) {
                StreakAwardActivity streakAwardActivity = this;
                layoutParams.width = UIHelper.dip2px(streakAwardActivity, 250.0f);
                layoutParams.height = UIHelper.dip2px(streakAwardActivity, 100.0f);
                shapeableImageView.setLayoutParams(layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        if (i3 != 2) {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ActivityStreakAwardBinding activityStreakAwardBinding4 = this.binding;
            if (activityStreakAwardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStreakAwardBinding = activityStreakAwardBinding4;
            }
            ShapeableImageView shapeableImageView2 = activityStreakAwardBinding.giftImageView;
            if (count == 1) {
                i2 = R.drawable.ic_freeze_one;
            } else if (count == 2) {
                i2 = R.drawable.ic_freeze_two;
            } else {
                i2 = R.drawable.ic_freeze_three;
            }
            shapeableImageView2.setImageResource(i2);
            return;
        }
        if (AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
            i = AppIconSelectorHelper.INSTANCE.getIconData(iconId).getIconResource();
        } else {
            i = R.drawable.icon_lola_unknown;
        }
        ActivityStreakAwardBinding activityStreakAwardBinding5 = this.binding;
        if (activityStreakAwardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakAwardBinding5 = null;
        }
        activityStreakAwardBinding5.giftImageView.setImageResource(i);
        ActivityStreakAwardBinding activityStreakAwardBinding6 = this.binding;
        if (activityStreakAwardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStreakAwardBinding = activityStreakAwardBinding6;
        }
        ShapeableImageView giftImageView2 = activityStreakAwardBinding.giftImageView;
        Intrinsics.checkNotNullExpressionValue(giftImageView2, "giftImageView");
        ShapeableImageView shapeableImageView3 = giftImageView2;
        ViewGroup.LayoutParams layoutParams2 = shapeableImageView3.getLayoutParams();
        if (layoutParams2 != null) {
            StreakAwardActivity streakAwardActivity2 = this;
            layoutParams2.width = UIHelper.dip2px(streakAwardActivity2, 100.0f);
            layoutParams2.height = UIHelper.dip2px(streakAwardActivity2, 100.0f);
            shapeableImageView3.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayContinueButton(StreaksReachedGoalType type) {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        ActivityStreakAwardBinding activityStreakAwardBinding = this.binding;
        if (activityStreakAwardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStreakAwardBinding = null;
        }
        Button button = activityStreakAwardBinding.continueButton;
        int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i2 == 1) {
            i = R.string.achievements_streak_see_exclusive_content;
        } else if (i2 == 2) {
            i = R.string.achievements_streak_choose_icon;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.common_continue;
        }
        button.setText(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayContinueBroadcast(StreaksReachedGoalType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intent intent = new Intent(STREAK_AWARD_CONTINUE_ACTION);
        intent.putExtra(STREAK_AWARD_TYPE, type);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivityInput
    public void displayUpdateModal() {
        StreakAwardRouterInput streakAwardRouterInput = this.router;
        if (streakAwardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            streakAwardRouterInput = null;
        }
        streakAwardRouterInput.openUpdateModal();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ObjectAnimator objectAnimator = this.starImageAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
