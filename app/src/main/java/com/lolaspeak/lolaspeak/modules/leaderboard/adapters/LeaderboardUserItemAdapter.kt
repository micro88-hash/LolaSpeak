package com.lolaspeak.lolaspeak.modules.leaderboard.adapters

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LeaderboardUserItemBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardZoneItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.NoWhenBranchMatchedException
class LeaderboardUserItemAdapter {
    private var xi: ,
    private val ITEM_TYPE_ZONE: Int
    fun LeaderboardLeagueZoneViewHolder(leaderboardUserItemAdapter: LeaderboardUserItemAdapter, binding: LeaderboardZoneItemBinding): public {
        super(binding.getRoot())
        this$0 = leaderboardUserItemAdapter
        binding = binding
    }
    fun bind(item: LeaderboardUserItem): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 20.0f)
        val leaderboardZoneItemBinding: LeaderboardZoneItemBinding = binding
        leaderboardZoneItemBinding.gradientBackgroundView.setBackground(LeaderboardUserItemAdapter.INSTANCE.getGradientBackground(item))
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()]
        if (i == 1) {
        leaderboardZoneItemBinding.zoneNameView.setVisibility(0)
        leaderboardZoneItemBinding.zoneNameView.setText(R.string.screen_leaderboard_promotion_zone)
        leaderboardZoneItemBinding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_dot_8, 0, 0, 0)
        leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(0)
        val gradientBackgroundView: View = leaderboardZoneItemBinding.gradientBackgroundView
        Intrinsics.checkNotNullExpressionValue(gradientBackgroundView, "gradientBackgroundView")
        val layoutParams: LayoutParams = gradientBackgroundView.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        val marginLayoutParams2: MarginLayoutParams = marginLayoutParams
        marginLayoutParams2.topMargin = 0
        marginLayoutParams2.bottomMargin = dip2px
        gradientBackgroundView.setLayoutParams(marginLayoutParams)
        return
        if (i != 2) {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        leaderboardZoneItemBinding.zoneNameView.setVisibility(8)
        leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(8)
        return
        leaderboardZoneItemBinding.zoneNameView.setVisibility(0)
        leaderboardZoneItemBinding.zoneNameView.setText(R.string.screen_leaderboard_demotion_zone)
        leaderboardZoneItemBinding.zoneNameView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_dot_8, 0, 0, 0)
        leaderboardZoneItemBinding.gradientBackgroundView.setVisibility(0)
        val gradientBackgroundView2: View = leaderboardZoneItemBinding.gradientBackgroundView
        Intrinsics.checkNotNullExpressionValue(gradientBackgroundView2, "gradientBackgroundView")
        val layoutParams2: LayoutParams = gradientBackgroundView2.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams3: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        val marginLayoutParams4: MarginLayoutParams = marginLayoutParams3
        marginLayoutParams4.topMargin = dip2px
        marginLayoutParams4.bottomMargin = 0
        gradientBackgroundView2.setLayoutParams(marginLayoutParams3)
    }
    fun LeaderboardLeagueUserViewHolder(leaderboardUserItemAdapter: LeaderboardUserItemAdapter, binding: LeaderboardUserItemBinding): public {
        super(binding.getRoot())
        this$0 = leaderboardUserItemAdapter
        binding = binding
    }
    fun bind(item: LeaderboardUserItem): Unit {
        int i
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val leaderboardUserItemBinding: LeaderboardUserItemBinding = binding
        leaderboardUserItemBinding.gradientBackgroundView.setBackground(LeaderboardUserItemAdapter.INSTANCE.getGradientBackground(item))
        if (item.getAvatar().length() > 0) {
        val avatarView: ShapeableImageView = leaderboardUserItemBinding.avatarView
        Intrinsics.checkNotNullExpressionValue(avatarView, "avatarView")
        DownloadImageTask.execute$default(DownloadImageTask(avatarView), item.getAvatar(), null, 2, null)
        } else {
        leaderboardUserItemBinding.avatarView.setImageResource(R.color.semitransparent_black)
        leaderboardUserItemBinding.placeTextView.setText(String.valueOf(item.getPosition()))
        leaderboardUserItemBinding.xpTextView.setText(context.getResources().getString(R.string.screen_leaderboard_xp, Integer.valueOf(item.getXp())))
        val position: Int = item.getPosition()
        if (1 <= position && position < 4) {
        leaderboardUserItemBinding.placeIcon.setVisibility(0)
        val position2: Int = item.getPosition()
        if (position2 == 1) {
        leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_32)
        leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_1_place)
        } else if (position2 == 2) {
        leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_32)
        leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_2_place)
        } else if (position2 == 3) {
        leaderboardUserItemBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_32)
        leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_3_place)
        leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        } else {
        leaderboardUserItemBinding.placeIcon.setVisibility(8)
        leaderboardUserItemBinding.itemBackgroundImage.setImageResource(R.drawable.bg_leaderboard_item)
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()]
        if (i2 == 1) {
        leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_green))
        } else if (i2 == 2) {
        leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        } else {
        if (i2 != 3) {
        throw NoWhenBranchMatchedException()
        leaderboardUserItemBinding.placeTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_red))
        if (item.getMe()) {
        leaderboardUserItemBinding.nameTextView.setText(context.getResources().getString(R.string.screen_leaderboard_you, item.getName()))
        leaderboardUserItemBinding.nameTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label07))
        val shapeableImageView: ShapeableImageView = leaderboardUserItemBinding.itemBackgroundImage
        val i3: Int = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()]
        if (i3 == 1) {
        i = R.drawable.bg_leaderboard_me_promotion
        } else if (i3 == 2) {
        i = R.drawable.bg_leaderboard_me_middle
        } else {
        if (i3 != 3) {
        throw NoWhenBranchMatchedException()
        i = R.drawable.bg_leaderboard_me_demotion
        shapeableImageView.setImageResource(i)
        return
        leaderboardUserItemBinding.nameTextView.setText(item.getName())
        leaderboardUserItemBinding.nameTextView.setTextColor(ContextCompat.getColor(context, R.color.m_white_08))
    }
    fun getGradientBackground(item: LeaderboardUserItem): GradientDrawable {
        int i
        int i2
        val i3: Int = WhenMappings.$EnumSwitchMapping$0[item.getZone().ordinal()]
        if (i3 == 1) {
        i = LeaderboardUserItemAdapter.promotionStartColor
        i2 = LeaderboardUserItemAdapter.promotionEndColor
        } else {
        if (i3 != 2) {
        return null
        i = LeaderboardUserItemAdapter.demotionStartColor
        i2 = LeaderboardUserItemAdapter.demotionEndColor
        val gradientDrawable: GradientDrawable = GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, int[]{interpolateColor(i, i2, item.getTopColorFraction()), interpolateColor(i, i2, item.getBottomColorFraction())})
        gradientDrawable.setCornerRadius(0.0f)
        gradientDrawable.setDither(true)
        return gradientDrawable
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
