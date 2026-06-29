package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentItemBinding
import io.sentry.Session
import java.time.temporal.ChronoUnit
class PaywallTrialOptionsComponentItem : ConstraintLayout {
    private var xi: ,
    fun PaywallTrialOptionsComponentItem(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PaywallTrialOptionsComponentItem(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PaywallTrialOptionsComponentItem(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallTrialOptionsComponentItemBinding = PaywallTrialOptionsComponentItemBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
    }
    fun setDuration(duration: Int, unit: ChronoUnit): Unit {
        String quantityString
        val i: Int = WhenMappings.$EnumSwitchMapping$0[unit.ordinal()]
        if (i == 1) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks, duration, Integer.valueOf(duration))
        } else if (i == 2) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_months, duration, Integer.valueOf(duration))
        } else if (i == 3) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_years, duration, Integer.valueOf(duration))
        } else {
        quantityString = ""
        Intrinsics.checkNotNull(quantityString)
        binding.durationLabel.setText(quantityString)
    }
    fun setPricePerMonth(price: String): Unit {
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString)
    }
    fun setPricePerWeek(price: String): Unit {
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        binding.pricePerMonthLabel.setText(price + DomExceptionUtils.SEPARATOR + quantityString)
    }
    fun select(animate: Boolean): Unit {
        val paywallTrialOptionsComponentItemBinding: PaywallTrialOptionsComponentItemBinding = binding
        if (animate) {
        paywallTrialOptionsComponentItemBinding.offerTickSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        } else {
        paywallTrialOptionsComponentItemBinding.offerTickSelected.setAlpha(1.0f)
    }
    fun deselect(animate: Boolean): Unit {
        val paywallTrialOptionsComponentItemBinding: PaywallTrialOptionsComponentItemBinding = binding
        if (animate) {
        paywallTrialOptionsComponentItemBinding.offerTickSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        } else {
        paywallTrialOptionsComponentItemBinding.offerTickSelected.setAlpha(0.0f)
    }
}
