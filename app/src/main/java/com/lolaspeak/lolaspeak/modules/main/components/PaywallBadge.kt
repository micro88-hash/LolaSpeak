package com.lolaspeak.lolaspeak.modules.main.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallBadgeBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType

class PaywallBadge @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallBadgeBinding =
        PaywallBadgeBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        binding.root.background = BackgroundFactory.paywallBadge(context)
    }

    @JvmOverloads
    fun setData(
        paywallType: PaywallType,
        trialAvailable: Boolean = false,
        expiresMillis: Long = 0,
        discount: Int = 0
    ) {
        if (paywallType == PaywallType.SPECIAL_OFFER || paywallType == PaywallType.WINBACK_OFFER) {
            binding.giftForYouImage.visibility = View.GONE
            binding.giftForYouText.visibility = View.GONE
            val text = if (paywallType == PaywallType.WINBACK_OFFER) {
                resources.getString(R.string.common_special_offer)
            } else {
                resources.getString(R.string.banner_paywall_discount_offer, discount)
            }
            if (expiresMillis != 0L) {
                binding.badgeTextLeft.visibility = View.VISIBLE
                binding.timerTextView.visibility = View.VISIBLE
                binding.iconView.visibility = View.GONE
                binding.badgeTextCenter.visibility = View.GONE
                binding.badgeTextLeft.text = text
            } else {
                binding.timerTextView.visibility = View.GONE
                binding.badgeTextLeft.visibility = View.GONE
                binding.iconView.visibility = View.VISIBLE
                binding.badgeTextCenter.visibility = View.VISIBLE
                binding.iconView.setBackgroundResource(R.drawable.ic_crown)
                binding.badgeTextCenter.text = text
            }
        } else if (paywallType == PaywallType.BEST_OFFER) {
            binding.timerTextView.visibility = View.GONE
            binding.badgeTextCenter.visibility = View.GONE
            binding.badgeTextLeft.visibility = View.GONE
            binding.iconView.visibility = View.GONE
            binding.giftForYouImage.visibility = View.VISIBLE
            binding.giftForYouText.visibility = View.VISIBLE
        } else {
            binding.timerTextView.visibility = View.GONE
            binding.giftForYouImage.visibility = View.GONE
            binding.giftForYouText.visibility = View.GONE
            binding.badgeTextLeft.visibility = View.GONE
            binding.iconView.visibility = View.VISIBLE
            binding.badgeTextCenter.visibility = View.VISIBLE
            if (trialAvailable) {
                binding.iconView.setBackgroundResource(R.drawable.ic_rocket)
                binding.badgeTextCenter.setText(R.string.banner_paywall_free_trial)
            } else {
                binding.iconView.setBackgroundResource(R.drawable.ic_crown)
                binding.badgeTextCenter.setText(R.string.banner_paywall_unlimited_access)
            }
        }
    }

    fun updateTimer(hours: String, minutes: String, seconds: String, warning: Boolean) {
        binding.timerTextView.text = if (hours == "00") {
            "$minutes : $seconds"
        } else {
            "$hours : $minutes : $seconds"
        }
        val colorRes = if (warning) R.color.warnings_red else R.color.text_label02
        binding.timerTextView.setTextColor(context.getColor(colorRes))
    }
}
