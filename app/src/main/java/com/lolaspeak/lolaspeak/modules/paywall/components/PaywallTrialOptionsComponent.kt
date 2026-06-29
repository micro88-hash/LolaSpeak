package com.lolaspeak.lolaspeak.modules.paywall.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.PaywallTrialOptionsComponentBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function1
class PaywallTrialOptionsComponent : ConstraintLayout {
    private var xi: ,
    private var longOfferDuration: OfferDuration
    private var onOptionClickListener: Unit>
    private var selectedOption: OfferDuration
    fun PaywallTrialOptionsComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PaywallTrialOptionsComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PaywallTrialOptionsComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallTrialOptionsComponentBinding = PaywallTrialOptionsComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        selectedOption = OfferDuration.ANNUAL
        longOfferDuration = OfferDuration.ANNUAL
        showBestOfferLabel(false)
        inflate.shortOfferBgSelected.setAlpha(0.0f)
        inflate.shortOfferBorderSelected.setAlpha(0.0f)
        inflate.longOfferBgDeselected.setAlpha(0.0f)
        inflate.longOfferBorderDeselected.setAlpha(0.0f)
        inflate.longOfferDetailsContainer.select(false)
        inflate.shortOfferDetailsContainer.deselect(false)
    }
    fun showBestOfferLabel(visible: Boolean): Unit {
        val bestOfferLabel: TextView = binding.bestOfferLabel
        Intrinsics.checkNotNullExpressionValue(bestOfferLabel, "bestOfferLabel")
        bestOfferLabel.setVisibility(visible ? 0 : 8)
    }
    fun onOptionClick(listener: Function1<OfferDuration, Unit>): Unit {
        onOptionClickListener = listener
    }
    fun setOffersDurations(longOfferDuration: OfferDuration, shortOfferDuration: OfferDuration): Unit {
        longOfferDuration = longOfferDuration
        selectedOption = longOfferDuration
        val paywallTrialOptionsComponentBinding: PaywallTrialOptionsComponentBinding = binding
        paywallTrialOptionsComponentBinding.longOfferButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallTrialOptionsComponent.setOffersDurations$lambda$0$0(PaywallTrialOptionsComponent.this, longOfferDuration, view)
        })
        paywallTrialOptionsComponentBinding.shortOfferButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallTrialOptionsComponent.setOffersDurations$lambda$0$1(PaywallTrialOptionsComponent.this, shortOfferDuration, view)
        })
        paywallTrialOptionsComponentBinding.longOfferDetailsContainer.setDuration(longOfferDuration.getDuration(), longOfferDuration.getUnit())
        paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.setDuration(shortOfferDuration.getDuration(), shortOfferDuration.getUnit())
    }
    private var function1: Unit>
    private var function1: Unit>
    fun setPricePerMonthOrWeek(longOfferPricePerMonthOrWeek: String, shortOfferPricePerMonthOrWeek: String, shortOfferDuration: OfferDuration): Unit {
        if (shortOfferDuration == OfferDuration.WEEKLY) {
        binding.longOfferDetailsContainer.setPricePerWeek(longOfferPricePerMonthOrWeek)
        binding.shortOfferDetailsContainer.setPricePerWeek(shortOfferPricePerMonthOrWeek)
        } else {
        binding.longOfferDetailsContainer.setPricePerMonth(longOfferPricePerMonthOrWeek)
        binding.shortOfferDetailsContainer.setPricePerMonth(shortOfferPricePerMonthOrWeek)
    }
    fun selectOfferDuration(offerDuration: OfferDuration): Unit {
        selectedOption = offerDuration
        val z: Boolean = offerDuration == longOfferDuration
        val paywallTrialOptionsComponentBinding: PaywallTrialOptionsComponentBinding = binding
        val paywallTrialOptionsComponentItem: PaywallTrialOptionsComponentItem = paywallTrialOptionsComponentBinding.longOfferDetailsContainer
        if (z) {
        paywallTrialOptionsComponentItem.select(false)
        } else {
        paywallTrialOptionsComponentItem.deselect(false)
        val paywallTrialOptionsComponentItem2: PaywallTrialOptionsComponentItem = paywallTrialOptionsComponentBinding.shortOfferDetailsContainer
        if (z) {
        paywallTrialOptionsComponentItem2.deselect(false)
        } else {
        paywallTrialOptionsComponentItem2.select(false)
        paywallTrialOptionsComponentBinding.longOfferBgSelected.setAlpha(z ? 1.0f : 0.0f)
        paywallTrialOptionsComponentBinding.shortOfferBgSelected.setAlpha(z ? 0.0f : 1.0f)
        paywallTrialOptionsComponentBinding.longOfferBgDeselected.setAlpha(z ? 0.0f : 1.0f)
        paywallTrialOptionsComponentBinding.shortOfferBgDeselected.setAlpha(z ? 1.0f : 0.0f)
        paywallTrialOptionsComponentBinding.longOfferBorderSelected.setAlpha(z ? 1.0f : 0.0f)
        paywallTrialOptionsComponentBinding.shortOfferBorderSelected.setAlpha(z ? 0.0f : 1.0f)
        paywallTrialOptionsComponentBinding.longOfferBorderDeselected.setAlpha(z ? 0.0f : 1.0f)
        paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.setAlpha(z ? 1.0f : 0.0f)
    }
    fun displayShortOffer(offerDuration: OfferDuration): Unit {
        if (selectedOption != offerDuration) {
        selectedOption = offerDuration
        val paywallTrialOptionsComponentBinding: PaywallTrialOptionsComponentBinding = binding
        paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.select(true)
        paywallTrialOptionsComponentBinding.longOfferDetailsContainer.deselect(true)
        paywallTrialOptionsComponentBinding.shortOfferBgSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBgSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBgDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBgDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
    }
    fun displayLongOffer(offerDuration: OfferDuration): Unit {
        if (selectedOption != offerDuration) {
        selectedOption = offerDuration
        val paywallTrialOptionsComponentBinding: PaywallTrialOptionsComponentBinding = binding
        paywallTrialOptionsComponentBinding.longOfferDetailsContainer.select(true)
        paywallTrialOptionsComponentBinding.shortOfferDetailsContainer.deselect(true)
        paywallTrialOptionsComponentBinding.longOfferBgSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBgSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBgDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBgDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.longOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        paywallTrialOptionsComponentBinding.shortOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
    }
}
