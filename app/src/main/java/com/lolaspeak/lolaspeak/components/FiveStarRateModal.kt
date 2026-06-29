package com.lolaspeak.lolaspeak.components;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FiveStarRateModalBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: FiveStarRateModal.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010%\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020#H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/FiveStarRateModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/FiveStarRateModalBinding;", "result", "", "showGratitude", "", "showJourneyItemTypeSettings", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "requestJourneySettings", "requestToDisableItemType", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "mainHandler", "Landroid/os/Handler;", "starIcons", "", "Landroid/widget/ImageView;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "onStarClick", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onDestroyView", "JourneyItemTypeSettingsMode", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FiveStarRateModal extends EdgeToEdgeBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY = "FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY";
    public static final String FIVE_STAR_RATE_MODAL_RESULT_KEY = "FIVE_STAR_RATE_MODAL_RESULT_KEY";
    public static final String FIVE_STAR_RATE_MODAL_SKIP_KEY = "FIVE_STAR_RATE_MODAL_SKIP_KEY";
    private static final String JOURNEY_ITEM_TYPE_PARAM = "JOURNEY_ITEM_TYPE_PARAM";
    public static final String RATE_RESULT_PARAM = "RATE_RESULT_PARAM";
    public static final String REQUEST_JOURNEY_SETTINGS_RESULT_PARAM = "REQUEST_JOURNEY_SETTINGS_RESULT_PARAM";
    public static final String REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM = "REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM";
    private static final String SHOW_GRATITUDE_PARAM = "SHOW_GRATITUDE_PARAM";
    private static final String SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM = "SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM";
    public static final String TAG = "FiveStarRateModal";
    private FiveStarRateModalBinding _binding;
    private JourneyItemType journeyItemType;
    private boolean requestJourneySettings;
    private boolean requestToDisableItemType;
    private int result;
    private boolean showGratitude;
    private JourneyItemTypeSettingsMode showJourneyItemTypeSettings = JourneyItemTypeSettingsMode.HIDDEN;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final List<ImageView> starIcons = new ArrayList();

    private final FiveStarRateModalBinding getBinding() {
        FiveStarRateModalBinding fiveStarRateModalBinding = this._binding;
        Intrinsics.checkNotNull(fiveStarRateModalBinding);
        return fiveStarRateModalBinding;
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
        this._binding = FiveStarRateModalBinding.inflate(inflater, container, false);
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
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.showGratitude = arguments.getBoolean(SHOW_GRATITUDE_PARAM, false);
            Serializable serializable = arguments.getSerializable(SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM);
            JourneyItemTypeSettingsMode journeyItemTypeSettingsMode = serializable instanceof JourneyItemTypeSettingsMode ? (JourneyItemTypeSettingsMode) serializable : null;
            if (journeyItemTypeSettingsMode == null) {
                journeyItemTypeSettingsMode = JourneyItemTypeSettingsMode.HIDDEN;
            }
            this.showJourneyItemTypeSettings = journeyItemTypeSettingsMode;
            Serializable serializable2 = arguments.getSerializable(JOURNEY_ITEM_TYPE_PARAM);
            this.journeyItemType = serializable2 instanceof JourneyItemType ? (JourneyItemType) serializable2 : null;
        }
        List<ImageView> list = this.starIcons;
        ImageView starIcon1 = getBinding().starIcon1;
        Intrinsics.checkNotNullExpressionValue(starIcon1, "starIcon1");
        list.add(starIcon1);
        List<ImageView> list2 = this.starIcons;
        ImageView starIcon2 = getBinding().starIcon2;
        Intrinsics.checkNotNullExpressionValue(starIcon2, "starIcon2");
        list2.add(starIcon2);
        List<ImageView> list3 = this.starIcons;
        ImageView starIcon3 = getBinding().starIcon3;
        Intrinsics.checkNotNullExpressionValue(starIcon3, "starIcon3");
        list3.add(starIcon3);
        List<ImageView> list4 = this.starIcons;
        ImageView starIcon4 = getBinding().starIcon4;
        Intrinsics.checkNotNullExpressionValue(starIcon4, "starIcon4");
        list4.add(starIcon4);
        List<ImageView> list5 = this.starIcons;
        ImageView starIcon5 = getBinding().starIcon5;
        Intrinsics.checkNotNullExpressionValue(starIcon5, "starIcon5");
        list5.add(starIcon5);
        getBinding().starButton1.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.this.onStarClick(1);
            }
        });
        getBinding().starButton2.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.this.onStarClick(2);
            }
        });
        getBinding().starButton3.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.this.onStarClick(3);
            }
        });
        getBinding().starButton4.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.this.onStarClick(4);
            }
        });
        getBinding().starButton5.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.this.onStarClick(5);
            }
        });
        if (getContext() != null) {
            LinearLayout linearLayout = getBinding().settingsButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            linearLayout.setBackground(backgroundFactory.secondaryButton(requireContext, 16.0f, 1.0f));
        }
        getBinding().settingsButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.configureView$lambda$6(FiveStarRateModal.this, view);
            }
        });
        getBinding().typeSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                FiveStarRateModal.configureView$lambda$7(FiveStarRateModal.this, compoundButton, z);
            }
        });
        if (getContext() != null) {
            Button button = getBinding().continueButton;
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            button.setBackground(backgroundFactory2.primaryButton(requireContext2, 16.0f, 1.0f));
        }
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FiveStarRateModal.configureView$lambda$8(FiveStarRateModal.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$6(FiveStarRateModal fiveStarRateModal, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        fiveStarRateModal.requestJourneySettings = true;
        fiveStarRateModal.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$7(FiveStarRateModal fiveStarRateModal, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        SwitchCompat typeSwitch = fiveStarRateModal.getBinding().typeSwitch;
        Intrinsics.checkNotNullExpressionValue(typeSwitch, "typeSwitch");
        ViewExtKt.performHapticFeedback(typeSwitch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$8(FiveStarRateModal fiveStarRateModal, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        fiveStarRateModal.requestToDisableItemType = !fiveStarRateModal.getBinding().typeSwitch.isChecked();
        fiveStarRateModal.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStarClick(int result) {
        int i;
        int i2;
        if (this.result == 0) {
            this.result = result;
            TextView headerTextView = getBinding().headerTextView;
            Intrinsics.checkNotNullExpressionValue(headerTextView, "headerTextView");
            ViewExtKt.performHapticFeedback(headerTextView);
            Iterator<Integer> it = RangesKt.until(0, result).iterator();
            while (it.hasNext()) {
                this.starIcons.get(((IntIterator) it).nextInt()).setImageResource(R.drawable.ic_star_34_yellow);
            }
            if (result < 4 && this.showJourneyItemTypeSettings != JourneyItemTypeSettingsMode.HIDDEN) {
                JourneyItemType journeyItemType = this.journeyItemType;
                if (journeyItemType != null) {
                    if (journeyItemType == JourneyItemType.WORDS || journeyItemType == JourneyItemType.WORDS_IN_PROGRESS) {
                        i = R.string.content_kind_settings_words;
                        i2 = R.drawable.ic_journey_new_words_24;
                    } else {
                        i = journeyItemType.getTitleTextRes();
                        i2 = journeyItemType.getIcon24Res();
                    }
                    getBinding().typeTextView.setText(i);
                    getBinding().typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(i2, 0, 0, 0);
                    if (getContext() != null) {
                        getBinding().typeTextView.setTextColor(requireContext().getColor(journeyItemType.getTitleColorRes()));
                    }
                }
                if (this.showJourneyItemTypeSettings == JourneyItemTypeSettingsMode.FULL_EXTENDED_UI) {
                    getBinding().journeySettingsSwitchContainer.setVisibility(0);
                } else {
                    getBinding().journeySettingsSwitchContainer.setVisibility(8);
                }
                getBinding().journeySettingsContainer.setAlpha(0.0f);
                LinearLayout journeySettingsContainer = getBinding().journeySettingsContainer;
                Intrinsics.checkNotNullExpressionValue(journeySettingsContainer, "journeySettingsContainer");
                ViewExtKt.visible(journeySettingsContainer, true, 300L);
                FragmentKt.setFragmentResult(this, FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY, BundleKt.bundleOf());
                return;
            }
            if (this.showGratitude) {
                getBinding().headerTextView.setText(R.string.banner_issue_gratitude_title);
                this.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.FiveStarRateModal$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FiveStarRateModal.this.dismissAllowingStateLoss();
                    }
                }, 500L);
            } else {
                dismiss();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mainHandler.removeCallbacksAndMessages(null);
        int i = this.result;
        if (i == 0) {
            FragmentKt.setFragmentResult(this, FIVE_STAR_RATE_MODAL_SKIP_KEY, BundleKt.bundleOf());
        } else {
            FragmentKt.setFragmentResult(this, FIVE_STAR_RATE_MODAL_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(RATE_RESULT_PARAM, Integer.valueOf(i)), TuplesKt.to(REQUEST_JOURNEY_SETTINGS_RESULT_PARAM, Boolean.valueOf(this.requestJourneySettings)), TuplesKt.to(REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM, Boolean.valueOf(this.requestToDisableItemType))));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FiveStarRateModal.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "", "<init>", "(Ljava/lang/String;I)V", "FULL_EXTENDED_UI", "SETTINGS_BUTTON_ONLY", "HIDDEN", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JourneyItemTypeSettingsMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ JourneyItemTypeSettingsMode[] $VALUES;
        public static final JourneyItemTypeSettingsMode FULL_EXTENDED_UI = new JourneyItemTypeSettingsMode("FULL_EXTENDED_UI", 0);
        public static final JourneyItemTypeSettingsMode SETTINGS_BUTTON_ONLY = new JourneyItemTypeSettingsMode("SETTINGS_BUTTON_ONLY", 1);
        public static final JourneyItemTypeSettingsMode HIDDEN = new JourneyItemTypeSettingsMode("HIDDEN", 2);

        private static final /* synthetic */ JourneyItemTypeSettingsMode[] $values() {
            return new JourneyItemTypeSettingsMode[]{FULL_EXTENDED_UI, SETTINGS_BUTTON_ONLY, HIDDEN};
        }

        public static EnumEntries<JourneyItemTypeSettingsMode> getEntries() {
            return $ENTRIES;
        }

        public static JourneyItemTypeSettingsMode valueOf(String str) {
            return (JourneyItemTypeSettingsMode) Enum.valueOf(JourneyItemTypeSettingsMode.class, str);
        }

        public static JourneyItemTypeSettingsMode[] values() {
            return (JourneyItemTypeSettingsMode[]) $VALUES.clone();
        }

        private JourneyItemTypeSettingsMode(String str, int i) {
        }

        static {
            JourneyItemTypeSettingsMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: FiveStarRateModal.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$Companion;", "", "<init>", "()V", "TAG", "", "FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY", "FIVE_STAR_RATE_MODAL_SKIP_KEY", "FIVE_STAR_RATE_MODAL_RESULT_KEY", "RATE_RESULT_PARAM", "REQUEST_JOURNEY_SETTINGS_RESULT_PARAM", "REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM", "SHOW_GRATITUDE_PARAM", "SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM", "JOURNEY_ITEM_TYPE_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal;", "showGratitude", "", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FiveStarRateModal newInstance(boolean showGratitude, JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType) {
            Intrinsics.checkNotNullParameter(journeyItemTypeSettingsMode, "journeyItemTypeSettingsMode");
            FiveStarRateModal fiveStarRateModal = new FiveStarRateModal();
            Bundle bundle = new Bundle();
            bundle.putBoolean(FiveStarRateModal.SHOW_GRATITUDE_PARAM, showGratitude);
            bundle.putSerializable(FiveStarRateModal.SHOW_JOURNEY_ITEM_TYPE_SETTINGS_PARAM, journeyItemTypeSettingsMode);
            bundle.putSerializable(FiveStarRateModal.JOURNEY_ITEM_TYPE_PARAM, journeyItemType);
            fiveStarRateModal.setArguments(bundle);
            return fiveStarRateModal;
        }
    }
}
