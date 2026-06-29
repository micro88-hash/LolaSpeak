package com.lolaspeak.lolaspeak.modules.watch.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.databinding.FragmentWatchBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.watch.WatchConfigurator;
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter;
import com.lolaspeak.lolaspeak.modules.watch.interactor.WatchInteractorInput;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.modules.watch.router.WatchRouterInput;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchFragment.kt */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u0016\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0016J$\u0010!\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0#H\u0016J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020)H\u0016J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u0011H\u0016J\b\u00100\u001a\u00020\u0011H\u0016J\b\u00101\u001a\u00020\u0011H\u0016J\u0010\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0011H\u0016J\u0010\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u000208H\u0016J\b\u00109\u001a\u00020\u0011H\u0016J\b\u0010:\u001a\u00020\u0011H\u0016J\u0010\u0010;\u001a\u00020\u00112\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u00020\u0011H\u0016J\b\u0010?\u001a\u00020\u0011H\u0016J\b\u0010@\u001a\u00020\u0011H\u0016J\u0010\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020\u0011H\u0016J(\u0010E\u001a\u00020\u00112\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020 2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020)H\u0016J(\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020N2\u0006\u0010Q\u001a\u00020 H\u0016J\b\u0010R\u001a\u00020\u0011H\u0016J\u0018\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020N2\u0006\u0010U\u001a\u00020NH\u0016J\b\u0010V\u001a\u00020\u0011H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/lolaspeak/lolaspeak/modules/watch/fragment/WatchFragmentInput;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/watch/interactor/WatchInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/watch/router/WatchRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentWatchBinding;", "watchPackItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter;", "watchPackHeaderAdapter", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackHeaderAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "configureView", "configure", "displayLoaderState", "visible", "", "displayWatchList", "watchPackItems", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "recommendedWatchVideos", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "displayWatchVideo", "tipId", "", "displayWatchPack", "watchPackId", "displayYoutubeVideo", "youtubeVideo", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "displayYoutubePack", "displayRecent", "displayInbox", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayLockedGiftContentHint", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "scrollToTop", "displayProfile", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "onResume", "onPause", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "onDestroy", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "updatePaywallBadgeTimer", "hours", "", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchFragment extends Fragment implements WatchFragmentInput, BadgesAwareComponent {
    private FragmentWatchBinding binding;
    private WatchInteractorInput interactor;
    private WatchRouterInput router;
    private WatchPackHeaderAdapter watchPackHeaderAdapter;
    private WatchPackItemAdapter watchPackItemAdapter;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWatchBinding inflate = FragmentWatchBinding.inflate(inflater, container, false);
        this.binding = inflate;
        Intrinsics.checkNotNull(inflate);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        WatchConfigurator.INSTANCE.configure(this);
        configureView();
    }

    private final void configureView() {
        final FragmentWatchBinding fragmentWatchBinding;
        final Context context = getContext();
        if (context == null || (fragmentWatchBinding = this.binding) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(fragmentWatchBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = WatchFragment.configureView$lambda$0$0(context, fragmentWatchBinding, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        WatchPackItemAdapter watchPackItemAdapter = null;
        fragmentWatchBinding.watchRecycleView.setItemAnimator(null);
        fragmentWatchBinding.watchRecycleView.setLayoutManager(new LinearLayoutManager(context));
        this.watchPackItemAdapter = new WatchPackItemAdapter(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = WatchFragment.configureView$lambda$0$1(FragmentWatchBinding.this, this, ((Integer) obj).intValue(), (String) obj2);
                return configureView$lambda$0$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$2;
                configureView$lambda$0$2 = WatchFragment.configureView$lambda$0$2(FragmentWatchBinding.this, this, (WatchPackItemVideo) obj);
                return configureView$lambda$0$2;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$3;
                configureView$lambda$0$3 = WatchFragment.configureView$lambda$0$3(FragmentWatchBinding.this, this);
                return configureView$lambda$0$3;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = WatchFragment.configureView$lambda$0$4(FragmentWatchBinding.this, this, (YoutubeVideo) obj);
                return configureView$lambda$0$4;
            }
        });
        this.watchPackHeaderAdapter = new WatchPackHeaderAdapter(getActivity(), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = WatchFragment.configureView$lambda$0$5(WatchFragment.this, (RecommendedWatchVideo) obj);
                return configureView$lambda$0$5;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = WatchFragment.configureView$lambda$0$6(WatchFragment.this);
                return configureView$lambda$0$6;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = WatchFragment.configureView$lambda$0$7(WatchFragment.this);
                return configureView$lambda$0$7;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = WatchFragment.configureView$lambda$0$8(WatchFragment.this);
                return configureView$lambda$0$8;
            }
        });
        RecyclerView recyclerView = fragmentWatchBinding.watchRecycleView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        adapterArr[0] = this.watchPackHeaderAdapter;
        WatchPackItemAdapter watchPackItemAdapter2 = this.watchPackItemAdapter;
        if (watchPackItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchPackItemAdapter");
        } else {
            watchPackItemAdapter = watchPackItemAdapter2;
        }
        adapterArr[1] = watchPackItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(Context context, FragmentWatchBinding fragmentWatchBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int dip2px = UIHelper.dip2px(context, 60.0f);
        RecyclerView watchRecycleView = fragmentWatchBinding.watchRecycleView;
        Intrinsics.checkNotNullExpressionValue(watchRecycleView, "watchRecycleView");
        RecyclerView recyclerView = watchRecycleView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), insets2.bottom + dip2px);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(FragmentWatchBinding fragmentWatchBinding, WatchFragment watchFragment, int i, String watchPackName) {
        Intrinsics.checkNotNullParameter(watchPackName, "watchPackName");
        RecyclerView watchRecycleView = fragmentWatchBinding.watchRecycleView;
        Intrinsics.checkNotNullExpressionValue(watchRecycleView, "watchRecycleView");
        ViewExtKt.performHapticFeedback(watchRecycleView);
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestWatchPack(i, watchPackName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(FragmentWatchBinding fragmentWatchBinding, WatchFragment watchFragment, WatchPackItemVideo watchPackItemVideo) {
        Intrinsics.checkNotNullParameter(watchPackItemVideo, "watchPackItemVideo");
        RecyclerView watchRecycleView = fragmentWatchBinding.watchRecycleView;
        Intrinsics.checkNotNullExpressionValue(watchRecycleView, "watchRecycleView");
        ViewExtKt.performHapticFeedback(watchRecycleView);
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestWatchVideo(watchPackItemVideo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$3(FragmentWatchBinding fragmentWatchBinding, WatchFragment watchFragment) {
        RecyclerView watchRecycleView = fragmentWatchBinding.watchRecycleView;
        Intrinsics.checkNotNullExpressionValue(watchRecycleView, "watchRecycleView");
        ViewExtKt.performHapticFeedback(watchRecycleView);
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestYoutubePack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(FragmentWatchBinding fragmentWatchBinding, WatchFragment watchFragment, YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        RecyclerView watchRecycleView = fragmentWatchBinding.watchRecycleView;
        Intrinsics.checkNotNullExpressionValue(watchRecycleView, "watchRecycleView");
        ViewExtKt.performHapticFeedback(watchRecycleView);
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestYoutubeVideo(youtubeVideo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(WatchFragment watchFragment, RecommendedWatchVideo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestRecommendedVideo(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(WatchFragment watchFragment) {
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestProfile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(WatchFragment watchFragment) {
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestPaywallFromBadge();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(WatchFragment watchFragment) {
        WatchInteractorInput watchInteractorInput = watchFragment.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.requestGiftPurchaseScreen();
        return Unit.INSTANCE;
    }

    public final void configure(WatchInteractorInput interactor, WatchRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayLoaderState(boolean visible) {
        CircularProgressIndicator circularProgressIndicator;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentWatchBinding fragmentWatchBinding = this.binding;
        if (fragmentWatchBinding != null && (edgeToEdgeConstraintLayout = fragmentWatchBinding.loader) != null) {
            edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
        }
        FragmentWatchBinding fragmentWatchBinding2 = this.binding;
        if (fragmentWatchBinding2 == null || (circularProgressIndicator = fragmentWatchBinding2.loaderProgress) == null) {
            return;
        }
        circularProgressIndicator.setIndeterminate(visible);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayWatchList(List<WatchPackItem> watchPackItems, List<RecommendedWatchVideo> recommendedWatchVideos) {
        Intrinsics.checkNotNullParameter(watchPackItems, "watchPackItems");
        Intrinsics.checkNotNullParameter(recommendedWatchVideos, "recommendedWatchVideos");
        WatchPackItemAdapter watchPackItemAdapter = this.watchPackItemAdapter;
        if (watchPackItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watchPackItemAdapter");
            watchPackItemAdapter = null;
        }
        watchPackItemAdapter.submitList(watchPackItems);
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.setRecommendedVideos(recommendedWatchVideos);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayWatchVideo(int tipId) {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openWatchVideo(tipId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayWatchPack(int watchPackId) {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openWatchPack(watchPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openYoutubeVideo(youtubeVideo);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayYoutubePack() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openYoutubePack();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayRecent() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openRecent();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayInbox() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openInbox();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openAchievement(achievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayLockedGiftContentHint() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openLockedGiftContentHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void scrollToTop() {
        RecyclerView recyclerView;
        FragmentWatchBinding fragmentWatchBinding = this.binding;
        if (fragmentWatchBinding == null || (recyclerView = fragmentWatchBinding.watchRecycleView) == null) {
            return;
        }
        recyclerView.smoothScrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayProfile() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openLeaderboardResult(data);
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayGiftPurchaseScreen() {
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openGiftPurchaseScreen();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.onResume();
        }
        WatchInteractorInput watchInteractorInput = this.interactor;
        if (watchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            watchInteractorInput = null;
        }
        watchInteractorInput.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.onPause();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
    public void displayPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WatchRouterInput watchRouterInput = this.router;
        if (watchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            watchRouterInput = null;
        }
        watchRouterInput.openPaywall(source);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.releasePlayer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.updatePaywallBadgeTimer(hours, minutes, seconds, warning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.hidePaywallBadge();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.showGiftBadge(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        WatchPackHeaderAdapter watchPackHeaderAdapter = this.watchPackHeaderAdapter;
        if (watchPackHeaderAdapter != null) {
            watchPackHeaderAdapter.hideGiftBadge();
        }
    }
}
