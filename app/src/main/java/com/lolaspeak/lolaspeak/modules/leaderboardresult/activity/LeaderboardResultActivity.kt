package com.lolaspeak.lolaspeak.modules.leaderboardresult.activity;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardResultBinding;
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultMiddleOrDemotionBinding;
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultPromotionBinding;
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultTopThreeBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.LeaderboardResultConfigurator;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractorInput;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultActivity.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/activity/LeaderboardResultActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/activity/LeaderboardResultActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/interactor/LeaderboardResultInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/router/LeaderboardResultRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityLeaderboardResultBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayMiddleOrDemotionResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayTopThreeResult", "displayPromotionResult", "currentLanguage", "", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardResultActivity extends LocalizedActivity implements LeaderboardResultActivityInput {
    public static final String LEADERBOARD_RESULT_DATA_EXTRA = "LEADERBOARD_RESULT_DATA_EXTRA";
    private ActivityLeaderboardResultBinding binding;
    private LeaderboardResultInteractorInput interactor;
    private LeaderboardResultRouterInput router;
    private ObjectAnimator starImageAnimator;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLeaderboardResultBinding inflate = ActivityLeaderboardResultBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LeaderboardResultInteractorInput leaderboardResultInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        LeaderboardResultConfigurator.INSTANCE.configure(this);
        configureView();
        LeaderboardResultInteractorInput leaderboardResultInteractorInput2 = this.interactor;
        if (leaderboardResultInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            leaderboardResultInteractorInput = leaderboardResultInteractorInput2;
        }
        leaderboardResultInteractorInput.initialize();
    }

    public final void configure(LeaderboardResultInteractorInput interactor, LeaderboardResultRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding = this.binding;
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding2 = null;
        if (activityLeaderboardResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding = null;
        }
        activityLeaderboardResultBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding3 = this.binding;
        if (activityLeaderboardResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding3 = null;
        }
        activityLeaderboardResultBinding3.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardResultActivity.configureView$lambda$0(LeaderboardResultActivity.this, view);
            }
        });
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding4 = this.binding;
        if (activityLeaderboardResultBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLeaderboardResultBinding2 = activityLeaderboardResultBinding4;
        }
        activityLeaderboardResultBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LeaderboardResultActivity.configureView$lambda$1(LeaderboardResultActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(LeaderboardResultActivity leaderboardResultActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LeaderboardResultInteractorInput leaderboardResultInteractorInput = leaderboardResultActivity.interactor;
        if (leaderboardResultInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardResultInteractorInput = null;
        }
        leaderboardResultInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(LeaderboardResultActivity leaderboardResultActivity, View view) {
        LeaderboardResultInteractorInput leaderboardResultInteractorInput = leaderboardResultActivity.interactor;
        if (leaderboardResultInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            leaderboardResultInteractorInput = null;
        }
        leaderboardResultInteractorInput.requestClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
    public void close() {
        LeaderboardResultRouterInput leaderboardResultRouterInput = this.router;
        if (leaderboardResultRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            leaderboardResultRouterInput = null;
        }
        leaderboardResultRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
    public void displayMiddleOrDemotionResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding = this.binding;
        if (activityLeaderboardResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding = null;
        }
        activityLeaderboardResultBinding.rootView.setBackgroundResource(R.drawable.background_linear_gradient_black);
        LayoutInflater from = LayoutInflater.from(this);
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding2 = this.binding;
        if (activityLeaderboardResultBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding2 = null;
        }
        LeaderboardResultMiddleOrDemotionBinding inflate = LeaderboardResultMiddleOrDemotionBinding.inflate(from, activityLeaderboardResultBinding2.contentContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding3 = this.binding;
        if (activityLeaderboardResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding3 = null;
        }
        activityLeaderboardResultBinding3.contentContainer.removeAllViews();
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding4 = this.binding;
        if (activityLeaderboardResultBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding4 = null;
        }
        activityLeaderboardResultBinding4.contentContainer.addView(inflate.getRoot());
        if (data.getZone() == LeaderboardZone.MIDDLE) {
            inflate.titleTextView.setText(R.string.screen_leaderboard_result_neutral_title);
            inflate.descriptionTextView.setText(R.string.screen_leaderboard_result_neutral_description);
            inflate.wishTextView.setText(R.string.screen_leaderboard_result_neutral_wish);
            inflate.redArrowIcon.setVisibility(8);
        } else if (data.getZone() == LeaderboardZone.DEMOTION) {
            inflate.titleTextView.setText(R.string.screen_leaderboard_result_demotion_title);
            inflate.descriptionTextView.setText(R.string.screen_leaderboard_result_demotion_description);
            inflate.wishTextView.setText(R.string.screen_leaderboard_result_demotion_wish);
            inflate.redArrowIcon.setVisibility(0);
        }
        LeaderboardResultLeague lowerLeague = data.getLowerLeague();
        if (lowerLeague != null) {
            ImageView lowerLeagueImage = inflate.lowerLeagueImage;
            Intrinsics.checkNotNullExpressionValue(lowerLeagueImage, "lowerLeagueImage");
            DownloadImageTask.execute$default(new DownloadImageTask(lowerLeagueImage), lowerLeague.getImage(), null, 2, null);
        }
        LeaderboardResultLeague upperLeague = data.getUpperLeague();
        if (upperLeague != null) {
            ImageView upperLeagueImage = inflate.upperLeagueImage;
            Intrinsics.checkNotNullExpressionValue(upperLeagueImage, "upperLeagueImage");
            DownloadImageTask.execute$default(new DownloadImageTask(upperLeagueImage), upperLeague.getImage(), null, 2, null);
        }
        ImageView newLeagueImage = inflate.newLeagueImage;
        Intrinsics.checkNotNullExpressionValue(newLeagueImage, "newLeagueImage");
        DownloadImageTask.execute$default(new DownloadImageTask(newLeagueImage), data.getNewLeague().getImage(), null, 2, null);
        inflate.leagueNameTextView.setText(data.getNewLeague().getName());
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
    public void displayTopThreeResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LayoutInflater from = LayoutInflater.from(this);
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding = this.binding;
        if (activityLeaderboardResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding = null;
        }
        LeaderboardResultTopThreeBinding inflate = LeaderboardResultTopThreeBinding.inflate(from, activityLeaderboardResultBinding.contentContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding2 = this.binding;
        if (activityLeaderboardResultBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding2 = null;
        }
        activityLeaderboardResultBinding2.contentContainer.removeAllViews();
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding3 = this.binding;
        if (activityLeaderboardResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding3 = null;
        }
        activityLeaderboardResultBinding3.contentContainer.addView(inflate.getRoot());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
        ImageView avatarImage = inflate.avatarImage;
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage");
        DownloadImageTask.execute$default(new DownloadImageTask(avatarImage), data.getUser().getAvatar(), null, 2, null);
        inflate.placeTextView.setText(String.valueOf(data.getPosition()));
        int position = data.getPosition();
        if (position == 1) {
            inflate.crownImage.setImageResource(R.drawable.crown_gold);
            inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_58);
        } else if (position == 2) {
            inflate.crownImage.setImageResource(R.drawable.crown_silver);
            inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_58);
        } else {
            if (position != 3) {
                return;
            }
            inflate.crownImage.setImageResource(R.drawable.crown_bronze);
            inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_58);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput
    public void displayPromotionResult(LeaderboardResultData data, String currentLanguage) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        LayoutInflater from = LayoutInflater.from(this);
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding = this.binding;
        if (activityLeaderboardResultBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding = null;
        }
        LeaderboardResultPromotionBinding inflate = LeaderboardResultPromotionBinding.inflate(from, activityLeaderboardResultBinding.contentContainer, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding2 = this.binding;
        if (activityLeaderboardResultBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding2 = null;
        }
        activityLeaderboardResultBinding2.contentContainer.removeAllViews();
        ActivityLeaderboardResultBinding activityLeaderboardResultBinding3 = this.binding;
        if (activityLeaderboardResultBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLeaderboardResultBinding3 = null;
        }
        activityLeaderboardResultBinding3.contentContainer.addView(inflate.getRoot());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
        inflate.descriptionTextView.setText(getString(R.string.screen_leaderboard_result_promotion_description, new Object[]{data.getNewLeague().getName()}));
        ImageView newLeagueImage = inflate.newLeagueImage;
        Intrinsics.checkNotNullExpressionValue(newLeagueImage, "newLeagueImage");
        DownloadImageTask.execute$default(new DownloadImageTask(newLeagueImage), data.getNewLeague().getImage(), null, 2, null);
        ImageView avatarImage = inflate.avatarImage;
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage");
        DownloadImageTask.execute$default(new DownloadImageTask(avatarImage), data.getUser().getAvatar(), null, 2, null);
        inflate.placeTextView.setText(String.valueOf(data.getPosition()));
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
