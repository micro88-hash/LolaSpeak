package com.lolaspeak.lolaspeak.modules.paywall.components;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PaywallOptionsModal.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J0\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0019H\u0002J8\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0003J\b\u0010&\u001a\u00020\u0014H\u0002J\b\u0010'\u001a\u00020\u0014H\u0002J\u0018\u0010(\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010)\u001a\u00020\u0014H\u0002J\b\u0010*\u001a\u00020\u0014H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006,"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallOptionsModal;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/PaywallOptionsModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/PaywallOptionsModalBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "updateFreeTrialTextView", "isSpecialOffer", "", "trialPeriod", "", "price", "", "pricePerMonthOrWeek", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "updateContinueButton", "longSubscribeButtonText", "setLongOfferOfferPrices", "shortOfferDuration", "basePrice", "displayShortOffer", "displayLongOffer", "displayFreeTrialContinueButton", "displayNormalContinueButton", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallOptionsModal extends EdgeToEdgeBottomSheetDialogFragment {
    public static final String CONTINUE_RESULT_KEY = "CONTINUE_RESULT_KEY";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String IS_SPECIAL_OFFER_PARAM = "IS_SPECIAL_OFFER_PARAM";
    public static final String LONG_OFFER_BASE_PRICE_PARAM = "LONG_OFFER_BASE_PRICE_PARAM";
    public static final String LONG_OFFER_DURATION_PARAM = "LONG_OFFER_DURATION_PARAM";
    public static final String LONG_OFFER_PRICE_PARAM = "LONG_OFFER_PRICE_PARAM";
    public static final String LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM = "LONG_OFFER_PRICE_PER_MONTH_PARAM";
    public static final String LONG_OFFER_TRIAL_PERIOD_PARAM = "LONG_OFFER_TRIAL_PERIOD_PARAM";
    public static final String LONG_SUBSCRIBE_BUTTON_TEXT = "LONG_SUBSCRIBE_BUTTON_TEXT";
    public static final String OFFER_DURATION_PARAM = "OFFER_DURATION_PARAM";
    public static final String OFFER_DURATION_RESULT_KEY = "OFFER_DURATION_RESULT_KEY";
    public static final String PRIVACY_RESULT_KEY = "PRIVACY_RESULT_KEY";
    public static final String SHORT_OFFER_DURATION_PARAM = "SHORT_OFFER_DURATION_PARAM";
    public static final String SHORT_OFFER_PRICE_PARAM = "SHORT_OFFER_PRICE_PARAM";
    public static final String SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM = "SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM";
    public static final String SHORT_OFFER_TRIAL_PERIOD_PARAM = "SHORT_OFFER_TRIAL_PERIOD_PARAM";
    public static final String TAG = "PaywallOptionsModal";
    public static final String TERMS_RESULT_KEY = "TERMS_RESULT_KEY";
    private PaywallOptionsModalBinding _binding;

    /* compiled from: PaywallOptionsModal.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferDuration.values().length];
            try {
                iArr[OfferDuration.WEEKLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferDuration.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferDuration.THREE_MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OfferDuration.ANNUAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final PaywallOptionsModalBinding getBinding() {
        PaywallOptionsModalBinding paywallOptionsModalBinding = this._binding;
        Intrinsics.checkNotNull(paywallOptionsModalBinding);
        return paywallOptionsModalBinding;
    }

    @Override // com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme);
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = PaywallOptionsModalBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        configureView();
    }

    private final void configureView() {
        OfferDuration offerDuration;
        int i;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(SHORT_OFFER_DURATION_PARAM) : null;
        OfferDuration offerDuration2 = serializable instanceof OfferDuration ? (OfferDuration) serializable : null;
        if (offerDuration2 == null) {
            offerDuration2 = OfferDuration.MONTHLY;
        }
        Bundle arguments2 = getArguments();
        final String str = (arguments2 == null || (string5 = arguments2.getString(SHORT_OFFER_PRICE_PARAM)) == null) ? "" : string5;
        Bundle arguments3 = getArguments();
        final String str2 = (arguments3 == null || (string4 = arguments3.getString(SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM)) == null) ? "" : string4;
        Bundle arguments4 = getArguments();
        int i2 = arguments4 != null ? arguments4.getInt(SHORT_OFFER_TRIAL_PERIOD_PARAM) : 0;
        Bundle arguments5 = getArguments();
        Serializable serializable2 = arguments5 != null ? arguments5.getSerializable(LONG_OFFER_DURATION_PARAM) : null;
        OfferDuration offerDuration3 = serializable2 instanceof OfferDuration ? (OfferDuration) serializable2 : null;
        if (offerDuration3 == null) {
            offerDuration3 = OfferDuration.ANNUAL;
        }
        final OfferDuration offerDuration4 = offerDuration3;
        Bundle arguments6 = getArguments();
        String str3 = (arguments6 == null || (string3 = arguments6.getString(LONG_OFFER_PRICE_PARAM)) == null) ? "" : string3;
        Bundle arguments7 = getArguments();
        String str4 = (arguments7 == null || (string2 = arguments7.getString(LONG_OFFER_BASE_PRICE_PARAM)) == null) ? "" : string2;
        Bundle arguments8 = getArguments();
        String str5 = (arguments8 == null || (string = arguments8.getString(LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM)) == null) ? "" : string;
        Bundle arguments9 = getArguments();
        int i3 = arguments9 != null ? arguments9.getInt(LONG_OFFER_TRIAL_PERIOD_PARAM) : 0;
        Bundle arguments10 = getArguments();
        final boolean z = arguments10 != null ? arguments10.getBoolean(IS_SPECIAL_OFFER_PARAM) : false;
        Bundle arguments11 = getArguments();
        final boolean z2 = arguments11 != null ? arguments11.getBoolean(LONG_SUBSCRIBE_BUTTON_TEXT) : false;
        PaywallOptionsModalBinding binding = getBinding();
        binding.termsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallOptionsModal.configureView$lambda$0$0(PaywallOptionsModal.this, view);
            }
        });
        binding.conditionsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallOptionsModal.configureView$lambda$0$1(PaywallOptionsModal.this, view);
            }
        });
        if (getContext() != null) {
            Button button = binding.continueButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            offerDuration = offerDuration2;
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            i = i2;
            button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        } else {
            offerDuration = offerDuration2;
            i = i2;
        }
        binding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallOptionsModal.configureView$lambda$0$2(PaywallOptionsModal.this, view);
            }
        });
        final OfferDuration offerDuration5 = offerDuration;
        final int i4 = i;
        binding.shortOfferContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallOptionsModal.configureView$lambda$0$3(PaywallOptionsModal.this, i4, z2, z, str, str2, offerDuration5, view);
            }
        });
        ConstraintLayout constraintLayout = binding.longOfferContainer;
        final String str6 = str3;
        final int i5 = i3;
        String str7 = str2;
        final String str8 = str5;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaywallOptionsModal.configureView$lambda$0$4(PaywallOptionsModal.this, i5, z2, z, str6, str8, offerDuration4, view);
            }
        };
        boolean z3 = z;
        boolean z4 = z2;
        constraintLayout.setOnClickListener(onClickListener);
        binding.shortOfferDetailsContainer.setDuration(offerDuration5);
        PaywallOptionsModalItem shortOfferDetailsContainer = binding.shortOfferDetailsContainer;
        Intrinsics.checkNotNullExpressionValue(shortOfferDetailsContainer, "shortOfferDetailsContainer");
        PaywallOptionsModalItem.setBasePrice$default(shortOfferDetailsContainer, null, false, 1, null);
        PaywallOptionsModalItem shortOfferDetailsContainer2 = binding.shortOfferDetailsContainer;
        Intrinsics.checkNotNullExpressionValue(shortOfferDetailsContainer2, "shortOfferDetailsContainer");
        PaywallOptionsModalItem.setPrice$default(shortOfferDetailsContainer2, null, false, 1, null);
        if (offerDuration5 == OfferDuration.WEEKLY) {
            binding.shortOfferDetailsContainer.setPricePerWeek(str7);
        } else {
            binding.shortOfferDetailsContainer.setPricePerMonth(str7);
        }
        binding.longOfferDetailsContainer.setDuration(offerDuration4);
        binding.shortOfferDetailsContainer.getOfferTickSelected().setAlpha(0.0f);
        updateContinueButton(i5, z4);
        updateFreeTrialTextView(z3, i5, str6, str8, offerDuration4);
        setLongOfferOfferPrices(offerDuration5, str6, str4, str8, i5, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(PaywallOptionsModal paywallOptionsModal, View view) {
        FragmentKt.setFragmentResult(paywallOptionsModal, TERMS_RESULT_KEY, BundleKt.bundleOf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(PaywallOptionsModal paywallOptionsModal, View view) {
        FragmentKt.setFragmentResult(paywallOptionsModal, PRIVACY_RESULT_KEY, BundleKt.bundleOf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(PaywallOptionsModal paywallOptionsModal, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        FragmentKt.setFragmentResult(paywallOptionsModal, "CONTINUE_RESULT_KEY", BundleKt.bundleOf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(PaywallOptionsModal paywallOptionsModal, int i, boolean z, boolean z2, String str, String str2, OfferDuration offerDuration, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        paywallOptionsModal.displayShortOffer();
        paywallOptionsModal.updateContinueButton(i, z);
        paywallOptionsModal.updateFreeTrialTextView(z2, i, str, str2, offerDuration);
        FragmentKt.setFragmentResult(paywallOptionsModal, OFFER_DURATION_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(OFFER_DURATION_PARAM, offerDuration)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(PaywallOptionsModal paywallOptionsModal, int i, boolean z, boolean z2, String str, String str2, OfferDuration offerDuration, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        paywallOptionsModal.displayLongOffer();
        paywallOptionsModal.updateContinueButton(i, z);
        paywallOptionsModal.updateFreeTrialTextView(z2, i, str, str2, offerDuration);
        FragmentKt.setFragmentResult(paywallOptionsModal, OFFER_DURATION_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(OFFER_DURATION_PARAM, offerDuration)));
    }

    private final void updateFreeTrialTextView(boolean isSpecialOffer, int trialPeriod, String price, String pricePerMonthOrWeek, OfferDuration offerDuration) {
        String quantityString;
        String string;
        int i = WhenMappings.$EnumSwitchMapping$0[offerDuration.ordinal()];
        if (i == 1) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, offerDuration.getDuration());
        } else if (i == 2) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, offerDuration.getDuration());
        } else if (i == 3) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months, offerDuration.getDuration(), Integer.valueOf(offerDuration.getDuration()));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            quantityString = getResources().getQuantityString(R.plurals.common_plural_years_without_digits, offerDuration.getDuration());
        }
        Intrinsics.checkNotNull(quantityString);
        String str = price + " / " + quantityString;
        if (isSpecialOffer) {
            getBinding().freeTrialTextView.setVisibility(8);
            getBinding().freeTrialTextView.setText("");
            return;
        }
        if (trialPeriod > 0) {
            String quantityString2 = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            String string2 = getResources().getString(R.string.paywall_some_days_free, quantityString2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getResources().getString(R.string.paywall_then_price_per_period, str);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            SpannableString spannableString = new SpannableString(string2 + " " + string3);
            SpannableString spannableString2 = spannableString;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, string2, 0, false, 6, (Object) null);
            int color = getContext() != null ? ContextCompat.getColor(requireContext(), R.color.text_label01) : -1;
            spannableString.setSpan(new ForegroundColorSpan(color), indexOf$default, string2.length() + indexOf$default, 33);
            int indexOf$default2 = StringsKt.indexOf$default((CharSequence) spannableString2, price, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(color), indexOf$default2, price.length() + indexOf$default2, 33);
            getBinding().freeTrialTextView.setText(spannableString2);
            return;
        }
        if (offerDuration == OfferDuration.WEEKLY) {
            String quantityString3 = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1);
            Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
            string = pricePerMonthOrWeek + " / " + quantityString3;
        } else {
            String quantityString4 = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1);
            Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
            string = getResources().getString(R.string.paywall_price_full, str, pricePerMonthOrWeek + " / " + quantityString4);
            Intrinsics.checkNotNull(string);
        }
        getBinding().freeTrialTextView.setText(string);
    }

    private final void updateContinueButton(int trialPeriod, boolean longSubscribeButtonText) {
        if (trialPeriod != 0) {
            displayFreeTrialContinueButton(trialPeriod, longSubscribeButtonText);
        } else {
            displayNormalContinueButton();
        }
    }

    private final void setLongOfferOfferPrices(OfferDuration shortOfferDuration, String price, String basePrice, String pricePerMonthOrWeek, int trialPeriod, boolean isSpecialOffer) {
        PaywallOptionsModalBinding binding = getBinding();
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            binding.longOfferDetailsContainer.setPricePerWeek(pricePerMonthOrWeek);
        } else {
            binding.longOfferDetailsContainer.setPricePerMonth(pricePerMonthOrWeek);
        }
        binding.trialLabelContainer.setVisibility(8);
        binding.bestOfferLabelContainer.setVisibility(8);
        if (isSpecialOffer) {
            if (basePrice.length() == 0) {
                PaywallOptionsModalItem longOfferDetailsContainer = binding.longOfferDetailsContainer;
                Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer, "longOfferDetailsContainer");
                PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer, null, false, 1, null);
            } else {
                PaywallOptionsModalItem longOfferDetailsContainer2 = binding.longOfferDetailsContainer;
                Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer2, "longOfferDetailsContainer");
                PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer2, basePrice, false, 2, null);
            }
            PaywallOptionsModalItem longOfferDetailsContainer3 = binding.longOfferDetailsContainer;
            Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer3, "longOfferDetailsContainer");
            PaywallOptionsModalItem.setPrice$default(longOfferDetailsContainer3, price, false, 2, null);
            binding.bestOfferLabelContainer.setVisibility(0);
            return;
        }
        PaywallOptionsModalItem longOfferDetailsContainer4 = binding.longOfferDetailsContainer;
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer4, "longOfferDetailsContainer");
        PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer4, null, false, 1, null);
        PaywallOptionsModalItem longOfferDetailsContainer5 = binding.longOfferDetailsContainer;
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer5, "longOfferDetailsContainer");
        PaywallOptionsModalItem.setPrice$default(longOfferDetailsContainer5, null, false, 1, null);
        if (trialPeriod > 0) {
            binding.trialLabelText.setText("Free " + trialPeriod + " day trial");
            binding.trialLabelContainer.setVisibility(0);
        }
        if (getContext() != null) {
            ConstraintLayout longOfferContainer = binding.longOfferContainer;
            Intrinsics.checkNotNullExpressionValue(longOfferContainer, "longOfferContainer");
            ConstraintLayout constraintLayout = longOfferContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                layoutParams.height = UIHelper.dip2px(requireContext, 60.0f);
                constraintLayout.setLayoutParams(layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    private final void displayShortOffer() {
        PaywallOptionsModalBinding binding = getBinding();
        binding.shortOfferDetailsContainer.getOfferTickSelected().animate().alpha(1.0f).setDuration(300L).withLayer().start();
        binding.longOfferDetailsContainer.getOfferTickSelected().animate().alpha(0.0f).setDuration(300L).withLayer().start();
        binding.shortOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        binding.longOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
        binding.shortOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
        binding.longOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
    }

    private final void displayLongOffer() {
        PaywallOptionsModalBinding binding = getBinding();
        binding.longOfferDetailsContainer.getOfferTickSelected().animate().alpha(1.0f).setDuration(300L).withLayer().start();
        binding.shortOfferDetailsContainer.getOfferTickSelected().animate().alpha(0.0f).setDuration(300L).withLayer().start();
        binding.shortOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
        binding.longOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        binding.shortOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        binding.longOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start();
    }

    private final void displayFreeTrialContinueButton(int trialPeriod, boolean longSubscribeButtonText) {
        String string;
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        Button button = getBinding().continueButton;
        if (longSubscribeButtonText) {
            string = getResources().getString(R.string.paywall_free_trial_purchase_button_long, quantityString);
        } else {
            string = getResources().getString(R.string.paywall_free_trial_purchase_button, quantityString);
        }
        button.setText(string);
    }

    private final void displayNormalContinueButton() {
        getBinding().continueButton.setText(R.string.common_continue);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: PaywallOptionsModal.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallOptionsModal$Companion;", "", "<init>", "()V", "TAG", "", "OFFER_DURATION_RESULT_KEY", "TERMS_RESULT_KEY", "PRIVACY_RESULT_KEY", "CONTINUE_RESULT_KEY", "OFFER_DURATION_PARAM", "SHORT_OFFER_DURATION_PARAM", "SHORT_OFFER_PRICE_PARAM", "SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM", "SHORT_OFFER_TRIAL_PERIOD_PARAM", "LONG_OFFER_DURATION_PARAM", "LONG_OFFER_PRICE_PARAM", "LONG_OFFER_BASE_PRICE_PARAM", "LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM", "LONG_OFFER_TRIAL_PERIOD_PARAM", "IS_SPECIAL_OFFER_PARAM", "LONG_SUBSCRIBE_BUTTON_TEXT", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallOptionsModal;", "shortOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "shortOfferPrice", "shortOfferPricePerMonthOrWeek", "shortOfferTrialPeriod", "", "longOfferDuration", "longOfferPrice", "longOfferBasePrice", "longOfferPricePerMonthOrWeek", "longOfferTrialPeriod", "isSpecialOffer", "", "longSubscribeButtonText", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaywallOptionsModal newInstance(OfferDuration shortOfferDuration, String shortOfferPrice, String shortOfferPricePerMonthOrWeek, int shortOfferTrialPeriod, OfferDuration longOfferDuration, String longOfferPrice, String longOfferBasePrice, String longOfferPricePerMonthOrWeek, int longOfferTrialPeriod, boolean isSpecialOffer, boolean longSubscribeButtonText) {
            Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
            Intrinsics.checkNotNullParameter(shortOfferPrice, "shortOfferPrice");
            Intrinsics.checkNotNullParameter(shortOfferPricePerMonthOrWeek, "shortOfferPricePerMonthOrWeek");
            Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
            Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
            Intrinsics.checkNotNullParameter(longOfferBasePrice, "longOfferBasePrice");
            Intrinsics.checkNotNullParameter(longOfferPricePerMonthOrWeek, "longOfferPricePerMonthOrWeek");
            PaywallOptionsModal paywallOptionsModal = new PaywallOptionsModal();
            Bundle bundle = new Bundle();
            bundle.putSerializable(PaywallOptionsModal.SHORT_OFFER_DURATION_PARAM, shortOfferDuration);
            bundle.putString(PaywallOptionsModal.SHORT_OFFER_PRICE_PARAM, shortOfferPrice);
            bundle.putString(PaywallOptionsModal.SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM, shortOfferPricePerMonthOrWeek);
            bundle.putInt(PaywallOptionsModal.SHORT_OFFER_TRIAL_PERIOD_PARAM, shortOfferTrialPeriod);
            bundle.putSerializable(PaywallOptionsModal.LONG_OFFER_DURATION_PARAM, longOfferDuration);
            bundle.putString(PaywallOptionsModal.LONG_OFFER_PRICE_PARAM, longOfferPrice);
            bundle.putString(PaywallOptionsModal.LONG_OFFER_BASE_PRICE_PARAM, longOfferBasePrice);
            bundle.putString(PaywallOptionsModal.LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM, longOfferPricePerMonthOrWeek);
            bundle.putInt(PaywallOptionsModal.LONG_OFFER_TRIAL_PERIOD_PARAM, longOfferTrialPeriod);
            bundle.putBoolean(PaywallOptionsModal.IS_SPECIAL_OFFER_PARAM, isSpecialOffer);
            bundle.putBoolean(PaywallOptionsModal.LONG_SUBSCRIBE_BUTTON_TEXT, longSubscribeButtonText);
            paywallOptionsModal.setArguments(bundle);
            return paywallOptionsModal;
        }
    }
}
