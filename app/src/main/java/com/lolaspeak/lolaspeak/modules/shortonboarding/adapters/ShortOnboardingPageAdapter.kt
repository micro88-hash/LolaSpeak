package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingAiPoweredPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingExerciseYourBrainPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingFreeTrialEnabledPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingGetFeedbackPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingImprovePronunciationPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingLearnNewWordsPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingProgressGrowPageBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortOnboardingPageAdapter.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0011\u0012\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0016¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemViewType", "onViewRecycled", "VideoItemViewHolder", "WhatYouGetViewHolder", "FreeTrialItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingPageAdapter extends ListAdapter<ShortOnboardingPageItem, RecyclerView.ViewHolder> {
    public ShortOnboardingPageAdapter() {
        super(new ItemDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == ShortOnboardingPageType.AI_POWERED.ordinal()) {
            ShortOnboardingAiPoweredPageBinding inflate = ShortOnboardingAiPoweredPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            ConstraintLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer = inflate.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer, "edgeToEdgeContentContainer");
            TextureView videoTexture = inflate.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture");
            return new VideoItemViewHolder(root, edgeToEdgeContentContainer, videoTexture);
        }
        if (viewType == ShortOnboardingPageType.GET_FEEDBACK.ordinal()) {
            ShortOnboardingGetFeedbackPageBinding inflate2 = ShortOnboardingGetFeedbackPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            ConstraintLayout root2 = inflate2.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer2 = inflate2.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer2, "edgeToEdgeContentContainer");
            TextureView videoTexture2 = inflate2.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture2, "videoTexture");
            return new VideoItemViewHolder(root2, edgeToEdgeContentContainer2, videoTexture2);
        }
        if (viewType == ShortOnboardingPageType.LEARN_NEW_WORDS.ordinal()) {
            ShortOnboardingLearnNewWordsPageBinding inflate3 = ShortOnboardingLearnNewWordsPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            ConstraintLayout root3 = inflate3.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer3 = inflate3.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer3, "edgeToEdgeContentContainer");
            TextureView videoTexture3 = inflate3.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture3, "videoTexture");
            return new VideoItemViewHolder(root3, edgeToEdgeContentContainer3, videoTexture3);
        }
        if (viewType == ShortOnboardingPageType.IMPROVE_PRONUNCIATION.ordinal()) {
            ShortOnboardingImprovePronunciationPageBinding inflate4 = ShortOnboardingImprovePronunciationPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            ConstraintLayout root4 = inflate4.getRoot();
            Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer4 = inflate4.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer4, "edgeToEdgeContentContainer");
            TextureView videoTexture4 = inflate4.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture4, "videoTexture");
            return new VideoItemViewHolder(root4, edgeToEdgeContentContainer4, videoTexture4);
        }
        if (viewType == ShortOnboardingPageType.PROGRESS_GROW.ordinal()) {
            ShortOnboardingProgressGrowPageBinding inflate5 = ShortOnboardingProgressGrowPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
            ConstraintLayout root5 = inflate5.getRoot();
            Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer5 = inflate5.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer5, "edgeToEdgeContentContainer");
            TextureView videoTexture5 = inflate5.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture5, "videoTexture");
            return new VideoItemViewHolder(root5, edgeToEdgeContentContainer5, videoTexture5);
        }
        if (viewType == ShortOnboardingPageType.EXERCISE_YOUR_BRAIN.ordinal()) {
            ShortOnboardingExerciseYourBrainPageBinding inflate6 = ShortOnboardingExerciseYourBrainPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
            ConstraintLayout root6 = inflate6.getRoot();
            Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)");
            ConstraintLayout edgeToEdgeContentContainer6 = inflate6.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer6, "edgeToEdgeContentContainer");
            TextureView videoTexture6 = inflate6.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture6, "videoTexture");
            return new VideoItemViewHolder(root6, edgeToEdgeContentContainer6, videoTexture6);
        }
        if (viewType == ShortOnboardingPageType.WHAT_YOU_GET.ordinal()) {
            ShortOnboardingWhatYouGetPageBinding inflate7 = ShortOnboardingWhatYouGetPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
            return new WhatYouGetViewHolder(inflate7);
        }
        if (viewType == ShortOnboardingPageType.FREE_TRIAL_ENABLED.ordinal()) {
            ShortOnboardingFreeTrialEnabledPageBinding inflate8 = ShortOnboardingFreeTrialEnabledPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
            return new FreeTrialItemViewHolder(inflate8);
        }
        throw new IllegalStateException("viewType " + viewType + " does not satisfy ShortOnboardingPageType enum");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ShortOnboardingPageItem item = getItem(position);
        if (holder instanceof VideoItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((VideoItemViewHolder) holder).bind(item);
        } else if (holder instanceof WhatYouGetViewHolder) {
            ((WhatYouGetViewHolder) holder).bind();
        } else if (holder instanceof FreeTrialItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((FreeTrialItemViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getItem(position).getType().ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof VideoItemViewHolder) {
            ((VideoItemViewHolder) holder).release();
        }
    }

    /* compiled from: ShortOnboardingPageAdapter.kt */
    @Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u000e\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$VideoItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "root", "Landroid/view/View;", "edgeToEdgeContentContainer", "textureView", "Landroid/view/TextureView;", "<init>", "(Landroid/view/View;Landroid/view/View;Landroid/view/TextureView;)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "currentVideoResId", "", "loopListener", "com/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "seekToStart", "startPlayback", "release", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VideoItemViewHolder extends RecyclerView.ViewHolder {
        private int currentVideoResId;
        private final View edgeToEdgeContentContainer;
        private final ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1 loopListener;
        private ExoPlayer player;
        private final TextureView textureView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1] */
        public VideoItemViewHolder(View root, View edgeToEdgeContentContainer, TextureView textureView) {
            super(root);
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(edgeToEdgeContentContainer, "edgeToEdgeContentContainer");
            Intrinsics.checkNotNullParameter(textureView, "textureView");
            this.edgeToEdgeContentContainer = edgeToEdgeContentContainer;
            this.textureView = textureView;
            this.currentVideoResId = -1;
            this.loopListener = new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1
                /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
                
                    r0 = r0.this$0.player;
                 */
                @Override // androidx.media3.common.Player.Listener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onMediaItemTransition(androidx.media3.common.MediaItem r1, int r2) {
                    /*
                        r0 = this;
                        com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder r1 = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.this
                        androidx.media3.exoplayer.ExoPlayer r1 = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.access$getPlayer$p(r1)
                        if (r1 == 0) goto L1a
                        int r1 = r1.getCurrentMediaItemIndex()
                        r2 = 1
                        if (r1 != r2) goto L1a
                        com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder r0 = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.this
                        androidx.media3.exoplayer.ExoPlayer r0 = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.access$getPlayer$p(r0)
                        if (r0 == 0) goto L1a
                        r0.setRepeatMode(r2)
                    L1a:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1.onMediaItemTransition(androidx.media3.common.MediaItem, int):void");
                }
            };
            Context context = this.itemView.getContext();
            if (context != null) {
                float width = ContextExtKt.getFullScreenSize(context).getWidth();
                float height = ContextExtKt.getFullScreenSize(context).getHeight();
                if (width == 0.0f || height == 0.0f) {
                    return;
                }
                float f = width / height;
                try {
                    if (f > 0.46666667f) {
                        textureView.setScaleX(1.0f);
                        textureView.setScaleY(f / 0.46666667f);
                    } else {
                        textureView.setScaleX(0.46666667f / f);
                        textureView.setScaleY(1.0f);
                    }
                } catch (Exception unused) {
                }
            }
        }

        public final void bind(ShortOnboardingPageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Insets systemInsets = ContextExtKt.getSystemInsets(context);
            View view = this.edgeToEdgeContentContainer;
            view.setPadding(view.getPaddingLeft(), systemInsets.top, view.getPaddingRight(), systemInsets.bottom);
            int bgVideoResId = item.getType().getBgVideoResId();
            int loopVideoResId = item.getType().getLoopVideoResId();
            if (this.player == null) {
                ExoPlayer build = new ExoPlayer.Builder(this.itemView.getContext()).build();
                build.setRepeatMode(0);
                build.setVolume(0.0f);
                build.setPlayWhenReady(false);
                build.setVideoTextureView(this.textureView);
                this.player = build;
            }
            if (this.currentVideoResId != bgVideoResId) {
                ExoPlayer exoPlayer = this.player;
                if (exoPlayer != null) {
                    if (loopVideoResId != 0) {
                        exoPlayer.setMediaItems(CollectionsKt.listOf((Object[]) new MediaItem[]{MediaItem.fromUri(bind$resIdToUri(bgVideoResId)), MediaItem.fromUri(bind$resIdToUri(loopVideoResId))}));
                        exoPlayer.addListener(this.loopListener);
                    } else {
                        exoPlayer.setMediaItem(MediaItem.fromUri(bind$resIdToUri(bgVideoResId)));
                    }
                    exoPlayer.prepare();
                }
                this.currentVideoResId = bgVideoResId;
            }
        }

        private static final Uri bind$resIdToUri(int i) {
            return new Uri.Builder().scheme("android.resource").path(String.valueOf(i)).build();
        }

        public final void seekToStart() {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                if (exoPlayer.getMediaItemCount() > 1) {
                    exoPlayer.setRepeatMode(0);
                    exoPlayer.seekTo(0, 0L);
                } else {
                    exoPlayer.seekTo(0L);
                }
            }
        }

        public final void startPlayback() {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.play();
            }
        }

        public final void release() {
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.release();
            }
            this.player = null;
            this.currentVideoResId = -1;
        }
    }

    /* compiled from: ShortOnboardingPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$WhatYouGetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ShortOnboardingWhatYouGetPageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ShortOnboardingWhatYouGetPageBinding;)V", "bind", "", "startPaging", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WhatYouGetViewHolder extends RecyclerView.ViewHolder {
        private final ShortOnboardingWhatYouGetPageBinding binding;

        public final void startPaging() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WhatYouGetViewHolder(ShortOnboardingWhatYouGetPageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind() {
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            Insets systemInsets = ContextExtKt.getSystemInsets(context);
            final ShortOnboardingWhatYouGetPageBinding shortOnboardingWhatYouGetPageBinding = this.binding;
            ConstraintLayout edgeToEdgeContentContainer = shortOnboardingWhatYouGetPageBinding.edgeToEdgeContentContainer;
            Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer, "edgeToEdgeContentContainer");
            ConstraintLayout constraintLayout = edgeToEdgeContentContainer;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), systemInsets.top, constraintLayout.getPaddingRight(), systemInsets.bottom);
            shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setOffscreenPageLimit(3);
            shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setAdapter(new WhatYouGetAdapter(CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0})));
            shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setCurrentItem(1);
            shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.removeAllTabs();
            for (int i = 0; i < 2; i++) {
                int dip2px = UIHelper.dip2px(context, 8.0f);
                ImageView imageView = new ImageView(context);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
                imageView.setImageResource(R.drawable.tab_selector);
                TabLayout.Tab newTab = shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.newTab();
                Intrinsics.checkNotNullExpressionValue(newTab, "newTab(...)");
                newTab.setCustomView(imageView);
                shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.addTab(newTab);
            }
            shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setOnIndicatorProgress(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$WhatYouGetViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit bind$lambda$0$1;
                    bind$lambda$0$1 = ShortOnboardingPageAdapter.WhatYouGetViewHolder.bind$lambda$0$1(ShortOnboardingWhatYouGetPageBinding.this, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
                    return bind$lambda$0$1;
                }
            });
            ArrayList touchables = shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.getTouchables();
            Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)");
            Iterator it = touchables.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setClickable(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1(ShortOnboardingWhatYouGetPageBinding shortOnboardingWhatYouGetPageBinding, int i, float f) {
            if (f == 0.0f) {
                TabLayout.Tab tabAt = shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.getTabAt(i % 2 == 0 ? 0 : 1);
                if (tabAt != null) {
                    tabAt.select();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ShortOnboardingPageAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$FreeTrialItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ShortOnboardingFreeTrialEnabledPageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ShortOnboardingFreeTrialEnabledPageBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "playAnimation", "onComplete", "Lkotlin/Function0;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class FreeTrialItemViewHolder extends RecyclerView.ViewHolder {
        private final ShortOnboardingFreeTrialEnabledPageBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeTrialItemViewHolder(ShortOnboardingFreeTrialEnabledPageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(ShortOnboardingPageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            this.binding.title.setText(context.getString(R.string.onboarding_short_trial_is_enabled, Integer.valueOf(item.getValue())));
        }

        public final void playAnimation(final Function0<Unit> onComplete) {
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            final Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            final ShortOnboardingFreeTrialEnabledPageBinding shortOnboardingFreeTrialEnabledPageBinding = this.binding;
            shortOnboardingFreeTrialEnabledPageBinding.switchContainer.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$FreeTrialItemViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ShortOnboardingPageAdapter.FreeTrialItemViewHolder.playAnimation$lambda$0$0(context, shortOnboardingFreeTrialEnabledPageBinding, onComplete);
                }
            }, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAnimation$lambda$0$0(Context context, final ShortOnboardingFreeTrialEnabledPageBinding shortOnboardingFreeTrialEnabledPageBinding, final Function0 function0) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            float dip2px = UIHelper.dip2px(context, ResourcesExtKt.isRtl(resources) ? -61.0f : 61.0f);
            shortOnboardingFreeTrialEnabledPageBinding.switchEnabled.animate().alpha(1.0f).setDuration(500L).withLayer().start();
            shortOnboardingFreeTrialEnabledPageBinding.switchDisabled.animate().alpha(0.0f).setDuration(500L).withLayer().start();
            shortOnboardingFreeTrialEnabledPageBinding.switchIndicator.animate().translationX(dip2px).setDuration(500L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$FreeTrialItemViewHolder$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ShortOnboardingPageAdapter.FreeTrialItemViewHolder.playAnimation$lambda$0$0$0(ShortOnboardingFreeTrialEnabledPageBinding.this, function0);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAnimation$lambda$0$0$0(ShortOnboardingFreeTrialEnabledPageBinding shortOnboardingFreeTrialEnabledPageBinding, final Function0 function0) {
            shortOnboardingFreeTrialEnabledPageBinding.switchContainer.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$FreeTrialItemViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Function0.this.invoke();
                }
            }, 1000L);
        }
    }

    /* compiled from: ShortOnboardingPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/ShortOnboardingPageAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<ShortOnboardingPageItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(ShortOnboardingPageItem oldItem, ShortOnboardingPageItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getType() == newItem.getType();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(ShortOnboardingPageItem oldItem, ShortOnboardingPageItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
