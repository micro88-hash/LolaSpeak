package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoLoopViewHolder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/VideoLoopViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatVideoLoopItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatVideoLoopItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "bind", "", "pauseVideo", "playVideo", "releaseResources", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class VideoLoopViewHolder extends ChatMessageAdapter.ChatItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatVideoLoopItemBinding binding;
    private ChatMessageItem item;
    private ExoPlayer player;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoLoopViewHolder(com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding r7, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r8) {
        /*
            r6 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r6.<init>(r0)
            r6.binding = r7
            r6.adapter = r8
            android.view.View r8 = r6.itemView
            android.content.Context r8 = r8.getContext()
            if (r8 == 0) goto L3e
            android.widget.Button r7 = r7.continueButton
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r0 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r6 = r6.itemView
            android.content.Context r1 = r6.getContext()
            java.lang.String r6 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            android.graphics.drawable.Drawable r6 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.primaryButton$default(r0, r1, r2, r3, r4, r5)
            r7.setBackground(r6)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        final ChatVideoLoopItemBinding chatVideoLoopItemBinding = this.binding;
        if (item != null && item.getAutoplay()) {
            if (chatVideoLoopItemBinding.getRoot().getContext() != null) {
                Button continueButton = chatVideoLoopItemBinding.continueButton;
                Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
                Button button = continueButton;
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                if (layoutParams != null) {
                    Context context = chatVideoLoopItemBinding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    layoutParams.height = UIHelper.dip2px(context, 56.0f);
                    button.setLayoutParams(layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            chatVideoLoopItemBinding.continueButton.setVisibility(0);
        } else {
            chatVideoLoopItemBinding.continueButton.setVisibility(8);
        }
        chatVideoLoopItemBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoLoopViewHolder.bind$lambda$0$1(VideoLoopViewHolder.this, chatVideoLoopItemBinding, view);
            }
        });
        Glide.with(chatVideoLoopItemBinding.coverImage).load(item.getCoverImage()).into((RequestBuilder<Drawable>) new CustomTarget<Drawable>() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder$bind$1$3
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Context context2 = ChatVideoLoopItemBinding.this.coverImage.getContext();
                if (context2 != null) {
                    Pair<Integer, Integer> calculateSizeToFit = UIHelper.INSTANCE.calculateSizeToFit(UIHelper.dip2px(context2, resource.getIntrinsicWidth()), UIHelper.dip2px(context2, resource.getIntrinsicHeight()), UIHelper.dip2px(context2, 300.0f), UIHelper.dip2px(context2, 425.0f));
                    ShapeableImageView coverImage = ChatVideoLoopItemBinding.this.coverImage;
                    Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
                    ShapeableImageView shapeableImageView = coverImage;
                    ViewGroup.LayoutParams layoutParams2 = shapeableImageView.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = calculateSizeToFit.getFirst().intValue();
                        layoutParams2.height = calculateSizeToFit.getSecond().intValue();
                        shapeableImageView.setLayoutParams(layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                ChatVideoLoopItemBinding.this.coverImage.setImageDrawable(resource);
            }
        });
        if (chatVideoLoopItemBinding.getRoot().getContext() != null) {
            ExoPlayer build = new ExoPlayer.Builder(chatVideoLoopItemBinding.getRoot().getContext()).build();
            this.player = build;
            Intrinsics.checkNotNull(build);
            build.setRepeatMode(1);
            ExoPlayer exoPlayer = this.player;
            Intrinsics.checkNotNull(exoPlayer);
            exoPlayer.setVolume(0.0f);
            ExoPlayer exoPlayer2 = this.player;
            Intrinsics.checkNotNull(exoPlayer2);
            exoPlayer2.setVideoTextureView(chatVideoLoopItemBinding.videoTexture);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1(VideoLoopViewHolder videoLoopViewHolder, final ChatVideoLoopItemBinding chatVideoLoopItemBinding, View view) {
        videoLoopViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(videoLoopViewHolder.getBindingAdapterPosition()));
        chatVideoLoopItemBinding.continueButton.setVisibility(4);
        chatVideoLoopItemBinding.continueButton.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VideoLoopViewHolder.bind$lambda$0$1$0(ChatVideoLoopItemBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1$0(final ChatVideoLoopItemBinding chatVideoLoopItemBinding) {
        ValueAnimator duration = ValueAnimator.ofInt(chatVideoLoopItemBinding.continueButton.getMeasuredHeight(), 0).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                VideoLoopViewHolder.bind$lambda$0$1$0$0(ChatVideoLoopItemBinding.this, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(duration);
        duration.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder$bind$lambda$0$1$0$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ChatVideoLoopItemBinding.this.continueButton.setVisibility(8);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1$0$0(ChatVideoLoopItemBinding chatVideoLoopItemBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button continueButton = chatVideoLoopItemBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        Button button = continueButton;
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            button.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void pauseVideo() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = this.player) == null) {
            return;
        }
        exoPlayer.stop();
    }

    public final void playVideo() {
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null) {
            Intrinsics.checkNotNull(chatMessageItem);
            MediaItem fromUri = MediaItem.fromUri(Uri.parse(chatMessageItem.getVideoSource()));
            Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.setMediaItem(fromUri);
            }
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 != null) {
                exoPlayer2.prepare();
            }
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null) {
                exoPlayer3.play();
            }
        }
    }

    public final void releaseResources() {
        this.binding.coverImage.setImageResource(R.color.transparent);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.release();
        }
        this.player = null;
    }
}
