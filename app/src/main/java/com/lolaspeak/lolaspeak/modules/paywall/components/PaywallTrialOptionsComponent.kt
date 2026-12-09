package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

class PaywallTrialOptionsComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallTrialOptionsComponentBinding =
        PaywallTrialOptionsComponentBinding.inflate(LayoutInflater.from(context), this)

    private var onOptionClickListener: ((OfferDuration) -> Unit)? = null
    private var selectedOption: OfferDuration = OfferDuration.ANNUAL
    private var longOfferDuration: OfferDuration = OfferDuration.ANNUAL

    init {
        showBestOfferLabel(false)
        binding.shortOfferBgSelected.alpha = 0f
        binding.shortOfferBorderSelected.alpha = 0f
        binding.longOfferBgDeselected.alpha = 0f
        binding.longOfferBorderDeselected.alpha = 0f
        binding.longOfferDetailsContainer.select(false)
        binding.shortOfferDetailsContainer.deselect(false)
    }

    fun showBestOfferLabel(visible: Boolean) {
        binding.bestOfferLabel.isVisible = visible
    }

    fun onOptionClick(listener: (OfferDuration) -> Unit) {
        onOptionClickListener = listener
    }

    fun setOffersDurations(longOfferDuration: OfferDuration, shortOfferDuration: OfferDuration) {
        this.longOfferDuration = longOfferDuration
        selectedOption = longOfferDuration
        binding.longOfferButton.setOnClickListener { view ->
            view.performHapticFeedback()
            displayLongOffer(longOfferDuration)
            onOptionClickListener?.invoke(longOfferDuration)
        }
        binding.shortOfferButton.setOnClickListener { view ->
            view.performHapticFeedback()
            displayShortOffer(shortOfferDuration)
            onOptionClickListener?.invoke(shortOfferDuration)
        }
        binding.longOfferDetailsContainer.setDuration(longOfferDuration.duration, longOfferDuration.unit)
        binding.shortOfferDetailsContainer.setDuration(shortOfferDuration.duration, shortOfferDuration.unit)
    }

    fun setPricePerMonthOrWeek(
        longOfferPricePerMonthOrWeek: String,
        shortOfferPricePerMonthOrWeek: String,
        shortOfferDuration: OfferDuration
    ) {
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            binding.longOfferDetailsContainer.setPricePerWeek(longOfferPricePerMonthOrWeek)
            binding.shortOfferDetailsContainer.setPricePerWeek(shortOfferPricePerMonthOrWeek)
        } else {
            binding.longOfferDetailsContainer.setPricePerMonth(longOfferPricePerMonthOrWeek)
            binding.shortOfferDetailsContainer.setPricePerMonth(shortOfferPricePerMonthOrWeek)
        }
    }

    fun selectOfferDuration(offerDuration: OfferDuration) {
        selectedOption = offerDuration
        val isLongSelected = offerDuration == longOfferDuration
        if (isLongSelected) {
            binding.longOfferDetailsContainer.select(false)
            binding.shortOfferDetailsContainer.deselect(false)
        } else {
            binding.longOfferDetailsContainer.deselect(false)
            binding.shortOfferDetailsContainer.select(false)
        }
        binding.longOfferBgSelected.alpha = if (isLongSelected) 1f else 0f
        binding.shortOfferBgSelected.alpha = if (isLongSelected) 0f else 1f
        binding.longOfferBgDeselected.alpha = if (isLongSelected) 0f else 1f
        binding.shortOfferBgDeselected.alpha = if (isLongSelected) 1f else 0f
        binding.longOfferBorderSelected.alpha = if (isLongSelected) 1f else 0f
        binding.shortOfferBorderSelected.alpha = if (isLongSelected) 0f else 1f
        binding.longOfferBorderDeselected.alpha = if (isLongSelected) 0f else 1f
        binding.shortOfferBorderDeselected.alpha = if (isLongSelected) 1f else 0f
    }

    private fun displayShortOffer(offerDuration: OfferDuration) {
        if (selectedOption == offerDuration) return
        selectedOption = offerDuration
        binding.shortOfferDetailsContainer.select(true)
        binding.longOfferDetailsContainer.deselect(true)
        binding.shortOfferBgSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferBgSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBgDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBgDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
    }

    private fun displayLongOffer(offerDuration: OfferDuration) {
        if (selectedOption == offerDuration) return
        selectedOption = offerDuration
        binding.longOfferDetailsContainer.select(true)
        binding.shortOfferDetailsContainer.deselect(true)
        binding.longOfferBgSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.shortOfferBgSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBgDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBgDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
    }
}
