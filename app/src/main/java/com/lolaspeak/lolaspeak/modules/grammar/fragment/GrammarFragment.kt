package com.lolaspeak.lolaspeak.modules.grammar.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.databinding.FragmentGrammarBinding;
import com.lolaspeak.lolaspeak.databinding.GrammarLevelItemBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.grammar.GrammarConfigurator;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarLevelItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarSearchItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammar.helpers.GrammarHeaderAnimationHelper;
import com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractorInput;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouterInput;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.skydoves.balloon.BalloonAlign;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: GrammarFragment.kt */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001sB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010%\u001a\u00020#H\u0002J\u0016\u0010&\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010'\u001a\u00020#H\u0016J\b\u0010(\u001a\u00020#H\u0016J\u0010\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020#2\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020#H\u0016J\u0010\u00106\u001a\u00020#2\u0006\u00107\u001a\u000208H\u0016J\u001e\u00109\u001a\u00020#2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020<H\u0016J&\u0010A\u001a\u00020#2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0;2\u0006\u0010D\u001a\u00020>2\u0006\u0010E\u001a\u00020>H\u0016J\u0018\u0010F\u001a\u00020>2\u0006\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020>H\u0002J\u0018\u0010I\u001a\u00020#2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KH\u0016J\b\u0010M\u001a\u00020#H\u0016J\b\u0010N\u001a\u00020#H\u0016J\u0016\u0010O\u001a\u00020#2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0;H\u0016J\u0010\u0010R\u001a\u00020#2\u0006\u0010*\u001a\u00020+H\u0016J \u0010S\u001a\u00020#2\u0006\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020>2\u0006\u0010V\u001a\u00020WH\u0016J\u0018\u0010X\u001a\u00020#2\u0006\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020>H\u0016J\u0018\u0010Y\u001a\u00020#2\u0006\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020>H\u0016J\b\u0010Z\u001a\u00020#H\u0016J\b\u0010[\u001a\u00020#H\u0016J\b\u0010\\\u001a\u00020#H\u0002J\u0010\u0010]\u001a\u00020#2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010^\u001a\u00020#2\u0006\u0010_\u001a\u00020CH\u0016J\b\u0010`\u001a\u00020#H\u0016J(\u0010a\u001a\u00020#2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020+2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020>H\u0016J(\u0010h\u001a\u00020#2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020j2\u0006\u0010l\u001a\u00020j2\u0006\u0010m\u001a\u00020+H\u0016J\b\u0010n\u001a\u00020#H\u0016J\u0018\u0010o\u001a\u00020#2\u0006\u0010p\u001a\u00020j2\u0006\u0010q\u001a\u00020jH\u0016J\b\u0010r\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/lolaspeak/lolaspeak/modules/grammar/fragment/GrammarFragmentInput;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/grammar/interactor/GrammarInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/grammar/router/GrammarRouterInput;", "grammarLevelItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarLevelItemAdapter;", "grammarTopicItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarTopicItemAdapter;", "grammarSearchItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentGrammarBinding;", "mainHandler", "Landroid/os/Handler;", "showBannerRunnable", "Ljava/lang/Runnable;", "practiceResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "configureView", "configure", "onResume", "onPause", "displayLoaderState", "visible", "", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayAchievement", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayLeaderboardResult", "leaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayProfile", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayGrammarLevels", "levels", "", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarLevel;", "currentLevelIndex", "", "displayLevelData", "level", "displayLevelTopics", "topics", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "expandedTopicIndex", "currentExerciseIndex", "calculateOffsetForExerciseIndex", "recyclerViewHeight", "exerciseIndex", "displayHeaderState", "oldState", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarHeaderState;", "newState", "displaySearchOpen", "displaySearchClose", "displaySearchResult", "searchItems", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "displayNoResultState", "displayGrammarTheory", "id", "programId", "exerciseSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "displayGrammarTopic", "displayGrammarSpeaking", "displayFeedbackModal", "displayFirstLoadTooltip", "checkExpandedTopicVisibility", "displayCurrentTopicBannerVisibility", "displayCurrentTopicBannerData", "topic", "displayGiftPurchaseScreen", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "updatePaywallBadgeTimer", "hours", "", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarFragment extends Fragment implements GrammarFragmentInput, BadgesAwareComponent {
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    private FragmentGrammarBinding binding;
    private GrammarLevelItemAdapter grammarLevelItemAdapter;
    private GrammarSearchItemAdapter grammarSearchItemAdapter;
    private GrammarTopicItemAdapter grammarTopicItemAdapter;
    private GrammarInteractorInput interactor;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ActivityResultLauncher<Intent> practiceResultLauncher;
    private GrammarRouterInput router;
    private Runnable showBannerRunnable;

    /* compiled from: GrammarFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GrammarHeaderState.values().length];
            try {
                iArr[GrammarHeaderState.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GrammarHeaderState.EXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GrammarHeaderState.SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GrammarFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda7
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GrammarFragment.practiceResultLauncher$lambda$0(GrammarFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.practiceResultLauncher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void practiceResultLauncher$lambda$0(GrammarFragment grammarFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        Parcelable parcelableExtra = data.getParcelableExtra("NEXT_PRACTICE_EXTRA");
        GrammarInteractorInput grammarInteractorInput = null;
        GrammarNextPractice grammarNextPractice = parcelableExtra instanceof GrammarNextPractice ? (GrammarNextPractice) parcelableExtra : null;
        if (grammarNextPractice != null) {
            GrammarInteractorInput grammarInteractorInput2 = grammarFragment.interactor;
            if (grammarInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                grammarInteractorInput = grammarInteractorInput2;
            }
            grammarInteractorInput.setNextPractice(grammarNextPractice);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentGrammarBinding inflate = FragmentGrammarBinding.inflate(inflater, container, false);
        this.binding = inflate;
        Intrinsics.checkNotNull(inflate);
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GrammarConfigurator.INSTANCE.configure(this);
        configureView();
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$smoothScroller$1] */
    private final void configureView() {
        final FragmentGrammarBinding fragmentGrammarBinding;
        final Context context = getContext();
        if (context == null || (fragmentGrammarBinding = this.binding) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(fragmentGrammarBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda13
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = GrammarFragment.configureView$lambda$0$0(context, fragmentGrammarBinding, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        fragmentGrammarBinding.paywallBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$1(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.giftBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$2(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.profileButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$3(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.searchOpenButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$4(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.searchTextInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f));
        fragmentGrammarBinding.searchCancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$5(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.currentGrammarLevelContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$6(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.chevronIconExpand.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$7(GrammarFragment.this, view);
            }
        });
        fragmentGrammarBinding.chevronIconCollapse.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarFragment.configureView$lambda$0$8(GrammarFragment.this, view);
            }
        });
        View childAt = fragmentGrammarBinding.grammarLevelPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        final RecyclerView recyclerView = (RecyclerView) childAt;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        GrammarSearchItemAdapter grammarSearchItemAdapter = null;
        final LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        recyclerView.setOverScrollMode(2);
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        recyclerView.setOnFlingListener(null);
        int width = (ContextExtKt.getFullScreenSize(context).getWidth() - UIHelper.dip2px(context, 96.0f)) / 2;
        recyclerView.setPadding(width, 0, width, 0);
        final LinearSmoothScroller r5 = new LinearSmoothScroller(context) { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 75.0f / displayMetrics.densityDpi;
            }
        };
        this.grammarLevelItemAdapter = new GrammarLevelItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$9;
                configureView$lambda$0$9 = GrammarFragment.configureView$lambda$0$9(FragmentGrammarBinding.this, recyclerView, r5, linearLayoutManager, this, ((Integer) obj).intValue());
                return configureView$lambda$0$9;
            }
        });
        fragmentGrammarBinding.grammarLevelPager.setUserInputEnabled(true);
        ViewPager2 viewPager2 = fragmentGrammarBinding.grammarLevelPager;
        GrammarLevelItemAdapter grammarLevelItemAdapter = this.grammarLevelItemAdapter;
        if (grammarLevelItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarLevelItemAdapter");
            grammarLevelItemAdapter = null;
        }
        viewPager2.setAdapter(grammarLevelItemAdapter);
        final float f = 0.67f;
        final int dip2px = UIHelper.dip2px(context, ((1 - 0.67f) * 96.0f) / 2.0f);
        final float width2 = ((ContextExtKt.getFullScreenSize(context).getWidth() / 2.0f) - UIHelper.dip2px(context, 144.48001f)) / 2.0f;
        fragmentGrammarBinding.grammarLevelPager.setPageTransformer(new ViewPager2.PageTransformer() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda14
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f2) {
                GrammarFragment.configureView$lambda$0$10(f, dip2px, width2, this, view, f2);
            }
        });
        fragmentGrammarBinding.grammarLevelPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$11
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                GrammarInteractorInput grammarInteractorInput;
                super.onPageScrollStateChanged(state);
                if (state == 0) {
                    ViewPager2 grammarLevelPager = FragmentGrammarBinding.this.grammarLevelPager;
                    Intrinsics.checkNotNullExpressionValue(grammarLevelPager, "grammarLevelPager");
                    ViewExtKt.performHapticFeedback(grammarLevelPager);
                    grammarInteractorInput = this.interactor;
                    if (grammarInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        grammarInteractorInput = null;
                    }
                    grammarInteractorInput.requestLevel(FragmentGrammarBinding.this.grammarLevelPager.getCurrentItem());
                }
            }
        });
        fragmentGrammarBinding.currentTopicBanner.getRoot().setBackground(BackgroundFactory.cardViewGreen$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        fragmentGrammarBinding.topicsRecyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$12
            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onScrollStateChanged(int state) {
                GrammarInteractorInput grammarInteractorInput;
                super.onScrollStateChanged(state);
                if (state == 1) {
                    grammarInteractorInput = this.interactor;
                    if (grammarInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        grammarInteractorInput = null;
                    }
                    grammarInteractorInput.collapseExpandedHeader();
                }
            }
        });
        fragmentGrammarBinding.topicsRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$13
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                GrammarFragment.this.checkExpandedTopicVisibility();
            }
        });
        this.grammarTopicItemAdapter = new GrammarTopicItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$11;
                configureView$lambda$0$11 = GrammarFragment.configureView$lambda$0$11(FragmentGrammarBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$0$11;
            }
        }, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$12;
                configureView$lambda$0$12 = GrammarFragment.configureView$lambda$0$12(FragmentGrammarBinding.this, this, (GrammarTopic) obj, (GrammarExercise) obj2);
                return configureView$lambda$0$12;
            }
        });
        RecyclerView recyclerView2 = fragmentGrammarBinding.topicsRecyclerView;
        GrammarTopicItemAdapter grammarTopicItemAdapter = this.grammarTopicItemAdapter;
        if (grammarTopicItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarTopicItemAdapter");
            grammarTopicItemAdapter = null;
        }
        recyclerView2.setAdapter(grammarTopicItemAdapter);
        fragmentGrammarBinding.searchRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        this.grammarSearchItemAdapter = new GrammarSearchItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$13;
                configureView$lambda$0$13 = GrammarFragment.configureView$lambda$0$13(FragmentGrammarBinding.this, this, (GrammarSearchItem) obj);
                return configureView$lambda$0$13;
            }
        });
        RecyclerView recyclerView3 = fragmentGrammarBinding.searchRecyclerView;
        GrammarSearchItemAdapter grammarSearchItemAdapter2 = this.grammarSearchItemAdapter;
        if (grammarSearchItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter");
        } else {
            grammarSearchItemAdapter = grammarSearchItemAdapter2;
        }
        recyclerView3.setAdapter(grammarSearchItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(Context context, FragmentGrammarBinding fragmentGrammarBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int dip2px = insets2.bottom + UIHelper.dip2px(context, 60.0f);
        if (isVisible) {
            RecyclerView topicsRecyclerView = fragmentGrammarBinding.topicsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
            RecyclerView recyclerView = topicsRecyclerView;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i);
            RecyclerView searchRecyclerView = fragmentGrammarBinding.searchRecyclerView;
            Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView");
            RecyclerView recyclerView2 = searchRecyclerView;
            recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), i);
            TextView noResultText = fragmentGrammarBinding.noResultText;
            Intrinsics.checkNotNullExpressionValue(noResultText, "noResultText");
            TextView textView = noResultText;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = i;
                textView.setLayoutParams(marginLayoutParams);
                return insets;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        RecyclerView topicsRecyclerView2 = fragmentGrammarBinding.topicsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView2, "topicsRecyclerView");
        RecyclerView recyclerView3 = topicsRecyclerView2;
        recyclerView3.setPadding(recyclerView3.getPaddingLeft(), recyclerView3.getPaddingTop(), recyclerView3.getPaddingRight(), dip2px);
        RecyclerView searchRecyclerView2 = fragmentGrammarBinding.searchRecyclerView;
        Intrinsics.checkNotNullExpressionValue(searchRecyclerView2, "searchRecyclerView");
        RecyclerView recyclerView4 = searchRecyclerView2;
        recyclerView4.setPadding(recyclerView4.getPaddingLeft(), recyclerView4.getPaddingTop(), recyclerView4.getPaddingRight(), dip2px);
        TextView noResultText2 = fragmentGrammarBinding.noResultText;
        Intrinsics.checkNotNullExpressionValue(noResultText2, "noResultText");
        TextView textView2 = noResultText2;
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        if (layoutParams2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.bottomMargin = dip2px;
            textView2.setLayoutParams(marginLayoutParams2);
            return insets;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestPaywallFromBadge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestGiftPurchaseScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestProfile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestSearchOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestSearchClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestHeaderState(GrammarHeaderState.EXPANDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestHeaderState(GrammarHeaderState.EXPANDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$8(GrammarFragment grammarFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.requestHeaderState(GrammarHeaderState.COLLAPSED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(FragmentGrammarBinding fragmentGrammarBinding, RecyclerView recyclerView, GrammarFragment$configureView$1$smoothScroller$1 grammarFragment$configureView$1$smoothScroller$1, LinearLayoutManager linearLayoutManager, final GrammarFragment grammarFragment, final int i) {
        if (fragmentGrammarBinding.grammarLevelPager.getCurrentItem() != i) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$configureView$1$10$listener$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView rv, int newState) {
                    GrammarInteractorInput grammarInteractorInput;
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    if (newState == 0) {
                        rv.removeOnScrollListener(this);
                        ViewExtKt.performHapticFeedback(rv);
                        grammarInteractorInput = GrammarFragment.this.interactor;
                        if (grammarInteractorInput == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("interactor");
                            grammarInteractorInput = null;
                        }
                        grammarInteractorInput.requestLevel(i);
                    }
                }
            });
            grammarFragment$configureView$1$smoothScroller$1.setTargetPosition(i);
            if (linearLayoutManager != null) {
                linearLayoutManager.startSmoothScroll(grammarFragment$configureView$1$smoothScroller$1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$10(float f, int i, float f2, GrammarFragment grammarFragment, View page, float f3) {
        Intrinsics.checkNotNullParameter(page, "page");
        float coerceIn = RangesKt.coerceIn(f3, -1.0f, 1.0f);
        float f4 = 1;
        float abs = (f4 - Math.abs(coerceIn)) + (f * Math.abs(coerceIn));
        page.setScaleX(abs);
        page.setScaleY(abs);
        float f5 = i;
        float f6 = ((coerceIn * f5) - ((2 * f3) * f5)) + (f3 * f2);
        Intrinsics.checkNotNullExpressionValue(grammarFragment.getResources(), "getResources(...)");
        page.setTranslationX(f6 * ResourcesExtKt.getLayoutDirectionSign(r4));
        GrammarLevelItemBinding bind = GrammarLevelItemBinding.bind(page);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        bind.selectedLevelBg.setAlpha(f4 - Math.abs(coerceIn));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$11(FragmentGrammarBinding fragmentGrammarBinding, GrammarFragment grammarFragment, int i) {
        RecyclerView topicsRecyclerView = fragmentGrammarBinding.topicsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
        ViewExtKt.performHapticFeedback(topicsRecyclerView);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.onTopicClicked(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$12(FragmentGrammarBinding fragmentGrammarBinding, GrammarFragment grammarFragment, GrammarTopic topic, GrammarExercise exercise) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(exercise, "exercise");
        RecyclerView topicsRecyclerView = fragmentGrammarBinding.topicsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
        ViewExtKt.performHapticFeedback(topicsRecyclerView);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.onExerciseClicked(topic, exercise, GrammarExerciseSource.TAB);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$13(FragmentGrammarBinding fragmentGrammarBinding, GrammarFragment grammarFragment, GrammarSearchItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView searchRecyclerView = fragmentGrammarBinding.searchRecyclerView;
        Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView");
        ViewExtKt.performHapticFeedback(searchRecyclerView);
        GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.onSearchTopicClicked(it);
        return Unit.INSTANCE;
    }

    public final void configure(GrammarInteractorInput interactor, GrammarRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        GrammarInteractorInput grammarInteractorInput = this.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        GrammarInteractorInput grammarInteractorInput = this.interactor;
        if (grammarInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarInteractorInput = null;
        }
        grammarInteractorInput.onPause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayLoaderState(boolean visible) {
        CircularProgressIndicator circularProgressIndicator;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null && (edgeToEdgeConstraintLayout = fragmentGrammarBinding.loader) != null) {
            edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
        }
        FragmentGrammarBinding fragmentGrammarBinding2 = this.binding;
        if (fragmentGrammarBinding2 == null || (circularProgressIndicator = fragmentGrammarBinding2.loaderProgress) == null) {
            return;
        }
        circularProgressIndicator.setIndeterminate(visible);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayAchievement(AchievementItem achievementItem) {
        Intrinsics.checkNotNullParameter(achievementItem, "achievementItem");
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openAchievement(achievementItem);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayLeaderboardResult(LeaderboardResultData leaderboardResult) {
        Intrinsics.checkNotNullParameter(leaderboardResult, "leaderboardResult");
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openLeaderboardResult(leaderboardResult);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayProfile() {
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayPaywall(Source source) {
        EditText editText;
        Intrinsics.checkNotNullParameter(source, "source");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null && (editText = fragmentGrammarBinding.searchTextInput) != null) {
            ViewExtKt.hideKeyboard(editText);
        }
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayGrammarLevels(List<GrammarLevel> levels, final int currentLevelIndex) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        final FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.grammarLevelPager.setOffscreenPageLimit(levels.size());
            GrammarLevelItemAdapter grammarLevelItemAdapter = this.grammarLevelItemAdapter;
            if (grammarLevelItemAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grammarLevelItemAdapter");
                grammarLevelItemAdapter = null;
            }
            grammarLevelItemAdapter.submitList(levels, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    GrammarFragment.displayGrammarLevels$lambda$0$0(currentLevelIndex, fragmentGrammarBinding, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayGrammarLevels$lambda$0$0(int i, FragmentGrammarBinding fragmentGrammarBinding, GrammarFragment grammarFragment) {
        if (i == fragmentGrammarBinding.grammarLevelPager.getCurrentItem()) {
            GrammarInteractorInput grammarInteractorInput = grammarFragment.interactor;
            if (grammarInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                grammarInteractorInput = null;
            }
            grammarInteractorInput.requestLevel(i);
            return;
        }
        fragmentGrammarBinding.grammarLevelPager.setCurrentItem(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayLevelData(GrammarLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.currentGrammarLevelTextView.setText(level.getName());
            fragmentGrammarBinding.currentGrammarLevelProgressBar.setProgress(MathKt.roundToInt(level.getProgress() * 10000));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayLevelTopics(final List<GrammarTopic> topics, final int expandedTopicIndex, final int currentExerciseIndex) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        final FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            GrammarTopicItemAdapter grammarTopicItemAdapter = this.grammarTopicItemAdapter;
            if (grammarTopicItemAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grammarTopicItemAdapter");
                grammarTopicItemAdapter = null;
            }
            grammarTopicItemAdapter.submitList(topics, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    GrammarFragment.displayLevelTopics$lambda$0$0(expandedTopicIndex, topics, fragmentGrammarBinding, this, currentExerciseIndex);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLevelTopics$lambda$0$0(final int i, List list, final FragmentGrammarBinding fragmentGrammarBinding, final GrammarFragment grammarFragment, final int i2) {
        if (i < 0 || i >= list.size()) {
            return;
        }
        final Function0 function0 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean displayLevelTopics$lambda$0$0$0;
                displayLevelTopics$lambda$0$0$0 = GrammarFragment.displayLevelTopics$lambda$0$0$0(FragmentGrammarBinding.this, grammarFragment, i, i2);
                return Boolean.valueOf(displayLevelTopics$lambda$0$0$0);
            }
        };
        fragmentGrammarBinding.topicsRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                Function0.this.invoke();
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean displayLevelTopics$lambda$0$0$0(final FragmentGrammarBinding fragmentGrammarBinding, final GrammarFragment grammarFragment, final int i, final int i2) {
        return fragmentGrammarBinding.topicsRecyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                GrammarFragment.displayLevelTopics$lambda$0$0$0$0(GrammarFragment.this, fragmentGrammarBinding, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLevelTopics$lambda$0$0$0$0(final GrammarFragment grammarFragment, final FragmentGrammarBinding fragmentGrammarBinding, int i, final int i2) {
        if (grammarFragment.getContext() != null) {
            final int overScrollMode = fragmentGrammarBinding.topicsRecyclerView.getOverScrollMode();
            fragmentGrammarBinding.topicsRecyclerView.setOverScrollMode(2);
            fragmentGrammarBinding.topicsRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$displayLevelTopics$1$1$scrollToTopic$1$1$listener$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView rv, int newState) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    if (newState == 0) {
                        rv.removeOnScrollListener(this);
                        rv.setOverScrollMode(overScrollMode);
                    }
                }
            });
            final Context context = grammarFragment.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$displayLevelTopics$1$1$scrollToTopic$1$1$smoothScroller$1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected int getVerticalSnapPreference() {
                    return -1;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return 50.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public int calculateDyToMakeVisible(View view, int snapPreference) {
                    int calculateOffsetForExerciseIndex;
                    Intrinsics.checkNotNullParameter(view, "view");
                    int calculateDyToMakeVisible = super.calculateDyToMakeVisible(view, snapPreference);
                    calculateOffsetForExerciseIndex = GrammarFragment.this.calculateOffsetForExerciseIndex(fragmentGrammarBinding.topicsRecyclerView.getHeight(), i2);
                    return calculateDyToMakeVisible + calculateOffsetForExerciseIndex;
                }
            };
            linearSmoothScroller.setTargetPosition(i);
            RecyclerView.LayoutManager layoutManager = fragmentGrammarBinding.topicsRecyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.startSmoothScroll(linearSmoothScroller);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int calculateOffsetForExerciseIndex(int recyclerViewHeight, int exerciseIndex) {
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        float dip2px = UIHelper.dip2px(context, 20.0f);
        float dip2px2 = UIHelper.dip2px(context, 96.0f);
        float dip2px3 = UIHelper.dip2px(context, 204.0f);
        float width = (ContextExtKt.getFullScreenSize(context).getWidth() - dip2px2) / 2.0f;
        if (width > dip2px3) {
            dip2px3 = width;
        }
        float f = 0.0f;
        if (exerciseIndex >= 0) {
            float f2 = ((((recyclerViewHeight / 2) - dip2px) - dip2px2) - ((exerciseIndex / 2) * (width + dip2px2))) - (dip2px3 / 2.0f);
            if (exerciseIndex % 2 == 0) {
                dip2px2 = 0.0f;
            }
            f = f2 - dip2px2;
        }
        return (int) f;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayHeaderState(GrammarHeaderState oldState, GrammarHeaderState newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = WhenMappings.$EnumSwitchMapping$0[oldState.ordinal()];
        if (i == 1) {
            if (newState == GrammarHeaderState.EXPANDED) {
                GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToExpanded(this.binding);
                return;
            } else {
                if (newState == GrammarHeaderState.SEARCH) {
                    GrammarHeaderAnimationHelper.INSTANCE.animateHeaderCollapsedToSearch(this.binding);
                    return;
                }
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            GrammarHeaderAnimationHelper.INSTANCE.animateHeaderSearchToCollapsed(this.binding);
        } else if (newState == GrammarHeaderState.COLLAPSED) {
            GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToCollapsed(this.binding);
        } else if (newState == GrammarHeaderState.SEARCH) {
            GrammarHeaderAnimationHelper.INSTANCE.animateHeaderExpandedToSearch(this.binding);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displaySearchOpen() {
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            GrammarInteractorInput grammarInteractorInput = this.interactor;
            if (grammarInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                grammarInteractorInput = null;
            }
            grammarInteractorInput.onExpandedTopicVisibilityChanged(false);
            RecyclerView topicsRecyclerView = fragmentGrammarBinding.topicsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
            topicsRecyclerView.setVisibility(8);
            RecyclerView searchRecyclerView = fragmentGrammarBinding.searchRecyclerView;
            Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView");
            searchRecyclerView.setVisibility(0);
            EditText searchTextInput = fragmentGrammarBinding.searchTextInput;
            Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
            ViewExtKt.showKeyboard(searchTextInput);
            EditText searchTextInput2 = fragmentGrammarBinding.searchTextInput;
            Intrinsics.checkNotNullExpressionValue(searchTextInput2, "searchTextInput");
            searchTextInput2.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$displaySearchOpen$lambda$0$$inlined$doOnTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                    GrammarInteractorInput grammarInteractorInput2;
                    grammarInteractorInput2 = GrammarFragment.this.interactor;
                    if (grammarInteractorInput2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        grammarInteractorInput2 = null;
                    }
                    if (text == null) {
                    }
                    grammarInteractorInput2.searchTextChanged(text.toString());
                }
            });
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displaySearchClose() {
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            RecyclerView topicsRecyclerView = fragmentGrammarBinding.topicsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
            topicsRecyclerView.setVisibility(0);
            RecyclerView searchRecyclerView = fragmentGrammarBinding.searchRecyclerView;
            Intrinsics.checkNotNullExpressionValue(searchRecyclerView, "searchRecyclerView");
            searchRecyclerView.setVisibility(8);
            EditText searchTextInput = fragmentGrammarBinding.searchTextInput;
            Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
            ViewExtKt.hideKeyboard(searchTextInput);
            EditText searchTextInput2 = fragmentGrammarBinding.searchTextInput;
            Intrinsics.checkNotNullExpressionValue(searchTextInput2, "searchTextInput");
            searchTextInput2.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$displaySearchClose$lambda$0$$inlined$doOnTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            });
            fragmentGrammarBinding.searchTextInput.getText().clear();
            GrammarSearchItemAdapter grammarSearchItemAdapter = this.grammarSearchItemAdapter;
            if (grammarSearchItemAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter");
                grammarSearchItemAdapter = null;
            }
            grammarSearchItemAdapter.submitList(null);
            checkExpandedTopicVisibility();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displaySearchResult(List<GrammarSearchItem> searchItems) {
        Intrinsics.checkNotNullParameter(searchItems, "searchItems");
        if (this.binding != null) {
            GrammarSearchItemAdapter grammarSearchItemAdapter = this.grammarSearchItemAdapter;
            if (grammarSearchItemAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grammarSearchItemAdapter");
                grammarSearchItemAdapter = null;
            }
            grammarSearchItemAdapter.submitList(searchItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayNoResultState(boolean visible) {
        TextView textView;
        EditText editText;
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null && (editText = fragmentGrammarBinding.searchTextInput) != null) {
            editText.setSelected(visible);
        }
        FragmentGrammarBinding fragmentGrammarBinding2 = this.binding;
        if (fragmentGrammarBinding2 == null || (textView = fragmentGrammarBinding2.noResultText) == null) {
            return;
        }
        textView.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayGrammarTheory(int id, int programId, GrammarExerciseSource exerciseSource) {
        Intrinsics.checkNotNullParameter(exerciseSource, "exerciseSource");
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openGrammarTheory(this.practiceResultLauncher, id, programId, exerciseSource);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayGrammarTopic(int id, int programId) {
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openGrammarTopic(this.practiceResultLauncher, id, programId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayGrammarSpeaking(int id, int programId) {
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openGrammarSpeaking(this.practiceResultLauncher, id, programId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayFeedbackModal() {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            GrammarRouterInput grammarRouterInput = this.router;
            if (grammarRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                grammarRouterInput = null;
            }
            grammarRouterInput.openFeedbackModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayFirstLoadTooltip() {
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding == null || getContext() == null || !getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        ViewPager2 grammarLevelPager = fragmentGrammarBinding.grammarLevelPager;
        Intrinsics.checkNotNullExpressionValue(grammarLevelPager, "grammarLevelPager");
        View currentView = ViewPager2ExtKt.getCurrentView(grammarLevelPager);
        if (currentView == null) {
            return;
        }
        GrammarFragment grammarFragment = this;
        BalloonAlign balloonAlign = BalloonAlign.BOTTOM;
        ModalTextTooltip.HighlightShape highlightShape = ModalTextTooltip.HighlightShape.OVAL;
        ModalTextTooltip.AnchorActionType anchorActionType = ModalTextTooltip.AnchorActionType.TOUCH;
        String string = requireContext.getString(R.string.screen_grammar_difficulty_tooltip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new ModalTextTooltip(requireContext, grammarFragment, currentView, balloonAlign, -2, highlightShape, anchorActionType, StringExtKt.getSplitInTwoLines(string)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkExpandedTopicVisibility() {
        RecyclerView recyclerView;
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding == null || (recyclerView = fragmentGrammarBinding.topicsRecyclerView) == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        GrammarInteractorInput grammarInteractorInput = null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        GrammarTopicItemAdapter grammarTopicItemAdapter = this.grammarTopicItemAdapter;
        if (grammarTopicItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarTopicItemAdapter");
            grammarTopicItemAdapter = null;
        }
        int itemCount = grammarTopicItemAdapter.getItemCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= itemCount) {
                i = -1;
                break;
            }
            List<GrammarTopic> currentList = grammarTopicItemAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            GrammarTopic grammarTopic = (GrammarTopic) CollectionsKt.getOrNull(currentList, i);
            if (grammarTopic != null && grammarTopic.isExpanded()) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            View findViewByPosition = linearLayoutManager.findViewByPosition(i);
            if (findViewByPosition != null) {
                int top = findViewByPosition.getTop();
                int bottom = findViewByPosition.getBottom();
                Context context = getContext();
                if (context == null) {
                    return;
                }
                int dip2px = UIHelper.dip2px(context, 40.0f);
                int dip2px2 = UIHelper.dip2px(context, 100.0f);
                boolean z2 = top < (-dip2px);
                if (bottom >= dip2px2 && z2) {
                    z = true;
                }
                GrammarInteractorInput grammarInteractorInput2 = this.interactor;
                if (grammarInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    grammarInteractorInput = grammarInteractorInput2;
                }
                grammarInteractorInput.onExpandedTopicVisibilityChanged(z);
                return;
            }
            GrammarInteractorInput grammarInteractorInput3 = this.interactor;
            if (grammarInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                grammarInteractorInput = grammarInteractorInput3;
            }
            grammarInteractorInput.onExpandedTopicVisibilityChanged(false);
            return;
        }
        GrammarInteractorInput grammarInteractorInput4 = this.interactor;
        if (grammarInteractorInput4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarInteractorInput = grammarInteractorInput4;
        }
        grammarInteractorInput.onExpandedTopicVisibilityChanged(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayCurrentTopicBannerVisibility(boolean visible) {
        if (visible) {
            if (this.showBannerRunnable == null) {
                Runnable runnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        GrammarFragment.displayCurrentTopicBannerVisibility$lambda$0(GrammarFragment.this);
                    }
                };
                this.showBannerRunnable = runnable;
                this.mainHandler.postDelayed(runnable, 300L);
                return;
            }
            return;
        }
        Runnable runnable2 = this.showBannerRunnable;
        if (runnable2 != null) {
            this.mainHandler.removeCallbacks(runnable2);
            this.showBannerRunnable = null;
        }
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            ConstraintLayout root = fragmentGrammarBinding.currentTopicBanner.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtKt.gone$default(root, false, 0L, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCurrentTopicBannerVisibility$lambda$0(GrammarFragment grammarFragment) {
        FragmentGrammarBinding fragmentGrammarBinding = grammarFragment.binding;
        if (fragmentGrammarBinding != null) {
            ConstraintLayout root = fragmentGrammarBinding.currentTopicBanner.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtKt.visible$default(root, false, 0L, 3, null);
        }
        grammarFragment.showBannerRunnable = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayCurrentTopicBannerData(GrammarTopic topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.currentTopicBanner.currentTopicDescription.setText(topic.getName());
            if (topic.getAvailable()) {
                fragmentGrammarBinding.currentTopicBanner.lockIcon.setVisibility(8);
                fragmentGrammarBinding.currentTopicBanner.topicProgress.setVisibility(0);
                fragmentGrammarBinding.currentTopicBanner.topicTick.setVisibility(0);
                fragmentGrammarBinding.currentTopicBanner.topicProgress.setDashCount(topic.getTotal());
                fragmentGrammarBinding.currentTopicBanner.topicProgress.setProgress(topic.getCompleted());
                fragmentGrammarBinding.currentTopicBanner.topicTick.setImageResource(topic.getCompleted() >= topic.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey);
                return;
            }
            fragmentGrammarBinding.currentTopicBanner.lockIcon.setVisibility(0);
            fragmentGrammarBinding.currentTopicBanner.topicProgress.setVisibility(8);
            fragmentGrammarBinding.currentTopicBanner.topicTick.setVisibility(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
    public void displayGiftPurchaseScreen() {
        GrammarRouterInput grammarRouterInput = this.router;
        if (grammarRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarRouterInput = null;
        }
        grammarRouterInput.openGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.paywallBadge.setVisibility(0);
            fragmentGrammarBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.paywallBadge.setVisibility(8);
            PaywallBadge paywallBadge = fragmentGrammarBinding.paywallBadge;
            Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge");
            PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.giftBadge.setVisibility(0);
            fragmentGrammarBinding.giftBadge.setData(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        FragmentGrammarBinding fragmentGrammarBinding = this.binding;
        if (fragmentGrammarBinding != null) {
            fragmentGrammarBinding.giftBadge.setVisibility(8);
        }
    }
}
