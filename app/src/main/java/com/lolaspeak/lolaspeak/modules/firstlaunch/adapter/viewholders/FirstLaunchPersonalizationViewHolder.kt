package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchReviewsAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: FirstLaunchPersonalizationViewHolder.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0018\u001a\u00020\u0014H\u0014J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\u0012\u0010 \u001a\u00020\u00142\b\u0010!\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\"\u001a\u00020\u0014H\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchPersonalizationViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchPersonalizationViewBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchPersonalizationViewBinding;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "topics", "", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "textColorWhite", "", "textColorRed", "textColorGreen", "textColorBlue", "callback30Percent", "Lkotlin/Function0;", "", "callback60Percent", "callback73Percent", "callback86Percent", "applyWindowInsets", "bind", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "startPersonalizing", "animatePhaseText", "textRes", "color", "animateTopic", "topic", "updateCurrentPlayerProgress", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPersonalizationViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private static final long POLL_INTERVAL_MS = 40;
    private final FirstLaunchPersonalizationViewBinding binding;
    private Function0<Unit> callback30Percent;
    private Function0<Unit> callback60Percent;
    private Function0<Unit> callback73Percent;
    private Function0<Unit> callback86Percent;
    private final FirstLaunchPageAdapter parentAdapter;
    private final ExoPlayer player;
    private final int textColorBlue;
    private final int textColorGreen;
    private final int textColorRed;
    private final int textColorWhite;
    private List<Topic> topics;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchPersonalizationViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding r3, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter r4) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.binding = r3
            r2.parentAdapter = r4
            android.view.View r4 = r2.itemView
            android.content.Context r4 = r4.getContext()
            int r0 = com.lolaspeak.lolaspeak.R.color.text_label01
            int r4 = r4.getColor(r0)
            r2.textColorWhite = r4
            android.view.View r4 = r2.itemView
            android.content.Context r4 = r4.getContext()
            int r0 = com.lolaspeak.lolaspeak.R.color.bittersweet
            int r4 = r4.getColor(r0)
            r2.textColorRed = r4
            android.view.View r4 = r2.itemView
            android.content.Context r4 = r4.getContext()
            int r0 = com.lolaspeak.lolaspeak.R.color.inchworm
            int r4 = r4.getColor(r0)
            r2.textColorGreen = r4
            android.view.View r4 = r2.itemView
            android.content.Context r4 = r4.getContext()
            int r0 = com.lolaspeak.lolaspeak.R.color.maya_blue
            int r4 = r4.getColor(r0)
            r2.textColorBlue = r4
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda3 r4 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda3
            r4.<init>()
            r2.callback30Percent = r4
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda4 r4 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda4
            r4.<init>()
            r2.callback60Percent = r4
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda5 r4 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda5
            r4.<init>()
            r2.callback73Percent = r4
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda6 r4 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda6
            r4.<init>()
            r2.callback86Percent = r4
            com.airbnb.lottie.LottieAnimationView r4 = r3.progressAnimation
            java.lang.String r0 = "progressbar_slow.json"
            r4.setAnimation(r0)
            com.asksira.loopingviewpager.LoopingViewPager r4 = r3.reviewsPager
            android.view.View r0 = r2.itemView
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = 1107820544(0x42080000, float:34.0)
            int r0 = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r0, r1)
            r4.setPageMargin(r0)
            androidx.media3.exoplayer.ExoPlayer$Builder r4 = new androidx.media3.exoplayer.ExoPlayer$Builder
            android.view.View r0 = r2.itemView
            android.content.Context r0 = r0.getContext()
            r4.<init>(r0)
            androidx.media3.exoplayer.ExoPlayer r4 = r4.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            r2.player = r4
            android.view.SurfaceView r0 = r3.videoSurfaceView
            r4.setVideoSurfaceView(r0)
            r0 = 0
            r4.setRepeatMode(r0)
            r4.setPlayWhenReady(r0)
            r0 = 0
            r4.setVolume(r0)
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1 r0 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1
            r0.<init>(r3, r2)
            androidx.media3.common.Player$Listener r0 = (androidx.media3.common.Player.Listener) r0
            r4.addListener(r0)
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = "android.resource"
            android.net.Uri$Builder r2 = r2.scheme(r3)
            int r3 = com.lolaspeak.lolaspeak.R.raw.first_launch_personalizing_video
            java.lang.String r3 = java.lang.String.valueOf(r3)
            android.net.Uri$Builder r2 = r2.path(r3)
            android.net.Uri r2 = r2.build()
            androidx.media3.common.MediaItem r2 = androidx.media3.common.MediaItem.fromUri(r2)
            java.lang.String r3 = "fromUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r4.setMediaItem(r2)
            r4.prepare()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callback30Percent$lambda$0(FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        firstLaunchPersonalizationViewHolder.animatePhaseText(R.string.personalizing_adding_chats, firstLaunchPersonalizationViewHolder.textColorBlue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callback60Percent$lambda$0(FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        firstLaunchPersonalizationViewHolder.animatePhaseText(R.string.personalizing_adding_interests, firstLaunchPersonalizationViewHolder.textColorRed);
        List<Topic> list = firstLaunchPersonalizationViewHolder.topics;
        firstLaunchPersonalizationViewHolder.animateTopic(list != null ? (Topic) CollectionsKt.getOrNull(list, 0) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callback73Percent$lambda$0(FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        List<Topic> list = firstLaunchPersonalizationViewHolder.topics;
        firstLaunchPersonalizationViewHolder.animateTopic(list != null ? (Topic) CollectionsKt.getOrNull(list, 1) : null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callback86Percent$lambda$0(FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        List<Topic> list = firstLaunchPersonalizationViewHolder.topics;
        firstLaunchPersonalizationViewHolder.animateTopic(list != null ? (Topic) CollectionsKt.getOrNull(list, 2) : null);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    protected void applyWindowInsets() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Insets systemInsets = ContextExtKt.getSystemInsets(context);
        ConstraintLayout controlsContainer = this.binding.controlsContainer;
        Intrinsics.checkNotNullExpressionValue(controlsContainer, "controlsContainer");
        ConstraintLayout constraintLayout = controlsContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), systemInsets.top, constraintLayout.getPaddingRight(), systemInsets.bottom);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(FirstLaunchPageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding = this.binding;
        firstLaunchPersonalizationViewBinding.reviewsPager.setOffscreenPageLimit(item.getItems().size() + 1);
        firstLaunchPersonalizationViewBinding.reviewsPager.setAdapter(new FirstLaunchReviewsAdapter(item.getItems()));
        firstLaunchPersonalizationViewBinding.reviewsPager.setCurrentItem(1);
        firstLaunchPersonalizationViewBinding.reviewsPager.pauseAutoScroll();
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        firstLaunchPersonalizationViewBinding.reviewsPageIndicator.setupWithViewPager(firstLaunchPersonalizationViewBinding.reviewsPager);
        int tabCount = firstLaunchPersonalizationViewBinding.reviewsPageIndicator.getTabCount() - 1;
        for (int i = 1; i < tabCount; i++) {
            int dip2px = UIHelper.dip2px(context, 8.0f);
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
            imageView.setImageResource(R.drawable.tab_selector);
            TabLayout.Tab tabAt = firstLaunchPersonalizationViewBinding.reviewsPageIndicator.getTabAt(i);
            if (tabAt != null) {
                tabAt.setCustomView(imageView);
            }
        }
        ArrayList touchables = firstLaunchPersonalizationViewBinding.reviewsPageIndicator.getTouchables();
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)");
        Iterator it = touchables.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setClickable(false);
        }
    }

    public final void startPersonalizing(List<Topic> topics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.topics = topics;
        float width = 0.46182266f / (this.binding.videoSurfaceView.getWidth() / this.binding.videoSurfaceView.getHeight());
        if (width >= 1.0f) {
            this.binding.videoSurfaceView.setScaleX(width);
        } else {
            this.binding.videoSurfaceView.setScaleY(1.0f / width);
        }
        this.itemView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchPersonalizationViewHolder.startPersonalizing$lambda$0(FirstLaunchPersonalizationViewHolder.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPersonalizing$lambda$0(FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder) {
        firstLaunchPersonalizationViewHolder.player.play();
        firstLaunchPersonalizationViewHolder.animatePhaseText(R.string.personalizing_choosing_episodes, firstLaunchPersonalizationViewHolder.textColorGreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animatePhaseText(int textRes, int color) {
        FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding = this.binding;
        firstLaunchPersonalizationViewBinding.phaseTextView.setAlpha(0.0f);
        firstLaunchPersonalizationViewBinding.phaseTextView.setScaleX(0.8f);
        firstLaunchPersonalizationViewBinding.phaseTextView.setScaleY(0.8f);
        firstLaunchPersonalizationViewBinding.phaseTextView.setText(textRes);
        firstLaunchPersonalizationViewBinding.phaseTextView.setTextColor(color);
        firstLaunchPersonalizationViewBinding.phaseTextView.animate().setDuration(300L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).withLayer().start();
    }

    private final void animateTopic(final Topic topic) {
        if (topic != null) {
            final FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding = this.binding;
            firstLaunchPersonalizationViewBinding.topicContainer.animate().alpha(0.0f).setDuration(200L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FirstLaunchPersonalizationViewHolder.animateTopic$lambda$0$0$0(FirstLaunchPersonalizationViewBinding.this, topic);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateTopic$lambda$0$0$0(FirstLaunchPersonalizationViewBinding firstLaunchPersonalizationViewBinding, Topic topic) {
        ImageView topicImage = firstLaunchPersonalizationViewBinding.topicImage;
        Intrinsics.checkNotNullExpressionValue(topicImage, "topicImage");
        DownloadImageTask.execute$default(new DownloadImageTask(topicImage), topic.getCoverImage(), false, null, 4, null);
        firstLaunchPersonalizationViewBinding.topicContainer.setVisibility(0);
        firstLaunchPersonalizationViewBinding.topicTitle.setText(topic.getTitle());
        firstLaunchPersonalizationViewBinding.topicCardView.setScaleX(0.7f);
        firstLaunchPersonalizationViewBinding.topicCardView.setScaleY(0.7f);
        firstLaunchPersonalizationViewBinding.topicCardView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).withLayer().start();
        firstLaunchPersonalizationViewBinding.topicContainer.animate().alpha(1.0f).setDuration(200L).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCurrentPlayerProgress() {
        if (!this.player.isPlaying() || this.player.getDuration() <= 0) {
            return;
        }
        int roundToInt = MathKt.roundToInt((this.player.getCurrentPosition() / this.player.getDuration()) * 100);
        this.binding.progressTextView.setText(String.valueOf(roundToInt));
        if (roundToInt >= 85) {
            Function0<Unit> function0 = this.callback86Percent;
            if (function0 != null) {
                function0.invoke();
            }
            this.callback86Percent = null;
        } else if (roundToInt >= 72) {
            Function0<Unit> function02 = this.callback73Percent;
            if (function02 != null) {
                function02.invoke();
            }
            this.callback73Percent = null;
        } else if (roundToInt >= 59) {
            Function0<Unit> function03 = this.callback60Percent;
            if (function03 != null) {
                function03.invoke();
            }
            this.callback60Percent = null;
        } else if (roundToInt >= 29) {
            Function0<Unit> function04 = this.callback30Percent;
            if (function04 != null) {
                function04.invoke();
            }
            this.callback30Percent = null;
        }
        this.itemView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchPersonalizationViewHolder.this.updateCurrentPlayerProgress();
            }
        }, POLL_INTERVAL_MS);
    }
}
