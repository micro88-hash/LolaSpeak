package com.lolaspeak.lolaspeak.modules.watchlist.activity;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityWatchListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.modules.watchlist.WatchListConfigurator;
import com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter;
import com.lolaspeak.lolaspeak.modules.watchlist.interactor.WatchListInteractorInput;
import com.lolaspeak.lolaspeak.modules.watchlist.router.WatchListRouterInput;
import com.r0adkll.slidr.Slidr;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchListActivity.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/activity/WatchListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/watchlist/activity/WatchListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/watchlist/interactor/WatchListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/watchlist/router/WatchListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWatchListBinding;", "watchListHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter;", "watchListVideoAdapter", "Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayPaywall", "displayWinbackOffer", "displayLoaderState", "visible", "", "displayLockedGiftContentHint", "displayVideoList", "watchPackItem", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "displayTipsActivity", "tipId", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListActivity extends LocalizedActivity implements WatchListActivityInput {
    public static final String WATCH_PACK_ID = "WATCH_PACK_ID";
    private ActivityWatchListBinding binding;
    private WatchListInteractorInput interactor;
    private WatchListRouterInput router;
    private GenericListHeaderAdapter watchListHeaderAdapter;
    private WatchListVideoAdapter watchListVideoAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWatchListBinding inflate = ActivityWatchListBinding.inflate(getLayoutInflater());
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
        WatchListConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(WatchListInteractorInput interactor, WatchListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityWatchListBinding activityWatchListBinding = this.binding;
        WatchListVideoAdapter watchListVideoAdapter = null;
        if (activityWatchListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityWatchListBinding.videoRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = WatchListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityWatchListBinding activityWatchListBinding2 = this.binding;
        if (activityWatchListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding2 = null;
        }
        activityWatchListBinding2.videoRecyclerView.setItemAnimator(null);
        this.watchListVideoAdapter = new WatchListVideoAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = WatchListActivity.configureView$lambda$1(WatchListActivity.this, (WatchPackItemVideo) obj);
                return configureView$lambda$1;
            }
        });
        this.watchListHeaderAdapter = new GenericListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = WatchListActivity.configureView$lambda$2(WatchListActivity.this);
                return configureView$lambda$2;
            }
        });
        ActivityWatchListBinding activityWatchListBinding3 = this.binding;
        if (activityWatchListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding3 = null;
        }
        RecyclerView recyclerView = activityWatchListBinding3.videoRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        GenericListHeaderAdapter genericListHeaderAdapter = this.watchListHeaderAdapter;
        if (genericListHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchListHeaderAdapter");
            genericListHeaderAdapter = null;
        }
        adapterArr[0] = genericListHeaderAdapter;
        WatchListVideoAdapter watchListVideoAdapter2 = this.watchListVideoAdapter;
        if (watchListVideoAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchListVideoAdapter");
        } else {
            watchListVideoAdapter = watchListVideoAdapter2;
        }
        adapterArr[1] = watchListVideoAdapter;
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
    public static final Unit configureView$lambda$1(WatchListActivity watchListActivity, WatchPackItemVideo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityWatchListBinding activityWatchListBinding = watchListActivity.binding;
        WatchListInteractorInput watchListInteractorInput = null;
        if (activityWatchListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding = null;
        }
        RecyclerView videoRecyclerView = activityWatchListBinding.videoRecyclerView;
        Intrinsics.checkNotNullExpressionValue(videoRecyclerView, "videoRecyclerView");
        ViewExtKt.performHapticFeedback(videoRecyclerView);
        WatchListInteractorInput watchListInteractorInput2 = watchListActivity.interactor;
        if (watchListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            watchListInteractorInput = watchListInteractorInput2;
        }
        watchListInteractorInput.requestTipsActivity(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(WatchListActivity watchListActivity) {
        WatchListInteractorInput watchListInteractorInput = watchListActivity.interactor;
        if (watchListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchListInteractorInput = null;
        }
        watchListInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        WatchListInteractorInput watchListInteractorInput = this.interactor;
        if (watchListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchListInteractorInput = null;
        }
        watchListInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void close() {
        WatchListRouterInput watchListRouterInput = this.router;
        if (watchListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchListRouterInput = null;
        }
        watchListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayPaywall() {
        WatchListRouterInput watchListRouterInput = this.router;
        if (watchListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchListRouterInput = null;
        }
        watchListRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayWinbackOffer() {
        WatchListRouterInput watchListRouterInput = this.router;
        if (watchListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchListRouterInput = null;
        }
        watchListRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityWatchListBinding activityWatchListBinding = this.binding;
        if (activityWatchListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding = null;
        }
        FrameLayout loader = activityWatchListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayLockedGiftContentHint() {
        WatchListRouterInput watchListRouterInput = this.router;
        if (watchListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchListRouterInput = null;
        }
        watchListRouterInput.openLockedGiftContentHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayVideoList(WatchPackItem watchPackItem) {
        String name;
        Intrinsics.checkNotNullParameter(watchPackItem, "watchPackItem");
        GenericListHeaderAdapter genericListHeaderAdapter = this.watchListHeaderAdapter;
        WatchListVideoAdapter watchListVideoAdapter = null;
        if (genericListHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchListHeaderAdapter");
            genericListHeaderAdapter = null;
        }
        if (watchPackItem.getType() == WatchPackItemType.GIFTS) {
            name = getResources().getString(R.string.screen_watch_pack_prizes);
        } else {
            name = watchPackItem.getName();
        }
        Intrinsics.checkNotNull(name);
        genericListHeaderAdapter.setTitleText(name);
        ActivityWatchListBinding activityWatchListBinding = this.binding;
        if (activityWatchListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchListBinding = null;
        }
        if (activityWatchListBinding.videoRecyclerView.getLayoutManager() == null) {
            if (watchPackItem.getCoverShape() == WatchPackItemCoverShape.ROUND) {
                ActivityWatchListBinding activityWatchListBinding2 = this.binding;
                if (activityWatchListBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchListBinding2 = null;
                }
                activityWatchListBinding2.videoRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            } else {
                GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, 3, 1, false);
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity$displayVideoList$1
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public int getSpanSize(int position) {
                        return position == 0 ? 3 : 1;
                    }
                });
                ActivityWatchListBinding activityWatchListBinding3 = this.binding;
                if (activityWatchListBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchListBinding3 = null;
                }
                activityWatchListBinding3.videoRecyclerView.setLayoutManager(gridLayoutManager);
            }
        }
        WatchListVideoAdapter watchListVideoAdapter2 = this.watchListVideoAdapter;
        if (watchListVideoAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchListVideoAdapter");
        } else {
            watchListVideoAdapter = watchListVideoAdapter2;
        }
        watchListVideoAdapter.submitList(watchPackItem.getVideos());
    }

    @Override // com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivityInput
    public void displayTipsActivity(int tipId) {
        WatchListRouterInput watchListRouterInput = this.router;
        if (watchListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchListRouterInput = null;
        }
        watchListRouterInput.openTipsActivity(tipId);
    }
}
