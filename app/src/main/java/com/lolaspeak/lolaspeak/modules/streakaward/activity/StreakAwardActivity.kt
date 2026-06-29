package com.lolaspeak.lolaspeak.modules.streakaward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.util.Property
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStreakAwardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.StreakAwardConfigurator
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouterInput
import kotlin.NoWhenBranchMatchedException
class StreakAwardActivity : LocalizedActivity implements StreakAwardActivityInput {
    private var xi: ,
    private val STREAK_AWARD_CONTINUE_ACTION: String
    private val STREAK_AWARD_TYPE: String
    private var binding: ActivityStreakAwardBinding
    private var interactor: StreakAwardInteractorInput
    private var router: StreakAwardRouterInput
    private var starImageAnimator: ObjectAnimator
    private var mv: 3,
    private var iArr: Array<Int>
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityStreakAwardBinding = ActivityStreakAwardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val streakAwardInteractorInput: StreakAwardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        StreakAwardConfigurator.INSTANCE.configure(this)
        configureView()
        val streakAwardInteractorInput2: StreakAwardInteractorInput = interactor
        if (streakAwardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        streakAwardInteractorInput = streakAwardInteractorInput2
        streakAwardInteractorInput.initialize()
    }
    fun configure(interactor: StreakAwardInteractorInput, router: StreakAwardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityStreakAwardBinding: ActivityStreakAwardBinding = binding
        val activityStreakAwardBinding2: ActivityStreakAwardBinding = null
        if (activityStreakAwardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding = null
        activityStreakAwardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StreakAwardActivity.configureView$lambda$0(StreakAwardActivity.this, view)
        })
        val activityStreakAwardBinding3: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding3 = null
        activityStreakAwardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityStreakAwardBinding4: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding2 = activityStreakAwardBinding4
        activityStreakAwardBinding2.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StreakAwardActivity.configureView$lambda$1(StreakAwardActivity.this, view)
        })
    }
    private var streakAwardInteractorInput: StreakAwardInteractorInput
    private var streakAwardInteractorInput: StreakAwardInteractorInput
    fun close(): Unit {
        val streakAwardRouterInput: StreakAwardRouterInput = router
        if (streakAwardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        streakAwardRouterInput = null
        streakAwardRouterInput.close()
    }
    fun displayStreakDay(goal: Int): Unit {
        val activityStreakAwardBinding: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding = null
        activityStreakAwardBinding.streakDayText.setText(String.valueOf(goal))
    }
    fun displayStarImage(visible: Boolean): Unit {
        val activityStreakAwardBinding: ActivityStreakAwardBinding = null
        if (visible) {
        val activityStreakAwardBinding2: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding2 = null
        activityStreakAwardBinding2.starImage.setVisibility(0)
        val activityStreakAwardBinding3: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding3
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(activityStreakAwardBinding.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        return
        val activityStreakAwardBinding4: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding4
        activityStreakAwardBinding.starImage.setVisibility(8)
    }
    fun displayGiftText(type: StreaksReachedGoalType, count: Int): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[type.ordinal()]
        val activityStreakAwardBinding: ActivityStreakAwardBinding = null
        if (i == 1) {
        val activityStreakAwardBinding2: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding2
        activityStreakAwardBinding.giftTextView.setText(R.string.achievements_streak_exclusive_content_unlocked)
        return
        if (i == 2) {
        val activityStreakAwardBinding3: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding3
        activityStreakAwardBinding.giftTextView.setText(R.string.achievements_streak_new_icon_unlocked)
        return
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        val quantityString: String = getResources().getQuantityString(R.plurals.achievements_plural_streak_freezes, count, Integer.valueOf(count))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val activityStreakAwardBinding4: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding4
        activityStreakAwardBinding.giftTextView.setText(quantityString)
    }
    fun displayGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int): Unit {
        int i
        int i2
        val i3: Int = WhenMappings.$EnumSwitchMapping$0[type.ordinal()]
        val activityStreakAwardBinding: ActivityStreakAwardBinding = null
        if (i3 == 1) {
        val activityStreakAwardBinding2: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding2 = null
        activityStreakAwardBinding2.giftImageView.setImageResource(R.drawable.ic_gift_video)
        val activityStreakAwardBinding3: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding3
        val giftImageView: ShapeableImageView = activityStreakAwardBinding.giftImageView
        Intrinsics.checkNotNullExpressionValue(giftImageView, "giftImageView")
        val shapeableImageView: ShapeableImageView = giftImageView
        val layoutParams: LayoutParams = shapeableImageView.getLayoutParams()
        if (layoutParams != null) {
        val streakAwardActivity: StreakAwardActivity = this
        layoutParams.width = UIHelper.dip2px(streakAwardActivity, 250.0f)
        layoutParams.height = UIHelper.dip2px(streakAwardActivity, 100.0f)
        shapeableImageView.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        if (i3 != 2) {
        if (i3 != 3) {
        throw NoWhenBranchMatchedException()
        val activityStreakAwardBinding4: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding4
        val shapeableImageView2: ShapeableImageView = activityStreakAwardBinding.giftImageView
        if (count == 1) {
        i2 = R.drawable.ic_freeze_one
        } else if (count == 2) {
        i2 = R.drawable.ic_freeze_two
        } else {
        i2 = R.drawable.ic_freeze_three
        shapeableImageView2.setImageResource(i2)
        return
        if (AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
        i = AppIconSelectorHelper.INSTANCE.getIconData(iconId).getIconResource()
        } else {
        i = R.drawable.icon_lola_unknown
        val activityStreakAwardBinding5: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding5 = null
        activityStreakAwardBinding5.giftImageView.setImageResource(i)
        val activityStreakAwardBinding6: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakAwardBinding = activityStreakAwardBinding6
        val giftImageView2: ShapeableImageView = activityStreakAwardBinding.giftImageView
        Intrinsics.checkNotNullExpressionValue(giftImageView2, "giftImageView")
        val shapeableImageView3: ShapeableImageView = giftImageView2
        val layoutParams2: LayoutParams = shapeableImageView3.getLayoutParams()
        if (layoutParams2 != null) {
        val streakAwardActivity2: StreakAwardActivity = this
        layoutParams2.width = UIHelper.dip2px(streakAwardActivity2, 100.0f)
        layoutParams2.height = UIHelper.dip2px(streakAwardActivity2, 100.0f)
        shapeableImageView3.setLayoutParams(layoutParams2)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun displayContinueButton(type: StreaksReachedGoalType): Unit {
        int i
        val activityStreakAwardBinding: ActivityStreakAwardBinding = binding
        if (activityStreakAwardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakAwardBinding = null
        val button: Button = activityStreakAwardBinding.continueButton
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[type.ordinal()]
        if (i2 == 1) {
        i = R.string.achievements_streak_see_exclusive_content
        } else if (i2 == 2) {
        i = R.string.achievements_streak_choose_icon
        } else {
        if (i2 != 3) {
        throw NoWhenBranchMatchedException()
        i = R.string.common_continue
        button.setText(i)
    }
    fun displayContinueBroadcast(type: StreaksReachedGoalType): Unit {
        val intent: Intent = Intent(STREAK_AWARD_CONTINUE_ACTION)
        intent.putExtra(STREAK_AWARD_TYPE, type)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }
    fun displayUpdateModal(): Unit {
        val streakAwardRouterInput: StreakAwardRouterInput = router
        if (streakAwardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        streakAwardRouterInput = null
        streakAwardRouterInput.openUpdateModal()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
    }
}
