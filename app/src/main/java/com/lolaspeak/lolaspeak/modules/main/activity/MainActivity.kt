package com.lolaspeak.lolaspeak.modules.main.activity;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.components.CustomTabLayout;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityMainBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment;
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment;
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput;
import com.lolaspeak.lolaspeak.modules.main.MainConfigurator;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal;
import com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment;
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity;
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType;
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment;
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput;
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment;
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0002UVB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0013H\u0014J\b\u0010\u001c\u001a\u00020\u0013H\u0014J\u0012\u0010\u001d\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010 \u001a\u00020\u0013H\u0002J\b\u0010!\u001a\u00020\u0013H\u0002J\b\u0010\"\u001a\u00020\u0013H\u0016J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0013H\u0016J\b\u0010*\u001a\u00020\u0013H\u0016J\b\u0010+\u001a\u00020\u0013H\u0016J\b\u0010,\u001a\u00020\u0013H\u0016J\b\u0010-\u001a\u00020\u0013H\u0016J\b\u0010.\u001a\u00020\u0013H\u0016J\u0010\u0010/\u001a\u00020\u00132\u0006\u00100\u001a\u000201H\u0016J\u0018\u00102\u001a\u00020\u00132\u0006\u00100\u001a\u0002012\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0013H\u0016J\b\u00106\u001a\u00020\u0013H\u0016J\b\u00107\u001a\u00020\u0013H\u0016J\u0018\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020(2\u0006\u0010:\u001a\u000204H\u0016J\u0010\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020(H\u0016J\b\u0010=\u001a\u00020\u0013H\u0016J(\u0010>\u001a\u00020\u00132\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u0002042\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020\u0013H\u0016J\u0018\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020(H\u0016J\u0010\u0010J\u001a\u00020\u00132\u0006\u00100\u001a\u000201H\u0016J\u0010\u0010K\u001a\u00020\u00132\u0006\u00100\u001a\u000201H\u0016J\b\u0010L\u001a\u00020\u0013H\u0016J\b\u0010M\u001a\u00020\u0013H\u0016J\b\u0010N\u001a\u00020\u0013H\u0016J\b\u0010O\u001a\u00020\u0013H\u0016J\b\u0010P\u001a\u00020\u0013H\u0016J\b\u0010Q\u001a\u00020\u0013H\u0016J\b\u0010R\u001a\u00020\u0013H\u0016J\u0010\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020(H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/main/interactor/MainInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/main/router/MainRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityMainBinding;", "pagerAdapter", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fadeIn", "Landroid/view/animation/Animation;", "fadeOut", "paywallBadgeTimer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "onPause", "trackAppNotificationEvent", "broadcastReceiver", "Landroid/content/BroadcastReceiver;", "openWatch", "openWordsToLearn", "displayTabs", "displayNavigationState", "state", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "displayAuthorizedWithLink", "email", "", "displayLanguageActivity", "displayGetStartedActivity", "displayOnboardingActivity", "displayFirstLaunchActivity", "showLoader", "hideLoader", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayWinbackOffer", "isFirstOffer", "", "showMinimalVersionAlert", "showNewestVersionAlert", "openGooglePlayUpdatePage", "displayLoaderTitle", "title", "showProgress", "displayLoaderMessage", "message", "hidePaywallBadge", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "", "hideGiftBadge", "showGiftBadge", "image", "text", "paywallRequestedFromChildFragment", "displayGiftForYouModal", "giftPurchaseRequestedFromChildFragment", "firstLoadStarted", "firstLoadCompleted", "displayProfileStreak", "displayMainActivityRestart", "displayWordsToLearn", "displayDailyWidgetUpdate", "displaySuccessScreen", "successVideoUrl", "ScreenSlidePagerAdapter", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MainActivity extends LocalizedActivity implements MainActivityInput {
    public static final String OPENED_FROM_LOGOUT_EXTRA = "OPENED_FROM_LOGOUT_EXTRA";
    public static final String OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA = "OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA";
    public static final String OPEN_JOURNEY_TAB_EXTRA = "OPEN_JOURNEY_TAB_EXTRA";
    public static final String OPEN_WORDS_TO_LEARN_EXTRA = "OPEN_WORDS_TO_LEARN_EXTRA";
    private ActivityMainBinding binding;
    private Animation fadeIn;
    private Animation fadeOut;
    private MainInteractorInput interactor;
    private FragmentStateAdapter pagerAdapter;
    private MainRouterInput router;
    private final CountDownTimerHelper paywallBadgeTimer = new CountDownTimerHelper();
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$broadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MainInteractorInput mainInteractorInput;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual(intent.getAction(), StreakAwardActivity.STREAK_AWARD_CONTINUE_ACTION)) {
                if (((StreaksReachedGoalType) intent.getSerializableExtra(StreakAwardActivity.STREAK_AWARD_TYPE)) == StreaksReachedGoalType.VIDEOS) {
                    MainActivity.this.openWatch();
                    return;
                }
                mainInteractorInput = MainActivity.this.interactor;
                if (mainInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    mainInteractorInput = null;
                }
                mainInteractorInput.requestProfileStreak();
            }
        }
    };

    /* compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TabItemState.values().length];
            try {
                iArr[TabItemState.JOURNEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabItemState.SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TabItemState.WORDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TabItemState.GRAMMAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TabItemState.WATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMinimalVersionAlert$lambda$0(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewestVersionAlert$lambda$0(DialogInterface dialogInterface, int i) {
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMainBinding inflate = ActivityMainBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        MainInteractorInput mainInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        MainConfigurator.INSTANCE.configure(this);
        configureView();
        MainInteractorInput mainInteractorInput2 = this.interactor;
        if (mainInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput = mainInteractorInput2;
        }
        mainInteractorInput.initialize();
        trackAppNotificationEvent(getIntent());
    }

    public final void configure(MainInteractorInput interactor, MainRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        MainActivity mainActivity = this;
        Animation loadAnimation = AnimationUtils.loadAnimation(mainActivity, R.anim.fade_out);
        Intrinsics.checkNotNullExpressionValue(loadAnimation, "loadAnimation(...)");
        this.fadeOut = loadAnimation;
        ActivityMainBinding activityMainBinding = null;
        if (loadAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeOut");
            loadAnimation = null;
        }
        loadAnimation.setDuration(150L);
        Animation loadAnimation2 = AnimationUtils.loadAnimation(mainActivity, R.anim.fade_in);
        Intrinsics.checkNotNullExpressionValue(loadAnimation2, "loadAnimation(...)");
        this.fadeIn = loadAnimation2;
        if (loadAnimation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeIn");
            loadAnimation2 = null;
        }
        loadAnimation2.setDuration(150L);
        final ActivityMainBinding activityMainBinding2 = this.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        activityMainBinding2.container.setOffscreenPageLimit(4);
        activityMainBinding2.container.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$configureView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                MainInteractorInput mainInteractorInput;
                super.onPageSelected(position);
                ConstraintLayout loader = ActivityMainBinding.this.loader;
                Intrinsics.checkNotNullExpressionValue(loader, "loader");
                if (loader.getVisibility() == 8) {
                    ViewPager2 container = ActivityMainBinding.this.container;
                    Intrinsics.checkNotNullExpressionValue(container, "container");
                    ViewExtKt.performHapticFeedback(container);
                }
                CustomTabLayout bottomNavigation = ActivityMainBinding.this.bottomNavigation;
                Intrinsics.checkNotNullExpressionValue(bottomNavigation, "bottomNavigation");
                CustomTabLayout.selectTab$default(bottomNavigation, position, false, false, 2, null);
                InnerNotificationBanner.INSTANCE.close();
                mainInteractorInput = this.interactor;
                if (mainInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    mainInteractorInput = null;
                }
                mainInteractorInput.requestPaywallUpdate();
            }
        });
        activityMainBinding2.successScreen.setOnStartButtonClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$0;
                configureView$lambda$0$0 = MainActivity.configureView$lambda$0$0(MainActivity.this);
                return configureView$lambda$0$0;
            }
        });
        activityMainBinding2.successScreen.setOnVideoCompletionListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = MainActivity.configureView$lambda$0$1(MainActivity.this);
                return configureView$lambda$0$1;
            }
        });
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.bottomNavigation.setOnTabSelectedListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = MainActivity.configureView$lambda$1(MainActivity.this, ((Integer) obj).intValue(), (CustomTabLayout.TabItem) obj2);
                return configureView$lambda$1;
            }
        });
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding = activityMainBinding4;
        }
        activityMainBinding.bottomNavigation.setOnSelectedTabClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = MainActivity.configureView$lambda$2(MainActivity.this, ((Integer) obj).intValue(), (CustomTabLayout.TabItem) obj2);
                return configureView$lambda$2;
            }
        });
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(StreakAwardActivity.STREAK_AWARD_CONTINUE_ACTION);
        LocalBroadcastManager.getInstance(mainActivity).registerReceiver(this.broadcastReceiver, intentFilter);
        getSupportFragmentManager().setFragmentResultListener("CONTINUE_RESULT_KEY", this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda2
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                MainActivity.configureView$lambda$3(MainActivity.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$0(MainActivity mainActivity) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.successScreenVideoFinished();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(MainActivity mainActivity) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.successScreenVideoFinished();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(MainActivity mainActivity, int i, CustomTabLayout.TabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "<unused var>");
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestNavigationState(TabItemState.INSTANCE.getByPosition(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(MainActivity mainActivity, int i, CustomTabLayout.TabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "<unused var>");
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestNavigationState(TabItemState.INSTANCE.getByPosition(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(MainActivity mainActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Serializable serializable = bundle.getSerializable(GiftForYouModal.ACTIVITY_SOURCE_PARAM);
        MainInteractorInput mainInteractorInput = null;
        Source source = serializable instanceof Source ? (Source) serializable : null;
        if (source == null) {
            source = Source.UNKNOWN;
        }
        MainInteractorInput mainInteractorInput2 = mainActivity.interactor;
        if (mainInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput = mainInteractorInput2;
        }
        mainInteractorInput.requestPaywall(source);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        trackAppNotificationEvent(intent);
        final Uri data = intent.getData();
        boolean booleanExtra = intent.getBooleanExtra(OPEN_JOURNEY_TAB_EXTRA, false);
        boolean booleanExtra2 = intent.getBooleanExtra(OPEN_WORDS_TO_LEARN_EXTRA, false);
        MainInteractorInput mainInteractorInput = null;
        ActivityMainBinding activityMainBinding = null;
        MainInteractorInput mainInteractorInput2 = null;
        MainInteractorInput mainInteractorInput3 = null;
        if (data != null) {
            ActivityMainBinding activityMainBinding2 = this.binding;
            if (activityMainBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding2 = null;
            }
            activityMainBinding2.loader.setVisibility(0);
            displayLoaderTitle("", true);
            displayLoaderMessage("");
            MainInteractorInput mainInteractorInput4 = this.interactor;
            if (mainInteractorInput4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                mainInteractorInput4 = null;
            }
            mainInteractorInput4.requestNavigationState(TabItemState.JOURNEY);
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = activityMainBinding3;
            }
            activityMainBinding.container.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.onNewIntent$lambda$0(MainActivity.this, data);
                }
            }, 300L);
            return;
        }
        if (booleanExtra2) {
            MainInteractorInput mainInteractorInput5 = this.interactor;
            if (mainInteractorInput5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                mainInteractorInput5 = null;
            }
            mainInteractorInput5.requestWordsToLearn();
            MainInteractorInput mainInteractorInput6 = this.interactor;
            if (mainInteractorInput6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                mainInteractorInput2 = mainInteractorInput6;
            }
            mainInteractorInput2.trackWidgetAppOpenedEvent(WidgetAppOpenedSource.PRACTICE);
            return;
        }
        if (booleanExtra) {
            MainInteractorInput mainInteractorInput7 = this.interactor;
            if (mainInteractorInput7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                mainInteractorInput7 = null;
            }
            mainInteractorInput7.requestNavigationState(TabItemState.JOURNEY);
            MainInteractorInput mainInteractorInput8 = this.interactor;
            if (mainInteractorInput8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                mainInteractorInput3 = mainInteractorInput8;
            }
            mainInteractorInput3.trackWidgetAppOpenedEvent(WidgetAppOpenedSource.STREAK);
            return;
        }
        MainInteractorInput mainInteractorInput9 = this.interactor;
        if (mainInteractorInput9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput = mainInteractorInput9;
        }
        mainInteractorInput.checkOnboardingOnNewIntent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewIntent$lambda$0(MainActivity mainActivity, Uri uri) {
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        MainInteractorInput mainInteractorInput = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.container.setAdapter(null);
        MainInteractorInput mainInteractorInput2 = mainActivity.interactor;
        if (mainInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput = mainInteractorInput2;
        }
        mainInteractorInput.requestAuthorizeByEmailLink(uri);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        MainInteractorInput mainInteractorInput = this.interactor;
        MainInteractorInput mainInteractorInput2 = null;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestPaywallUpdate();
        MainInteractorInput mainInteractorInput3 = this.interactor;
        if (mainInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput2 = mainInteractorInput3;
        }
        mainInteractorInput2.requestDailyWidgetUpdate();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.paywallBadgeTimer.stop();
    }

    private final void trackAppNotificationEvent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        Intrinsics.checkNotNull(extras);
        String string = extras.getString(ScheduledNotificationHelper.NOTIFICATION_TEXT_EXTRA, "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        Intrinsics.checkNotNull(string);
        mainInteractorInput.trackApplicationOpenedFromNotificationEvent(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openWatch() {
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestNavigationState(TabItemState.WATCH);
        for (ActivityResultCaller activityResultCaller : getSupportFragmentManager().getFragments()) {
            if (activityResultCaller instanceof WatchFragmentInput) {
                ((WatchFragmentInput) activityResultCaller).scrollToTop();
                return;
            }
        }
    }

    private final void openWordsToLearn() {
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestNavigationState(TabItemState.WORDS);
        for (ActivityResultCaller activityResultCaller : getSupportFragmentManager().getFragments()) {
            if (activityResultCaller instanceof WordsFragmentInput) {
                ((WordsFragmentInput) activityResultCaller).displayWordsToLearn(true);
                return;
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayTabs() {
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.container.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayTabs$lambda$0(MainActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTabs$lambda$0(MainActivity mainActivity) {
        mainActivity.pagerAdapter = new ScreenSlidePagerAdapter(mainActivity);
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        ViewPager2 viewPager2 = activityMainBinding.container;
        FragmentStateAdapter fragmentStateAdapter = mainActivity.pagerAdapter;
        if (fragmentStateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            fragmentStateAdapter = null;
        }
        viewPager2.setAdapter(fragmentStateAdapter);
        ActivityMainBinding activityMainBinding3 = mainActivity.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding3;
        }
        activityMainBinding2.container.setCurrentItem(0, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayNavigationState(final TabItemState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.container.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayNavigationState$lambda$0(TabItemState.this, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayNavigationState$lambda$0(TabItemState tabItemState, MainActivity mainActivity) {
        int i = WhenMappings.$EnumSwitchMapping$0[tabItemState.ordinal()];
        int i2 = 1;
        if (i != 1) {
            int i3 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i3 = 4;
                    if (i != 4) {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                i2 = i3;
            }
        } else {
            i2 = 0;
        }
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        Animation animation = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        if (i2 == activityMainBinding.container.getCurrentItem()) {
            if (i2 == 0) {
                for (ActivityResultCaller activityResultCaller : mainActivity.getSupportFragmentManager().getFragments()) {
                    if (activityResultCaller instanceof JourneyFragmentInput) {
                        ((JourneyFragmentInput) activityResultCaller).displayCurrentPosition();
                        return;
                    }
                }
                return;
            }
            return;
        }
        ActivityMainBinding activityMainBinding2 = mainActivity.binding;
        if (activityMainBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding2 = null;
        }
        ViewPager2 container = activityMainBinding2.container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        View currentView = ViewPager2ExtKt.getCurrentView(container);
        if (currentView != null) {
            Animation animation2 = mainActivity.fadeOut;
            if (animation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fadeOut");
                animation2 = null;
            }
            currentView.startAnimation(animation2);
        }
        ActivityMainBinding activityMainBinding3 = mainActivity.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding3 = null;
        }
        activityMainBinding3.container.setCurrentItem(i2, false);
        ActivityMainBinding activityMainBinding4 = mainActivity.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding4 = null;
        }
        ViewPager2 container2 = activityMainBinding4.container;
        Intrinsics.checkNotNullExpressionValue(container2, "container");
        View currentView2 = ViewPager2ExtKt.getCurrentView(container2);
        if (currentView2 != null) {
            Animation animation3 = mainActivity.fadeIn;
            if (animation3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fadeIn");
            } else {
                animation = animation3;
            }
            currentView2.startAnimation(animation);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayAuthorizedWithLink(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayAuthorizedWithLink$lambda$0(MainActivity.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayAuthorizedWithLink$lambda$0(MainActivity mainActivity) {
        Toast.makeText(mainActivity, mainActivity.getResources().getString(com.lolaspeak.lolaspeak.R.string.screen_setting_auth_success), 1).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayLanguageActivity() {
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openLanguageActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayGetStartedActivity() {
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openGetStartedActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayOnboardingActivity() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayOnboardingActivity$lambda$0(MainActivity.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayOnboardingActivity$lambda$0(MainActivity mainActivity) {
        MainRouterInput mainRouterInput = mainActivity.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openOnboardingActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayFirstLaunchActivity() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayFirstLaunchActivity$lambda$0(MainActivity.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFirstLaunchActivity$lambda$0(MainActivity mainActivity) {
        MainRouterInput mainRouterInput = mainActivity.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openFirstLaunchActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void showLoader() {
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.loader.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void hideLoader() {
        ActivityMainBinding activityMainBinding = this.binding;
        MainInteractorInput mainInteractorInput = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.loader.setVisibility(8);
        MainInteractorInput mainInteractorInput2 = this.interactor;
        if (mainInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            mainInteractorInput = mainInteractorInput2;
        }
        mainInteractorInput.stopLoaderAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayWinbackOffer(Source source, boolean isFirstOffer) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openWinbackOffer(source, isFirstOffer);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void showMinimalVersionAlert() {
        AlertDialog create = new AlertDialog.Builder(this, com.lolaspeak.lolaspeak.R.style.Dialog).setTitle(com.lolaspeak.lolaspeak.R.string.screen_start_update_fixed_critical_title).setMessage(com.lolaspeak.lolaspeak.R.string.screen_start_update_fixed_critical_message).setCancelable(false).setPositiveButton(com.lolaspeak.lolaspeak.R.string.screen_start_update_button_update, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showMinimalVersionAlert$lambda$0(dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.show();
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showMinimalVersionAlert$lambda$1(MainActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMinimalVersionAlert$lambda$1(MainActivity mainActivity, View view) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestUpdate();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void showNewestVersionAlert() {
        AlertDialog create = new AlertDialog.Builder(this, com.lolaspeak.lolaspeak.R.style.Dialog).setTitle(com.lolaspeak.lolaspeak.R.string.screen_start_update_new_version_title).setMessage(com.lolaspeak.lolaspeak.R.string.screen_start_update_fixed_critical_message).setCancelable(false).setPositiveButton(com.lolaspeak.lolaspeak.R.string.screen_start_update_button_update, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showNewestVersionAlert$lambda$0(dialogInterface, i);
            }
        }).setNegativeButton(com.lolaspeak.lolaspeak.R.string.screen_start_update_button_not_now, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.showNewestVersionAlert$lambda$1(MainActivity.this, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.show();
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.showNewestVersionAlert$lambda$2(MainActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewestVersionAlert$lambda$1(MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestContinueWithoutUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewestVersionAlert$lambda$2(MainActivity mainActivity, View view) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestUpdate();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void openGooglePlayUpdatePage() {
        ContextExtKt.openGooglePlayAppDetails(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayLoaderTitle(String title, boolean showProgress) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityMainBinding activityMainBinding = this.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.loaderTitle.setText(title);
        ActivityMainBinding activityMainBinding3 = this.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding3;
        }
        activityMainBinding2.loaderProgress.setVisibility(showProgress ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayLoaderMessage(final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message;
        ActivityMainBinding activityMainBinding = null;
        if (str.length() == 0) {
            ActivityMainBinding activityMainBinding2 = this.binding;
            if (activityMainBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMainBinding2 = null;
            }
            activityMainBinding2.loaderMessage.animate().cancel();
            ActivityMainBinding activityMainBinding3 = this.binding;
            if (activityMainBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityMainBinding = activityMainBinding3;
            }
            activityMainBinding.loaderMessage.setText(str);
            return;
        }
        ActivityMainBinding activityMainBinding4 = this.binding;
        if (activityMainBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding = activityMainBinding4;
        }
        activityMainBinding.loaderMessage.animate().alpha(0.0f).setDuration(200L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.displayLoaderMessage$lambda$0(MainActivity.this, message);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLoaderMessage$lambda$0(MainActivity mainActivity, String str) {
        ActivityMainBinding activityMainBinding = mainActivity.binding;
        ActivityMainBinding activityMainBinding2 = null;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.loaderMessage.setText(str);
        ActivityMainBinding activityMainBinding3 = mainActivity.binding;
        if (activityMainBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainBinding2 = activityMainBinding3;
        }
        activityMainBinding2.loaderMessage.animate().alpha(1.0f).setDuration(200L).withLayer().start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void hidePaywallBadge() {
        this.paywallBadgeTimer.stop();
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : fragments) {
            BadgesAwareComponent badgesAwareComponent = activityResultCaller instanceof BadgesAwareComponent ? (BadgesAwareComponent) activityResultCaller : null;
            if (badgesAwareComponent != null) {
                arrayList.add(badgesAwareComponent);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BadgesAwareComponent) it.next()).hidePaywallBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        if (expirationMillis != 0) {
            this.paywallBadgeTimer.setOnFinishListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit showPaywallBadge$lambda$0;
                    showPaywallBadge$lambda$0 = MainActivity.showPaywallBadge$lambda$0(MainActivity.this);
                    return showPaywallBadge$lambda$0;
                }
            });
            this.paywallBadgeTimer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.main.activity.MainActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit showPaywallBadge$lambda$1;
                    showPaywallBadge$lambda$1 = MainActivity.showPaywallBadge$lambda$1(MainActivity.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                    return showPaywallBadge$lambda$1;
                }
            });
            this.paywallBadgeTimer.start(expirationMillis - System.currentTimeMillis(), 1800000L);
        } else {
            this.paywallBadgeTimer.stop();
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : fragments) {
            BadgesAwareComponent badgesAwareComponent = activityResultCaller instanceof BadgesAwareComponent ? (BadgesAwareComponent) activityResultCaller : null;
            if (badgesAwareComponent != null) {
                arrayList.add(badgesAwareComponent);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BadgesAwareComponent) it.next()).showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPaywallBadge$lambda$0(MainActivity mainActivity) {
        MainInteractorInput mainInteractorInput = mainActivity.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.paywallBadgeTimeExpired();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPaywallBadge$lambda$1(MainActivity mainActivity, String hours, String minutes, String seconds, boolean z) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        List<Fragment> fragments = mainActivity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : fragments) {
            BadgesAwareComponent badgesAwareComponent = activityResultCaller instanceof BadgesAwareComponent ? (BadgesAwareComponent) activityResultCaller : null;
            if (badgesAwareComponent != null) {
                arrayList.add(badgesAwareComponent);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BadgesAwareComponent) it.next()).updatePaywallBadgeTimer(hours, minutes, seconds, z);
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void hideGiftBadge() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : fragments) {
            BadgesAwareComponent badgesAwareComponent = activityResultCaller instanceof BadgesAwareComponent ? (BadgesAwareComponent) activityResultCaller : null;
            if (badgesAwareComponent != null) {
                arrayList.add(badgesAwareComponent);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BadgesAwareComponent) it.next()).hideGiftBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (ActivityResultCaller activityResultCaller : fragments) {
            BadgesAwareComponent badgesAwareComponent = activityResultCaller instanceof BadgesAwareComponent ? (BadgesAwareComponent) activityResultCaller : null;
            if (badgesAwareComponent != null) {
                arrayList.add(badgesAwareComponent);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BadgesAwareComponent) it.next()).showGiftBadge(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void paywallRequestedFromChildFragment(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.requestPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayGiftForYouModal(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            MainRouterInput mainRouterInput = this.router;
            if (mainRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                mainRouterInput = null;
            }
            mainRouterInput.openGiftForYouModal(source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void giftPurchaseRequestedFromChildFragment() {
        hideGiftBadge();
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void firstLoadStarted() {
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.firstLoadStarted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void firstLoadCompleted() {
        MainInteractorInput mainInteractorInput = this.interactor;
        if (mainInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            mainInteractorInput = null;
        }
        mainInteractorInput.firstLoadCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayProfileStreak() {
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.openProfileStreak();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayMainActivityRestart() {
        MainRouterInput mainRouterInput = this.router;
        if (mainRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            mainRouterInput = null;
        }
        mainRouterInput.restartMainActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayWordsToLearn() {
        openWordsToLearn();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displayDailyWidgetUpdate() {
        DailyWordsWidget.INSTANCE.redrawWidgets(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
    public void displaySuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        ActivityMainBinding activityMainBinding = this.binding;
        if (activityMainBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainBinding = null;
        }
        activityMainBinding.successScreen.showSuccessScreen(successVideoUrl);
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivity$ScreenSlidePagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fa", "Landroidx/fragment/app/FragmentActivity;", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ScreenSlidePagerAdapter extends FragmentStateAdapter {
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return 5;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScreenSlidePagerAdapter(FragmentActivity fa) {
            super(fa);
            Intrinsics.checkNotNullParameter(fa, "fa");
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment createFragment(int position) {
            if (position == 0) {
                return new JourneyFragment();
            }
            if (position == 1) {
                return new SpeakFragment();
            }
            if (position == 2) {
                return new WordsFragment();
            }
            if (position == 3) {
                return new GrammarFragment();
            }
            return new WatchFragment();
        }
    }
}
