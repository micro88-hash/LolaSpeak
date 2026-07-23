package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentItemBinding
import java.time.temporal.ChronoUnit

class PaywallTrialOptionsComponentItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallTrialOptionsComponentItemBinding =
        PaywallTrialOptionsComponentItemBinding.inflate(LayoutInflater.from(context), this)

    fun setDuration(duration: Int, unit: ChronoUnit) {
        val label = when (unit) {
            ChronoUnit.WEEKS -> resources.getQuantityString(R.plurals.common_plural_weeks, duration, duration)
            ChronoUnit.MONTHS -> resources.getQuantityString(R.plurals.common_plural_months, duration, duration)
            ChronoUnit.YEARS -> resources.getQuantityString(R.plurals.common_plural_years, duration, duration)
            else -> ""
        }
        binding.durationLabel.text = label
    }

    fun setPricePerMonth(price: String) {
        val unit = resources.getQuantityString(R.plurals.common_plural_months_without_digits, 1)
        binding.pricePerMonthLabel.text = "$price/$unit"
    }

    fun setPricePerWeek(price: String) {
        val unit = resources.getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
        binding.pricePerMonthLabel.text = "$price/$unit"
    }

    fun select(animate: Boolean) {
        if (animate) {
            binding.offerTickSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        } else {
            binding.offerTickSelected.alpha = 1f
        }
    }

    fun deselect(animate: Boolean) {
        if (animate) {
            binding.offerTickSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        } else {
            binding.offerTickSelected.alpha = 0f
        }
    }
}
