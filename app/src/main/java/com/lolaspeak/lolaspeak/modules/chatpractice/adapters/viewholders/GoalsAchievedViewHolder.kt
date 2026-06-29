package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders;

import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: GoalsAchievedViewHolder.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/viewholders/GoalsAchievedViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter$ChatItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ChatGoalsAchievedItemBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/ChatGoalsAchievedItemBinding;Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GoalsAchievedViewHolder extends ChatMessageAdapter.ChatItemViewHolder {
    private final ChatMessageAdapter adapter;
    private final ChatGoalsAchievedItemBinding binding;
    private ChatMessageItem item;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GoalsAchievedViewHolder(com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding r3, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter r4) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.widget.FrameLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.binding = r3
            r2.adapter = r4
            android.view.View r4 = r2.itemView
            android.content.Context r4 = r4.getContext()
            if (r4 == 0) goto L3a
            android.widget.LinearLayout r3 = r3.itemDataContainer
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r4 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r2 = r2.itemView
            android.content.Context r2 = r2.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            android.graphics.drawable.Drawable r2 = r4.chatInfoItem(r2)
            r3.setBackground(r2)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.GoalsAchievedViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter.ChatItemViewHolder
    public void bind(ChatMessageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.binding.starsTextView.setText(StringsKt.trim((CharSequence) StringsKt.repeat("⭐ ", Math.max(item.getFreeSpeakingCompletedTasksCount(), 1))).toString());
        ChatMessageItem chatMessageItem = this.item;
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
            return;
        }
        this.binding.getRoot().postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.GoalsAchievedViewHolder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GoalsAchievedViewHolder.bind$lambda$0(GoalsAchievedViewHolder.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(GoalsAchievedViewHolder goalsAchievedViewHolder) {
        goalsAchievedViewHolder.adapter.getOnMessagePlaybackCompleted().invoke(Integer.valueOf(goalsAchievedViewHolder.getBindingAdapterPosition()));
    }
}
