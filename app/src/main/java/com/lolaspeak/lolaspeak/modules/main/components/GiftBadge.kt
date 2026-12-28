package com.lolaspeak.lolaspeak.modules.main.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GiftBadgeBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class GiftBadge @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: GiftBadgeBinding =
        GiftBadgeBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        binding.root.background = BackgroundFactory.paywallBadge(context)
    }

    fun setData(image: String, text: String) {
        if (image.isNotEmpty()) {
            binding.giftBadgeImage.setImageResource(R.color.transparent)
            DownloadImageTask(binding.giftBadgeImage).execute(image)
        }
        binding.giftBadgeText.text = text
    }
}
