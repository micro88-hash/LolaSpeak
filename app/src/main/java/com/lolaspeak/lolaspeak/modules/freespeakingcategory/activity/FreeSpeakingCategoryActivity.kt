package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingCategoryBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.FreeSpeakingCategoryConfigurator;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractorInput;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryActivity.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J \u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J&\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0016\u0010)\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/interactor/FreeSpeakingCategoryInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/router/FreeSpeakingCategoryRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFreeSpeakingCategoryBinding;", "freeSpeakingCategoryHeaderAdapter", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryHeaderAdapter;", "freeSpeakingCategoryTopicItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryTopicItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayLoaderState", "visible", "", "displayTopic", "topicId", "", "difficulty", "", "isUserGenerated", "displayFeedbackModal", "displayPaywall", "displayWinbackOffer", "displayCategoryList", "categoryImage", "categoryName", "items", "", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "displayMyTopicsList", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryActivity extends LocalizedActivity implements FreeSpeakingCategoryActivityInput {
    public static final String CATEGORY_ID_EXTRA = "CATEGORY_ID_EXTRA";
    public static final String CATEGORY_IMAGE_EXTRA = "CATEGORY_IMAGE_EXTRA";
    public static final String CATEGORY_NAME_EXTRA = "CATEGORY_NAME_EXTRA";
    public static final String IS_MY_TOPICS_EXTRA = "IS_MY_TOPICS_EXTRA";
    private ActivityFreeSpeakingCategoryBinding binding;
    private FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter;
    private FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter;
    private FreeSpeakingCategoryInteractorInput interactor;
    private FreeSpeakingCategoryRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFreeSpeakingCategoryBinding inflate = ActivityFreeSpeakingCategoryBinding.inflate(getLayoutInflater());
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
        FreeSpeakingCategoryConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(FreeSpeakingCategoryInteractorInput interactor, FreeSpeakingCategoryRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityFreeSpeakingCategoryBinding activityFreeSpeakingCategoryBinding = this.binding;
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter = null;
        if (activityFreeSpeakingCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingCategoryBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityFreeSpeakingCategoryBinding.topicsRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = FreeSpeakingCategoryActivity.configureView$lambda$0$0(view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityFreeSpeakingCategoryBinding.topicsRecyclerView.setItemAnimator(null);
        activityFreeSpeakingCategoryBinding.topicsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.freeSpeakingCategoryTopicItemAdapter = new FreeSpeakingCategoryTopicItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = FreeSpeakingCategoryActivity.configureView$lambda$0$1(ActivityFreeSpeakingCategoryBinding.this, this, (FreeSpeakingCategoryTopicItem) obj);
                return configureView$lambda$0$1;
            }
        });
        this.freeSpeakingCategoryHeaderAdapter = new FreeSpeakingCategoryHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$2;
                configureView$lambda$0$2 = FreeSpeakingCategoryActivity.configureView$lambda$0$2(FreeSpeakingCategoryActivity.this);
                return configureView$lambda$0$2;
            }
        });
        RecyclerView recyclerView = activityFreeSpeakingCategoryBinding.topicsRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter = this.freeSpeakingCategoryHeaderAdapter;
        if (freeSpeakingCategoryHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter");
            freeSpeakingCategoryHeaderAdapter = null;
        }
        adapterArr[0] = freeSpeakingCategoryHeaderAdapter;
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter2 = this.freeSpeakingCategoryTopicItemAdapter;
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter");
        } else {
            freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2;
        }
        adapterArr[1] = freeSpeakingCategoryTopicItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(ActivityFreeSpeakingCategoryBinding activityFreeSpeakingCategoryBinding, FreeSpeakingCategoryActivity freeSpeakingCategoryActivity, FreeSpeakingCategoryTopicItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView topicsRecyclerView = activityFreeSpeakingCategoryBinding.topicsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(topicsRecyclerView, "topicsRecyclerView");
        ViewExtKt.performHapticFeedback(topicsRecyclerView);
        FreeSpeakingCategoryInteractorInput freeSpeakingCategoryInteractorInput = freeSpeakingCategoryActivity.interactor;
        if (freeSpeakingCategoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingCategoryInteractorInput = null;
        }
        freeSpeakingCategoryInteractorInput.requestTopic(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(FreeSpeakingCategoryActivity freeSpeakingCategoryActivity) {
        FreeSpeakingCategoryInteractorInput freeSpeakingCategoryInteractorInput = freeSpeakingCategoryActivity.interactor;
        if (freeSpeakingCategoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingCategoryInteractorInput = null;
        }
        freeSpeakingCategoryInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FreeSpeakingCategoryInteractorInput freeSpeakingCategoryInteractorInput = this.interactor;
        if (freeSpeakingCategoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            freeSpeakingCategoryInteractorInput = null;
        }
        freeSpeakingCategoryInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void close() {
        FreeSpeakingCategoryRouterInput freeSpeakingCategoryRouterInput = this.router;
        if (freeSpeakingCategoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingCategoryRouterInput = null;
        }
        freeSpeakingCategoryRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityFreeSpeakingCategoryBinding activityFreeSpeakingCategoryBinding = this.binding;
        if (activityFreeSpeakingCategoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFreeSpeakingCategoryBinding = null;
        }
        activityFreeSpeakingCategoryBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayTopic(int topicId, String difficulty, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        FreeSpeakingCategoryRouterInput freeSpeakingCategoryRouterInput = this.router;
        if (freeSpeakingCategoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingCategoryRouterInput = null;
        }
        freeSpeakingCategoryRouterInput.openTopic(topicId, difficulty, isUserGenerated);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayFeedbackModal(int topicId) {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            FreeSpeakingCategoryRouterInput freeSpeakingCategoryRouterInput = this.router;
            if (freeSpeakingCategoryRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                freeSpeakingCategoryRouterInput = null;
            }
            freeSpeakingCategoryRouterInput.openFeedbackModal(topicId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayPaywall() {
        FreeSpeakingCategoryRouterInput freeSpeakingCategoryRouterInput = this.router;
        if (freeSpeakingCategoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingCategoryRouterInput = null;
        }
        freeSpeakingCategoryRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayWinbackOffer() {
        FreeSpeakingCategoryRouterInput freeSpeakingCategoryRouterInput = this.router;
        if (freeSpeakingCategoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            freeSpeakingCategoryRouterInput = null;
        }
        freeSpeakingCategoryRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayCategoryList(String categoryImage, String categoryName, List<FreeSpeakingCategoryTopicItem> items) {
        Intrinsics.checkNotNullParameter(categoryImage, "categoryImage");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter = this.freeSpeakingCategoryHeaderAdapter;
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter = null;
        if (freeSpeakingCategoryHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter");
            freeSpeakingCategoryHeaderAdapter = null;
        }
        freeSpeakingCategoryHeaderAdapter.setData(categoryImage, categoryName);
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter2 = this.freeSpeakingCategoryTopicItemAdapter;
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter");
        } else {
            freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2;
        }
        freeSpeakingCategoryTopicItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivityInput
    public void displayMyTopicsList(List<FreeSpeakingCategoryTopicItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FreeSpeakingCategoryHeaderAdapter freeSpeakingCategoryHeaderAdapter = this.freeSpeakingCategoryHeaderAdapter;
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter = null;
        if (freeSpeakingCategoryHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryHeaderAdapter");
            freeSpeakingCategoryHeaderAdapter = null;
        }
        freeSpeakingCategoryHeaderAdapter.setIsMyItems();
        FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter2 = this.freeSpeakingCategoryTopicItemAdapter;
        if (freeSpeakingCategoryTopicItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("freeSpeakingCategoryTopicItemAdapter");
        } else {
            freeSpeakingCategoryTopicItemAdapter = freeSpeakingCategoryTopicItemAdapter2;
        }
        freeSpeakingCategoryTopicItemAdapter.submitList(items);
    }
}
