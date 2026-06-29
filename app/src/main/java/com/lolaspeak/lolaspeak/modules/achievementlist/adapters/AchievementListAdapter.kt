package com.lolaspeak.lolaspeak.modules.achievementlist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.AchievementListItemBinding
import com.lolaspeak.lolaspeak.databinding.AchievementSeeMoreItemBinding
import com.lolaspeak.lolaspeak.databinding.LoscarAwardsListItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
import kotlin.text.StringsKt
class AchievementListAdapter {
    private var xi: ,
    private val TYPE_ITEM_LOSCAR_AWARD: Int
    private val TYPE_ITEM_SEE_MORE: Int
    private val centerItems: Boolean
    private var onItemClicked: Unit>
    private var onSeeMoreClicked: Unit>
    fun AchievementListAdapter(): public {
        this(null, null, false, 7, null)
    }
    fun AchievementListAdapter(onSeeMoreClicked: Function1<AchievementKind, Unit>, onItemClicked: Function1<AchievementItem, Unit>, z: Boolean): public {
        super(AchievementsDiffCallBack())
        onSeeMoreClicked = onSeeMoreClicked
        onItemClicked = onItemClicked
        centerItems = z
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 0) {
        val inflate: LoscarAwardsListItemBinding = LoscarAwardsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return LoscarAwardsViewHolder(this, inflate)
        if (viewType == 1) {
        val inflate2: AchievementListItemBinding = AchievementListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return AchievementViewHolder(this, inflate2)
        val inflate3: AchievementSeeMoreItemBinding = AchievementSeeMoreItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return SeeMoreItemViewHolder(this, inflate3)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        if (holder instanceof LoscarAwardsViewHolder) {
        val item: AchievementItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)")
        ((LoscarAwardsViewHolder) holder).bind(item)
        } else if (holder instanceof AchievementViewHolder) {
        val item2: AchievementItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item2, "getItem(...)")
        ((AchievementViewHolder) holder).bind(item2)
        } else if (holder instanceof SeeMoreItemViewHolder) {
        val item3: AchievementItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item3, "getItem(...)")
        ((SeeMoreItemViewHolder) holder).bind(item3)
    }
    fun getItemViewType(position: Int): Int {
        if (getCurrentList().get(position).isSeeMoreItem()) {
        return 2
        return getCurrentList().get(position).getKind() == AchievementKind.LOSCAR_AWARDS ? 0 : 1
    }
    fun getInProgressItemPosition(): Int {
        val currentList: List<AchievementItem> = getCurrentList()
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)")
        val it: Iterator<AchievementItem> = currentList.iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        if (it.next().getProgress() < 1.0f) {
        break
        i++
        if (i == -1 || i == 0) {
        return 0
        return i - 1
    }
    fun SeeMoreItemViewHolder(achievementListAdapter: AchievementListAdapter, binding: AchievementSeeMoreItemBinding): public {
        super(binding.getRoot())
        this$0 = achievementListAdapter
        binding = binding
    }
    fun LoscarAwardsViewHolder(achievementListAdapter: AchievementListAdapter, binding: LoscarAwardsListItemBinding): public {
        super(binding.getRoot())
        this$0 = achievementListAdapter
        binding = binding
        if (achievementListAdapter.centerItems) {
        binding.getRoot().getLayoutParams().width = -1
    }
    fun bind(item: AchievementItem): Unit {
        val view: View = itemView
        val achievementListAdapter: AchievementListAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        AchievementListAdapter.LoscarAwardsViewHolder.bind$lambda$0(AchievementListAdapter.LoscarAwardsViewHolder.this, achievementListAdapter, item, view2)
        })
        binding.loscarProgress.setImageLevel(MathKt.roundToInt(item.getProgress() * 10000))
        val courseLogo: ImageView = binding.courseLogo
        Intrinsics.checkNotNullExpressionValue(courseLogo, "courseLogo")
        DownloadImageTask.execute$default(DownloadImageTask(courseLogo), item.getImage(), null, 2, null)
    }
    fun AchievementViewHolder(achievementListAdapter: AchievementListAdapter, binding: AchievementListItemBinding): public {
        super(binding.getRoot())
        this$0 = achievementListAdapter
        binding = binding
        if (achievementListAdapter.centerItems) {
        binding.getRoot().getLayoutParams().width = -1
        if (itemView.getContext() != null) {
        val view: View = binding.progressBackgroundView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.normalTextInput(context, 6.0f, 1.0f))
    }
    fun bind(item: AchievementItem): Unit {
        int i
        float progress
        val view: View = itemView
        val achievementListAdapter: AchievementListAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        AchievementListAdapter.AchievementViewHolder.bind$lambda$0(AchievementItem.this, this, achievementListAdapter, view2)
        })
        val achievementListItemBinding: AchievementListItemBinding = binding
        val achievementLogo: ImageView = achievementListItemBinding.achievementLogo
        Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo")
        DownloadImageTask.execute$default(DownloadImageTask(achievementLogo), item.getImage(), null, 2, null)
        if (item.getKind() == AchievementKind.UNSPEAKABLE) {
        val textView: TextView = achievementListItemBinding.achievementUnit
        val string: String = itemView.getResources().getString(R.string.screen_words_progress_amount_learned)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val lowerCase: String = string.toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        textView.setText(lowerCase)
        } else {
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]
        if (i2 == 1) {
        i = R.plurals.common_plural_minutes
        } else if (i2 == 2) {
        i = R.plurals.common_plural_phrases
        } else if (i2 == 3) {
        i = R.plurals.common_plural_words
        } else {
        i = i2 != 4 ? 0 : R.plurals.common_plural_days
        if (i != 0) {
        val textView2: TextView = achievementListItemBinding.achievementUnit
        val quantityString: String = itemView.getResources().getQuantityString(i, (item.getCurrentAmount() == 0 || item.getState() == AchievementState.COMPLETED) ? item.getTotalAmount() : 100, "")
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        textView2.setText(trim((CharSequence) quantityString).toString())
        val achievementProgress: GradientProgress = achievementListItemBinding.achievementProgress
        Intrinsics.checkNotNullExpressionValue(achievementProgress, "achievementProgress")
        val i3: Int = WhenMappings.$EnumSwitchMapping$1[item.getState().ordinal()]
        if (i3 != 1) {
        progress = i3 != 2 ? 0.0f : 100.0f
        } else {
        progress = item.getProgress() * 100
        GradientProgress.setProgress$default(achievementProgress, progress, 0L, null, 6, null)
        val i4: Int = WhenMappings.$EnumSwitchMapping$1[item.getState().ordinal()]
        if (i4 == 1) {
        if (item.getCurrentAmount() > 0) {
        achievementListItemBinding.slash.setVisibility(0)
        achievementListItemBinding.achievementCurrent.setVisibility(0)
        achievementListItemBinding.achievementCurrent.setText(String.valueOf(item.getCurrentAmount()))
        achievementListItemBinding.achievementTotal.setVisibility(0)
        achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()))
        return
        achievementListItemBinding.slash.setVisibility(8)
        achievementListItemBinding.achievementCurrent.setVisibility(8)
        achievementListItemBinding.achievementTotal.setVisibility(0)
        achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()))
        return
        if (i4 == 2) {
        achievementListItemBinding.slash.setVisibility(8)
        achievementListItemBinding.achievementTotal.setVisibility(8)
        achievementListItemBinding.achievementCurrent.setVisibility(0)
        achievementListItemBinding.achievementCurrent.setText(String.valueOf(item.getTotalAmount()))
        return
        if (i4 != 3) {
        throw NoWhenBranchMatchedException()
        achievementListItemBinding.slash.setVisibility(8)
        achievementListItemBinding.achievementCurrent.setVisibility(8)
        achievementListItemBinding.achievementTotal.setVisibility(0)
        achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()))
    }
    private var itemView: View
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr2: Array<Int>
}
