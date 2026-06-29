package com.lolaspeak.lolaspeak.modules.episodes.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.OscarModalComponent;
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodesBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodes.EpisodesConfigurator;
import com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter;
import com.lolaspeak.lolaspeak.modules.episodes.interactor.EpisodesInteractorInput;
import com.lolaspeak.lolaspeak.modules.episodes.router.EpisodesRouterInput;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.r0adkll.slidr.Slidr;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodesActivity.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0019H\u0016J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\u0018\u0010+\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0016H\u0016J\u0010\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u000200H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/episodes/activity/EpisodesActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/episodes/interactor/EpisodesInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/episodes/router/EpisodesRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityEpisodesBinding;", "episodesViewAdapter", "Lcom/lolaspeak/lolaspeak/modules/episodes/adapters/EpisodesViewAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "displayInitialData", "course", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "displayLoaderState", "visible", "", "closeActivity", "displayEpisodeInfo", "episodeId", "", "displayOscarModal", "oscarModeUnlocked", "episodesOscarModeCountTotal", "episodesCountTotal", "hasOscar", "isWidget", "setEpisodeListPadding", "padding", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "episodeName", "", "displayWinbackOffer", "openMoreAboutCourseActivity", "courseData", "displayLoscarAward", "loscarAwardItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodesActivity extends LocalizedActivity implements EpisodesActivityInput {
    public static final String COURSE_ID_EXTRA = "COURSE_ID_EXTRA";
    private ActivityEpisodesBinding binding;
    private EpisodesViewAdapter episodesViewAdapter;
    private EpisodesInteractorInput interactor;
    private EpisodesRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEpisodesBinding inflate = ActivityEpisodesBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!ResourcesExtKt.isRtl(resources)) {
            Slidr.attach(this);
        }
        EpisodesConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(EpisodesInteractorInput interactor, EpisodesRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityEpisodesBinding activityEpisodesBinding = this.binding;
        ActivityEpisodesBinding activityEpisodesBinding2 = null;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityEpisodesBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda6
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = EpisodesActivity.configureView$lambda$0(EpisodesActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityEpisodesBinding activityEpisodesBinding3 = this.binding;
        if (activityEpisodesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding3 = null;
        }
        activityEpisodesBinding3.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EpisodesActivity.configureView$lambda$1(EpisodesActivity.this, view);
            }
        });
        ActivityEpisodesBinding activityEpisodesBinding4 = this.binding;
        if (activityEpisodesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEpisodesBinding2 = activityEpisodesBinding4;
        }
        activityEpisodesBinding2.oscarModal.setOnEarnedLoscarClickedListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = EpisodesActivity.configureView$lambda$2(EpisodesActivity.this);
                return configureView$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(EpisodesActivity episodesActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityEpisodesBinding activityEpisodesBinding = episodesActivity.binding;
        ActivityEpisodesBinding activityEpisodesBinding2 = null;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        ImageButton backButton = activityEpisodesBinding.backButton;
        Intrinsics.checkNotNullExpressionValue(backButton, "backButton");
        ImageButton imageButton = backButton;
        ViewGroup.LayoutParams layoutParams = imageButton.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = insets2.top + UIHelper.dip2px(episodesActivity, 24.0f);
            imageButton.setLayoutParams(marginLayoutParams);
            ActivityEpisodesBinding activityEpisodesBinding3 = episodesActivity.binding;
            if (activityEpisodesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityEpisodesBinding2 = activityEpisodesBinding3;
            }
            activityEpisodesBinding2.oscarModal.updateBottomPadding(insets2.bottom);
            return insets;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(EpisodesActivity episodesActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        EpisodesInteractorInput episodesInteractorInput = episodesActivity.interactor;
        if (episodesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodesInteractorInput = null;
        }
        episodesInteractorInput.requestCloseActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(EpisodesActivity episodesActivity) {
        ActivityEpisodesBinding activityEpisodesBinding = episodesActivity.binding;
        EpisodesInteractorInput episodesInteractorInput = null;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        OscarModalComponent oscarModal = activityEpisodesBinding.oscarModal;
        Intrinsics.checkNotNullExpressionValue(oscarModal, "oscarModal");
        ViewExtKt.performHapticFeedback(oscarModal);
        EpisodesInteractorInput episodesInteractorInput2 = episodesActivity.interactor;
        if (episodesInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            episodesInteractorInput = episodesInteractorInput2;
        }
        episodesInteractorInput.requestLoscarAward();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        EpisodesInteractorInput episodesInteractorInput = this.interactor;
        if (episodesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodesInteractorInput = null;
        }
        episodesInteractorInput.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayInitialData(final CourseData course) {
        Intrinsics.checkNotNullParameter(course, "course");
        EpisodesInteractorInput episodesInteractorInput = null;
        ActivityEpisodesBinding activityEpisodesBinding = null;
        if (this.episodesViewAdapter != null) {
            ActivityEpisodesBinding activityEpisodesBinding2 = this.binding;
            if (activityEpisodesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityEpisodesBinding = activityEpisodesBinding2;
            }
            activityEpisodesBinding.episodeRecycleView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EpisodesActivity.displayInitialData$lambda$0(EpisodesActivity.this, course);
                }
            });
            return;
        }
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.episodesViewAdapter = new EpisodesViewAdapter(course, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayInitialData$lambda$1;
                displayInitialData$lambda$1 = EpisodesActivity.displayInitialData$lambda$1(EpisodesActivity.this, ((Integer) obj).intValue());
                return displayInitialData$lambda$1;
            }
        }, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit displayInitialData$lambda$2;
                displayInitialData$lambda$2 = EpisodesActivity.displayInitialData$lambda$2(EpisodesActivity.this, ((Integer) obj).intValue(), (String) obj2);
                return displayInitialData$lambda$2;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayInitialData$lambda$3;
                displayInitialData$lambda$3 = EpisodesActivity.displayInitialData$lambda$3(EpisodesActivity.this);
                return displayInitialData$lambda$3;
            }
        });
        ActivityEpisodesBinding activityEpisodesBinding3 = this.binding;
        if (activityEpisodesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding3 = null;
        }
        activityEpisodesBinding3.episodeRecycleView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                EpisodesActivity.displayInitialData$lambda$4(EpisodesActivity.this, linearLayoutManager);
            }
        });
        final LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$displayInitialData$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int getVerticalSnapPreference() {
                return -1;
            }

            {
                super(EpisodesActivity.this);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateDyToMakeVisible(View view, int snapPreference) {
                return super.calculateDyToMakeVisible(view, snapPreference) + UIHelper.dip2px(EpisodesActivity.this, 48.0f);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 70.0f / displayMetrics.densityDpi;
            }
        };
        if (course.getNextEpisodePosition() > 0) {
            ActivityEpisodesBinding activityEpisodesBinding4 = this.binding;
            if (activityEpisodesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEpisodesBinding4 = null;
            }
            activityEpisodesBinding4.episodeRecycleView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    EpisodesActivity.displayInitialData$lambda$5(RecyclerView.SmoothScroller.this, course, linearLayoutManager);
                }
            }, 700L);
        }
        EpisodesInteractorInput episodesInteractorInput2 = this.interactor;
        if (episodesInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            episodesInteractorInput = episodesInteractorInput2;
        }
        episodesInteractorInput.showMoreAboutCourseIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayInitialData$lambda$0(EpisodesActivity episodesActivity, CourseData courseData) {
        EpisodesViewAdapter episodesViewAdapter = episodesActivity.episodesViewAdapter;
        Intrinsics.checkNotNull(episodesViewAdapter);
        episodesViewAdapter.updateData(courseData);
        episodesActivity.displayLoaderState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInitialData$lambda$1(EpisodesActivity episodesActivity, int i) {
        EpisodesInteractorInput episodesInteractorInput = episodesActivity.interactor;
        if (episodesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodesInteractorInput = null;
        }
        episodesInteractorInput.requestOpenEpisodeInfo(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInitialData$lambda$2(EpisodesActivity episodesActivity, int i, String episodeName) {
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        EpisodesInteractorInput episodesInteractorInput = episodesActivity.interactor;
        if (episodesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodesInteractorInput = null;
        }
        episodesInteractorInput.requestPaywall(Source.LOCKED_EPISODE, episodeName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayInitialData$lambda$3(EpisodesActivity episodesActivity) {
        EpisodesInteractorInput episodesInteractorInput = episodesActivity.interactor;
        if (episodesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodesInteractorInput = null;
        }
        episodesInteractorInput.requestMoreAboutCourseActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayInitialData$lambda$4(EpisodesActivity episodesActivity, LinearLayoutManager linearLayoutManager) {
        ActivityEpisodesBinding activityEpisodesBinding = episodesActivity.binding;
        ActivityEpisodesBinding activityEpisodesBinding2 = null;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        activityEpisodesBinding.episodeRecycleView.setLayoutManager(linearLayoutManager);
        ActivityEpisodesBinding activityEpisodesBinding3 = episodesActivity.binding;
        if (activityEpisodesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEpisodesBinding2 = activityEpisodesBinding3;
        }
        activityEpisodesBinding2.episodeRecycleView.setAdapter(episodesActivity.episodesViewAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayInitialData$lambda$5(RecyclerView.SmoothScroller smoothScroller, CourseData courseData, LinearLayoutManager linearLayoutManager) {
        smoothScroller.setTargetPosition(courseData.getNextEpisodePosition() + 1);
        linearLayoutManager.startSmoothScroll(smoothScroller);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityEpisodesBinding activityEpisodesBinding = this.binding;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        LinearLayout loader = activityEpisodesBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void closeActivity() {
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.goBack();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayEpisodeInfo(int episodeId) {
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.openEpisodeInfo(episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayOscarModal(boolean oscarModeUnlocked, int episodesOscarModeCountTotal, int episodesCountTotal, boolean hasOscar, boolean isWidget) {
        ActivityEpisodesBinding activityEpisodesBinding = this.binding;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        activityEpisodesBinding.oscarModal.configure(oscarModeUnlocked, episodesOscarModeCountTotal, episodesCountTotal, hasOscar, isWidget);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void setEpisodeListPadding(int padding) {
        EpisodesActivity episodesActivity = this;
        int dip2px = UIHelper.dip2px(episodesActivity, padding) + ContextExtKt.getSystemInsets(episodesActivity).bottom;
        ActivityEpisodesBinding activityEpisodesBinding = this.binding;
        if (activityEpisodesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodesBinding = null;
        }
        activityEpisodesBinding.episodeRecycleView.setPadding(0, 0, 0, dip2px);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayPaywall(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.openPaywall(source, episodeName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayWinbackOffer(Source source, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.openWinbackOffer(source, episodeName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void openMoreAboutCourseActivity(CourseData courseData) {
        Intrinsics.checkNotNullParameter(courseData, "courseData");
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.openMoreAboutCourseActivity(courseData);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivityInput
    public void displayLoscarAward(AchievementItem loscarAwardItem) {
        Intrinsics.checkNotNullParameter(loscarAwardItem, "loscarAwardItem");
        EpisodesRouterInput episodesRouterInput = this.router;
        if (episodesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodesRouterInput = null;
        }
        episodesRouterInput.openLoscarAward(loscarAwardItem);
    }
}
