package com.lolaspeak.lolaspeak.modules.main.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallBadgeBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import io.sentry.Session
class PaywallBadge : FrameLayout {
    private var xi: ,
    fun PaywallBadge(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PaywallBadge(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun setData(paywallType: PaywallType): Unit {
        setData$default(this, paywallType, false, 0L, 0, 14, null)
    }
    fun setData(paywallType: PaywallType, z: Boolean): Unit {
        setData$default(this, paywallType, z, 0L, 0, 12, null)
    }
    fun setData(paywallType: PaywallType, z: Boolean, j: Long): Unit {
        setData$default(this, paywallType, z, j, 0, 8, null)
    }
    fun PaywallBadge(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallBadgeBinding = PaywallBadgeBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.getRoot().setBackground(BackgroundFactory.paywallBadge$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun setData(paywallType: PaywallType, trialAvailable: Boolean, expiresMillis: Long, discount: Int): Unit {
        String string
        val paywallBadgeBinding: PaywallBadgeBinding = binding
        if (paywallType == PaywallType.SPECIAL_OFFER || paywallType == PaywallType.WINBACK_OFFER) {
        val giftForYouImage: ImageView = paywallBadgeBinding.giftForYouImage
        Intrinsics.checkNotNullExpressionValue(giftForYouImage, "giftForYouImage")
        giftForYouImage.setVisibility(8)
        val giftForYouText: TextView = paywallBadgeBinding.giftForYouText
        Intrinsics.checkNotNullExpressionValue(giftForYouText, "giftForYouText")
        giftForYouText.setVisibility(8)
        if (paywallType == PaywallType.WINBACK_OFFER) {
        string = getResources().getString(R.string.common_special_offer)
        } else {
        string = getResources().getString(R.string.banner_paywall_discount_offer, Integer.valueOf(discount))
        Intrinsics.checkNotNull(string)
        if (expiresMillis != 0) {
        val badgeTextLeft: TextView = paywallBadgeBinding.badgeTextLeft
        Intrinsics.checkNotNullExpressionValue(badgeTextLeft, "badgeTextLeft")
        badgeTextLeft.setVisibility(0)
        val timerTextView: TextView = paywallBadgeBinding.timerTextView
        Intrinsics.checkNotNullExpressionValue(timerTextView, "timerTextView")
        timerTextView.setVisibility(0)
        val iconView: View = paywallBadgeBinding.iconView
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView")
        iconView.setVisibility(8)
        val badgeTextCenter: TextView = paywallBadgeBinding.badgeTextCenter
        Intrinsics.checkNotNullExpressionValue(badgeTextCenter, "badgeTextCenter")
        badgeTextCenter.setVisibility(8)
        paywallBadgeBinding.badgeTextLeft.setText(string)
        return
        val timerTextView2: TextView = paywallBadgeBinding.timerTextView
        Intrinsics.checkNotNullExpressionValue(timerTextView2, "timerTextView")
        timerTextView2.setVisibility(8)
        val badgeTextLeft2: TextView = paywallBadgeBinding.badgeTextLeft
        Intrinsics.checkNotNullExpressionValue(badgeTextLeft2, "badgeTextLeft")
        badgeTextLeft2.setVisibility(8)
        val iconView2: View = paywallBadgeBinding.iconView
        Intrinsics.checkNotNullExpressionValue(iconView2, "iconView")
        iconView2.setVisibility(0)
        val badgeTextCenter2: TextView = paywallBadgeBinding.badgeTextCenter
        Intrinsics.checkNotNullExpressionValue(badgeTextCenter2, "badgeTextCenter")
        badgeTextCenter2.setVisibility(0)
        paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_crown)
        paywallBadgeBinding.badgeTextCenter.setText(string)
        return
        if (paywallType == PaywallType.BEST_OFFER) {
        val timerTextView3: TextView = paywallBadgeBinding.timerTextView
        Intrinsics.checkNotNullExpressionValue(timerTextView3, "timerTextView")
        timerTextView3.setVisibility(8)
        val badgeTextCenter3: TextView = paywallBadgeBinding.badgeTextCenter
        Intrinsics.checkNotNullExpressionValue(badgeTextCenter3, "badgeTextCenter")
        badgeTextCenter3.setVisibility(8)
        val badgeTextLeft3: TextView = paywallBadgeBinding.badgeTextLeft
        Intrinsics.checkNotNullExpressionValue(badgeTextLeft3, "badgeTextLeft")
        badgeTextLeft3.setVisibility(8)
        val iconView3: View = paywallBadgeBinding.iconView
        Intrinsics.checkNotNullExpressionValue(iconView3, "iconView")
        iconView3.setVisibility(8)
        val giftForYouImage2: ImageView = paywallBadgeBinding.giftForYouImage
        Intrinsics.checkNotNullExpressionValue(giftForYouImage2, "giftForYouImage")
        giftForYouImage2.setVisibility(0)
        val giftForYouText2: TextView = paywallBadgeBinding.giftForYouText
        Intrinsics.checkNotNullExpressionValue(giftForYouText2, "giftForYouText")
        giftForYouText2.setVisibility(0)
        return
        val timerTextView4: TextView = paywallBadgeBinding.timerTextView
        Intrinsics.checkNotNullExpressionValue(timerTextView4, "timerTextView")
        timerTextView4.setVisibility(8)
        val giftForYouImage3: ImageView = paywallBadgeBinding.giftForYouImage
        Intrinsics.checkNotNullExpressionValue(giftForYouImage3, "giftForYouImage")
        giftForYouImage3.setVisibility(8)
        val giftForYouText3: TextView = paywallBadgeBinding.giftForYouText
        Intrinsics.checkNotNullExpressionValue(giftForYouText3, "giftForYouText")
        giftForYouText3.setVisibility(8)
        val badgeTextLeft4: TextView = paywallBadgeBinding.badgeTextLeft
        Intrinsics.checkNotNullExpressionValue(badgeTextLeft4, "badgeTextLeft")
        badgeTextLeft4.setVisibility(8)
        val iconView4: View = paywallBadgeBinding.iconView
        Intrinsics.checkNotNullExpressionValue(iconView4, "iconView")
        iconView4.setVisibility(0)
        val badgeTextCenter4: TextView = paywallBadgeBinding.badgeTextCenter
        Intrinsics.checkNotNullExpressionValue(badgeTextCenter4, "badgeTextCenter")
        badgeTextCenter4.setVisibility(0)
        if (trialAvailable) {
        paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_rocket)
        paywallBadgeBinding.badgeTextCenter.setText(R.string.banner_paywall_free_trial)
        } else {
        paywallBadgeBinding.iconView.setBackgroundResource(R.drawable.ic_crown)
        paywallBadgeBinding.badgeTextCenter.setText(R.string.banner_paywall_unlimited_access)
    }
    fun updateTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        String str
        int i
        val textView: TextView = binding.timerTextView
        if (Intrinsics.areEqual(hours, "00")) {
        str = minutes + " : " + seconds
        } else {
        str = hours + " : " + minutes + " : " + seconds
        textView.setText(str)
        val context: Context = getContext()
        if (warning) {
        i = R.color.warnings_red
        } else {
        i = R.color.text_label02
        binding.timerTextView.setTextColor(context.getColor(i))
    }
}
