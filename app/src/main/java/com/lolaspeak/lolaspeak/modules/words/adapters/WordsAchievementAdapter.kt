package com.lolaspeak.lolaspeak.modules.words.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.WordsAchievementsItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class WordsAchievementAdapter {
    private var xi: ,
    fun WordsAchievementAdapter(): public {
        this(null, 1, 0 == true ? 1 : 0)
    }
    fun WordsAchievementAdapter(onItemClicked: Function1<AchievementItem, Unit>): public {
        super(AchievementsDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsAchievementsItemBinding = WordsAchievementsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return AchievementViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: AchievementItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)")
        ((AchievementViewHolder) holder).bind(item)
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
        if (it.next().getCompletedFraction() < 1.0f) {
        break
        i++
        if (i == -1 || i == 0) {
        return 0
        return i - 1
    }
    fun AchievementViewHolder(wordsAchievementAdapter: WordsAchievementAdapter, binding: WordsAchievementsItemBinding): public {
        super(binding.getRoot())
        this$0 = wordsAchievementAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = binding.progressBackgroundView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.normalTextInput(context, 5.0f, 1.0f))
    }
    fun bind(item: AchievementItem): Unit {
        val view: View = itemView
        val wordsAchievementAdapter: WordsAchievementAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        WordsAchievementAdapter.AchievementViewHolder.bind$lambda$0(AchievementItem.this, this, wordsAchievementAdapter, view2)
        })
        val wordsAchievementsItemBinding: WordsAchievementsItemBinding = binding
        val achievementLogo: ImageView = wordsAchievementsItemBinding.achievementLogo
        Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo")
        DownloadImageTask.execute$default(DownloadImageTask(achievementLogo), item.getImage(), null, 2, null)
        wordsAchievementsItemBinding.inProgressText.setVisibility(8)
        wordsAchievementsItemBinding.inProgressImage.setVisibility(8)
        wordsAchievementsItemBinding.completedImage.setVisibility(8)
        wordsAchievementsItemBinding.progressBackgroundView.setVisibility(8)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()]
        if (i == 1) {
        wordsAchievementsItemBinding.slash.setVisibility(8)
        wordsAchievementsItemBinding.achievementTotal.setVisibility(8)
        wordsAchievementsItemBinding.achievementCurrent.setVisibility(0)
        wordsAchievementsItemBinding.achievementCurrent.setText(String.valueOf(item.getTotalAmount()))
        return
        if (i != 2) {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        wordsAchievementsItemBinding.slash.setVisibility(8)
        wordsAchievementsItemBinding.achievementCurrent.setVisibility(8)
        wordsAchievementsItemBinding.achievementTotal.setVisibility(0)
        wordsAchievementsItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()))
        return
        wordsAchievementsItemBinding.slash.setVisibility(0)
        wordsAchievementsItemBinding.achievementCurrent.setVisibility(0)
        wordsAchievementsItemBinding.achievementCurrent.setText(String.valueOf(item.getCompletedAmount()))
        wordsAchievementsItemBinding.achievementTotal.setVisibility(0)
        wordsAchievementsItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()))
        wordsAchievementsItemBinding.inProgressText.setVisibility(0)
        wordsAchievementsItemBinding.inProgressImage.setVisibility(0)
        wordsAchievementsItemBinding.completedImage.setVisibility(0)
        wordsAchievementsItemBinding.progressBackgroundView.setVisibility(0)
        val f: Float = 10000
        val roundToInt: Int = MathKt.roundToInt(item.getCompletedFraction() * f)
        wordsAchievementsItemBinding.inProgressImage.setImageLevel(MathKt.roundToInt(item.getInProgressFraction() * f) + roundToInt)
        wordsAchievementsItemBinding.completedImage.setImageLevel(roundToInt)
    }
    private var itemView: View
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: AchievementItem, newItem: AchievementItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
