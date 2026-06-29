package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramTopicItemBinding
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FreeSpeakingProgramItemAdapter {
    private var xi: ,
    fun FreeSpeakingProgramItemAdapter(onItemSelected: Function1<FreeSpeakingProgramItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FreeSpeakingProgramTopicItemBinding = FreeSpeakingProgramTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingProgramItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(freeSpeakingProgramItemAdapter: FreeSpeakingProgramItemAdapter, binding: FreeSpeakingProgramTopicItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingProgramItemAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = backgroundFactory.secondaryButton(context, 24.0f, 1.0f)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        currentBackground = backgroundFactory2.highlightedButton(context2, 24.0f, 1.0f)
    }
    fun bind(item: FreeSpeakingProgramItem): Unit {
        val context: Context = binding.getRoot().getContext()
        if (context == null) {
        return
        val freeSpeakingProgramTopicItemBinding: FreeSpeakingProgramTopicItemBinding = binding
        val freeSpeakingProgramItemAdapter: FreeSpeakingProgramItemAdapter = this$0
        freeSpeakingProgramTopicItemBinding.clickableArea.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingProgramItemAdapter.ViewHolder.bind$lambda$0$0(FreeSpeakingProgramItemAdapter.this, item, view)
        })
        val topicImage: ShapeableImageView = freeSpeakingProgramTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage, "topicImage")
        DownloadImageTask.execute$default(DownloadImageTask(topicImage), item.getImage(), null, 2, null)
        freeSpeakingProgramTopicItemBinding.topicDescription.setText(item.getDescription())
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setDashCount(item.getGoalsCount())
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()]
        if (i == 1) {
        freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true)
        freeSpeakingProgramTopicItemBinding.getRoot().setBackground(normalBackground)
        val topicImage2: ShapeableImageView = freeSpeakingProgramTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage2, "topicImage")
        ImageViewExtKt.grayScale(topicImage2, false)
        freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        val arrowIcon: View = freeSpeakingProgramTopicItemBinding.arrowIcon
        Intrinsics.checkNotNullExpressionValue(arrowIcon, "arrowIcon")
        arrowIcon.setVisibility(8)
        val topicGoalsProgress: DashedCircularProgressView = freeSpeakingProgramTopicItemBinding.topicGoalsProgress
        Intrinsics.checkNotNullExpressionValue(topicGoalsProgress, "topicGoalsProgress")
        topicGoalsProgress.setVisibility(0)
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setProgress(item.getGoalsPassed())
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setAlpha(1.0f)
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setBgGradientColorsRes(R.color.text_label02, R.color.text_label02)
        val topicGoalsStar: View = freeSpeakingProgramTopicItemBinding.topicGoalsStar
        Intrinsics.checkNotNullExpressionValue(topicGoalsStar, "topicGoalsStar")
        topicGoalsStar.setVisibility(0)
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setAlpha(1.0f)
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundTintList(null)
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundResource(item.getGoalsPassed() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02)
        val lockIcon: View = freeSpeakingProgramTopicItemBinding.lockIcon
        Intrinsics.checkNotNullExpressionValue(lockIcon, "lockIcon")
        lockIcon.setVisibility(8)
        return
        if (i == 2) {
        freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true)
        freeSpeakingProgramTopicItemBinding.getRoot().setBackground(currentBackground)
        val topicImage3: ShapeableImageView = freeSpeakingProgramTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage3, "topicImage")
        ImageViewExtKt.grayScale(topicImage3, false)
        freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        val arrowIcon2: View = freeSpeakingProgramTopicItemBinding.arrowIcon
        Intrinsics.checkNotNullExpressionValue(arrowIcon2, "arrowIcon")
        arrowIcon2.setVisibility(0)
        val topicGoalsProgress2: DashedCircularProgressView = freeSpeakingProgramTopicItemBinding.topicGoalsProgress
        Intrinsics.checkNotNullExpressionValue(topicGoalsProgress2, "topicGoalsProgress")
        topicGoalsProgress2.setVisibility(8)
        val topicGoalsStar2: View = freeSpeakingProgramTopicItemBinding.topicGoalsStar
        Intrinsics.checkNotNullExpressionValue(topicGoalsStar2, "topicGoalsStar")
        topicGoalsStar2.setVisibility(8)
        val lockIcon2: View = freeSpeakingProgramTopicItemBinding.lockIcon
        Intrinsics.checkNotNullExpressionValue(lockIcon2, "lockIcon")
        lockIcon2.setVisibility(8)
        return
        if (i != 3) {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true)
        freeSpeakingProgramTopicItemBinding.getRoot().setBackground(normalBackground)
        val topicImage4: ShapeableImageView = freeSpeakingProgramTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage4, "topicImage")
        ImageViewExtKt.grayScale(topicImage4, true)
        freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label04))
        val arrowIcon3: View = freeSpeakingProgramTopicItemBinding.arrowIcon
        Intrinsics.checkNotNullExpressionValue(arrowIcon3, "arrowIcon")
        arrowIcon3.setVisibility(8)
        val topicGoalsProgress3: DashedCircularProgressView = freeSpeakingProgramTopicItemBinding.topicGoalsProgress
        Intrinsics.checkNotNullExpressionValue(topicGoalsProgress3, "topicGoalsProgress")
        topicGoalsProgress3.setVisibility(8)
        val topicGoalsStar3: View = freeSpeakingProgramTopicItemBinding.topicGoalsStar
        Intrinsics.checkNotNullExpressionValue(topicGoalsStar3, "topicGoalsStar")
        topicGoalsStar3.setVisibility(8)
        val lockIcon3: View = freeSpeakingProgramTopicItemBinding.lockIcon
        Intrinsics.checkNotNullExpressionValue(lockIcon3, "lockIcon")
        lockIcon3.setVisibility(0)
        return
        freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(false)
        freeSpeakingProgramTopicItemBinding.getRoot().setBackground(normalBackground)
        val topicImage5: ShapeableImageView = freeSpeakingProgramTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage5, "topicImage")
        ImageViewExtKt.grayScale(topicImage5, true)
        freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label04))
        val arrowIcon4: View = freeSpeakingProgramTopicItemBinding.arrowIcon
        Intrinsics.checkNotNullExpressionValue(arrowIcon4, "arrowIcon")
        arrowIcon4.setVisibility(8)
        val topicGoalsProgress4: DashedCircularProgressView = freeSpeakingProgramTopicItemBinding.topicGoalsProgress
        Intrinsics.checkNotNullExpressionValue(topicGoalsProgress4, "topicGoalsProgress")
        topicGoalsProgress4.setVisibility(0)
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setProgress(0)
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setAlpha(0.1f)
        freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setBgGradientColorsRes(R.color.text_label01, R.color.text_label01)
        val topicGoalsStar4: View = freeSpeakingProgramTopicItemBinding.topicGoalsStar
        Intrinsics.checkNotNullExpressionValue(topicGoalsStar4, "topicGoalsStar")
        topicGoalsStar4.setVisibility(0)
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setAlpha(0.1f)
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.text_label01))
        freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundResource(R.drawable.ic_star_24_label02)
        val lockIcon4: View = freeSpeakingProgramTopicItemBinding.lockIcon
        Intrinsics.checkNotNullExpressionValue(lockIcon4, "lockIcon")
        lockIcon4.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FreeSpeakingProgramItem, newItem: FreeSpeakingProgramItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
