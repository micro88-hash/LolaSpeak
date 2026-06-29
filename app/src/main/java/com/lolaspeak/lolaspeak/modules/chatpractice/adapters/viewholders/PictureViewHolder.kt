package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PictureViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/PictureViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatPictureItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatPictureItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bind", "", "releaseResources", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PictureViewHolder extends ChatMessageAdapter.ChatItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatPictureItemBinding binding;
    private ChatMessageItem item;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PictureViewHolder(com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding r7, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r8) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        final ChatPictureItemBinding chatPictureItemBinding = this.binding;
        Glide.with(chatPictureItemBinding.pictureImageView).load(item.getCoverImage()).into((RequestBuilder<Drawable>) new CustomTarget<Drawable>() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder$bind$1$1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                Context context = ChatPictureItemBinding.this.pictureImageView.getContext();
                if (context != null) {
                    Pair<Integer, Integer> calculateSizeToFit = UIHelper.INSTANCE.calculateSizeToFit(UIHelper.dip2px(context, resource.getIntrinsicWidth()), UIHelper.dip2px(context, resource.getIntrinsicHeight()), UIHelper.dip2px(context, 300.0f), UIHelper.dip2px(context, 425.0f));
                    ShapeableImageView pictureImageView = ChatPictureItemBinding.this.pictureImageView;
                    Intrinsics.checkNotNullExpressionValue(pictureImageView, "pictureImageView");
                    ShapeableImageView shapeableImageView = pictureImageView;
                    ViewGroup.LayoutParams layoutParams = shapeableImageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = calculateSizeToFit.getFirst().intValue();
                        layoutParams.height = calculateSizeToFit.getSecond().intValue();
                        shapeableImageView.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                ChatPictureItemBinding.this.pictureImageView.setImageDrawable(resource);
            }
        });
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem != null && chatMessageItem.getAutoplay()) {
            if (chatPictureItemBinding.getRoot().getContext() != null) {
                Button continueButton = chatPictureItemBinding.continueButton;
                Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
                Button button = continueButton;
                ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                if (layoutParams != null) {
                    Context context = chatPictureItemBinding.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    layoutParams.height = UIHelper.dip2px(context, 56.0f);
                    button.setLayoutParams(layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            chatPictureItemBinding.continueButton.setVisibility(0);
        } else {
            chatPictureItemBinding.continueButton.setVisibility(8);
        }
        chatPictureItemBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PictureViewHolder.bind$lambda$0$1(PictureViewHolder.this, chatPictureItemBinding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1(PictureViewHolder pictureViewHolder, final ChatPictureItemBinding chatPictureItemBinding, View view) {
        pictureViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(pictureViewHolder.getBindingAdapterPosition()));
        chatPictureItemBinding.continueButton.setVisibility(4);
        chatPictureItemBinding.continueButton.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PictureViewHolder.bind$lambda$0$1$0(ChatPictureItemBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1$0(final ChatPictureItemBinding chatPictureItemBinding) {
        ValueAnimator duration = ValueAnimator.ofInt(chatPictureItemBinding.continueButton.getMeasuredHeight(), 0).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PictureViewHolder.bind$lambda$0$1$0$0(ChatPictureItemBinding.this, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(duration);
        duration.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder$bind$lambda$0$1$0$$inlined$addListener$default$1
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
                ChatPictureItemBinding.this.continueButton.setVisibility(8);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$1$0$0(ChatPictureItemBinding chatPictureItemBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button continueButton = chatPictureItemBinding.continueButton;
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

    public final void releaseResources() {
        this.binding.pictureImageView.setImageResource(R.color.transparent);
    }
}
