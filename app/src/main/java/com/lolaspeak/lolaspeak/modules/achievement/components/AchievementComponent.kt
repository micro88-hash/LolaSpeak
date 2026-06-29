package com.lolaspeak.lolaspeak.modules.achievement.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.util.Property
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AchievementComponentBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
class AchievementComponent : ConstraintLayout {
    private var xi: ,
    private var onShareClickListener: Function0<Unit>
    private var starImageAnimator: ObjectAnimator
    fun AchievementComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun AchievementComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun AchievementComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: AchievementComponentBinding = AchievementComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        inflate.shareAchievementButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AchievementComponent._init_$lambda$1(AchievementComponent.this, view)
        })
    }
    private var function0: Function0<Unit>
    fun showShareButton(show: Boolean): Unit {
        binding.shareAchievementButton.setVisibility(show ? 0 : 8)
    }
    fun showTitle(isNewAchievement: Boolean): Unit {
        if (isNewAchievement) {
        binding.congratulationsText.setVisibility(0)
        binding.congratulationsSubtitle.setVisibility(0)
        binding.awardEarnedText.setVisibility(8)
        } else {
        binding.congratulationsText.setVisibility(8)
        binding.congratulationsSubtitle.setVisibility(8)
        binding.awardEarnedText.setVisibility(0)
    }
    fun setLogo(image: String): Unit {
        val achievementLogo: ImageView = binding.achievementLogo
        Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo")
        DownloadImageTask.execute$default(DownloadImageTask(achievementLogo), image, null, 2, null)
    }
    fun setLogo(resId: Int): Unit {
        binding.achievementLogo.setImageResource(resId)
    }
    fun setKind(kind: AchievementKind): Unit {
        val i: Int = 0
        binding.achievementKindText.setVisibility(0)
        binding.courseLogo.setVisibility(8)
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
        case 1:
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
        binding.achievementKindText.setText(getResources().getString(i))
        } else {
        binding.achievementKindText.setVisibility(8)
    }
    fun setLevel(level: Int): Unit {
        binding.achievementLevelText.setVisibility(0)
        binding.courseLogo.setVisibility(8)
        binding.achievementLevelText.setText(getResources().getString(R.string.achievements_level, Integer.valueOf(level)))
    }
    fun setCourseLogo(image: String): Unit {
        binding.achievementKindText.setVisibility(8)
        binding.achievementLevelText.setVisibility(8)
        binding.courseLogo.setVisibility(0)
        val courseLogo: ImageView = binding.courseLogo
        Intrinsics.checkNotNullExpressionValue(courseLogo, "courseLogo")
        DownloadImageTask.execute$default(DownloadImageTask(courseLogo), image, null, 2, null)
    }
    fun setResult(kind: AchievementKind, totalAmount: Int): Unit {
        String str
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
        case 1:
        str = ""
        break
        case 2:
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_minutes, totalAmount, Integer.valueOf(totalAmount))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        str = getResources().getString(R.string.achievements_lord_of_time_result, quantityString)
        Intrinsics.checkNotNull(str)
        break
        case 3:
        val quantityString2: String = getResources().getQuantityString(R.plurals.common_plural_phrases, totalAmount, Integer.valueOf(totalAmount))
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)")
        str = getResources().getString(R.string.achievements_pronunciation_guru_result, quantityString2)
        Intrinsics.checkNotNull(str)
        break
        case 4:
        val quantityString3: String = getResources().getQuantityString(R.plurals.common_plural_unique_words, totalAmount, Integer.valueOf(totalAmount))
        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)")
        str = getResources().getString(R.string.achievements_speaking_master_result, quantityString3)
        Intrinsics.checkNotNull(str)
        break
        case 5:
        val quantityString4: String = getResources().getQuantityString(R.plurals.common_plural_days, totalAmount, Integer.valueOf(totalAmount))
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)")
        str = getResources().getString(R.string.achievements_streak_power_result, quantityString4)
        Intrinsics.checkNotNull(str)
        break
        case 6:
        str = getResources().getQuantityString(R.plurals.common_plural_words_learned, totalAmount, Integer.valueOf(totalAmount))
        Intrinsics.checkNotNull(str)
        break
        default:
        throw NoWhenBranchMatchedException()
        binding.achievementResultText.setText(str)
    }
    fun setResult(resId: Int): Unit {
        binding.achievementResultText.setText(resId)
    }
    fun setOnShareClickListener(listener: Function0<Unit>): Unit {
        onShareClickListener = listener
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
        starImageAnimator = null
    }
}
