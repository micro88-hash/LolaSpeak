package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.text.SpannableString
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.util.AttributeSet
import android.view.View
import android.widget.TextView
import androidx.appcompat.widget.AppCompatTextView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.FunctionReferenceImpl
import kotlin.text.StringsKt
class PrivacyAndTermsComponent : AppCompatTextView {
    private var xi: ,
    private var termsAndConditionsClickListener: Function0<Unit>
    fun PrivacyAndTermsComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PrivacyAndTermsComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PrivacyAndTermsComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val string: String = getResources().getString(R.string.paywall_footer_conditions)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val string2: String = getResources().getString(R.string.paywall_footer_terms)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val spannableString: SpannableString = SpannableString(string2 + " • " + string)
        addClickableSpan(spannableString, string, AnonymousClass1(this))
        addClickableSpan(spannableString, string2, AnonymousClass2(this))
        setText(spannableString, TextView.BufferType.SPANNABLE)
        setMovementMethod(LinkMovementMethod.getInstance())
        setHighlightColor(0)
        setTextAlignment(4)
        setLetterSpacing(0.02f)
        setTextColor(context.getColor(R.color.text_label03))
        setLineSpacing(UIHelper.dip2px(context, 4.0f), 1.0f)
        setTextSize(2, 14.0f)
    }
    fun invoke(): Unit {
        invoke2()
        return Unit
    }
    fun invoke2(): Unit {
        ((PrivacyAndTermsComponent) receiver).privacyPolicyClicked()
    }
    fun invoke(): Unit {
        invoke2()
        return Unit
    }
    fun invoke2(): Unit {
        ((PrivacyAndTermsComponent) receiver).termsAndConditionsClicked()
    }
    fun addClickableSpan(spannableString: SpannableString, spanText: String, onClickHandler: Function0<Unit>): Unit {
        val clickableSpan: ClickableSpan = ClickableSpan() {             override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint)
        textPaint.setUnderlineText(false)
        textPaint.setColor(PrivacyAndTermsComponent.getContext().getColor(R.color.text_label01))
        override // android.text.style.ClickableSpan
        void onClick(View view) {
        val function0: Function0<Unit> = onClickHandler
        if (function0 != null) {
        function0.invoke()
        }
        int indexOf$default = indexOf$default((CharSequence) spannableString, spanText, 0, false, 6, (Object) null)
        spannableString.setSpan(clickableSpan, indexOf$default, spanText.length() + indexOf$default, 33)
    }
    fun privacyPolicyClicked(): Unit {
        val function0: Function0<Unit> = privacyPolicyClickListener
        if (function0 != null) {
        function0.invoke()
    }
    fun termsAndConditionsClicked(): Unit {
        val function0: Function0<Unit> = termsAndConditionsClickListener
        if (function0 != null) {
        function0.invoke()
    }
    fun setPrivacyPolicyClickListener(listener: Function0<Unit>): Unit {
        privacyPolicyClickListener = listener
    }
    fun setTermsAndConditionsClickListener(listener: Function0<Unit>): Unit {
        termsAndConditionsClickListener = listener
    }
}
