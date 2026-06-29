package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: WatchVideoViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0017J\b\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/WatchVideoViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatWatchVideoItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatWatchVideoItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bind", "", "hideComponents", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchVideoViewHolder extends ChatMessageAdapter.ChatItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatWatchVideoItemBinding binding;
    private ChatMessageItem item;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WatchVideoViewHolder(com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding r7, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r8) {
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
            android.view.View r8 = r6.itemView
            android.content.Context r1 = r8.getContext()
            java.lang.String r8 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            android.graphics.drawable.Drawable r8 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.primaryButton$default(r0, r1, r2, r3, r4, r5)
            r7.setBackground(r8)
        L3e:
            r6.hideComponents()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        hideComponents();
        final ChatWatchVideoItemBinding chatWatchVideoItemBinding = this.binding;
        ShapeableImageView coverImage = chatWatchVideoItemBinding.coverImage;
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
        new DownloadImageTask(coverImage).execute(item.getCoverImage(), false, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit bind$lambda$0$0;
                bind$lambda$0$0 = WatchVideoViewHolder.bind$lambda$0$0(WatchVideoViewHolder.this, chatWatchVideoItemBinding);
                return bind$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0$0(final WatchVideoViewHolder watchVideoViewHolder, final ChatWatchVideoItemBinding chatWatchVideoItemBinding) {
        ChatMessageItem chatMessageItem = watchVideoViewHolder.item;
        if (chatMessageItem != null) {
            Intrinsics.checkNotNull(chatMessageItem);
            if (chatMessageItem.getAutoplay()) {
                chatWatchVideoItemBinding.playIcon.setVisibility(8);
                chatWatchVideoItemBinding.getRoot().postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        WatchVideoViewHolder.bind$lambda$0$0$0(WatchVideoViewHolder.this);
                    }
                }, 500L);
                chatWatchVideoItemBinding.getRoot().postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        WatchVideoViewHolder.bind$lambda$0$0$1(ChatWatchVideoItemBinding.this, watchVideoViewHolder);
                    }
                }, 1000L);
            } else {
                chatWatchVideoItemBinding.playIcon.setVisibility(0);
                chatWatchVideoItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchVideoViewHolder.bind$lambda$0$0$2(WatchVideoViewHolder.this, view);
                    }
                });
            }
            chatWatchVideoItemBinding.nameTextView.setVisibility(0);
            TextView textView = chatWatchVideoItemBinding.nameTextView;
            ChatMessageItem chatMessageItem2 = watchVideoViewHolder.item;
            Intrinsics.checkNotNull(chatMessageItem2);
            textView.setText(chatMessageItem2.getText());
            chatWatchVideoItemBinding.durationTextView.setVisibility(0);
            TextView textView2 = chatWatchVideoItemBinding.durationTextView;
            ChatMessageItem chatMessageItem3 = watchVideoViewHolder.item;
            Intrinsics.checkNotNull(chatMessageItem3);
            textView2.setText(UIHelper.formatSecondsTo_mm_ss(MathKt.roundToInt(chatMessageItem3.getWatchVideoDuration())) + " " + chatWatchVideoItemBinding.getRoot().getResources().getString(R.string.common_minutes_short));
            chatWatchVideoItemBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatchVideoViewHolder.bind$lambda$0$0$3(WatchVideoViewHolder.this, chatWatchVideoItemBinding, view);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$0(WatchVideoViewHolder watchVideoViewHolder) {
        Function1<Integer, Unit> onWatchVideoPlay = watchVideoViewHolder.adapter.getOnWatchVideoPlay();
        ChatMessageItem chatMessageItem = watchVideoViewHolder.item;
        Intrinsics.checkNotNull(chatMessageItem);
        onWatchVideoPlay.invoke(Integer.valueOf(chatMessageItem.getWatchVideoId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$1(ChatWatchVideoItemBinding chatWatchVideoItemBinding, final WatchVideoViewHolder watchVideoViewHolder) {
        chatWatchVideoItemBinding.playIcon.setVisibility(0);
        chatWatchVideoItemBinding.continueButton.setVisibility(0);
        if (chatWatchVideoItemBinding.getRoot().getContext() != null) {
            Button continueButton = chatWatchVideoItemBinding.continueButton;
            Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
            Button button = continueButton;
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            if (layoutParams != null) {
                Context context = chatWatchVideoItemBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.height = UIHelper.dip2px(context, 56.0f);
                button.setLayoutParams(layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        chatWatchVideoItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WatchVideoViewHolder.bind$lambda$0$0$1$1(WatchVideoViewHolder.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$1$1(WatchVideoViewHolder watchVideoViewHolder, View view) {
        Function1<Integer, Unit> onWatchVideoPlay = watchVideoViewHolder.adapter.getOnWatchVideoPlay();
        ChatMessageItem chatMessageItem = watchVideoViewHolder.item;
        Intrinsics.checkNotNull(chatMessageItem);
        onWatchVideoPlay.invoke(Integer.valueOf(chatMessageItem.getWatchVideoId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$2(WatchVideoViewHolder watchVideoViewHolder, View view) {
        Function1<Integer, Unit> onWatchVideoPlay = watchVideoViewHolder.adapter.getOnWatchVideoPlay();
        ChatMessageItem chatMessageItem = watchVideoViewHolder.item;
        Intrinsics.checkNotNull(chatMessageItem);
        onWatchVideoPlay.invoke(Integer.valueOf(chatMessageItem.getWatchVideoId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$3(WatchVideoViewHolder watchVideoViewHolder, final ChatWatchVideoItemBinding chatWatchVideoItemBinding, View view) {
        watchVideoViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(watchVideoViewHolder.getBindingAdapterPosition()));
        chatWatchVideoItemBinding.continueButton.setVisibility(4);
        chatWatchVideoItemBinding.continueButton.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WatchVideoViewHolder.bind$lambda$0$0$3$0(ChatWatchVideoItemBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$3$0(final ChatWatchVideoItemBinding chatWatchVideoItemBinding) {
        ValueAnimator duration = ValueAnimator.ofInt(chatWatchVideoItemBinding.continueButton.getMeasuredHeight(), 0).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                WatchVideoViewHolder.bind$lambda$0$0$3$0$0(ChatWatchVideoItemBinding.this, valueAnimator);
            }
        });
        Intrinsics.checkNotNull(duration);
        duration.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder$bind$lambda$0$0$3$0$$inlined$addListener$default$1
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
                ChatWatchVideoItemBinding.this.continueButton.setVisibility(8);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0$0$3$0$0(ChatWatchVideoItemBinding chatWatchVideoItemBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Button continueButton = chatWatchVideoItemBinding.continueButton;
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

    private final void hideComponents() {
        ChatWatchVideoItemBinding chatWatchVideoItemBinding = this.binding;
        chatWatchVideoItemBinding.playIcon.setVisibility(8);
        chatWatchVideoItemBinding.nameTextView.setVisibility(8);
        chatWatchVideoItemBinding.durationTextView.setVisibility(8);
        chatWatchVideoItemBinding.continueButton.setVisibility(8);
    }
}
