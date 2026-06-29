package com.lolaspeak.lolaspeak.modules.main.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import android.widget.ImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GiftBadgeBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
class GiftBadge : FrameLayout {
    private var xi: ,
    fun GiftBadge(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun GiftBadge(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun GiftBadge(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: GiftBadgeBinding = GiftBadgeBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.getRoot().setBackground(BackgroundFactory.paywallBadge$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun setData(image: String, text: String): Unit {
        if (image.length() > 0) {
        binding.giftBadgeImage.setImageResource(R.color.transparent)
        val giftBadgeImage: ImageView = binding.giftBadgeImage
        Intrinsics.checkNotNullExpressionValue(giftBadgeImage, "giftBadgeImage")
        DownloadImageTask.execute$default(DownloadImageTask(giftBadgeImage), image, null, 2, null)
        binding.giftBadgeText.setText(text)
    }
}
