package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatMessageTextViewHolder.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/ChatMessageTextViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$EnabledStateChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatMessageTextItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatMessageTextItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bind", "", "hasVisibleButtons", "", "getHasVisibleButtons", "()Z", "setEnabledState", "enabled", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatMessageTextViewHolder extends ChatMessageAdapter.ChatItemViewHolder implements ChatMessageAdapter.EnabledStateChatItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatMessageTextItemBinding binding;
    private ChatMessageItem item;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ChatMessageTextViewHolder(final com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding r3, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r4) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.binding = r3
            r2.adapter = r4
            android.widget.ImageButton r4 = r3.favoritesButton
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda0 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda0
            r0.<init>()
            r4.setOnClickListener(r0)
            android.widget.ImageButton r4 = r3.translateButton
            com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda1 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r4.setOnTouchListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    static final void lambda$0$0(ChatMessageTextViewHolder chatMessageTextViewHolder, View view) {
        if (chatMessageTextViewHolder.adapter.getInteractionsEnabled()) {
            chatMessageTextViewHolder.adapter.getOnFavoritesClicked().invoke(Integer.valueOf(chatMessageTextViewHolder.getBindingAdapterPosition()));
        }
    }

    static final boolean lambda$0$1(ChatMessageTextViewHolder chatMessageTextViewHolder, ChatMessageTextItemBinding chatMessageTextItemBinding, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && chatMessageTextViewHolder.adapter.getInteractionsEnabled()) {
            chatMessageTextItemBinding.messageTextView.setVisibility(8);
            chatMessageTextItemBinding.translationTextView.setVisibility(0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            chatMessageTextItemBinding.messageTextView.setVisibility(0);
            chatMessageTextItemBinding.translationTextView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        ChatMessageTextItemBinding chatMessageTextItemBinding = this.binding;
        chatMessageTextItemBinding.messageTextView.setText(item.getText());
        chatMessageTextItemBinding.translationTextView.setText(item.getTranslation());
        float f = 1.0f;
        if (item.getCoverImage().length() > 0) {
            ShapeableImageView messageImage = chatMessageTextItemBinding.messageImage;
            Intrinsics.checkNotNullExpressionValue(messageImage, "messageImage");
            DownloadImageTask.execute$default(new DownloadImageTask(messageImage), item.getCoverImage(), false, null, 4, null);
            chatMessageTextItemBinding.messageImageContainer.setVisibility(0);
            FrameLayout messageImageContainer = chatMessageTextItemBinding.messageImageContainer;
            Intrinsics.checkNotNullExpressionValue(messageImageContainer, "messageImageContainer");
            FrameLayout frameLayout = messageImageContainer;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            if (item.getTranslation().length() <= 0 && !item.getShowFavorites()) {
                f = 0.0f;
            }
            layoutParams3.horizontalBias = f;
            frameLayout.setLayoutParams(layoutParams2);
        } else {
            chatMessageTextItemBinding.messageImage.setImageResource(R.color.transparent);
            chatMessageTextItemBinding.messageImageContainer.setVisibility(8);
            FrameLayout messageImageContainer2 = chatMessageTextItemBinding.messageImageContainer;
            Intrinsics.checkNotNullExpressionValue(messageImageContainer2, "messageImageContainer");
            FrameLayout frameLayout2 = messageImageContainer2;
            ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
            if (layoutParams4 != null) {
                ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                layoutParams5.horizontalBias = 1.0f;
                frameLayout2.setLayoutParams(layoutParams5);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        chatMessageTextItemBinding.translateButton.setVisibility(item.getTranslation().length() == 0 ? 8 : 0);
        chatMessageTextItemBinding.favoritesButton.setVisibility(item.getShowFavorites() ? 0 : 8);
        chatMessageTextItemBinding.textMessageContainer.setBackgroundResource(item.getPartnerMessageTheme().getBackgroundRes());
        ConstraintLayout textMessageContainer = chatMessageTextItemBinding.textMessageContainer;
        Intrinsics.checkNotNullExpressionValue(textMessageContainer, "textMessageContainer");
        ConstraintLayout constraintLayout = textMessageContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), getHasVisibleButtons() ? this.adapter.getDp64() : this.adapter.getDp16());
        int dp96 = (!item.getShowFavorites() || item.getTranslation().length() <= 0) ? this.adapter.getDp96() : this.adapter.getDp160();
        chatMessageTextItemBinding.messageTextView.setMinimumWidth(dp96);
        chatMessageTextItemBinding.translationTextView.setMinimumWidth(dp96);
        setEnabledState(this.adapter.getIsEnabled());
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
            return;
        }
        this.binding.getRoot().postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ChatMessageTextViewHolder.bind$lambda$1(ChatMessageTextViewHolder.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(ChatMessageTextViewHolder chatMessageTextViewHolder) {
        chatMessageTextViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(chatMessageTextViewHolder.getBindingAdapterPosition()));
    }

    private final boolean getHasVisibleButtons() {
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem == null || !chatMessageItem.getShowFavorites()) {
            ChatMessageItem chatMessageItem2 = this.item;
            String translation = chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null;
            if (translation == null || translation.length() == 0) {
                ChatMessageItem chatMessageItem3 = this.item;
                String coverImage = chatMessageItem3 != null ? chatMessageItem3.getCoverImage() : null;
                if (coverImage == null || coverImage.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.EnabledStateChatItemViewHolder
    public void setEnabledState(boolean enabled) {
        this.binding.favoritesButton.setAlpha(enabled ? 0.5f : 0.25f);
        this.binding.translateButton.setAlpha(enabled ? 0.5f : 0.25f);
    }
}
