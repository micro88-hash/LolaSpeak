package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PrivacyAndTermsComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002J\b\u0010\u0015\u001a\u00020\fH\u0002J\u0014\u0010\u0016\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0018\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PrivacyAndTermsComponent;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "privacyPolicyClickListener", "Lkotlin/Function0;", "", "termsAndConditionsClickListener", "addClickableSpan", "spannableString", "Landroid/text/SpannableString;", "spanText", "", "onClickHandler", "privacyPolicyClicked", "termsAndConditionsClicked", "setPrivacyPolicyClickListener", "listener", "setTermsAndConditionsClickListener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PrivacyAndTermsComponent extends AppCompatTextView {
    private Function0<Unit> privacyPolicyClickListener;
    private Function0<Unit> termsAndConditionsClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivacyAndTermsComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivacyAndTermsComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyAndTermsComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = getResources().getString(R.string.paywall_footer_conditions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(R.string.paywall_footer_terms);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2 + " • " + string);
        addClickableSpan(spannableString, string, new AnonymousClass1(this));
        addClickableSpan(spannableString, string2, new AnonymousClass2(this));
        setText(spannableString, TextView.BufferType.SPANNABLE);
        setMovementMethod(LinkMovementMethod.getInstance());
        setHighlightColor(0);
        setTextAlignment(4);
        setLetterSpacing(0.02f);
        setTextColor(context.getColor(R.color.text_label03));
        setLineSpacing(UIHelper.dip2px(context, 4.0f), 1.0f);
        setTextSize(2, 14.0f);
    }

    public /* synthetic */ PrivacyAndTermsComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: PrivacyAndTermsComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.components.PrivacyAndTermsComponent$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, PrivacyAndTermsComponent.class, "privacyPolicyClicked", "privacyPolicyClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((PrivacyAndTermsComponent) this.receiver).privacyPolicyClicked();
        }
    }

    /* compiled from: PrivacyAndTermsComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.components.PrivacyAndTermsComponent$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, PrivacyAndTermsComponent.class, "termsAndConditionsClicked", "termsAndConditionsClicked()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((PrivacyAndTermsComponent) this.receiver).termsAndConditionsClicked();
        }
    }

    private final void addClickableSpan(SpannableString spannableString, String spanText, final Function0<Unit> onClickHandler) {
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.lolaspeak.lolaspeak.components.PrivacyAndTermsComponent$addClickableSpan$span$1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(PrivacyAndTermsComponent.this.getContext().getColor(R.color.text_label01));
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Function0<Unit> function0 = onClickHandler;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, spanText, 0, false, 6, (Object) null);
        spannableString.setSpan(clickableSpan, indexOf$default, spanText.length() + indexOf$default, 33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void privacyPolicyClicked() {
        Function0<Unit> function0 = this.privacyPolicyClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void termsAndConditionsClicked() {
        Function0<Unit> function0 = this.termsAndConditionsClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setPrivacyPolicyClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.privacyPolicyClickListener = listener;
    }

    public final void setTermsAndConditionsClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.termsAndConditionsClickListener = listener;
    }
}
