package com.lolaspeak.lolaspeak.modules.watch.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.asksira.loopingviewpager.LoopingViewPager;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;
import com.lolaspeak.lolaspeak.databinding.RecommendedWatchVideoItemBinding;
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerHeaderBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter;
import com.lolaspeak.lolaspeak.networking.model.watchpacks.RecommendedWatchVideo;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;

/* compiled from: WatchPackHeaderAdapter.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001:BO\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0016\u001a\u00020\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0018J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u001dH\u0016J\u0006\u0010\"\u001a\u00020\tJ\u0006\u0010#\u001a\u00020\tJ\b\u0010$\u001a\u00020\tH\u0002J\b\u0010%\u001a\u00020\tH\u0002J\u0006\u0010&\u001a\u00020\tJ(\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001dH\u0016J(\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00104\u001a\u00020+H\u0016J\b\u00105\u001a\u00020\tH\u0016J\u0018\u00106\u001a\u00020\t2\u0006\u00107\u001a\u0002012\u0006\u00108\u001a\u000201H\u0016J\b\u00109\u001a\u00020\tH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "context", "Landroid/content/Context;", "onStartClicked", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/networking/model/watchpacks/RecommendedWatchVideo;", "", "onProfileClicked", "Lkotlin/Function0;", "onPaywallBadgeClicked", "onGiftBadgeClicked", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "headerBinding", "Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerHeaderBinding;", "recommendedVideosAdapter", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/RecommendedVideosAdapter;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "setRecommendedVideos", "recommendedVideos", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "onPause", "onResume", "stopVideo", "resumeCurrentVideo", "releasePlayer", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "", "expirationMillis", "", "discount", "updatePaywallBadgeTimer", "hours", "", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "WatchHeaderViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchPackHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements BadgesAwareComponent {
    private final Context context;
    private WatchRecyclerHeaderBinding headerBinding;
    private final Function0<Unit> onGiftBadgeClicked;
    private final Function0<Unit> onPaywallBadgeClicked;
    private final Function0<Unit> onProfileClicked;
    private final Function1<RecommendedWatchVideo, Unit> onStartClicked;
    private ExoPlayer player;
    private RecommendedVideosAdapter recommendedVideosAdapter;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WatchPackHeaderAdapter(Context context, Function1<? super RecommendedWatchVideo, Unit> onStartClicked, Function0<Unit> onProfileClicked, Function0<Unit> onPaywallBadgeClicked, Function0<Unit> onGiftBadgeClicked) {
        Intrinsics.checkNotNullParameter(onStartClicked, "onStartClicked");
        Intrinsics.checkNotNullParameter(onProfileClicked, "onProfileClicked");
        Intrinsics.checkNotNullParameter(onPaywallBadgeClicked, "onPaywallBadgeClicked");
        Intrinsics.checkNotNullParameter(onGiftBadgeClicked, "onGiftBadgeClicked");
        this.context = context;
        this.onStartClicked = onStartClicked;
        this.onProfileClicked = onProfileClicked;
        this.onPaywallBadgeClicked = onPaywallBadgeClicked;
        this.onGiftBadgeClicked = onGiftBadgeClicked;
        if (context != null) {
            ExoPlayer build = new ExoPlayer.Builder(context).build();
            this.player = build;
            if (build != null) {
                build.setRepeatMode(1);
            }
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.setVolume(0.0f);
            }
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 != null) {
                exoPlayer2.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter.1
                    @Override // androidx.media3.common.Player.Listener
                    public void onIsPlayingChanged(boolean isPlaying) {
                        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding;
                        LoopingViewPager loopingViewPager;
                        View view;
                        if (!isPlaying || (watchRecyclerHeaderBinding = WatchPackHeaderAdapter.this.headerBinding) == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null || (view = (View) CollectionsKt.getOrNull(CollectionsKt.sortedWith(SequencesKt.toList(ViewGroupKt.getChildren(loopingViewPager)), new Comparator() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$1$onIsPlayingChanged$lambda$0$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Float.valueOf(((View) t).getX()), Float.valueOf(((View) t2).getX()));
                            }
                        }), loopingViewPager.getCurrentItem())) == null) {
                            return;
                        }
                        RecommendedWatchVideoItemBinding.bind(view).videoTexture.setVisibility(0);
                    }
                });
            }
        }
    }

    public final void setRecommendedVideos(List<RecommendedWatchVideo> recommendedVideos) {
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding;
        TabLayout tabLayout;
        int i;
        LoopingViewPager loopingViewPager;
        LoopingViewPager loopingViewPager2;
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding2;
        LoopingViewPager loopingViewPager3;
        LoopingViewPager loopingViewPager4;
        Intrinsics.checkNotNullParameter(recommendedVideos, "recommendedVideos");
        RecommendedVideosAdapter recommendedVideosAdapter = this.recommendedVideosAdapter;
        if (Intrinsics.areEqual(recommendedVideosAdapter != null ? recommendedVideosAdapter.getItemList() : null, recommendedVideos)) {
            return;
        }
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding3 = this.headerBinding;
        if (watchRecyclerHeaderBinding3 != null && (loopingViewPager4 = watchRecyclerHeaderBinding3.recommendedVideosPager) != null) {
            loopingViewPager4.setOffscreenPageLimit(recommendedVideos.size() + 1);
        }
        RecommendedVideosAdapter recommendedVideosAdapter2 = this.recommendedVideosAdapter;
        if (recommendedVideosAdapter2 != null) {
            recommendedVideosAdapter2.setItemList(recommendedVideos);
        }
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding4 = this.headerBinding;
        if (watchRecyclerHeaderBinding4 != null && (loopingViewPager2 = watchRecyclerHeaderBinding4.recommendedVideosPager) != null && loopingViewPager2.getCurrentItem() == 0 && (watchRecyclerHeaderBinding2 = this.headerBinding) != null && (loopingViewPager3 = watchRecyclerHeaderBinding2.recommendedVideosPager) != null) {
            loopingViewPager3.setCurrentItem(1);
        }
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding5 = this.headerBinding;
        if (watchRecyclerHeaderBinding5 != null && (loopingViewPager = watchRecyclerHeaderBinding5.recommendedVideosPager) != null) {
            loopingViewPager.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WatchPackHeaderAdapter.setRecommendedVideos$lambda$0(WatchPackHeaderAdapter.this);
                }
            });
        }
        if (this.context == null || (watchRecyclerHeaderBinding = this.headerBinding) == null || (tabLayout = watchRecyclerHeaderBinding.tabLayout) == null) {
            return;
        }
        int tabCount = tabLayout.getTabCount() - 1;
        for (int i2 = 1; i2 < tabCount; i2++) {
            RecommendedWatchVideo recommendedWatchVideo = (RecommendedWatchVideo) CollectionsKt.getOrNull(recommendedVideos, i2 - 1);
            if (recommendedWatchVideo != null) {
                int dip2px = UIHelper.dip2px(this.context, 12.0f);
                ImageView imageView = new ImageView(this.context);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
                if (recommendedWatchVideo.getViewed()) {
                    i = R.drawable.recommended_video_completed_selector;
                } else {
                    i = R.drawable.recommended_video_incompleted_selector;
                }
                imageView.setImageResource(i);
                TabLayout.Tab tabAt = tabLayout.getTabAt(i2);
                if (tabAt != null) {
                    tabAt.setCustomView(imageView);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRecommendedVideos$lambda$0(WatchPackHeaderAdapter watchPackHeaderAdapter) {
        watchPackHeaderAdapter.stopVideo();
        watchPackHeaderAdapter.resumeCurrentVideo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WatchRecyclerHeaderBinding inflate = WatchRecyclerHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WatchHeaderViewHolder(this, inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchPackHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackHeaderAdapter$WatchHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerHeaderBinding;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WatchHeaderViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ WatchPackHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchHeaderViewHolder(final WatchPackHeaderAdapter watchPackHeaderAdapter, final WatchRecyclerHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = watchPackHeaderAdapter;
            if (watchPackHeaderAdapter.context != null) {
                watchPackHeaderAdapter.headerBinding = binding;
                ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$$ExternalSyntheticLambda0
                    @Override // androidx.core.view.OnApplyWindowInsetsListener
                    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                        return WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$0(view, windowInsetsCompat);
                    }
                });
                binding.paywallBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$1(WatchPackHeaderAdapter.this, view);
                    }
                });
                binding.giftBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$2(WatchPackHeaderAdapter.this, view);
                    }
                });
                binding.profileButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$3(WatchPackHeaderAdapter.this, view);
                    }
                });
                NestedScrollableHost recommendedVideosContainer = binding.recommendedVideosContainer;
                Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer");
                NestedScrollableHost nestedScrollableHost = recommendedVideosContainer;
                ViewGroup.LayoutParams layoutParams = nestedScrollableHost.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.height = MathKt.roundToInt(ContextExtKt.getFullScreenSize(watchPackHeaderAdapter.context).getWidth() * 1.25d);
                    nestedScrollableHost.setLayoutParams(layoutParams2);
                    binding.recommendedVideosPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$1$6
                        private boolean isFirstLoad = true;

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageScrollStateChanged(int state) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public void onPageSelected(int position) {
                            if (!this.isFirstLoad) {
                                LoopingViewPager recommendedVideosPager = WatchRecyclerHeaderBinding.this.recommendedVideosPager;
                                Intrinsics.checkNotNullExpressionValue(recommendedVideosPager, "recommendedVideosPager");
                                ViewExtKt.performHapticFeedback(recommendedVideosPager);
                            } else {
                                this.isFirstLoad = false;
                            }
                            watchPackHeaderAdapter.stopVideo();
                            watchPackHeaderAdapter.resumeCurrentVideo();
                        }
                    });
                    watchPackHeaderAdapter.recommendedVideosAdapter = new RecommendedVideosAdapter(CollectionsKt.emptyList(), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$WatchHeaderViewHolder$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WatchPackHeaderAdapter.WatchHeaderViewHolder.lambda$0$5(WatchRecyclerHeaderBinding.this, watchPackHeaderAdapter, (RecommendedWatchVideo) obj);
                        }
                    });
                    binding.recommendedVideosPager.setAdapter(watchPackHeaderAdapter.recommendedVideosAdapter);
                    binding.tabLayout.setupWithViewPager(binding.recommendedVideosPager);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }

        static final WindowInsetsCompat lambda$0$0(View v, WindowInsetsCompat insets) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(insets, "insets");
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
            v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        }

        static final void lambda$0$1(WatchPackHeaderAdapter watchPackHeaderAdapter, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            watchPackHeaderAdapter.onPaywallBadgeClicked.invoke();
        }

        static final void lambda$0$2(WatchPackHeaderAdapter watchPackHeaderAdapter, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            watchPackHeaderAdapter.onGiftBadgeClicked.invoke();
        }

        static final void lambda$0$3(WatchPackHeaderAdapter watchPackHeaderAdapter, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            watchPackHeaderAdapter.onProfileClicked.invoke();
        }

        static final Unit lambda$0$5(WatchRecyclerHeaderBinding watchRecyclerHeaderBinding, WatchPackHeaderAdapter watchPackHeaderAdapter, RecommendedWatchVideo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            LoopingViewPager recommendedVideosPager = watchRecyclerHeaderBinding.recommendedVideosPager;
            Intrinsics.checkNotNullExpressionValue(recommendedVideosPager, "recommendedVideosPager");
            ViewExtKt.performHapticFeedback(recommendedVideosPager);
            watchPackHeaderAdapter.onStartClicked.invoke(it);
            return Unit.INSTANCE;
        }
    }

    public final void onPause() {
        stopVideo();
    }

    public final void onResume() {
        resumeCurrentVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopVideo() {
        LoopingViewPager loopingViewPager;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null) {
            return;
        }
        Iterator<View> it = ViewGroupKt.getChildren(loopingViewPager).iterator();
        while (it.hasNext()) {
            RecommendedWatchVideoItemBinding.bind(it.next()).videoTexture.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeCurrentVideo() {
        LoopingViewPager loopingViewPager;
        String coverVideo;
        List<RecommendedWatchVideo> itemList;
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding == null || (loopingViewPager = watchRecyclerHeaderBinding.recommendedVideosPager) == null) {
            return;
        }
        View view = (View) CollectionsKt.getOrNull(CollectionsKt.sortedWith(SequencesKt.toList(ViewGroupKt.getChildren(loopingViewPager)), new Comparator() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackHeaderAdapter$resumeCurrentVideo$lambda$0$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((View) t).getX()), Float.valueOf(((View) t2).getX()));
            }
        }), loopingViewPager.getCurrentItem());
        RecommendedVideosAdapter recommendedVideosAdapter = this.recommendedVideosAdapter;
        RecommendedWatchVideo recommendedWatchVideo = (recommendedVideosAdapter == null || (itemList = recommendedVideosAdapter.getItemList()) == null) ? null : (RecommendedWatchVideo) CollectionsKt.getOrNull(itemList, loopingViewPager.getCurrentItem() - 1);
        if (view == null || recommendedWatchVideo == null || (coverVideo = recommendedWatchVideo.getCoverVideo()) == null || coverVideo.length() == 0) {
            return;
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setVideoTextureView(RecommendedWatchVideoItemBinding.bind(view).videoTexture);
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            String coverVideo2 = recommendedWatchVideo.getCoverVideo();
            Intrinsics.checkNotNull(coverVideo2);
            exoPlayer2.setMediaItem(MediaItem.fromUri(Uri.parse(coverVideo2)));
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.prepare();
        }
        ExoPlayer exoPlayer4 = this.player;
        if (exoPlayer4 != null) {
            exoPlayer4.play();
        }
    }

    public final void releasePlayer() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.player = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding != null) {
            if (this.context != null) {
                NestedScrollableHost recommendedVideosContainer = watchRecyclerHeaderBinding.recommendedVideosContainer;
                Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer");
                NestedScrollableHost nestedScrollableHost = recommendedVideosContainer;
                ViewGroup.LayoutParams layoutParams = nestedScrollableHost.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = -ContextExtKt.getSystemInsets(this.context).top;
                    nestedScrollableHost.setLayoutParams(marginLayoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            watchRecyclerHeaderBinding.paywallBadge.setVisibility(0);
            watchRecyclerHeaderBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding != null) {
            watchRecyclerHeaderBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding != null) {
            if (this.context != null) {
                NestedScrollableHost recommendedVideosContainer = watchRecyclerHeaderBinding.recommendedVideosContainer;
                Intrinsics.checkNotNullExpressionValue(recommendedVideosContainer, "recommendedVideosContainer");
                NestedScrollableHost nestedScrollableHost = recommendedVideosContainer;
                ViewGroup.LayoutParams layoutParams = nestedScrollableHost.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = UIHelper.dip2px(this.context, -80.0f);
                    nestedScrollableHost.setLayoutParams(marginLayoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            watchRecyclerHeaderBinding.paywallBadge.setVisibility(8);
            PaywallBadge paywallBadge = watchRecyclerHeaderBinding.paywallBadge;
            Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge");
            PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding != null) {
            watchRecyclerHeaderBinding.giftBadge.setVisibility(0);
            watchRecyclerHeaderBinding.giftBadge.setData(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        WatchRecyclerHeaderBinding watchRecyclerHeaderBinding = this.headerBinding;
        if (watchRecyclerHeaderBinding != null) {
            watchRecyclerHeaderBinding.giftBadge.setVisibility(8);
        }
    }
}
