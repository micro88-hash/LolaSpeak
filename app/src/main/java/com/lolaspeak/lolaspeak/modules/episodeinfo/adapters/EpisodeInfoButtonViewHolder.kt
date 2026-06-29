package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters

import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.StringRandomizer
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
class EpisodeInfoButtonViewHolder {
    private var xi: ,
    private val binding: EpisodeInfoRecyclerRowBinding
    private var expandable: Boolean
    private var expanded: Boolean
    private var item: EpisodeInfoItem
    private val normalBackground: Drawable
    fun EpisodeInfoButtonViewHolder(binding: EpisodeInfoRecyclerRowBinding): public {
        super(binding.getRoot())
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        activeBackground = BackgroundFactory.highlightedButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun configure(item: EpisodeInfoItem): Unit {
        Context context
        int i
        Context context2
        int i2
        String random
        String str
        String random2
        int i3
        int i4
        item = item
        val episodeInfoRecyclerRowBinding: EpisodeInfoRecyclerRowBinding = binding
        episodeInfoRecyclerRowBinding.progressPercentPreview.setText("")
        episodeInfoRecyclerRowBinding.progressPercent.setText("")
        episodeInfoRecyclerRowBinding.progress.setProgress(0)
        expandable = item.getState() != EpisodeInfoItem.ButtonState.DISABLED
        episodeInfoRecyclerRowBinding.icon.setImageResource(item.getType().getIcon())
        episodeInfoRecyclerRowBinding.icon.setColorFilter(ContextCompat.getColor(episodeInfoRecyclerRowBinding.getRoot().getContext(), item.getState().getTitleColor()))
        episodeInfoRecyclerRowBinding.titleLabel.setText(episodeInfoRecyclerRowBinding.getRoot().getResources().getString(item.getType().getTitle()))
        episodeInfoRecyclerRowBinding.titleLabel.setTextColor(ContextCompat.getColor(episodeInfoRecyclerRowBinding.getRoot().getContext(), item.getState().getTitleColor()))
        episodeInfoRecyclerRowBinding.chevron.setVisibility(expandable ? 0 : 8)
        episodeInfoRecyclerRowBinding.container.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodeInfoButtonViewHolder.configure$lambda$0$0(EpisodeInfoButtonViewHolder.this, view)
        })
        val percent: Integer = item.getPercent()
        if (percent != null) {
        val intValue: Int = percent.intValue()
        val resources: Resources = episodeInfoRecyclerRowBinding.getRoot().getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        val sb: String = (ResourcesExtKt.isRtl(resources) ? StringBuilder("%").append(intValue) : StringBuilder().append(intValue).append("%")).toString()
        episodeInfoRecyclerRowBinding.progressPercentPreview.setText(sb)
        episodeInfoRecyclerRowBinding.progressPercent.setText(sb)
        episodeInfoRecyclerRowBinding.progress.setProgress(intValue)
        if (item.getType() == EpisodeInfoItem.ButtonType.TIPS && item.getState() != EpisodeInfoItem.ButtonState.DISABLED) {
        val tipsCount: Integer = item.getTipsCount()
        if ((tipsCount != null ? tipsCount.intValue() : 0) > 0) {
        val textView: TextView = episodeInfoRecyclerRowBinding.progressPercentPreview
        val resources2: Resources = episodeInfoRecyclerRowBinding.getRoot().getResources()
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)")
        textView.setText(ResourcesExtKt.isRtl(resources2) ? item.getTipsCount() + DomExceptionUtils.SEPARATOR + item.getTipsWithProgress() : item.getTipsWithProgress() + DomExceptionUtils.SEPARATOR + item.getTipsCount())
        val textView2: TextView = episodeInfoRecyclerRowBinding.progressPercentPreview
        val percent2: Integer = item.getPercent()
        if ((percent2 != null ? percent2.intValue() : 0) >= 80 || item.getType() != EpisodeInfoItem.ButtonType.ACTION) {
        context = episodeInfoRecyclerRowBinding.getRoot().getContext()
        i = R.color.text_label07
        } else {
        context = episodeInfoRecyclerRowBinding.getRoot().getContext()
        i = R.color.warnings_red
        textView2.setTextColor(context.getColor(i))
        val textView3: TextView = episodeInfoRecyclerRowBinding.progressPercent
        val percent3: Integer = item.getPercent()
        if ((percent3 != null ? percent3.intValue() : 0) >= 80 || item.getType() != EpisodeInfoItem.ButtonType.ACTION) {
        context2 = episodeInfoRecyclerRowBinding.getRoot().getContext()
        i2 = R.color.text_label01
        } else {
        context2 = episodeInfoRecyclerRowBinding.getRoot().getContext()
        i2 = R.color.warnings_red
        textView3.setTextColor(context2.getColor(i2))
        if (item.getPercent() == null) {
        episodeInfoRecyclerRowBinding.descriptionActive.setText(episodeInfoRecyclerRowBinding.getRoot().getResources().getString(item.getType().getDefaultDescription()))
        episodeInfoRecyclerRowBinding.descriptionCompleted.setText("")
        } else {
        episodeInfoRecyclerRowBinding.descriptionActive.setText("")
        val textView4: TextView = episodeInfoRecyclerRowBinding.descriptionCompleted
        if (item.getType() == EpisodeInfoItem.ButtonType.PRONUNCIATION) {
        if (item.getPercent().intValue() < 30) {
        random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_1))
        } else if (item.getPercent().intValue() < 70) {
        random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_2))
        } else {
        random2 = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.screen_pronunciation_score_text_level_3))
        str = random2
        } else {
        if (item.getPercent().intValue() < 80) {
        if (item.getType() == EpisodeInfoItem.ButtonType.TRAINING) {
        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_practice_failure))
        } else {
        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_oscar_failure))
        } else if (item.getType() == EpisodeInfoItem.ButtonType.TRAINING) {
        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_practice_success))
        } else {
        random = StringRandomizer.getRandom(episodeInfoRecyclerRowBinding.getRoot().getResources().getStringArray(R.array.episode_info_oscar_success))
        str = random
        textView4.setText(str)
        episodeInfoRecyclerRowBinding.status.setImageResource(item.getState().getIcon())
        episodeInfoRecyclerRowBinding.topLine.setVisibility(item.getType() == EpisodeInfoItem.ButtonType.TRAINING ? 8 : 0)
        episodeInfoRecyclerRowBinding.bottomLine.setVisibility(item.getType() != EpisodeInfoItem.ButtonType.ACTION ? 0 : 8)
        val view: View = episodeInfoRecyclerRowBinding.topLine
        if (item.getState() == EpisodeInfoItem.ButtonState.COMPLETED) {
        if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.COMPLETED) {
        i3 = R.color.interface_int01
        } else if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getPrevItemState() == EpisodeInfoItem.ButtonState.ENABLED) {
        i3 = R.color.dark_blue_border_solid
        } else {
        i3 = R.color.semitransparent_blue_grey
        } else if (item.getState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getState() == EpisodeInfoItem.ButtonState.ENABLED) {
        if (item.getPrevItemState() == EpisodeInfoItem.ButtonState.DISABLED) {
        i3 = R.color.semitransparent_blue_grey
        } else {
        i3 = R.color.dark_blue_border_solid
        } else {
        i3 = R.color.semitransparent_blue_grey
        view.setBackgroundResource(i3)
        val view2: View = episodeInfoRecyclerRowBinding.bottomLine
        if (item.getState() == EpisodeInfoItem.ButtonState.COMPLETED) {
        if (item.getNextItemState() == EpisodeInfoItem.ButtonState.COMPLETED) {
        i4 = R.color.interface_int01
        } else if (item.getNextItemState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getNextItemState() == EpisodeInfoItem.ButtonState.ENABLED) {
        i4 = R.color.dark_blue_border_solid
        } else {
        i4 = R.color.semitransparent_blue_grey
        } else if (item.getState() == EpisodeInfoItem.ButtonState.ACTIVE || item.getState() == EpisodeInfoItem.ButtonState.ENABLED) {
        if (item.getNextItemState() == EpisodeInfoItem.ButtonState.DISABLED) {
        i4 = R.color.semitransparent_blue_grey
        } else {
        i4 = R.color.dark_blue_border_solid
        } else {
        i4 = R.color.semitransparent_blue_grey
        view2.setBackgroundResource(i4)
        episodeInfoRecyclerRowBinding.backgroundImage.setImageResource(item.getType().getBackgroundImage())
        changeExpandState(item.getState() == EpisodeInfoItem.ButtonState.ACTIVE)
        val i5: Int = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()]
        if (i5 == 1) {
        episodeInfoRecyclerRowBinding.container.setBackgroundResource(R.drawable.bg_episode_info_disabled)
        } else if (i5 == 2) {
        episodeInfoRecyclerRowBinding.container.setBackground(normalBackground)
        } else if (i5 == 3) {
        episodeInfoRecyclerRowBinding.container.setBackground(activeBackground)
        } else {
        if (i5 != 4) {
        throw NoWhenBranchMatchedException()
        episodeInfoRecyclerRowBinding.container.setBackground(normalBackground)
        episodeInfoRecyclerRowBinding.arrowIcon.setImageResource(item.getState().getArrowIcon())
        if (item.getType() == EpisodeInfoItem.ButtonType.TIPS) {
        episodeInfoRecyclerRowBinding.getRoot().setId(999)
        } else {
        episodeInfoRecyclerRowBinding.getRoot().setId(0)
    }
    fun changeExpandState(r5: Boolean): Unit {
        /*
        r4 = this
        val r0: Boolean = r4.expandable
        if (r0 != 0) goto L6
        if (r5 != 0) goto La
        L6:
        val r0: EpisodeInfoItem = r4.item
        if (r0 != 0) goto Lb
        La:
        return
        Lb:
        r4.expanded = r5
        val r5: EpisodeInfoRecyclerRowBinding = r4.binding
        val r0: LinearLayout = r5.expandedInfo
        val r1: Boolean = r4.expanded
        r2 = 0
        r3 = 8
        if (r1 == 0) goto L1a
        r1 = r2
        goto L1b
        L1a:
        r1 = r3
        L1b:
        r0.setVisibility(r1)
        val r0: ImageView = r5.backgroundImage
        val r1: Boolean = r4.expanded
        if (r1 == 0) goto L31
        val r1: EpisodeInfoItem = r4.item
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        val r1: Integer = r1.getPercent()
        if (r1 != 0) goto L31
        r1 = r2
        goto L32
        L31:
        r1 = r3
        L32:
        r0.setVisibility(r1)
        val r0: TextView = r5.descriptionActive
        val r1: Boolean = r4.expanded
        if (r1 == 0) goto L48
        val r1: EpisodeInfoItem = r4.item
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        val r1: Integer = r1.getPercent()
        if (r1 != 0) goto L48
        r1 = r2
        goto L49
        L48:
        r1 = r3
        L49:
        r0.setVisibility(r1)
        val r0: TextView = r5.progressPercentPreview
        val r1: Boolean = r4.expanded
        if (r1 != 0) goto L6a
        val r1: EpisodeInfoItem = r4.item
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        val r1: Integer = r1.getPercent()
        if (r1 != 0) goto L68
        val r1: EpisodeInfoItem = r4.item
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        val r1: Integer = r1.getTipsCount()
        if (r1 == 0) goto L6a
        L68:
        r1 = r2
        goto L6b
        L6a:
        r1 = r3
        L6b:
        r0.setVisibility(r1)
        val r0: FrameLayout = r5.progressContainer
        val r1: Boolean = r4.expanded
        if (r1 == 0) goto L80
        val r1: EpisodeInfoItem = r4.item
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        val r1: Integer = r1.getPercent()
        if (r1 == 0) goto L80
        goto L81
        L80:
        r2 = r3
        L81:
        r0.setVisibility(r2)
        val r5: ImageView = r5.chevron
        val r4: Boolean = r4.expanded
        if (r4 == 0) goto L8d
        r4 = 1127481344(0x43340000, float:180.0)
        goto L8e
        L8d:
        r4 = 0
        L8e:
        r5.setRotation(r4)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoButtonViewHolder.changeExpandState(boolean):void")
    }
}
