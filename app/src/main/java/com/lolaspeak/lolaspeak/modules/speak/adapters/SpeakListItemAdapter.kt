package com.lolaspeak.lolaspeak.modules.speak.adapters

import android.content.Context
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.CourseSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.PronunciationSpeakListItemBinding
import com.lolaspeak.lolaspeak.databinding.ReadingChatSpeakListItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SpeakListItemAdapter {
    private var xi: ,
    fun SpeakListItemAdapter(onItemClicked: Function1<SpeakListItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == SpeakPracticeType.FREE_SPEAKING.ordinal()) {
        val inflate: FreeSpeakingSpeakListItemBinding = FreeSpeakingSpeakListItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FreeSpeakingItemViewHolder(this, inflate)
        if (viewType == SpeakPracticeType.READING_CHATS.ordinal()) {
        val inflate2: ReadingChatSpeakListItemBinding = ReadingChatSpeakListItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return ReadingChatItemViewHolder(this, inflate2)
        if (viewType == SpeakPracticeType.EXPERIENCES.ordinal()) {
        val inflate3: CourseSpeakListItemBinding = CourseSpeakListItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return CourseItemViewHolder(this, inflate3)
        if (viewType == SpeakPracticeType.PRONUNCIATION.ordinal()) {
        val inflate4: PronunciationSpeakListItemBinding = PronunciationSpeakListItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return PronunciationItemViewHolder(this, inflate4)
        throw IllegalArgumentException()
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SpeakListItem = getItem(position)
        if (holder instanceof FreeSpeakingItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((FreeSpeakingItemViewHolder) holder).bind(item)
        return
        if (holder instanceof ReadingChatItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((ReadingChatItemViewHolder) holder).bind(item)
        } else if (holder instanceof CourseItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((CourseItemViewHolder) holder).bind(item)
        } else if (holder instanceof PronunciationItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((PronunciationItemViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return getCurrentList().get(position).getType().ordinal()
    }
    fun FreeSpeakingItemViewHolder(speakListItemAdapter: SpeakListItemAdapter, binding: FreeSpeakingSpeakListItemBinding): public {
        super(binding.getRoot())
        this$0 = speakListItemAdapter
        binding = binding
    }
    fun ReadingChatItemViewHolder(speakListItemAdapter: SpeakListItemAdapter, binding: ReadingChatSpeakListItemBinding): public {
        super(binding.getRoot())
        this$0 = speakListItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = binding.backgroundView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.normalTextInput(context, 44.0f, 1.0f))
    }
    fun CourseItemViewHolder(speakListItemAdapter: SpeakListItemAdapter, binding: CourseSpeakListItemBinding): public {
        super(binding.getRoot())
        this$0 = speakListItemAdapter
        binding = binding
    }
    fun PronunciationItemViewHolder(speakListItemAdapter: SpeakListItemAdapter, binding: PronunciationSpeakListItemBinding): public {
        super(binding.getRoot())
        this$0 = speakListItemAdapter
        binding = binding
    }
    fun bind(item: SpeakListItem): Unit {
        val view: View = itemView
        val speakListItemAdapter: SpeakListItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        SpeakListItemAdapter.PronunciationItemViewHolder.bind$lambda$0(SpeakListItemAdapter.this, item, view2)
        })
        val coverImage: ShapeableImageView = binding.coverImage
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage")
        DownloadImageTask.execute$default(DownloadImageTask(coverImage), item.getCoverImage(), null, 2, null)
        binding.titleLabel.setText(item.getTitle())
        val completedIcon: View = binding.completedIcon
        Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon")
        completedIcon.setVisibility(item.getCompleted() && item.getAvailable() ? 0 : 8)
        val lockedIcon: View = binding.lockedIcon
        Intrinsics.checkNotNullExpressionValue(lockedIcon, "lockedIcon")
        lockedIcon.setVisibility(item.getAvailable() ? 8 : 0)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SpeakListItem, newItem: SpeakListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
