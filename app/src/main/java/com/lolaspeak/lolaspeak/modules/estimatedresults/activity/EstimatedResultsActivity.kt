package com.lolaspeak.lolaspeak.modules.estimatedresults.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityEstimatedResultsBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.estimatedresults.EstimatedResultsConfigurator;
import com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter;
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractorInput;
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem;
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultsActivity.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0016\u0010\u0017\u001a\b\u0018\u00010\u0018R\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\u0016\u0010\u001d\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000eH\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/interactor/EstimatedResultsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/router/EstimatedResultsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityEstimatedResultsBinding;", "viewAdapter", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter;", "pulseAnimationSources", "", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "getViewHolder", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter$EstimatedResultItemViewHolder;", "position", "", "displayPaywall", "closeActivity", "displayEstimatedResults", "items", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/model/EstimatedResultItem;", "displayNext", "displayPrevious", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultsActivity extends LocalizedActivity implements EstimatedResultsActivityInput {
    public static final String AGE_EXTRA = "AGE_EXTRA";
    public static final String ENGAGEMENT_RATE_EXTRA = "ENGAGEMENT_RATE_EXTRA";
    public static final String HOW_EXTRA = "HOW_EXTRA";
    public static final String PRACTICE_GOAL_EXTRA = "PRACTICE_GOAL_EXTRA";
    public static final String USER_LEVEL_EXTRA = "USER_LEVEL_EXTRA";
    private ActivityEstimatedResultsBinding binding;
    private EstimatedResultsInteractorInput interactor;
    private EstimatedResultsRouterInput router;
    private final EstimatedResultItemAdapter viewAdapter = new EstimatedResultItemAdapter();
    private final List<String> pulseAnimationSources = CollectionsKt.listOf((Object[]) new String[]{"PulseBlue.json", "PulseGreen.json", "PulsePink.json", "PulseYellow.json"});

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEstimatedResultsBinding inflate = ActivityEstimatedResultsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        EstimatedResultsInteractorInput estimatedResultsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        EstimatedResultsConfigurator.INSTANCE.configure(this);
        configureView();
        EstimatedResultsInteractorInput estimatedResultsInteractorInput2 = this.interactor;
        if (estimatedResultsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            estimatedResultsInteractorInput = estimatedResultsInteractorInput2;
        }
        estimatedResultsInteractorInput.initialize();
    }

    public final void configure(EstimatedResultsInteractorInput interactor, EstimatedResultsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        activityEstimatedResultsBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        activityEstimatedResultsBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EstimatedResultsActivity.configureView$lambda$0$0(EstimatedResultsActivity.this, view);
            }
        });
        activityEstimatedResultsBinding.prevButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EstimatedResultsActivity.configureView$lambda$0$1(EstimatedResultsActivity.this, view);
            }
        });
        View childAt = activityEstimatedResultsBinding.resultsPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        activityEstimatedResultsBinding.resultsPager.setPageTransformer(new MarginPageTransformer((int) (12 * Resources.getSystem().getDisplayMetrics().density)));
        activityEstimatedResultsBinding.resultsPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity$configureView$1$3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                List list;
                EstimatedResultItemAdapter.EstimatedResultItemViewHolder viewHolder;
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                ActivityEstimatedResultsBinding.this.waveAnimation.setProgress((position + positionOffset) / 3.0f);
                if (positionOffset == 0.0f) {
                    LottieAnimationView lottieAnimationView = ActivityEstimatedResultsBinding.this.pulseAnimation;
                    list = this.pulseAnimationSources;
                    lottieAnimationView.setAnimation((String) list.get(position));
                    ActivityEstimatedResultsBinding.this.pulseAnimation.playAnimation();
                    ActivityEstimatedResultsBinding.this.pulseAnimation.setVisibility(0);
                    viewHolder = this.getViewHolder(position);
                    if (viewHolder != null) {
                        viewHolder.playAnimation();
                        return;
                    }
                    return;
                }
                ActivityEstimatedResultsBinding.this.pulseAnimation.pauseAnimation();
                ActivityEstimatedResultsBinding.this.pulseAnimation.setProgress(0.0f);
                ActivityEstimatedResultsBinding.this.pulseAnimation.setVisibility(8);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                EstimatedResultsInteractorInput estimatedResultsInteractorInput;
                super.onPageSelected(position);
                ViewPager2 resultsPager = ActivityEstimatedResultsBinding.this.resultsPager;
                Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager");
                ViewExtKt.performHapticFeedback(resultsPager);
                ActivityEstimatedResultsBinding.this.prevButton.setVisibility(position == 0 ? 8 : 0);
                estimatedResultsInteractorInput = this.interactor;
                if (estimatedResultsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    estimatedResultsInteractorInput = null;
                }
                estimatedResultsInteractorInput.onPageSelected(position);
            }
        });
        activityEstimatedResultsBinding.resultsPager.setAdapter(this.viewAdapter);
        new TabLayoutMediator(activityEstimatedResultsBinding.tabLayout, activityEstimatedResultsBinding.resultsPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity$$ExternalSyntheticLambda2
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                EstimatedResultsActivity.configureView$lambda$0$2(EstimatedResultsActivity.this, tab, i);
            }
        }).attach();
        activityEstimatedResultsBinding.pulseAnimation.setAnimation(this.pulseAnimationSources.get(0));
        activityEstimatedResultsBinding.pulseAnimation.setRepeatMode(1);
        activityEstimatedResultsBinding.pulseAnimation.setRepeatCount(-1);
        activityEstimatedResultsBinding.waveAnimation.setAnimation("FirstLaunchWave.json");
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(EstimatedResultsActivity estimatedResultsActivity, View view) {
        EstimatedResultsInteractorInput estimatedResultsInteractorInput = estimatedResultsActivity.interactor;
        if (estimatedResultsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            estimatedResultsInteractorInput = null;
        }
        estimatedResultsInteractorInput.requestNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(EstimatedResultsActivity estimatedResultsActivity, View view) {
        EstimatedResultsInteractorInput estimatedResultsInteractorInput = estimatedResultsActivity.interactor;
        if (estimatedResultsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            estimatedResultsInteractorInput = null;
        }
        estimatedResultsInteractorInput.requestPrevious();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(EstimatedResultsActivity estimatedResultsActivity, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        EstimatedResultsActivity estimatedResultsActivity2 = estimatedResultsActivity;
        int dip2px = UIHelper.dip2px(estimatedResultsActivity2, 8.0f);
        ImageView imageView = new ImageView(estimatedResultsActivity2);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
        imageView.setImageResource(R.drawable.tab_selector);
        tab.setCustomView(imageView);
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity$setupBackPressedHandler$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                EstimatedResultsInteractorInput estimatedResultsInteractorInput;
                estimatedResultsInteractorInput = EstimatedResultsActivity.this.interactor;
                if (estimatedResultsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    estimatedResultsInteractorInput = null;
                }
                estimatedResultsInteractorInput.requestPrevious();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EstimatedResultItemAdapter.EstimatedResultItemViewHolder getViewHolder(int position) {
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        ViewPager2 resultsPager = activityEstimatedResultsBinding.resultsPager;
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager");
        View view = ViewGroupKt.get(resultsPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof EstimatedResultItemAdapter.EstimatedResultItemViewHolder) {
            return (EstimatedResultItemAdapter.EstimatedResultItemViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
    public void displayPaywall() {
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        EstimatedResultsRouterInput estimatedResultsRouterInput = null;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        ViewPager2 resultsPager = activityEstimatedResultsBinding.resultsPager;
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager");
        ViewExtKt.performHapticFeedback(resultsPager);
        EstimatedResultsRouterInput estimatedResultsRouterInput2 = this.router;
        if (estimatedResultsRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            estimatedResultsRouterInput = estimatedResultsRouterInput2;
        }
        estimatedResultsRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
    public void closeActivity() {
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        EstimatedResultsRouterInput estimatedResultsRouterInput = null;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        ViewPager2 resultsPager = activityEstimatedResultsBinding.resultsPager;
        Intrinsics.checkNotNullExpressionValue(resultsPager, "resultsPager");
        ViewExtKt.performHapticFeedback(resultsPager);
        EstimatedResultsRouterInput estimatedResultsRouterInput2 = this.router;
        if (estimatedResultsRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            estimatedResultsRouterInput = estimatedResultsRouterInput2;
        }
        estimatedResultsRouterInput.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
    public void displayEstimatedResults(List<EstimatedResultItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        activityEstimatedResultsBinding.resultsPager.setOffscreenPageLimit(items.size() - 1);
        this.viewAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
    public void displayNext() {
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        ViewPager2 viewPager2 = activityEstimatedResultsBinding.resultsPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
    public void displayPrevious() {
        ActivityEstimatedResultsBinding activityEstimatedResultsBinding = this.binding;
        if (activityEstimatedResultsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEstimatedResultsBinding = null;
        }
        activityEstimatedResultsBinding.resultsPager.setCurrentItem(r1.getCurrentItem() - 1);
    }
}
