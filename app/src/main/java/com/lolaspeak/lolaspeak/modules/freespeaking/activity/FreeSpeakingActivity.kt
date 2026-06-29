package com.lolaspeak.lolaspeak.modules.freespeaking.activity;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.listeners.TouchClickListener;
import com.lolaspeak.lolaspeak.modules.freespeaking.FreeSpeakingConfigurator;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractorInput;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.ProgramSectionsScrollingParams;
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingActivity.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0016\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u001bH\u0016J\u0018\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\b\u0010.\u001a\u00020\u0012H\u0016J\u001e\u0010/\u001a\u00020\u00122\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001e2\u0006\u00102\u001a\u00020%H\u0016J\b\u00103\u001a\u00020\u0012H\u0016J\b\u00104\u001a\u00020\u0012H\u0016J\u001e\u00105\u001a\u00020\u00122\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001e2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/activity/FreeSpeakingActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/activity/FreeSpeakingActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/interactor/FreeSpeakingInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/router/FreeSpeakingRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFreeSpeakingBinding;", "freeSpeakingSelectedTopicItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingSelectedTopicItemAdapter;", "freeSpeakingCategoryItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter;", "freeSpeakingProgramSectionAdapter", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramSectionAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayLoaderState", "visible", "", "displayCategoryItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "displayCategoryTopicItemsList", "category", "displayMyTopicItemsList", "displayFeedbackModal", "topicId", "", "displayStartTopicItemButton", "buttonTextKey", "available", "displayChatPractice", "chatId", "chatDifficulty", "", "displayPaywall", "displayWinbackOffer", "displaySelectedTopicItems", "topics", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "currentPosition", "displayFreeSpeakingProgram", "displayFreeSpeakingTopics", "displayProgramSections", "sections", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "scrollingParams", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/ProgramSectionsScrollingParams;", "displayLockedContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingActivity extends LocalizedActivity implements FreeSpeakingActivityInput {
    private ActivityFreeSpeakingBinding binding;
    private FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter;
    private FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter;
    private FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter;
    private FreeSpeakingInteractorInput interactor;
    private FreeSpeakingRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFreeSpeakingBinding inflate = ActivityFreeSpeakingBinding.inflate(getLayoutInflater());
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
        FreeSpeakingConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(FreeSpeakingInteractorInput interactor, FreeSpeakingRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter = null;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityFreeSpeakingBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda12
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = FreeSpeakingActivity.configureView$lambda$0$0(ActivityFreeSpeakingBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityFreeSpeakingBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingActivity.configureView$lambda$0$1(FreeSpeakingActivity.this, view);
            }
        });
        FreeSpeakingActivity freeSpeakingActivity = this;
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f));
        activityFreeSpeakingBinding.programButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingActivity.configureView$lambda$0$2(FreeSpeakingActivity.this, view);
            }
        });
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f));
        activityFreeSpeakingBinding.topicsButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingActivity.configureView$lambda$0$3(FreeSpeakingActivity.this, view);
            }
        });
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setOffscreenPageLimit(1);
        View childAt = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setPageTransformer(new MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)));
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$configureView$1$5
            private boolean firstTimeLoad = true;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                FreeSpeakingInteractorInput freeSpeakingInteractorInput;
                super.onPageSelected(position);
                freeSpeakingInteractorInput = FreeSpeakingActivity.this.interactor;
                if (freeSpeakingInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    freeSpeakingInteractorInput = null;
                }
                freeSpeakingInteractorInput.setCurrentFreeSpeakingTopic(position);
                if (this.firstTimeLoad) {
                    this.firstTimeLoad = false;
                } else {
                    ViewPager2 freeSpeakingSelectedTopicItemPager = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager;
                    Intrinsics.checkNotNullExpressionValue(freeSpeakingSelectedTopicItemPager, "freeSpeakingSelectedTopicItemPager");
                    ViewExtKt.performHapticFeedback(freeSpeakingSelectedTopicItemPager);
                }
                if (position == 0) {
                    activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setVisibility(4);
                } else {
                    activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setVisibility(0);
                }
                if (position == (activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.getAdapter() != null ? r2.getItemCount() : 0) - 1) {
                    activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setVisibility(4);
                } else {
                    activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setVisibility(0);
                }
            }
        });
        activityFreeSpeakingBinding.freeSpeakingTopicItemPrev.setOnTouchListener(new TouchClickListener(freeSpeakingActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = FreeSpeakingActivity.configureView$lambda$0$4(ActivityFreeSpeakingBinding.this, (MotionEvent) obj);
                return configureView$lambda$0$4;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = FreeSpeakingActivity.configureView$lambda$0$5(ActivityFreeSpeakingBinding.this);
                return configureView$lambda$0$5;
            }
        }));
        activityFreeSpeakingBinding.freeSpeakingTopicItemNext.setOnTouchListener(new TouchClickListener(freeSpeakingActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = FreeSpeakingActivity.configureView$lambda$0$6(ActivityFreeSpeakingBinding.this, (MotionEvent) obj);
                return configureView$lambda$0$6;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = FreeSpeakingActivity.configureView$lambda$0$7(ActivityFreeSpeakingBinding.this);
                return configureView$lambda$0$7;
            }
        }));
        this.freeSpeakingSelectedTopicItemAdapter = new FreeSpeakingSelectedTopicItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = FreeSpeakingActivity.configureView$lambda$0$8(ActivityFreeSpeakingBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$0$8;
            }
        });
        ViewPager2 viewPager2 = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager;
        FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter = this.freeSpeakingSelectedTopicItemAdapter;
        if (freeSpeakingSelectedTopicItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingSelectedTopicItemAdapter");
            freeSpeakingSelectedTopicItemAdapter = null;
        }
        viewPager2.setAdapter(freeSpeakingSelectedTopicItemAdapter);
        activityFreeSpeakingBinding.startTopicItemButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingActivity, 0.0f, 0.0f, 6, null));
        activityFreeSpeakingBinding.startTopicItemButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FreeSpeakingActivity.configureView$lambda$0$9(ActivityFreeSpeakingBinding.this, this, view);
            }
        });
        activityFreeSpeakingBinding.categoriesRecyclerView.setItemAnimator(null);
        activityFreeSpeakingBinding.categoriesRecyclerView.setLayoutManager(new GridLayoutManager((Context) freeSpeakingActivity, 2, 1, false));
        this.freeSpeakingCategoryItemAdapter = new FreeSpeakingCategoryItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$10;
                configureView$lambda$0$10 = FreeSpeakingActivity.configureView$lambda$0$10(ActivityFreeSpeakingBinding.this, this, (FreeSpeakingCategoryItem) obj);
                return configureView$lambda$0$10;
            }
        });
        RecyclerView recyclerView = activityFreeSpeakingBinding.categoriesRecyclerView;
        FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter = this.freeSpeakingCategoryItemAdapter;
        if (freeSpeakingCategoryItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryItemAdapter");
            freeSpeakingCategoryItemAdapter = null;
        }
        recyclerView.setAdapter(freeSpeakingCategoryItemAdapter);
        this.freeSpeakingProgramSectionAdapter = new FreeSpeakingProgramSectionAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$11;
                configureView$lambda$0$11 = FreeSpeakingActivity.configureView$lambda$0$11(ActivityFreeSpeakingBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$0$11;
            }
        }, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$12;
                configureView$lambda$0$12 = FreeSpeakingActivity.configureView$lambda$0$12(ActivityFreeSpeakingBinding.this, this, (FreeSpeakingProgramSection) obj, (FreeSpeakingProgramItem) obj2);
                return configureView$lambda$0$12;
            }
        });
        activityFreeSpeakingBinding.programRecyclerView.setLayoutManager(new LinearLayoutManager(freeSpeakingActivity));
        RecyclerView recyclerView2 = activityFreeSpeakingBinding.programRecyclerView;
        FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter2 = this.freeSpeakingProgramSectionAdapter;
        if (freeSpeakingProgramSectionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingProgramSectionAdapter");
        } else {
            freeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter2;
        }
        recyclerView2.setAdapter(freeSpeakingProgramSectionAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        RecyclerView programRecyclerView = activityFreeSpeakingBinding.programRecyclerView;
        Intrinsics.checkNotNullExpressionValue(programRecyclerView, "programRecyclerView");
        RecyclerView recyclerView = programRecyclerView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(FreeSpeakingActivity freeSpeakingActivity, View view) {
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(FreeSpeakingActivity freeSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.requestFreeSpeakingProgram();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(FreeSpeakingActivity freeSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.requestFreeSpeakingTopics();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(ActivityFreeSpeakingBinding activityFreeSpeakingBinding) {
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setCurrentItem(r1.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(ActivityFreeSpeakingBinding activityFreeSpeakingBinding) {
        ViewPager2 viewPager2 = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, FreeSpeakingActivity freeSpeakingActivity, int i) {
        if (activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.getCurrentItem() == i) {
            ViewPager2 freeSpeakingSelectedTopicItemPager = activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager;
            Intrinsics.checkNotNullExpressionValue(freeSpeakingSelectedTopicItemPager, "freeSpeakingSelectedTopicItemPager");
            ViewExtKt.performHapticFeedback(freeSpeakingSelectedTopicItemPager);
            FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
            if (freeSpeakingInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                freeSpeakingInteractorInput = null;
            }
            freeSpeakingInteractorInput.startSelectedTopicItem();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$9(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, FreeSpeakingActivity freeSpeakingActivity, View view) {
        LinearLayout startTopicItemButton = activityFreeSpeakingBinding.startTopicItemButton;
        Intrinsics.checkNotNullExpressionValue(startTopicItemButton, "startTopicItemButton");
        ViewExtKt.performHapticFeedback(startTopicItemButton);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.startSelectedTopicItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$10(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, FreeSpeakingActivity freeSpeakingActivity, FreeSpeakingCategoryItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView categoriesRecyclerView = activityFreeSpeakingBinding.categoriesRecyclerView;
        Intrinsics.checkNotNullExpressionValue(categoriesRecyclerView, "categoriesRecyclerView");
        ViewExtKt.performHapticFeedback(categoriesRecyclerView);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.requestCategoryTopicItemsList(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$11(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, FreeSpeakingActivity freeSpeakingActivity, int i) {
        RecyclerView programRecyclerView = activityFreeSpeakingBinding.programRecyclerView;
        Intrinsics.checkNotNullExpressionValue(programRecyclerView, "programRecyclerView");
        ViewExtKt.performHapticFeedback(programRecyclerView);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.onSectionSelected(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$12(ActivityFreeSpeakingBinding activityFreeSpeakingBinding, FreeSpeakingActivity freeSpeakingActivity, FreeSpeakingProgramSection section, FreeSpeakingProgramItem item) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView programRecyclerView = activityFreeSpeakingBinding.programRecyclerView;
        Intrinsics.checkNotNullExpressionValue(programRecyclerView, "programRecyclerView");
        ViewExtKt.performHapticFeedback(programRecyclerView);
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = freeSpeakingActivity.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.requestProgramItem(item);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FreeSpeakingInteractorInput freeSpeakingInteractorInput = this.interactor;
        if (freeSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingInteractorInput = null;
        }
        freeSpeakingInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void close() {
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        FrameLayout loader = activityFreeSpeakingBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayCategoryItems(List<FreeSpeakingCategoryItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter = this.freeSpeakingCategoryItemAdapter;
        if (freeSpeakingCategoryItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryItemAdapter");
            freeSpeakingCategoryItemAdapter = null;
        }
        freeSpeakingCategoryItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayCategoryTopicItemsList(FreeSpeakingCategoryItem category) {
        Intrinsics.checkNotNullParameter(category, "category");
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openCategoryTopicItemsList(category);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayMyTopicItemsList() {
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openMyTopicItemsList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayFeedbackModal(int topicId) {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
            if (freeSpeakingRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                freeSpeakingRouterInput = null;
            }
            freeSpeakingRouterInput.openFeedbackModal(topicId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayStartTopicItemButton(int buttonTextKey, boolean available) {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding2 = null;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        activityFreeSpeakingBinding.startTopicItemButtonText.setText(buttonTextKey);
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding3 = this.binding;
        if (activityFreeSpeakingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFreeSpeakingBinding2 = activityFreeSpeakingBinding3;
        }
        ImageView startTopicItemButtonLockIcon = activityFreeSpeakingBinding2.startTopicItemButtonLockIcon;
        Intrinsics.checkNotNullExpressionValue(startTopicItemButtonLockIcon, "startTopicItemButtonLockIcon");
        startTopicItemButtonLockIcon.setVisibility(!available ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openChatPractice(chatId, chatDifficulty);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayPaywall() {
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayWinbackOffer() {
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displaySelectedTopicItems(List<FreeSpeakingSelectedTopicItem> topics, final int currentPosition) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter = this.freeSpeakingSelectedTopicItemAdapter;
        if (freeSpeakingSelectedTopicItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingSelectedTopicItemAdapter");
            freeSpeakingSelectedTopicItemAdapter = null;
        }
        freeSpeakingSelectedTopicItemAdapter.submitList(topics, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingActivity.displaySelectedTopicItems$lambda$0(FreeSpeakingActivity.this, currentPosition);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySelectedTopicItems$lambda$0(final FreeSpeakingActivity freeSpeakingActivity, final int i) {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = freeSpeakingActivity.binding;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingActivity.displaySelectedTopicItems$lambda$0$0(FreeSpeakingActivity.this, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySelectedTopicItems$lambda$0$0(FreeSpeakingActivity freeSpeakingActivity, int i) {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = freeSpeakingActivity.binding;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        activityFreeSpeakingBinding.freeSpeakingSelectedTopicItemPager.setCurrentItem(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayFreeSpeakingProgram() {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        activityFreeSpeakingBinding.mainPager.setCurrentItem(0);
        activityFreeSpeakingBinding.programButton.setTextColor(getColor(R.color.interface_int02));
        FreeSpeakingActivity freeSpeakingActivity = this;
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f));
        activityFreeSpeakingBinding.topicsButton.setTextColor(getColor(R.color.interface_int03));
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f));
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayFreeSpeakingTopics() {
        ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        activityFreeSpeakingBinding.mainPager.setCurrentItem(1);
        activityFreeSpeakingBinding.programButton.setTextColor(getColor(R.color.interface_int03));
        FreeSpeakingActivity freeSpeakingActivity = this;
        activityFreeSpeakingBinding.programButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(freeSpeakingActivity, 16.0f, 1.0f));
        activityFreeSpeakingBinding.topicsButton.setTextColor(getColor(R.color.interface_int02));
        activityFreeSpeakingBinding.topicsButton.setBackground(BackgroundFactory.INSTANCE.listItemSelected(freeSpeakingActivity, 16.0f, 1.0f));
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayProgramSections(final List<FreeSpeakingProgramSection> sections, final ProgramSectionsScrollingParams scrollingParams) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(scrollingParams, "scrollingParams");
        final ActivityFreeSpeakingBinding activityFreeSpeakingBinding = this.binding;
        FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter = null;
        if (activityFreeSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingBinding = null;
        }
        FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter2 = this.freeSpeakingProgramSectionAdapter;
        if (freeSpeakingProgramSectionAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingProgramSectionAdapter");
        } else {
            freeSpeakingProgramSectionAdapter = freeSpeakingProgramSectionAdapter2;
        }
        freeSpeakingProgramSectionAdapter.submitList(sections, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingActivity.displayProgramSections$lambda$0$0(ProgramSectionsScrollingParams.this, sections, activityFreeSpeakingBinding, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayProgramSections$lambda$0$0(final ProgramSectionsScrollingParams programSectionsScrollingParams, List list, final ActivityFreeSpeakingBinding activityFreeSpeakingBinding, final FreeSpeakingActivity freeSpeakingActivity) {
        if (programSectionsScrollingParams.isScrollingNeeded()) {
            int size = list.size();
            int scrollToSectionIndex = programSectionsScrollingParams.getScrollToSectionIndex();
            if (scrollToSectionIndex < 0 || scrollToSectionIndex >= size) {
                return;
            }
            final Function0 function0 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean displayProgramSections$lambda$0$0$0;
                    displayProgramSections$lambda$0$0$0 = FreeSpeakingActivity.displayProgramSections$lambda$0$0$0(ActivityFreeSpeakingBinding.this, programSectionsScrollingParams, freeSpeakingActivity);
                    return Boolean.valueOf(displayProgramSections$lambda$0$0$0);
                }
            };
            activityFreeSpeakingBinding.programRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    Function0.this.invoke();
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean displayProgramSections$lambda$0$0$0(final ActivityFreeSpeakingBinding activityFreeSpeakingBinding, final ProgramSectionsScrollingParams programSectionsScrollingParams, final FreeSpeakingActivity freeSpeakingActivity) {
        return activityFreeSpeakingBinding.programRecyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                FreeSpeakingActivity.displayProgramSections$lambda$0$0$0$0(ActivityFreeSpeakingBinding.this, programSectionsScrollingParams, freeSpeakingActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayProgramSections$lambda$0$0$0$0(final ActivityFreeSpeakingBinding activityFreeSpeakingBinding, final ProgramSectionsScrollingParams programSectionsScrollingParams, final FreeSpeakingActivity freeSpeakingActivity) {
        final int overScrollMode = activityFreeSpeakingBinding.programRecyclerView.getOverScrollMode();
        activityFreeSpeakingBinding.programRecyclerView.setOverScrollMode(2);
        activityFreeSpeakingBinding.programRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$displayProgramSections$1$1$scrollToSection$1$1$listener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView rv, int newState) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                if (newState == 0) {
                    rv.removeOnScrollListener(this);
                    rv.setOverScrollMode(overScrollMode);
                }
            }
        });
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity$displayProgramSections$1$1$scrollToSection$1$1$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int getVerticalSnapPreference() {
                return -1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(FreeSpeakingActivity.this);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 50.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateDyToMakeVisible(View view, int snapPreference) {
                float f;
                Intrinsics.checkNotNullParameter(view, "view");
                if (programSectionsScrollingParams.getScrollToItemIndex() >= 0) {
                    f = (((activityFreeSpeakingBinding.programRecyclerView.getHeight() / 2.0f) - activityFreeSpeakingBinding.programRecyclerView.getPaddingTop()) - activityFreeSpeakingBinding.programRecyclerView.getPaddingBottom()) - ((programSectionsScrollingParams.getScrollToItemIndex() + 1.5f) * UIHelper.dip2px(FreeSpeakingActivity.this, 112.0f));
                } else {
                    f = 0.0f;
                }
                return super.calculateDyToMakeVisible(view, snapPreference) + ((int) f);
            }
        };
        linearSmoothScroller.setTargetPosition(programSectionsScrollingParams.getScrollToSectionIndex());
        RecyclerView.LayoutManager layoutManager = activityFreeSpeakingBinding.programRecyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivityInput
    public void displayLockedContentHint() {
        FreeSpeakingRouterInput freeSpeakingRouterInput = this.router;
        if (freeSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingRouterInput = null;
        }
        freeSpeakingRouterInput.openLockedContentHint();
    }
}
