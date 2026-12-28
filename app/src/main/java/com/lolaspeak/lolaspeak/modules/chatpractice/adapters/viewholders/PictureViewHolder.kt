package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.graphics.drawable.Drawable
import android.view.View
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem

class PictureViewHolder(
    private val binding: ChatPictureItemBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root) {

    private var item: ChatMessageItem? = null

    init {
        if (itemView.context != null) {
            binding.continueButton.background =
                BackgroundFactory.primaryButton(itemView.context)
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        Glide.with(binding.pictureImageView)
            .load(item.coverImage.takeUnless { com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(it) })   // no local file: nothing is requested
            .into(object : CustomTarget<Drawable>() {
                override fun onResourceReady(
                    resource: Drawable,
                    transition: Transition<in Drawable>?
                ) {
                    val context = binding.pictureImageView.context
                    if (context != null) {
                        val (width, height) = UIHelper.calculateSizeToFit(
                            UIHelper.dip2px(context, resource.intrinsicWidth.toFloat()),
                            UIHelper.dip2px(context, resource.intrinsicHeight.toFloat()),
                            UIHelper.dip2px(context, 300f),
                            UIHelper.dip2px(context, 425f),
                        )
                        val params = binding.pictureImageView.layoutParams
                        params.width = width
                        params.height = height
                        binding.pictureImageView.layoutParams = params
                    }
                    binding.pictureImageView.setImageDrawable(resource)
                }

                override fun onLoadCleared(placeholder: Drawable?) = Unit
            })
        if (this.item?.autoplay == true) {
            if (binding.root.context != null) {
                val params = binding.continueButton.layoutParams
                params.height = UIHelper.dip2px(binding.root.context, 56f)
                binding.continueButton.layoutParams = params
            }
            binding.continueButton.visibility = View.VISIBLE
        } else {
            binding.continueButton.visibility = View.GONE
        }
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

    fun releaseResources() {
        binding.pictureImageView.setImageResource(R.color.transparent)
    }
}
