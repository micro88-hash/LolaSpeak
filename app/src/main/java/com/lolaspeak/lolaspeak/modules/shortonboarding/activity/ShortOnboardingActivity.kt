package com.lolaspeak.lolaspeak.modules.shortonboarding.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.OnBackPressedCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityShortOnboardingBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.shortonboarding.ShortOnboardingConfigurator;
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter;
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractorInput;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem;
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortOnboardingActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/activity/ShortOnboardingActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/activity/ShortOnboardingActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/interactor/ShortOnboardingInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/router/ShortOnboardingRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityShortOnboardingBinding;", "shortOnboardingPageAdapter", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "displayPages", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "displayPage", "index", "", "displayWhatYouGetPaging", "displayFreeTrialEnabled", "displayPaywall", "displayLanguagesActivity", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingActivity extends LocalizedActivity implements ShortOnboardingActivityInput {
    public static final String FREE_TRIAL_AVAILABLE_EXTRA = "FREE_TRIAL_AVAILABLE_EXTRA";
    public static final String FREE_TRIAL_DAYS_EXTRA = "FREE_TRIAL_DAYS_EXTRA";
    public static final String IS_SUBSCRIBED_EXTRA = "IS_SUBSCRIBED_EXTRA";
    private ActivityShortOnboardingBinding binding;
    private ShortOnboardingInteractorInput interactor;
    private ShortOnboardingRouterInput router;
    private final ShortOnboardingPageAdapter shortOnboardingPageAdapter = new ShortOnboardingPageAdapter();

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityShortOnboardingBinding inflate = ActivityShortOnboardingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ShortOnboardingInteractorInput shortOnboardingInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ShortOnboardingConfigurator.INSTANCE.configure(this);
        configureView();
        ShortOnboardingInteractorInput shortOnboardingInteractorInput2 = this.interactor;
        if (shortOnboardingInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            shortOnboardingInteractorInput = shortOnboardingInteractorInput2;
        }
        shortOnboardingInteractorInput.initialize();
    }

    public final void configure(ShortOnboardingInteractorInput interactor, ShortOnboardingRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityShortOnboardingBinding activityShortOnboardingBinding = this.binding;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        ShortOnboardingActivity shortOnboardingActivity = this;
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null);
        activityShortOnboardingBinding.progressBar.setNormalBackground(segmentedProgressNormal$default);
        activityShortOnboardingBinding.progressBar.setCurrentBackground(segmentedProgressCurrent$default);
        activityShortOnboardingBinding.progressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityShortOnboardingBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, shortOnboardingActivity, 0.0f, 0.0f, 6, null));
        activityShortOnboardingBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortOnboardingActivity.configureView$lambda$0$0(ShortOnboardingActivity.this, view);
            }
        });
        activityShortOnboardingBinding.contentPager.setOffscreenPageLimit(1);
        activityShortOnboardingBinding.contentPager.setUserInputEnabled(false);
        activityShortOnboardingBinding.contentPager.setAdapter(this.shortOnboardingPageAdapter);
        activityShortOnboardingBinding.contentPager.registerOnPageChangeCallback(new ShortOnboardingActivity$configureView$1$2(this));
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ShortOnboardingActivity shortOnboardingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ShortOnboardingInteractorInput shortOnboardingInteractorInput = shortOnboardingActivity.interactor;
        if (shortOnboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            shortOnboardingInteractorInput = null;
        }
        shortOnboardingInteractorInput.requestNextPage();
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity$setupBackPressedHandler$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                ShortOnboardingInteractorInput shortOnboardingInteractorInput;
                shortOnboardingInteractorInput = ShortOnboardingActivity.this.interactor;
                if (shortOnboardingInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    shortOnboardingInteractorInput = null;
                }
                shortOnboardingInteractorInput.requestPrevPage();
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayPages(List<ShortOnboardingPageItem> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.shortOnboardingPageAdapter.submitList(pages);
        ActivityShortOnboardingBinding activityShortOnboardingBinding = this.binding;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        activityShortOnboardingBinding.progressBar.initialize(pages.size(), 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayPage(int index) {
        ActivityShortOnboardingBinding activityShortOnboardingBinding = this.binding;
        ActivityShortOnboardingBinding activityShortOnboardingBinding2 = null;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        activityShortOnboardingBinding.contentPager.setCurrentItem(index);
        ActivityShortOnboardingBinding activityShortOnboardingBinding3 = this.binding;
        if (activityShortOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityShortOnboardingBinding2 = activityShortOnboardingBinding3;
        }
        activityShortOnboardingBinding2.progressBar.setProgress(index + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayWhatYouGetPaging(int index) {
        ActivityShortOnboardingBinding activityShortOnboardingBinding = this.binding;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        ViewPager2 contentPager = activityShortOnboardingBinding.contentPager;
        Intrinsics.checkNotNullExpressionValue(contentPager, "contentPager");
        RecyclerView.ViewHolder viewHolderAt = ViewPager2ExtKt.getViewHolderAt(contentPager, index);
        ShortOnboardingPageAdapter.WhatYouGetViewHolder whatYouGetViewHolder = viewHolderAt instanceof ShortOnboardingPageAdapter.WhatYouGetViewHolder ? (ShortOnboardingPageAdapter.WhatYouGetViewHolder) viewHolderAt : null;
        if (whatYouGetViewHolder != null) {
            whatYouGetViewHolder.startPaging();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayFreeTrialEnabled(int index) {
        ActivityShortOnboardingBinding activityShortOnboardingBinding = this.binding;
        if (activityShortOnboardingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding = null;
        }
        SegmentedProgressBar progressBar = activityShortOnboardingBinding.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(8);
        ActivityShortOnboardingBinding activityShortOnboardingBinding2 = this.binding;
        if (activityShortOnboardingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding2 = null;
        }
        Button nextButton = activityShortOnboardingBinding2.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(8);
        ActivityShortOnboardingBinding activityShortOnboardingBinding3 = this.binding;
        if (activityShortOnboardingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShortOnboardingBinding3 = null;
        }
        ViewPager2 contentPager = activityShortOnboardingBinding3.contentPager;
        Intrinsics.checkNotNullExpressionValue(contentPager, "contentPager");
        RecyclerView.ViewHolder viewHolderAt = ViewPager2ExtKt.getViewHolderAt(contentPager, index);
        ShortOnboardingPageAdapter.FreeTrialItemViewHolder freeTrialItemViewHolder = viewHolderAt instanceof ShortOnboardingPageAdapter.FreeTrialItemViewHolder ? (ShortOnboardingPageAdapter.FreeTrialItemViewHolder) viewHolderAt : null;
        if (freeTrialItemViewHolder != null) {
            freeTrialItemViewHolder.playAnimation(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit displayFreeTrialEnabled$lambda$0;
                    displayFreeTrialEnabled$lambda$0 = ShortOnboardingActivity.displayFreeTrialEnabled$lambda$0(ShortOnboardingActivity.this);
                    return displayFreeTrialEnabled$lambda$0;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayFreeTrialEnabled$lambda$0(ShortOnboardingActivity shortOnboardingActivity) {
        ShortOnboardingInteractorInput shortOnboardingInteractorInput = shortOnboardingActivity.interactor;
        if (shortOnboardingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            shortOnboardingInteractorInput = null;
        }
        shortOnboardingInteractorInput.requestNextPage();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayPaywall() {
        ShortOnboardingRouterInput shortOnboardingRouterInput = this.router;
        if (shortOnboardingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            shortOnboardingRouterInput = null;
        }
        shortOnboardingRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput
    public void displayLanguagesActivity() {
        ShortOnboardingRouterInput shortOnboardingRouterInput = this.router;
        if (shortOnboardingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            shortOnboardingRouterInput = null;
        }
        shortOnboardingRouterInput.openLanguagesActivity();
    }
}
