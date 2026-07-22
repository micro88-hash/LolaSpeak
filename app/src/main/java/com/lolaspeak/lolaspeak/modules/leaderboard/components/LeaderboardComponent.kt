package com.lolaspeak.lolaspeak.modules.leaderboard.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.doOnLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LeaderboardComponentBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardLeagueItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardUserItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Date
import kotlin.math.abs

class LeaderboardComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    val binding: LeaderboardComponentBinding =
        LeaderboardComponentBinding.inflate(LayoutInflater.from(context), this)

    private val leaderboardLeagueItemAdapter = LeaderboardLeagueItemAdapter()
    private val leaderboardUserItemAdapter = LeaderboardUserItemAdapter()
    private var collapsedTriggerHeight = UIHelper.dip2px(context, 96f)

    private val starImageAnimator: ObjectAnimator
    private val starImageCollapsedAnimator: ObjectAnimator

    init {
        val starImageAnimator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f)
        starImageAnimator.duration = 30000L
        starImageAnimator.repeatCount = ObjectAnimator.INFINITE
        starImageAnimator.interpolator = LinearInterpolator()
        starImageAnimator.start()
        this.starImageAnimator = starImageAnimator

        val starImageCollapsedAnimator =
            ObjectAnimator.ofFloat(binding.starImageCollapsed, View.ROTATION, 0f, 360f)
        starImageCollapsedAnimator.duration = 30000L
        starImageCollapsedAnimator.repeatCount = ObjectAnimator.INFINITE
        starImageCollapsedAnimator.interpolator = LinearInterpolator()
        starImageCollapsedAnimator.start()
        this.starImageCollapsedAnimator = starImageCollapsedAnimator

        binding.leaguesViewPager.adapter = leaderboardLeagueItemAdapter
        binding.leaguesViewPager.isUserInputEnabled = false
        (binding.leaguesViewPager.getChildAt(0) as RecyclerView).overScrollMode =
            View.OVER_SCROLL_NEVER
        val minScale = 0.45f
        val pageMargin = UIHelper.dip2px(context, ((1 - minScale) * 70f) / 2f)
        val translationFactor =
            (context.getFullScreenSize().width / 2f - UIHelper.dip2px(context, 107.45f)) / 3f
        binding.leaguesViewPager.setPageTransformer { page, position ->
            val clampedPosition = position.coerceIn(-1f, 1f)
            val scale = (1 - abs(clampedPosition)) + minScale * abs(clampedPosition)
            page.scaleX = scale
            page.scaleY = scale
            val translationX =
                (clampedPosition * pageMargin - 2 * position * pageMargin) + position * translationFactor
            page.translationX = translationX * resources.layoutDirectionSign
        }
        binding.usersRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.usersRecyclerView.itemAnimator = null
        binding.usersRecyclerView.adapter = leaderboardUserItemAdapter
    }

    fun setTopPadding(topPadding: Int) {
        val ctx = context ?: return
        val usersRecyclerView = binding.usersRecyclerView
        usersRecyclerView.setPadding(
            usersRecyclerView.paddingLeft,
            UIHelper.dip2px(ctx, 230f) + topPadding,
            usersRecyclerView.paddingRight,
            usersRecyclerView.paddingBottom
        )
        val expandedHeader = binding.expandedHeader
        expandedHeader.setPadding(
            expandedHeader.paddingLeft,
            topPadding,
            expandedHeader.paddingRight,
            expandedHeader.paddingBottom
        )
        val expandedLayoutParams = expandedHeader.layoutParams
        expandedLayoutParams.height = UIHelper.dip2px(ctx, 230f) + topPadding
        expandedHeader.layoutParams = expandedLayoutParams

        val collapsedHeaderContent = binding.collapsedHeaderContent
        collapsedHeaderContent.setPadding(
            collapsedHeaderContent.paddingLeft,
            topPadding,
            collapsedHeaderContent.paddingRight,
            collapsedHeaderContent.paddingBottom
        )
        val collapsedLayoutParams = collapsedHeaderContent.layoutParams
        collapsedLayoutParams.height = UIHelper.dip2px(ctx, 80f) + topPadding
        collapsedHeaderContent.layoutParams = collapsedLayoutParams

        collapsedTriggerHeight = UIHelper.dip2px(ctx, 96f) + topPadding
    }

    fun initCollapsableHeader() {
        RecyclerViewCollapsingHeaderHelper.setup(
            binding.usersRecyclerView,
            binding.expandedHeader,
            binding.collapsedHeader,
            collapsedTriggerHeight
        )
    }

    fun setData(
        endTimestamp: Long,
        leagues: List<LeaderboardLeagueItem>,
        users: List<LeaderboardUserItem>
    ) {
        val timeLeft = endTimestamp - Date().time
        val timeLeftText = if (timeLeft < 3_600_000) {
            val minutes = (timeLeft / 60_000).toInt()
            resources.getQuantityString(R.plurals.common_plural_minutes_left, minutes, minutes)
        } else if (timeLeft < 86_400_000) {
            val hours = (timeLeft / 3_600_000).toInt()
            resources.getQuantityString(R.plurals.common_plural_hours_left, hours, hours)
        } else {
            val days = (timeLeft / 86_400_000).toInt()
            resources.getQuantityString(R.plurals.common_plural_days_left, days, days)
        }

        var mutableUsers = users.toMutableList()
        val meUser = users.firstOrNull { it.me }

        binding.timeLeftView.text = timeLeftText

        if (leagues.isNotEmpty()) {
            binding.leaguesViewPager.offscreenPageLimit = leagues.size
            var currentLeagueIndex = -1
            for ((index, league) in leagues.withIndex()) {
                if (league.current) {
                    currentLeagueIndex = index
                    break
                }
            }
            val finalIndex = if (currentLeagueIndex != -1) currentLeagueIndex else 0
            val currentLeague = leagues.getOrNull(finalIndex)
            val leagueName = currentLeague?.name ?: ""
            binding.leagueTitle.text = leagueName
            binding.leagueTitleCollapsed.text = leagueName
            DownloadImageTask(binding.leagueImageCollapsed).execute(currentLeague?.image, null)
            leaderboardLeagueItemAdapter.submitList(leagues) {
                binding.leaguesViewPager.setCurrentItem(finalIndex, false)
            }
        }

        binding.hintTextView.visibility = View.GONE
        binding.noXpItemView.root.visibility = View.GONE

        if (meUser != null && context != null) {
            if (meUser.xp == 0) {
                binding.hintTextView.setText(R.string.screen_leaderboard_complete_lesson)
                binding.hintTextView.setTextColor(ContextCompat.getColor(context, R.color.m_white_08))
                binding.hintTextView.visibility = View.VISIBLE
                mutableUsers.remove(meUser)
                mutableUsers = mutableUsers.mapIndexed { index, user ->
                    user.copy(position = index + 1)
                }.toMutableList()
                binding.noXpItemView.root.visibility = View.VISIBLE
                binding.noXpItemView.noXpNameTextView.text = resources.getString(
                    R.string.screen_leaderboard_you,
                    meUser.name
                )
                DownloadImageTask(binding.noXpItemView.noXpAvatarView).execute(meUser.avatar, null)
            } else {
                val position = meUser.position
                if (position in 4..<6) {
                    binding.hintTextView.setText(R.string.screen_leaderboard_in_the_top_5)
                    binding.hintTextView.setTextColor(
                        ContextCompat.getColor(context, R.color.m_white_08)
                    )
                    binding.hintTextView.visibility = View.VISIBLE
                } else if (meUser.zone == LeaderboardZone.DEMOTION) {
                    binding.hintTextView.setText(R.string.screen_leaderboard_close_to_dropping_out)
                    binding.hintTextView.setTextColor(
                        ContextCompat.getColor(context, R.color.warnings_red)
                    )
                    binding.hintTextView.visibility = View.VISIBLE
                }
            }
        }

        val promotionUsers = mutableUsers.filter { it.zone == LeaderboardZone.PROMOTION }.toMutableList()
        val middleUsers = mutableUsers.filter { it.zone == LeaderboardZone.MIDDLE }
        val demotionUsers = mutableUsers.filter { it.zone == LeaderboardZone.DEMOTION }.toMutableList()

        if (promotionUsers.isNotEmpty()) {
            promotionUsers.add(LeaderboardUserItem(-1, LeaderboardZone.PROMOTION))
            promotionUsers.forEachIndexed { index, user ->
                user.topColorFraction = index.toFloat() / promotionUsers.size
                user.bottomColorFraction = (index + 1).toFloat() / promotionUsers.size
            }
        }
        if (demotionUsers.isNotEmpty()) {
            demotionUsers.add(0, LeaderboardUserItem(-2, LeaderboardZone.DEMOTION))
            demotionUsers.forEachIndexed { index, user ->
                user.topColorFraction = index.toFloat() / demotionUsers.size
                user.bottomColorFraction = (index + 1).toFloat() / demotionUsers.size
            }
        }

        val combinedUsers = promotionUsers + middleUsers + demotionUsers
        leaderboardUserItemAdapter.submitList(combinedUsers) {
            if (meUser == null || meUser.xp == 0) return@submitList
            val userIndex = combinedUsers.indexOf(meUser)
            if (userIndex == -1) return@submitList
            this@LeaderboardComponent.doOnLayout {
                centerUserItem(binding.usersRecyclerView, userIndex)
            }
        }
    }

    private fun centerUserItem(recyclerView: RecyclerView, position: Int) {
        val linearLayoutManager = recyclerView.layoutManager as? LinearLayoutManager ?: return
        var targetPosition = position
        if (position >= linearLayoutManager.findFirstVisibleItemPosition()) {
            targetPosition = position + 2
        }
        recyclerView.smoothScrollToPosition(targetPosition)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        starImageAnimator.cancel()
        starImageCollapsedAnimator.cancel()
    }
}
