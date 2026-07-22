package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.math.roundToInt

class WatchVideoViewHolder(
    private val binding: ChatWatchVideoItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null

    init {
        if (itemView.context != null) {
            binding.continueButton.background =
                BackgroundFactory.primaryButton(itemView.context)
        }
        hideComponents()
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        hideComponents()
        DownloadImageTask(binding.coverImage).execute(item.coverImage, false) {
            val currentItem = this.item ?: return@execute
            if (currentItem.autoplay) {
                binding.playIcon.visibility = View.GONE
                binding.root.postDelayed({
                    adapter.onWatchVideoPlay(currentItem.watchVideoId)
                }, 500L)
                binding.root.postDelayed({
                    binding.playIcon.visibility = View.VISIBLE
                    binding.continueButton.visibility = View.VISIBLE
                    if (binding.root.context != null) {
                        val params = binding.continueButton.layoutParams
                        params.height = UIHelper.dip2px(binding.root.context, 56f)
                        binding.continueButton.layoutParams = params
                    }
                    binding.root.setOnClickListener {
                        adapter.onWatchVideoPlay(currentItem.watchVideoId)
                    }
                }, 1000L)
            } else {
                binding.playIcon.visibility = View.VISIBLE
                binding.root.setOnClickListener {
                    adapter.onWatchVideoPlay(currentItem.watchVideoId)
                }
            }
            binding.nameTextView.visibility = View.VISIBLE
            binding.nameTextView.text = currentItem.text
            binding.durationTextView.visibility = View.VISIBLE
            binding.durationTextView.text =
                "${UIHelper.formatSecondsTo_mm_ss(currentItem.watchVideoDuration.roundToInt())} " +
                    binding.root.resources.getString(R.string.common_minutes_short)
            binding.continueButton.setOnClickListener {
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
                binding.continueButton.visibility = View.INVISIBLE
                binding.continueButton.post {
                    val animator = ValueAnimator.ofInt(
                        binding.continueButton.measuredHeight,
                        0,
                    ).setDuration(200L)
                    animator.addUpdateListener { valueAnimator ->
                        val params = binding.continueButton.layoutParams
                        params.height = valueAnimator.animatedValue as Int
                        binding.continueButton.layoutParams = params
                    }
                    animator.addListener(object : Animator.AnimatorListener {
                        override fun onAnimationStart(animation: Animator) = Unit
                        override fun onAnimationCancel(animation: Animator) = Unit
                        override fun onAnimationRepeat(animation: Animator) = Unit
                        override fun onAnimationEnd(animation: Animator) {
                            binding.continueButton.visibility = View.GONE
                        }
                    })
                    animator.start()
                }
            }
        }
    }

    private fun hideComponents() {
        binding.playIcon.visibility = View.GONE
        binding.nameTextView.visibility = View.GONE
        binding.durationTextView.visibility = View.GONE
        binding.continueButton.visibility = View.GONE
    }
}
