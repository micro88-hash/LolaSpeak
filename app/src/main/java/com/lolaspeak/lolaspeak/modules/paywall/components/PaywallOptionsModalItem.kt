package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalItemBinding
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.time.temporal.ChronoUnit

class PaywallOptionsModalItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallOptionsModalItemBinding =
        PaywallOptionsModalItemBinding.inflate(LayoutInflater.from(context), this)

    val offerTickSelected: ImageView = binding.offerTickSelected

    fun setDuration(offerDuration: OfferDuration) {
        val pluralRes = when (offerDuration.unit) {
            ChronoUnit.WEEKS -> R.plurals.common_plural_weeks
            ChronoUnit.MONTHS -> R.plurals.common_plural_months
            ChronoUnit.YEARS -> R.plurals.common_plural_years
            else -> null
        }
        if (pluralRes != null) {
            binding.durationLabel.text = resources.getQuantityString(
                pluralRes,
                offerDuration.duration,
                offerDuration.duration
            )
        }
    }

    @JvmOverloads
    fun setPrice(price: String = "", visible: Boolean = true) {
        binding.priceLabel.isVisible = visible
        binding.priceLabel.text = price
    }

    @JvmOverloads
    fun setBasePrice(price: String = "", visible: Boolean = true) {
        binding.basePriceLabel.isVisible = visible
        binding.basePriceLabel.text = price
    }

    fun setPricePerMonth(price: String) {
        val unit = resources.getQuantityString(R.plurals.common_plural_months_without_digits, 1)
        binding.pricePerMonthLabel.text = "$price/$unit"
    }

    fun setPricePerWeek(price: String) {
        val unit = resources.getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
        binding.pricePerMonthLabel.text = "$price/$unit"
    }
}
