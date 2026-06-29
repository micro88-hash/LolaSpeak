package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import kotlin.text.StringsKt
class GoalsAchievedViewHolder {
    private var xi: ,
    private val binding: ChatGoalsAchievedItemBinding
    private var item: ChatMessageItem
    fun GoalsAchievedViewHolder(r3: ChatGoalsAchievedItemBinding, r4: ChatMessageAdapter): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: String = "adapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: FrameLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        r2.adapter = r4
        val r4: View = r2.itemView
        val r4: Context = r4.getContext()
        if (r4 == 0) goto L3a
        val r3: LinearLayout = r3.itemDataContainer
        val r4: BackgroundFactory = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
        val r2: View = r2.itemView
        val r2: Context = r2.getContext()
        val r0: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        val r2: Drawable = r4.chatInfoItem(r2)
        r3.setBackground(r2)
        L3a:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.GoalsAchievedViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatGoalsAchievedItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        binding.starsTextView.setText(trim((CharSequence) repeat("⭐ ", Math.max(item.getFreeSpeakingCompletedTasksCount(), 1))).toString())
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
        return
        binding.getRoot().postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        GoalsAchievedViewHolder.bind$lambda$0(GoalsAchievedViewHolder.this)
        }, 500L)
    }
}
