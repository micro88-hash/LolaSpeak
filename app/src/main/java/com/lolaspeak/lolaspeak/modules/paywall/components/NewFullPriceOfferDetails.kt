package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallNewFullPriceOfferDetailsBinding
import com.lolaspeak.lolaspeak.extensions.plusDays
import com.lolaspeak.lolaspeak.extensions.toLocalizedFullDateString
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.util.Date
import java.util.Locale

class NewFullPriceOfferDetails @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: PaywallNewFullPriceOfferDetailsBinding =
        PaywallNewFullPriceOfferDetailsBinding.inflate(LayoutInflater.from(context), this)

    fun setData(
        shortOfferPriceStr: String,
        longOfferPriceStr: String,
        zeroPriceStr: String,
        shortOfferTrialPeriod: Int,
        offerDuration: OfferDuration,
        language: String
    ) {
        when (offerDuration) {
            OfferDuration.WEEKLY -> {
                binding.dueOnDateText.text = context.getString(
                    R.string.screen_paywall_due_date,
                    Date().plusDays(shortOfferTrialPeriod).toLocalizedFullDateString(Locale(language))
                )
                binding.priceThenText.text = shortOfferPriceStr
                binding.priceThenText.setTextColor(context.getColor(R.color.text_label01))
                val daysText = resources.getQuantityString(
                    R.plurals.common_plural_days,
                    shortOfferTrialPeriod,
                    shortOfferTrialPeriod
                )
                binding.daysFreeText.text = resources.getString(R.string.paywall_some_days_free, daysText)
                binding.daysFreeText.isVisible = true
                binding.priceTodayText.text = zeroPriceStr
            }
            OfferDuration.ANNUAL -> {
                binding.dueOnDateText.setText(R.string.screen_paywall_no_payment)
                binding.priceThenText.setText(R.string.screen_paywall_best_deal)
                binding.priceThenText.setTextColor(context.getColor(R.color.interface_int01))
                binding.daysFreeText.isVisible = false
                binding.priceTodayText.text = longOfferPriceStr
            }
            else -> Unit
        }
    }
}
