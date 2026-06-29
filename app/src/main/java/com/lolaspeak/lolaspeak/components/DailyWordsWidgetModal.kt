package com.lolaspeak.lolaspeak.components;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.DailyWordsWidgetModalBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DailyWordsWidgetModal.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/DailyWordsWidgetModal;", "Lcom/lolaspeak/lolaspeak/components/AdaptivePeekHeightBottomSheetDialogFragment;", "<init>", "()V", "result", "", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/DailyWordsWidgetModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/DailyWordsWidgetModalBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DailyWordsWidgetModal extends AdaptivePeekHeightBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY = "DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY";
    public static final String DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM = "DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM";
    private static final String IGNORE_WIDGET_ADDED_PARAM = "IGNORE_WIDGET_ADDED_PARAM";
    public static final String TAG = "DailyWordsWidgetModal";
    private DailyWordsWidgetModalBinding _binding;
    private boolean result;

    private final DailyWordsWidgetModalBinding getBinding() {
        DailyWordsWidgetModalBinding dailyWordsWidgetModalBinding = this._binding;
        Intrinsics.checkNotNull(dailyWordsWidgetModalBinding);
        return dailyWordsWidgetModalBinding;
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
        this._binding = DailyWordsWidgetModalBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.lolaspeak.lolaspeak.components.AdaptivePeekHeightBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        configureView();
    }

    private final void configureView() {
        Bundle arguments = getArguments();
        final boolean z = arguments != null ? arguments.getBoolean(IGNORE_WIDGET_ADDED_PARAM) : false;
        if (getContext() != null) {
            Button button = getBinding().addButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        }
        getBinding().addButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DailyWordsWidgetModal.configureView$lambda$0(DailyWordsWidgetModal.this, z, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(DailyWordsWidgetModal dailyWordsWidgetModal, boolean z, View view) {
        if (dailyWordsWidgetModal.getContext() != null) {
            DailyWordsWidget.Companion companion = DailyWordsWidget.INSTANCE;
            Context requireContext = dailyWordsWidgetModal.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.showWidgetPicker(requireContext, z);
        }
        dailyWordsWidgetModal.result = true;
        dailyWordsWidgetModal.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentKt.setFragmentResult(this, DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to(DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, Boolean.valueOf(this.result))));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: DailyWordsWidgetModal.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/DailyWordsWidgetModal$Companion;", "", "<init>", "()V", "TAG", "", "DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY", "DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM", "IGNORE_WIDGET_ADDED_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/components/DailyWordsWidgetModal;", "ignoreWidgetAdded", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ DailyWordsWidgetModal newInstance$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.newInstance(z);
        }

        public final DailyWordsWidgetModal newInstance(boolean ignoreWidgetAdded) {
            DailyWordsWidgetModal dailyWordsWidgetModal = new DailyWordsWidgetModal();
            Bundle bundle = new Bundle();
            bundle.putBoolean(DailyWordsWidgetModal.IGNORE_WIDGET_ADDED_PARAM, ignoreWidgetAdded);
            dailyWordsWidgetModal.setArguments(bundle);
            return dailyWordsWidgetModal;
        }
    }
}
