package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.content.res.Resources
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.AwardProgressComponentBinding
import com.lolaspeak.lolaspeak.databinding.AwardProgressItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
import java.util.List
import java.util.Locale
import kotlin.NoWhenBranchMatchedException
import kotlin.text.StringsKt
class AwardProgressComponent : ConstraintLayout {
    private var xi: ,
    fun AwardProgressComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun AwardProgressComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun AwardProgressComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: AwardProgressComponentBinding = AwardProgressComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        setBackgroundResource(R.drawable.bg_award_progress_gradient)
        inflate.awardProgressRecyclerView.setLayoutManager(LinearLayoutManager(context))
        inflate.awardProgressRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(UIHelper.dip2px(context, 24.0f), 0, false, 6, null))
    }
    fun AwardProgressViewHolder(awardProgressAdapter: AwardProgressAdapter, binding: AwardProgressItemBinding): public {
        super(binding.getRoot())
        this$0 = awardProgressAdapter
        binding = binding
    }
    fun bind(item: AchievementItem): Unit {
        int i
        String str
        String str2
        val awardLogo: ImageView = binding.awardLogo
        Intrinsics.checkNotNullExpressionValue(awardLogo, "awardLogo")
        DownloadImageTask.execute$default(DownloadImageTask(awardLogo), item.getImage(), null, 2, null)
        binding.awardLevel.setText(itemView.getResources().getString(R.string.achievements_level, Integer.valueOf(item.getLevel())))
        val awardProgress: GradientProgress = binding.awardProgress
        Intrinsics.checkNotNullExpressionValue(awardProgress, "awardProgress")
        GradientProgress.setProgress$default(awardProgress, 100 * item.getProgress(), 0L, null, 6, null)
        switch (WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]) {
        case 1:
        i = 0
        break
        case 2:
        i = R.string.achievements_lord_of_time_title
        break
        case 3:
        i = R.string.achievements_pronunciation_guru_title
        break
        case 4:
        i = R.string.achievements_speaking_master_title
        break
        case 5:
        i = R.string.achievements_streak_power_title
        break
        case 6:
        i = R.string.achievements_word_wizard_title
        break
        default:
        throw NoWhenBranchMatchedException()
        if (i != 0) {
        binding.awardKind.setText(itemView.getResources().getString(i))
        val resources: Resources = itemView.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        str = item.getTotalAmount() + DomExceptionUtils.SEPARATOR + item.getCurrentAmount()
        } else {
        str = item.getCurrentAmount() + DomExceptionUtils.SEPARATOR + item.getTotalAmount()
        val str3: String = str
        switch (WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]) {
        case 1:
        str2 = ""
        break
        case 2:
        val quantityString: String = itemView.getResources().getQuantityString(R.plurals.common_plural_minutes, item.getTotalAmount(), str3)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        str2 = itemView.getResources().getString(R.string.achievements_lord_of_time_result, quantityString)
        Intrinsics.checkNotNull(str2)
        break
        case 3:
        val quantityString2: String = itemView.getResources().getQuantityString(R.plurals.common_plural_phrases, item.getTotalAmount(), str3)
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)")
        str2 = itemView.getResources().getString(R.string.achievements_pronunciation_guru_result, quantityString2)
        Intrinsics.checkNotNull(str2)
        break
        case 4:
        val quantityString3: String = itemView.getResources().getQuantityString(R.plurals.common_plural_unique_words, item.getTotalAmount(), str3)
        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)")
        str2 = itemView.getResources().getString(R.string.achievements_speaking_master_result, quantityString3)
        Intrinsics.checkNotNull(str2)
        break
        case 5:
        val quantityString4: String = itemView.getResources().getQuantityString(R.plurals.common_plural_days, item.getTotalAmount(), str3)
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)")
        str2 = itemView.getResources().getString(R.string.achievements_streak_power_result, quantityString4)
        Intrinsics.checkNotNull(str2)
        break
        case 6:
        val string: String = itemView.getResources().getString(R.string.screen_words_progress_amount_learned)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val lowerCase: String = string.toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        str2 = str3 + " " + lowerCase
        break
        default:
        throw NoWhenBranchMatchedException()
        val spannableString: SpannableString = SpannableString(str2)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, str3, 0, false, 6, (Object) null)
        spannableString.setSpan(ForegroundColorSpan(-1), indexOf$default, str3.length() + indexOf$default, 33)
        binding.awardStats.setText(spannableString2, TextView.BufferType.SPANNABLE)
    }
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
