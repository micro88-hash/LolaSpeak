package com.lolaspeak.lolaspeak.modules.journey.adapters

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.facebook.share.internal.ShareConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneyLargeItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyNormalItemViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitNewViewBinding
import com.lolaspeak.lolaspeak.databinding.JourneyUnitViewBinding
import com.lolaspeak.lolaspeak.extensions.DateExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemState
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemTrailType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Date
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
class JourneyItemsAdapter {
    private var xi: ,
    private val TYPE_NORMAL_ITEM: Int
    private val TYPE_UNIT: Int
    private val TYPE_UNIT_NEW: Int
    private val onFilterClick: Function0<Unit>
    private var onItemClick: Unit>
    private val player: ExoPlayer
    fun JourneyItemsAdapter(exoPlayer: ExoPlayer, onItemClick: Function1<JourneyItem, Unit>, onFilterClick: Function0<Unit>): public {
        super(JourneyItemDiffCallBack())
        player = exoPlayer
        onItemClick = onItemClick
        onFilterClick = onFilterClick
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 0) {
        val inflate: JourneyUnitViewBinding = JourneyUnitViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return JourneyUnitViewHolder(this, inflate)
        if (viewType == 1) {
        val inflate2: JourneyUnitNewViewBinding = JourneyUnitNewViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return JourneyNewUnitViewHolder(this, inflate2)
        if (viewType == 3) {
        val inflate3: JourneyLargeItemViewBinding = JourneyLargeItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return JourneyLargeItemViewHolder(this, inflate3)
        val inflate4: JourneyNormalItemViewBinding = JourneyNormalItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return JourneyNormalItemViewHolder(this, inflate4)
    }
    fun getItemViewType(position: Int): Int {
        val journeyItem: JourneyItem = getCurrentList().get(position)
        if (journeyItem.getType() == JourneyItemType.UNIT) {
        return 0
        if (journeyItem.getType() == JourneyItemType.UNIT_NEW) {
        return 1
        if (journeyItem.getState() == JourneyItemState.CURRENT || journeyItem.getState() == JourneyItemState.LOCKED) {
        return ((journeyItem.getLargePreviewVideo().length() > 0 && journeyItem.getLargePreviewImage().length() > 0) || journeyItem.getType() == JourneyItemType.PHRASES || journeyItem.getType() == JourneyItemType.FREE_SPEAKING || journeyItem.getType() == JourneyItemType.WORDS || journeyItem.getType() == JourneyItemType.WORDS_IN_PROGRESS) ? 3 : 2
        return 2
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: JourneyItem = getItem(position)
        if (holder instanceof JourneyUnitViewHolder) {
        Intrinsics.checkNotNull(item)
        ((JourneyUnitViewHolder) holder).bind(item)
        return
        if (holder instanceof JourneyNewUnitViewHolder) {
        Intrinsics.checkNotNull(item)
        ((JourneyNewUnitViewHolder) holder).bind(item)
        } else if (holder instanceof JourneyNormalItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((JourneyNormalItemViewHolder) holder).bind(item)
        } else if (holder instanceof JourneyLargeItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((JourneyLargeItemViewHolder) holder).bind(item)
    }
    fun onViewRecycled(holder: ViewHolder): Unit {
        super.onViewRecycled(holder)
        if (holder instanceof JourneyLargeItemViewHolder) {
        ((JourneyLargeItemViewHolder) holder).stopLockedContentTimer()
    }
    fun playCoverVideo(textureView: TextureView, uri: Uri): Unit {
        stopCoverVideo()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setVideoTextureView(textureView)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.setMediaItem(MediaItem.fromUri(uri))
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.prepare()
        val exoPlayer4: ExoPlayer = player
        if (exoPlayer4 != null) {
        exoPlayer4.play()
    }
    fun stopCoverVideo(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
    }
    fun JourneyUnitViewHolder(journeyItemsAdapter: JourneyItemsAdapter, binding: JourneyUnitViewBinding): public {
        super(binding.getRoot())
        this$0 = journeyItemsAdapter
        binding = binding
    }
    fun bind(item: JourneyItem): Unit {
        int dip2px
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val journeyUnitViewBinding: JourneyUnitViewBinding = binding
        if (item.getUnitNumber() == 1 && item.getSectionNumber() == 1) {
        journeyUnitViewBinding.lineView.setVisibility(8)
        journeyUnitViewBinding.trailImageView.setVisibility(8)
        } else {
        journeyUnitViewBinding.lineView.setVisibility(0)
        val lineView: ImageView = journeyUnitViewBinding.lineView
        Intrinsics.checkNotNullExpressionValue(lineView, "lineView")
        val imageView: ImageView = lineView
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
        dip2px = UIHelper.dip2px(context, 65.0f)
        } else {
        dip2px = UIHelper.dip2px(context, 88.0f)
        layoutParams.height = dip2px
        imageView.setLayoutParams(layoutParams)
        journeyUnitViewBinding.trailImageView.setVisibility(item.getTrailType() == JourneyItemTrailType.TO_RIGHT ? 0 : 8)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        journeyUnitViewBinding.unitTextView.setText("Unit " + item.getUnitNumber())
        journeyUnitViewBinding.unitTextView.setTextColor(context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getSectionNumber())))
        if (item.getState() == JourneyItemState.FUTURE) {
        journeyUnitViewBinding.lineView.setImageResource(R.drawable.journey_unit_line_locked)
        } else {
        journeyUnitViewBinding.lineView.setImageResource(R.drawable.journey_unit_line_available)
    }
    fun JourneyNewUnitViewHolder(journeyItemsAdapter: JourneyItemsAdapter, binding: JourneyUnitNewViewBinding): public {
        super(binding.getRoot())
        this$0 = journeyItemsAdapter
        binding = binding
    }
    fun bind(item: JourneyItem): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val journeyUnitNewViewBinding: JourneyUnitNewViewBinding = binding
        val journeyItemsAdapter: JourneyItemsAdapter = this$0
        if (item.getUnitNumber() == 1) {
        journeyUnitNewViewBinding.topLineView.setVisibility(8)
        } else {
        journeyUnitNewViewBinding.topLineView.setVisibility(0)
        journeyUnitNewViewBinding.unitNumberTextView.setText(String.valueOf(item.getUnitNumber()))
        journeyUnitNewViewBinding.unitNameTextView.setText(item.getUnitName())
        if (item.getState() == JourneyItemState.FUTURE) {
        journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_line_locked)
        journeyUnitNewViewBinding.topLineView.setImageResource(R.drawable.journey_item_line_locked)
        journeyUnitNewViewBinding.bottomLineView.setImageResource(R.drawable.journey_item_line_locked)
        journeyUnitNewViewBinding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label04))
        journeyUnitNewViewBinding.unitNumberTextView.setBackgroundResource(R.drawable.journey_unit_ring_locked)
        journeyUnitNewViewBinding.unitNameTextView.setTextColor(context.getColor(R.color.text_label04))
        } else {
        if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
        journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_curve_right_available)
        } else {
        journeyUnitNewViewBinding.trailImageView.setImageResource(R.drawable.journey_item_line_available)
        journeyUnitNewViewBinding.topLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getTopLineResource(item.getSectionNumber()))
        journeyUnitNewViewBinding.bottomLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getBottomLineResource(item.getSectionNumber()))
        journeyUnitNewViewBinding.unitNumberTextView.setTextColor(context.getColor(R.color.text_label01))
        journeyUnitNewViewBinding.unitNumberTextView.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getUnitRingResource(item.getSectionNumber()))
        journeyUnitNewViewBinding.unitNameTextView.setTextColor(context.getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getSectionNumber())))
        journeyUnitNewViewBinding.changeFilterButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneyItemsAdapter.JourneyNewUnitViewHolder.bind$lambda$0$0(JourneyItemsAdapter.this, view)
        })
        if (item.getShowChangeFilter()) {
        journeyUnitNewViewBinding.noLessonsTextView.setVisibility(0)
        journeyUnitNewViewBinding.changeFilterButton.setVisibility(0)
        val trailImageView: ImageView = journeyUnitNewViewBinding.trailImageView
        Intrinsics.checkNotNullExpressionValue(trailImageView, "trailImageView")
        val imageView: ImageView = trailImageView
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = UIHelper.dip2px(context, 2.0f)
        layoutParams.height = UIHelper.dip2px(context, 48.0f)
        imageView.setLayoutParams(layoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        } else {
        journeyUnitNewViewBinding.noLessonsTextView.setVisibility(8)
        journeyUnitNewViewBinding.changeFilterButton.setVisibility(8)
        val trailImageView2: ImageView = journeyUnitNewViewBinding.trailImageView
        Intrinsics.checkNotNullExpressionValue(trailImageView2, "trailImageView")
        val imageView2: ImageView = trailImageView2
        val layoutParams2: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.width = -2
        layoutParams2.height = -2
        imageView2.setLayoutParams(layoutParams2)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        if (item.getTrailType() == JourneyItemTrailType.TO_RIGHT) {
        journeyUnitNewViewBinding.trailImageView.setVisibility(8)
        } else {
        journeyUnitNewViewBinding.trailImageView.setVisibility(0)
    }
    fun JourneyNormalItemViewHolder(journeyItemsAdapter: JourneyItemsAdapter, binding: JourneyNormalItemViewBinding): public {
        super(binding.getRoot())
        this$0 = journeyItemsAdapter
        binding = binding
    }
    fun JourneyLargeItemViewHolder(journeyItemsAdapter: JourneyItemsAdapter, binding: JourneyLargeItemViewBinding): public {
        super(binding.getRoot())
        this$0 = journeyItemsAdapter
        binding = binding
        timer = CountDownTimerHelper()
        if (itemView.getContext() != null) {
        val linearLayout: LinearLayout = binding.startButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        linearLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: JourneyItem): Unit {
        val view: View = itemView
        val journeyItemsAdapter: JourneyItemsAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        JourneyItemsAdapter.JourneyLargeItemViewHolder.bind$lambda$0(JourneyItemsAdapter.this, item, view2)
        })
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 14.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 75.0f)
        val journeyLargeItemViewBinding: JourneyLargeItemViewBinding = binding
        val journeyItemsAdapter2: JourneyItemsAdapter = this$0
        journeyLargeItemViewBinding.trailImageView.setVisibility(item.getTrailType() == JourneyItemTrailType.NONE ? 8 : 0)
        journeyLargeItemViewBinding.itemImageView.setScaleType(ImageView.ScaleType.CENTER_CROP)
        val itemImageView: ImageView = journeyLargeItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView")
        val imageView: ImageView = itemImageView
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.topMargin = 0
        imageView.setLayoutParams(marginLayoutParams)
        if (item.getType() == JourneyItemType.PHRASES) {
        val videoTexture: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture")
        val textureView: TextureView = videoTexture
        val layoutParams2: LayoutParams = textureView.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        val marginLayoutParams3: MarginLayoutParams = marginLayoutParams2
        marginLayoutParams3.setMarginStart(dip2px)
        marginLayoutParams3.setMarginEnd(dip2px)
        marginLayoutParams3.topMargin = dip2px
        marginLayoutParams3.bottomMargin = dip2px
        textureView.setLayoutParams(marginLayoutParams2)
        journeyLargeItemViewBinding.itemImageView.setImageResource(R.color.transparent)
        val build: Uri = Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.pronunciation_cover_video)).build()
        val videoTexture2: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture2, "videoTexture")
        Intrinsics.checkNotNull(build)
        journeyItemsAdapter2.playCoverVideo(videoTexture2, build)
        } else if (item.getType() == JourneyItemType.WORDS || item.getType() == JourneyItemType.WORDS_IN_PROGRESS) {
        val videoTexture3: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture3, "videoTexture")
        val textureView2: TextureView = videoTexture3
        val layoutParams3: LayoutParams = textureView2.getLayoutParams()
        if (layoutParams3 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams4: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3
        val marginLayoutParams5: MarginLayoutParams = marginLayoutParams4
        marginLayoutParams5.setMarginStart(dip2px)
        marginLayoutParams5.setMarginEnd(dip2px)
        marginLayoutParams5.topMargin = dip2px
        marginLayoutParams5.bottomMargin = dip2px
        textureView2.setLayoutParams(marginLayoutParams4)
        journeyLargeItemViewBinding.itemImageView.setImageResource(R.color.transparent)
        val build2: Uri = Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.words_cover_video)).build()
        val videoTexture4: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture4, "videoTexture")
        Intrinsics.checkNotNull(build2)
        journeyItemsAdapter2.playCoverVideo(videoTexture4, build2)
        } else if (item.getType() == JourneyItemType.FREE_SPEAKING) {
        journeyLargeItemViewBinding.itemImageView.setScaleType(ImageView.ScaleType.FIT_CENTER)
        val itemImageView2: ImageView = journeyLargeItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView2, "itemImageView")
        val imageView2: ImageView = itemImageView2
        val layoutParams4: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams4 != null) {
        val marginLayoutParams6: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4
        marginLayoutParams6.topMargin = dip2px2
        imageView2.setLayoutParams(marginLayoutParams6)
        val videoTexture5: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture5, "videoTexture")
        val textureView3: TextureView = videoTexture5
        val layoutParams5: LayoutParams = textureView3.getLayoutParams()
        if (layoutParams5 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams7: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5
        val marginLayoutParams8: MarginLayoutParams = marginLayoutParams7
        marginLayoutParams8.setMarginStart(0)
        marginLayoutParams8.setMarginEnd(0)
        marginLayoutParams8.topMargin = 0
        marginLayoutParams8.bottomMargin = 0
        textureView3.setLayoutParams(marginLayoutParams7)
        journeyItemsAdapter2.stopCoverVideo()
        val itemImageView3: ImageView = journeyLargeItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView3, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView3), item.getLargePreviewImage(), null, 2, null)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        } else {
        val videoTexture6: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture6, "videoTexture")
        val textureView4: TextureView = videoTexture6
        val layoutParams6: LayoutParams = textureView4.getLayoutParams()
        if (layoutParams6 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams9: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6
        val marginLayoutParams10: MarginLayoutParams = marginLayoutParams9
        marginLayoutParams10.setMarginStart(0)
        marginLayoutParams10.setMarginEnd(0)
        marginLayoutParams10.topMargin = 0
        marginLayoutParams10.bottomMargin = 0
        textureView4.setLayoutParams(marginLayoutParams9)
        val itemImageView4: ImageView = journeyLargeItemViewBinding.itemImageView
        Intrinsics.checkNotNullExpressionValue(itemImageView4, "itemImageView")
        DownloadImageTask.execute$default(DownloadImageTask(itemImageView4), item.getLargePreviewImage(), false, null, 4, null)
        val videoTexture7: TextureView = journeyLargeItemViewBinding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture7, "videoTexture")
        journeyItemsAdapter2.playCoverVideo(videoTexture7, Uri.parse(item.getLargePreviewVideo()))
        journeyLargeItemViewBinding.typeTextView.setText(item.getType().getTitleTextRes())
        journeyLargeItemViewBinding.typeTextView.setTextColor(context.getColor(item.getType().getTitleColorRes()))
        journeyLargeItemViewBinding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.getType().getIcon24Res(), 0, 0, 0)
        timer.setOnTickListener(Function4() {                     override // kotlin.jvm.functions.Function4
        Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Unit bind$lambda$1$6
        bind$lambda$1$6 = JourneyItemsAdapter.JourneyLargeItemViewHolder.bind$lambda$1$6(JourneyLargeItemViewBinding.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue())
        return bind$lambda$1$6
        })
        if (item.getState() == JourneyItemState.LOCKED) {
        journeyLargeItemViewBinding.startButtonLockIcon.setVisibility(0)
        journeyLargeItemViewBinding.startButtonText.setText(R.string.screen_journey_unlock)
        journeyLargeItemViewBinding.timerTextView.setVisibility(0)
        timer.start(DateExtKt.getStartOfDay(DateExtKt.getTomorrow(Date())).getTime() - System.currentTimeMillis(), 1800000L)
        } else {
        journeyLargeItemViewBinding.startButtonLockIcon.setVisibility(8)
        journeyLargeItemViewBinding.startButtonText.setText(R.string.personalizing_button_start)
        journeyLargeItemViewBinding.timerTextView.setVisibility(8)
        stopLockedContentTimer()
        if (getBindingAdapterPosition() == 1 && item.getSectionNumber() == 1) {
        journeyLargeItemViewBinding.starsImage.setVisibility(0)
        journeyLargeItemViewBinding.completionsText.setVisibility(0)
        return
        } else {
        journeyLargeItemViewBinding.starsImage.setVisibility(8)
        journeyLargeItemViewBinding.completionsText.setVisibility(8)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
    }
    fun stopLockedContentTimer(): Unit {
        timer.stop()
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: JourneyItem, newItem: JourneyItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
