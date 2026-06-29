package com.lolaspeak.lolaspeak.modules.journey.components;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.JourneyLockedItemHintBinding;
import com.lolaspeak.lolaspeak.extensions.DateExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyLockedItemHint.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0003J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/components/JourneyLockedItemHint;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyLockedItemHintBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/JourneyLockedItemHintBinding;", "timer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyLockedItemHint extends EdgeToEdgeBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY = "JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY";
    public static final String TAG = "JourneyLockedItemHint";
    private JourneyLockedItemHintBinding _binding;
    private final CountDownTimerHelper timer = new CountDownTimerHelper();

    private final JourneyLockedItemHintBinding getBinding() {
        JourneyLockedItemHintBinding journeyLockedItemHintBinding = this._binding;
        Intrinsics.checkNotNull(journeyLockedItemHintBinding);
        return journeyLockedItemHintBinding;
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
        this._binding = JourneyLockedItemHintBinding.inflate(inflater, container, false);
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
        if (getContext() != null) {
            LinearLayout linearLayout = getBinding().unlockButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            linearLayout.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        }
        getBinding().unlockButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JourneyLockedItemHint.configureView$lambda$0(JourneyLockedItemHint.this, view);
            }
        });
        this.timer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = JourneyLockedItemHint.configureView$lambda$1(JourneyLockedItemHint.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                return configureView$lambda$1;
            }
        });
        this.timer.start(DateExtKt.getStartOfDay(DateExtKt.getTomorrow(new Date())).getTime() - System.currentTimeMillis(), 1800000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(JourneyLockedItemHint journeyLockedItemHint, View view) {
        FragmentKt.setFragmentResult(journeyLockedItemHint, JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY, BundleKt.bundleOf());
        journeyLockedItemHint.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(JourneyLockedItemHint journeyLockedItemHint, String hours, String minutes, String seconds, boolean z) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        journeyLockedItemHint.getBinding().timerTextView.setText(hours + " : " + minutes + " : " + seconds);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.timer.stop();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: JourneyLockedItemHint.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/components/JourneyLockedItemHint$Companion;", "", "<init>", "()V", "TAG", "", "JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/journey/components/JourneyLockedItemHint;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final JourneyLockedItemHint newInstance() {
            return new JourneyLockedItemHint();
        }
    }
}
