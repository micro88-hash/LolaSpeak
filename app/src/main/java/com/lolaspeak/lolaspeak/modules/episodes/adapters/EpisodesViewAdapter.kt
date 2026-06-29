package com.lolaspeak.lolaspeak.modules.episodes.adapters

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.databinding.EpisodesRecyclerRowBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.episodes.adapters.EpisodesViewAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreview
import com.lolaspeak.lolaspeak.networking.model.episodes.EpisodePreviewProgress
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.math.MathKt
class EpisodesViewAdapter {
    private var k: ,
    private val TYPE_ITEM: Int
    private var mData: CourseData
    private var onClick: Unit>
    private var onLockedItemClick: Unit>
    private val onMoreClick: Function0<Unit>
    fun getItemViewType(position: Int): Int {
        val position: return == 0 ? 0 : 1
    }
    fun EpisodesViewAdapter(mData: CourseData, onClick: Function1<Integer, Unit>, onLockedItemClick: Function2<Integer, String, Unit>, onMoreClick: Function0<Unit>): public {
        mData = mData
        onClick = onClick
        onLockedItemClick = onLockedItemClick
        onMoreClick = onMoreClick
    }
    fun updateData(data: CourseData): Unit {
        mData = data
        notifyDataSetChanged()
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: EpisodesRecyclerHeaderBinding = EpisodesRecyclerHeaderBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return HeaderViewHolder(this, inflate)
        val inflate2: EpisodesRecyclerRowBinding = EpisodesRecyclerRowBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return ItemViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        if (holder instanceof ItemViewHolder) {
        ((ItemViewHolder) holder).bind()
        } else if (holder instanceof HeaderViewHolder) {
        ((HeaderViewHolder) holder).bind()
    }
    fun getItemCount(): Int {
        return mData.getEpisodes().size() + 1
    }
    fun ItemViewHolder(episodesViewAdapter: EpisodesViewAdapter, binding: EpisodesRecyclerRowBinding): public {
        super(binding.getRoot())
        this$0 = episodesViewAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        disabledBackground = BackgroundFactory.secondaryButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
        if (itemView.getContext() != null) {
        val frameLayout: FrameLayout = binding.nextButton
        val backgroundFactory3: BackgroundFactory = BackgroundFactory.INSTANCE
        val context3: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)")
        frameLayout.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null))
    }
    fun bind(): Unit {
        boolean z
        boolean z2
        val bindingAdapterPosition: Int = getBindingAdapterPosition()
        val i: Int = bindingAdapterPosition - 1
        reset()
        initialize(this$0.mData.getEpisodes().get(i), i, i == this$0.mData.getNextEpisodePosition())
        val available: Boolean = this$0.mData.getEpisodes().get(i).getAvailable()
        val available2: Boolean = i < this$0.mData.getEpisodes().size() - 1 ? this$0.mData.getEpisodes().get(bindingAdapterPosition).getAvailable() : false
        val z3: Boolean = i == 0
        if (i == this$0.mData.getEpisodes().size() - 1) {
        z = available2
        z2 = true
        } else {
        z = available2
        z2 = false
        configureNumericLine(bindingAdapterPosition, z3, z2, available, z)
    }
    fun reset(): Unit {
        val context: Context = binding.getRoot().getContext()
        if (context != null) {
        binding.getRoot().setEnabled(false)
        binding.episodeRowBackground.setEnabled(false)
        binding.episodeRowBackground.setBackground(disabledBackground)
        binding.episodeProgressIconsView.clean()
        binding.episodePoster.setImageResource(0)
        binding.episodeTitle.setText("")
        binding.episodeDuration.setText("")
        binding.episodeTitle.setTextColor(context.getColor(R.color.text_label04))
        binding.getRoot().setEnabled(false)
    }
    fun initialize(episode: EpisodePreview, position: Int, isNext: Boolean): Unit {
        if (episode.getAvailable()) {
        binding.episodeRowBackground.setEnabled(true)
        binding.episodeRowBackground.setBackground(normalBackground)
        val progress: EpisodePreviewProgress = episode.getProgress()
        if (progress == null) {
        binding.episodeProgressIconsView.activate(false, null, false, false)
        } else {
        binding.episodeProgressIconsView.activate(progress.getTrainingQuality() != null, progress.getOscarQuality() != null ? Integer.valueOf((int) progress.getOscarQuality().floatValue()) : null, progress.getPronunciationQuality() != null, progress.getTipsPassed() >= episode.getTipsCount())
        val context: Context = binding.getRoot().getContext()
        if (context != null) {
        binding.episodeTitle.setTextColor(context.getColor(R.color.text_label01))
        val root: ConstraintLayout = binding.getRoot()
        val episodesViewAdapter: EpisodesViewAdapter = this$0
        root.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodesViewAdapter.ItemViewHolder.initialize$lambda$0(EpisodesViewAdapter.this, position, view)
        })
        val nextButton: FrameLayout = binding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        nextButton.setVisibility(isNext ? 0 : 8)
        } else {
        binding.episodeRowBackground.setEnabled(false)
        binding.episodeRowBackground.setBackground(disabledBackground)
        val root2: ConstraintLayout = binding.getRoot()
        val episodesViewAdapter2: EpisodesViewAdapter = this$0
        root2.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodesViewAdapter.ItemViewHolder.initialize$lambda$1(EpisodesViewAdapter.this, position, episode, view)
        })
        binding.nextButton.setVisibility(8)
        binding.getRoot().setEnabled(true)
        val episodePoster: ImageView = binding.episodePoster
        Intrinsics.checkNotNullExpressionValue(episodePoster, "episodePoster")
        DownloadImageTask(episodePoster).execute(episode.getCover(), null)
        binding.episodeTitle.setText(episode.getName())
        binding.episodeDuration.setText(UIHelper.formatSecondsTo_mm_ss(MathKt.roundToInt(episode.getDuration())) + " " + itemView.getResources().getString(R.string.common_minutes_short))
        binding.episodeProgressIconsView.setTipsAreAvailable(episode.getTipsCount() > 0)
    }
    fun HeaderViewHolder(episodesViewAdapter: EpisodesViewAdapter, binding: EpisodesRecyclerHeaderBinding): public {
        super(binding.getRoot())
        this$0 = episodesViewAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val textView: TextView = binding.moreAboutCourseButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        textView.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f))
    }
    fun bind(): Unit {
        val coursePoster: ImageView = binding.coursePoster
        Intrinsics.checkNotNullExpressionValue(coursePoster, "coursePoster")
        DownloadImageTask(coursePoster).execute(this$0.mData.getOverviewCoverImage_375_280(), null)
        val courseTitleImage: ImageView = binding.courseTitleImage
        Intrinsics.checkNotNullExpressionValue(courseTitleImage, "courseTitleImage")
        DownloadImageTask(courseTitleImage).execute(this$0.mData.getOverviewTitleImage_280_120(), null)
        val textView: TextView = binding.moreAboutCourseButton
        val episodesViewAdapter: EpisodesViewAdapter = this$0
        textView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodesViewAdapter.HeaderViewHolder.bind$lambda$0(EpisodesViewAdapter.this, view)
        })
    }
}
