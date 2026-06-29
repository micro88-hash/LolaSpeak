package com.lolaspeak.lolaspeak.modules.recent.activity;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityRecentBinding;
import com.lolaspeak.lolaspeak.modules.recent.RecentConfigurator;
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter;
import com.lolaspeak.lolaspeak.modules.recent.interactor.RecentInteractorInput;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem;
import com.lolaspeak.lolaspeak.modules.recent.router.RecentRouterInput;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentActivity.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0016\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001cH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/activity/RecentActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/recent/activity/RecentActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/recent/interactor/RecentInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/recent/router/RecentRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityRecentBinding;", "recentItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "hideLoader", "close", "displayRecentItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "displayTip", "tipId", "", "tipsSource", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsSource;", "displayPronunciation", "packId", "displayPaywall", "displayWinbackOffer", "displayEpisodeInfo", "episodeId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentActivity extends LocalizedActivity implements RecentActivityInput {
    private ActivityRecentBinding binding;
    private RecentInteractorInput interactor;
    private RecentItemAdapter recentItemAdapter;
    private RecentRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRecentBinding inflate = ActivityRecentBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        RecentConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(RecentInteractorInput interactor, RecentRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityRecentBinding activityRecentBinding = this.binding;
        RecentItemAdapter recentItemAdapter = null;
        if (activityRecentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecentBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityRecentBinding.recentRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = RecentActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityRecentBinding activityRecentBinding2 = this.binding;
        if (activityRecentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecentBinding2 = null;
        }
        activityRecentBinding2.recentRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recentItemAdapter = new RecentItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = RecentActivity.configureView$lambda$1(RecentActivity.this, (RecentActivityItem) obj);
                return configureView$lambda$1;
            }
        });
        ActivityRecentBinding activityRecentBinding3 = this.binding;
        if (activityRecentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecentBinding3 = null;
        }
        RecyclerView recyclerView = activityRecentBinding3.recentRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        adapterArr[0] = new RecentHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = RecentActivity.configureView$lambda$2(RecentActivity.this);
                return configureView$lambda$2;
            }
        });
        RecentItemAdapter recentItemAdapter2 = this.recentItemAdapter;
        if (recentItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentItemAdapter");
        } else {
            recentItemAdapter = recentItemAdapter2;
        }
        adapterArr[1] = recentItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(RecentActivity recentActivity, RecentActivityItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecentInteractorInput recentInteractorInput = recentActivity.interactor;
        if (recentInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            recentInteractorInput = null;
        }
        recentInteractorInput.requestRecentItem(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(RecentActivity recentActivity) {
        RecentInteractorInput recentInteractorInput = recentActivity.interactor;
        if (recentInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            recentInteractorInput = null;
        }
        recentInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        RecentInteractorInput recentInteractorInput = this.interactor;
        if (recentInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            recentInteractorInput = null;
        }
        recentInteractorInput.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void hideLoader() {
        ActivityRecentBinding activityRecentBinding = this.binding;
        if (activityRecentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRecentBinding = null;
        }
        activityRecentBinding.loader.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void close() {
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayRecentItems(List<RecentActivityItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        RecentItemAdapter recentItemAdapter = this.recentItemAdapter;
        if (recentItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentItemAdapter");
            recentItemAdapter = null;
        }
        recentItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayTip(int tipId, TipsSource tipsSource) {
        Intrinsics.checkNotNullParameter(tipsSource, "tipsSource");
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.openTip(tipId, tipsSource);
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayPronunciation(int packId) {
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.openPronunciation(packId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayPaywall() {
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayWinbackOffer() {
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivityInput
    public void displayEpisodeInfo(int episodeId) {
        RecentRouterInput recentRouterInput = this.router;
        if (recentRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            recentRouterInput = null;
        }
        recentRouterInput.openEpisodeInfo(episodeId);
    }
}
