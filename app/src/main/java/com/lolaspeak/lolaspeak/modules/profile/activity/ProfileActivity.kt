package com.lolaspeak.lolaspeak.modules.profile.activity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentResultListener;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.UsersStreakComponent;
import com.lolaspeak.lolaspeak.databinding.ActivityProfileBinding;
import com.lolaspeak.lolaspeak.databinding.ProfileLeaderboardButtonContainerBinding;
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.modules.profile.ProfileConfigurator;
import com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent;
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProfileActivity.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J<\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001e2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001bH\u0016J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001bH\u0016J\u0010\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u001bH\u0016J\u0018\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0015H\u0016J\b\u0010,\u001a\u00020\u000eH\u0016J\u0010\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u001bH\u0016J\u0010\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u001bH\u0016J\b\u00104\u001a\u00020\u000eH\u0016J\u0010\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u001bH\u0016J\b\u00107\u001a\u00020\u000eH\u0016J\b\u00108\u001a\u00020\u000eH\u0016J\b\u00109\u001a\u00020\u000eH\u0016J\u0010\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020<H\u0016J\u0018\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0016J\b\u0010A\u001a\u00020\u000eH\u0002J\u0010\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u0015H\u0016J\u0010\u0010D\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u0015H\u0016J\u0010\u0010F\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020?H\u0016J\u0016\u0010H\u001a\u00020\u000e2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020*0\u001eH\u0016J\b\u0010J\u001a\u00020\u000eH\u0016J\b\u0010K\u001a\u00020\u000eH\u0016J\b\u0010L\u001a\u00020\u000eH\u0016J\b\u0010M\u001a\u00020\u000eH\u0016J\b\u0010N\u001a\u00020\u000eH\u0016J\u0010\u0010O\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0015H\u0016J\b\u0010Q\u001a\u00020\u000eH\u0016J\b\u0010R\u001a\u00020\u000eH\u0016J\b\u0010S\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/profile/interactor/ProfileInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/profile/router/ProfileRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityProfileBinding;", "hallOfFameCarousel", "Lcom/lolaspeak/lolaspeak/modules/profile/components/HallOfFameCarouselComponent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "configure", "displayLoaderState", "visible", "", "displaySettings", "displayLoginButtons", "isAnonymousUser", "displayUserStreak", "streaksCount", "", "freezeCount", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "displayActivityTime", "time", "displayWordsSpoken", "wordsCount", "displayCourse", "courseId", "displayAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "displayScrollToStreak", "displayShareStreak", "currentStreakCount", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayUserStreakIconButtonShow", "iconResId", "displayUserStreakIconButtonHide", "displayIconChangeModal", "lastAvailableIconNumber", "displayClose", "displayLeaderboard", "displayCompetitionStart", "displayLeaderboardButtons", "leaderboardButtonsData", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "displayLeaderboardUserEdit", "avatar", "", "username", "submitEmail", "displayLoginButtonEnabled", "enabled", "displayMainActivity", "fromLogout", "displaySuccessEmailSent", "email", "displayHallOfFameCarousel", "achievements", "displayHallOfFame", "displayYoutube", "displayTiktok", "displayFacebook", "displayInstagram", "displayYourSubscription", "subscribed", "displayPaywall", "displayWinbackOffer", "onResume", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProfileActivity extends LocalizedActivity implements ProfileActivityInput {
    public static final String SCROLL_TO_STREAK_EXTRA = "SCROLL_TO_STREAK_EXTRA";
    private ActivityProfileBinding binding;
    private HallOfFameCarouselComponent hallOfFameCarousel;
    private ProfileInteractorInput interactor;
    private ProfileRouterInput router;

    /* compiled from: ProfileActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LeaderboardZone.values().length];
            try {
                iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LeaderboardZone.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LeaderboardZone.DEMOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityProfileBinding inflate = ActivityProfileBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ProfileInteractorInput profileInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ProfileConfigurator.INSTANCE.configure(this);
        configureView();
        ProfileInteractorInput profileInteractorInput2 = this.interactor;
        if (profileInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            profileInteractorInput = profileInteractorInput2;
        }
        profileInteractorInput.initialize();
    }

    private final void configureView() {
        final ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$0(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.settingsButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$1(ProfileActivity.this, view);
            }
        });
        ProfileActivity profileActivity = this;
        activityProfileBinding.loginButton.getRoot().setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.loginButton.textEdit.setBackground(BackgroundFactory.INSTANCE.textInput(profileActivity, 12.0f, 1.0f));
        activityProfileBinding.loginButton.textEdit.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda20
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean configureView$lambda$0$2;
                configureView$lambda$0$2 = ProfileActivity.configureView$lambda$0$2(ProfileActivity.this, textView, i, keyEvent);
                return configureView$lambda$0$2;
            }
        });
        activityProfileBinding.loginButton.arrowIcon.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.this.submitEmail();
            }
        });
        activityProfileBinding.leaderboardUserDataContainer.userAvatarView.setBackground(BackgroundFactory.INSTANCE.secondaryButton(profileActivity, 16.0f, 1.0f));
        activityProfileBinding.leaderboardUserDataContainer.editUserDataView.setBackground(BackgroundFactory.INSTANCE.secondaryButton(profileActivity, 16.0f, 1.0f));
        activityProfileBinding.leaderboardUserDataContainer.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$4(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.leaderboardButtonContainer.getRoot().setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.leaderboardButtonContainer.leaguePlace.setBackground(BackgroundFactory.INSTANCE.normalTextInput(profileActivity, 12.0f, 1.0f));
        activityProfileBinding.leaderboardButtonContainer.startText.setBackground(BackgroundFactory.INSTANCE.primaryButton(profileActivity, 12.0f, 1.0f));
        activityProfileBinding.usersStreak.setOnShareClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = ProfileActivity.configureView$lambda$0$5(ActivityProfileBinding.this, this);
                return configureView$lambda$0$5;
            }
        });
        activityProfileBinding.usersStreak.setOnChangeIconClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = ProfileActivity.configureView$lambda$0$6(ActivityProfileBinding.this, this);
                return configureView$lambda$0$6;
            }
        });
        activityProfileBinding.hallOfFameContainer.getRoot().setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.hallOfFameContainer.allButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(profileActivity, 16.0f, 1.0f));
        activityProfileBinding.hallOfFameContainer.allButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$7(ProfileActivity.this, view);
            }
        });
        RecyclerView itemsRecyclerView = activityProfileBinding.hallOfFameContainer.itemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(itemsRecyclerView, "itemsRecyclerView");
        HallOfFameCarouselComponent hallOfFameCarouselComponent = new HallOfFameCarouselComponent(itemsRecyclerView);
        this.hallOfFameCarousel = hallOfFameCarouselComponent;
        hallOfFameCarouselComponent.setOnItemClick(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = ProfileActivity.configureView$lambda$0$8(ActivityProfileBinding.this, this, (AchievementItem) obj);
                return configureView$lambda$0$8;
            }
        });
        activityProfileBinding.hallOfFameContainer.buttonPrev.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$9(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.hallOfFameContainer.buttonNext.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$10(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.socialContainer.facebookButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.socialContainer.facebookButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$11(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.socialContainer.instagramButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.socialContainer.instagramButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$12(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.socialContainer.tiktokButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.socialContainer.tiktokButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$13(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.socialContainer.youtubeButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.socialContainer.youtubeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$14(ProfileActivity.this, view);
            }
        });
        activityProfileBinding.subscriptionContainer.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        activityProfileBinding.subscriptionButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(profileActivity, 12.0f, 1.0f));
        activityProfileBinding.subscriptionButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.configureView$lambda$0$15(ProfileActivity.this, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(AppIconSelectorFragment.APP_ICON_SELECTOR_REQUEST_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda18
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                ProfileActivity.configureView$lambda$1(ProfileActivity.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ProfileActivity profileActivity, View view) {
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.openSettings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$2(ProfileActivity profileActivity, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        profileActivity.submitEmail();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestLeaderboardUserEdit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(ActivityProfileBinding activityProfileBinding, ProfileActivity profileActivity) {
        UsersStreakComponent usersStreak = activityProfileBinding.usersStreak;
        Intrinsics.checkNotNullExpressionValue(usersStreak, "usersStreak");
        ViewExtKt.performHapticFeedback(usersStreak);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestShareStreak();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(ActivityProfileBinding activityProfileBinding, ProfileActivity profileActivity) {
        UsersStreakComponent usersStreak = activityProfileBinding.usersStreak;
        Intrinsics.checkNotNullExpressionValue(usersStreak, "usersStreak");
        ViewExtKt.performHapticFeedback(usersStreak);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestChangeIcon();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(ProfileActivity profileActivity, View view) {
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestHallOfFame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(ActivityProfileBinding activityProfileBinding, ProfileActivity profileActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView itemsRecyclerView = activityProfileBinding.hallOfFameContainer.itemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(itemsRecyclerView, "itemsRecyclerView");
        ViewExtKt.performHapticFeedback(itemsRecyclerView);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestAchievement(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$9(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        HallOfFameCarouselComponent hallOfFameCarouselComponent = profileActivity.hallOfFameCarousel;
        if (hallOfFameCarouselComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hallOfFameCarousel");
            hallOfFameCarouselComponent = null;
        }
        hallOfFameCarouselComponent.scrollToPrevious();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$10(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        HallOfFameCarouselComponent hallOfFameCarouselComponent = profileActivity.hallOfFameCarousel;
        if (hallOfFameCarouselComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hallOfFameCarousel");
            hallOfFameCarouselComponent = null;
        }
        hallOfFameCarouselComponent.scrollToNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$11(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestFacebook();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$12(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestInstagram();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$13(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestTiktok();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$14(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestYoutube();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$15(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestPaywall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(ProfileActivity profileActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestCurrentIconUpdate();
    }

    public final void configure(ProfileInteractorInput interactor, ProfileRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displaySettings() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openSettings();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLoginButtons(boolean isAnonymousUser) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        ConstraintLayout root = activityProfileBinding.loginButton.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(isAnonymousUser ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayUserStreak(int streaksCount, int freezeCount, List<StreakData> streaks, List<Integer> challengeStreaksDays, int challengeStreaksProgress) {
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.usersStreak.setData(streaksCount, freezeCount, streaks, challengeStreaksDays, challengeStreaksProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayActivityTime(int time) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.activityTime.setData(String.valueOf(time));
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayWordsSpoken(int wordsCount) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.wordsSpoken.setData(String.valueOf(wordsCount));
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayCourse(int courseId) {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openCourse(courseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayAchievement(AchievementItem item, boolean isNew) {
        Intrinsics.checkNotNullParameter(item, "item");
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openAchievement(item, isNew);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayScrollToStreak() {
        ActivityProfileBinding activityProfileBinding = this.binding;
        ActivityProfileBinding activityProfileBinding2 = null;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        NestedScrollView contentScrollView = activityProfileBinding.contentScrollView;
        Intrinsics.checkNotNullExpressionValue(contentScrollView, "contentScrollView");
        NestedScrollView nestedScrollView = contentScrollView;
        if (nestedScrollView.isLaidOut() && !nestedScrollView.isLayoutRequested()) {
            ActivityProfileBinding activityProfileBinding3 = this.binding;
            if (activityProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding3 = null;
            }
            UsersStreakComponent usersStreak = activityProfileBinding3.usersStreak;
            Intrinsics.checkNotNullExpressionValue(usersStreak, "usersStreak");
            UsersStreakComponent usersStreakComponent = usersStreak;
            ActivityProfileBinding activityProfileBinding4 = this.binding;
            if (activityProfileBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding4 = null;
            }
            NestedScrollView contentScrollView2 = activityProfileBinding4.contentScrollView;
            Intrinsics.checkNotNullExpressionValue(contentScrollView2, "contentScrollView");
            int relativeTop = UIHelper.getRelativeTop(usersStreakComponent, contentScrollView2) - UIHelper.dip2px(this, 16.0f);
            ActivityProfileBinding activityProfileBinding5 = this.binding;
            if (activityProfileBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityProfileBinding2 = activityProfileBinding5;
            }
            activityProfileBinding2.contentScrollView.smoothScrollTo(0, relativeTop);
            return;
        }
        nestedScrollView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$displayScrollToStreak$$inlined$doOnLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                view.removeOnLayoutChangeListener(this);
                ActivityProfileBinding activityProfileBinding6 = ProfileActivity.this.binding;
                ActivityProfileBinding activityProfileBinding7 = null;
                if (activityProfileBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityProfileBinding6 = null;
                }
                UsersStreakComponent usersStreak2 = activityProfileBinding6.usersStreak;
                Intrinsics.checkNotNullExpressionValue(usersStreak2, "usersStreak");
                UsersStreakComponent usersStreakComponent2 = usersStreak2;
                ActivityProfileBinding activityProfileBinding8 = ProfileActivity.this.binding;
                if (activityProfileBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityProfileBinding8 = null;
                }
                NestedScrollView contentScrollView3 = activityProfileBinding8.contentScrollView;
                Intrinsics.checkNotNullExpressionValue(contentScrollView3, "contentScrollView");
                int relativeTop2 = UIHelper.getRelativeTop(usersStreakComponent2, contentScrollView3) - UIHelper.dip2px(ProfileActivity.this, 16.0f);
                ActivityProfileBinding activityProfileBinding9 = ProfileActivity.this.binding;
                if (activityProfileBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityProfileBinding7 = activityProfileBinding9;
                }
                activityProfileBinding7.contentScrollView.smoothScrollTo(0, relativeTop2);
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayShareStreak(int currentStreakCount) {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openShareStreak(currentStreakCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayUserStreakIconButtonShow(int iconResId) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.usersStreak.showIconButton(iconResId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayUserStreakIconButtonHide() {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.usersStreak.hideIconButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayIconChangeModal(int lastAvailableIconNumber) {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openIconChangeModal(lastAvailableIconNumber);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayClose() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLeaderboard() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openLeaderboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayCompetitionStart() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLeaderboardButtons(LeaderboardButtonsData leaderboardButtonsData) {
        int i;
        Intrinsics.checkNotNullParameter(leaderboardButtonsData, "leaderboardButtonsData");
        ActivityProfileBinding activityProfileBinding = null;
        if (leaderboardButtonsData.getAssigned()) {
            ActivityProfileBinding activityProfileBinding2 = this.binding;
            if (activityProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding2 = null;
            }
            activityProfileBinding2.leaderboardUserDataContainer.getRoot().setVisibility(0);
            ActivityProfileBinding activityProfileBinding3 = this.binding;
            if (activityProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding3 = null;
            }
            activityProfileBinding3.leaderboardUserDataContainer.usernameView.setText(leaderboardButtonsData.getUsername());
            ActivityProfileBinding activityProfileBinding4 = this.binding;
            if (activityProfileBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding4 = null;
            }
            ImageView userAvatarView = activityProfileBinding4.leaderboardUserDataContainer.userAvatarView;
            Intrinsics.checkNotNullExpressionValue(userAvatarView, "userAvatarView");
            DownloadImageTask.execute$default(new DownloadImageTask(userAvatarView), leaderboardButtonsData.getAvatar(), null, 2, null);
            ActivityProfileBinding activityProfileBinding5 = this.binding;
            if (activityProfileBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileBinding5 = null;
            }
            ProfileLeaderboardButtonContainerBinding profileLeaderboardButtonContainerBinding = activityProfileBinding5.leaderboardButtonContainer;
            profileLeaderboardButtonContainerBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileActivity.displayLeaderboardButtons$lambda$0$0(ProfileActivity.this, view);
                }
            });
            ImageView leagueIcon = profileLeaderboardButtonContainerBinding.leagueIcon;
            Intrinsics.checkNotNullExpressionValue(leagueIcon, "leagueIcon");
            DownloadImageTask.execute$default(new DownloadImageTask(leagueIcon), leaderboardButtonsData.getLeagueImage(), null, 2, null);
            profileLeaderboardButtonContainerBinding.leagueTitle.setText(leaderboardButtonsData.getLeagueName());
            profileLeaderboardButtonContainerBinding.startText.setVisibility(8);
            profileLeaderboardButtonContainerBinding.leaguePlace.setVisibility(0);
            if (leaderboardButtonsData.getXp() == 0) {
                profileLeaderboardButtonContainerBinding.leaguePlace.setText("--");
                profileLeaderboardButtonContainerBinding.leaguePlace.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_green_dot_8, 0);
                return;
            }
            profileLeaderboardButtonContainerBinding.leaguePlace.setText(String.valueOf(leaderboardButtonsData.getPosition()));
            int i2 = WhenMappings.$EnumSwitchMapping$0[leaderboardButtonsData.getZone().ordinal()];
            if (i2 == 1) {
                i = R.drawable.ic_green_dot_8;
            } else if (i2 == 2) {
                i = R.drawable.ic_grey_dot_8;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.drawable.ic_red_dot_8;
            }
            profileLeaderboardButtonContainerBinding.leaguePlace.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, i, 0);
            return;
        }
        ActivityProfileBinding activityProfileBinding6 = this.binding;
        if (activityProfileBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding6 = null;
        }
        activityProfileBinding6.leaderboardUserDataContainer.getRoot().setVisibility(8);
        ActivityProfileBinding activityProfileBinding7 = this.binding;
        if (activityProfileBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityProfileBinding = activityProfileBinding7;
        }
        ProfileLeaderboardButtonContainerBinding profileLeaderboardButtonContainerBinding2 = activityProfileBinding.leaderboardButtonContainer;
        profileLeaderboardButtonContainerBinding2.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.displayLeaderboardButtons$lambda$1$0(ProfileActivity.this, view);
            }
        });
        profileLeaderboardButtonContainerBinding2.leagueIcon.setImageResource(R.drawable.leaderboard_cup_40);
        profileLeaderboardButtonContainerBinding2.leagueTitle.setText(R.string.screen_leaderboard_competition);
        profileLeaderboardButtonContainerBinding2.startText.setVisibility(0);
        profileLeaderboardButtonContainerBinding2.leaguePlace.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButtons$lambda$0$0(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestLeaderboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButtons$lambda$1$0(ProfileActivity profileActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ProfileInteractorInput profileInteractorInput = profileActivity.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.requestCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLeaderboardUserEdit(String avatar, String username) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(username, "username");
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openLeaderboardUserEdit(avatar, username);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitEmail() {
        ActivityProfileBinding activityProfileBinding = this.binding;
        ProfileInteractorInput profileInteractorInput = null;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        EditText textEdit = activityProfileBinding.loginButton.textEdit;
        Intrinsics.checkNotNullExpressionValue(textEdit, "textEdit");
        ViewExtKt.performHapticFeedback(textEdit);
        ActivityProfileBinding activityProfileBinding2 = this.binding;
        if (activityProfileBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding2 = null;
        }
        EditText textEdit2 = activityProfileBinding2.loginButton.textEdit;
        Intrinsics.checkNotNullExpressionValue(textEdit2, "textEdit");
        ViewExtKt.hideKeyboard(textEdit2);
        ActivityProfileBinding activityProfileBinding3 = this.binding;
        if (activityProfileBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding3 = null;
        }
        String obj = activityProfileBinding3.loginButton.textEdit.getText().toString();
        ProfileInteractorInput profileInteractorInput2 = this.interactor;
        if (profileInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            profileInteractorInput = profileInteractorInput2;
        }
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        profileInteractorInput.requestAuthorization(obj, packageName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayLoginButtonEnabled(boolean enabled) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        ActivityProfileBinding activityProfileBinding2 = null;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        activityProfileBinding.loginButton.arrowIcon.setEnabled(enabled);
        ActivityProfileBinding activityProfileBinding3 = this.binding;
        if (activityProfileBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding3 = null;
        }
        activityProfileBinding3.loginButton.arrowIcon.setClickable(enabled);
        ActivityProfileBinding activityProfileBinding4 = this.binding;
        if (activityProfileBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityProfileBinding2 = activityProfileBinding4;
        }
        activityProfileBinding2.loginButton.arrowIcon.setAlpha(enabled ? 1.0f : 0.5f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayMainActivity(boolean fromLogout) {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openMainActivity(fromLogout);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displaySuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        ProfileActivity profileActivity = this;
        AlertDialog.Builder builder = new AlertDialog.Builder(profileActivity, R.style.FullscreenDialogBlack);
        SuccessSentEmailDialogBinding inflate = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(profileActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(profileActivity).getWidth());
        inflate.getRoot().setMinimumHeight(ContextExtKt.getFullScreenSize(profileActivity).getHeight());
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), ContextExtKt.getSystemInsets(profileActivity).top, linearLayout.getPaddingRight(), ContextExtKt.getSystemInsets(profileActivity).bottom);
        inflate.openEmail.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null));
        inflate.openEmail.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileActivity.displaySuccessEmailSent$lambda$0(ProfileActivity.this, view);
            }
        });
        builder.setView(inflate.getRoot());
        final AlertDialog create = builder.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        if (create.getWindow() != null) {
            Window window = create.getWindow();
            Intrinsics.checkNotNull(window);
            WindowCompat.enableEdgeToEdge(window);
            Window window2 = create.getWindow();
            Intrinsics.checkNotNull(window2);
            Window window3 = create.getWindow();
            Intrinsics.checkNotNull(window3);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window2, window3.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            Window window4 = create.getWindow();
            Intrinsics.checkNotNull(window4);
            window4.setNavigationBarContrastEnforced(false);
        }
        create.show();
        inflate.closeDialog.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialog.this.dismiss();
            }
        });
        inflate.emailLabel.setText(email);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySuccessEmailSent$lambda$0(ProfileActivity profileActivity, View view) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.APP_EMAIL");
            profileActivity.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(profileActivity, "There is no email client installed.", 0).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayHallOfFameCarousel(List<AchievementItem> achievements) {
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        HallOfFameCarouselComponent hallOfFameCarouselComponent = this.hallOfFameCarousel;
        if (hallOfFameCarouselComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hallOfFameCarousel");
            hallOfFameCarouselComponent = null;
        }
        hallOfFameCarouselComponent.setItems(achievements);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayHallOfFame() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openHallOfFame();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayYoutube() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openYoutube();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayTiktok() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openTiktok();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayFacebook() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openFacebook();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayInstagram() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openInstagram();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayYourSubscription(boolean subscribed) {
        ActivityProfileBinding activityProfileBinding = this.binding;
        if (activityProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileBinding = null;
        }
        LinearLayout subscriptionContainer = activityProfileBinding.subscriptionContainer;
        Intrinsics.checkNotNullExpressionValue(subscriptionContainer, "subscriptionContainer");
        subscriptionContainer.setVisibility(!subscribed ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayPaywall() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput
    public void displayWinbackOffer() {
        ProfileRouterInput profileRouterInput = this.router;
        if (profileRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            profileRouterInput = null;
        }
        profileRouterInput.openWinbackOffer();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ProfileInteractorInput profileInteractorInput = this.interactor;
        if (profileInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            profileInteractorInput = null;
        }
        profileInteractorInput.onResume();
    }
}
