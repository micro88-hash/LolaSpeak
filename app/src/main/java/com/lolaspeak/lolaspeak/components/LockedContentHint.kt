package com.lolaspeak.lolaspeak.components;

import android.content.Context;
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
import com.lolaspeak.lolaspeak.databinding.LockedContentHintBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LockedContentHint.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/LockedContentHint;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/LockedContentHintBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/LockedContentHintBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "configureView", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LockedContentHint extends EdgeToEdgeBottomSheetDialogFragment {
    private static final String BUTTON_TEXT_RES_ID_PARAM = "BUTTON_TEXT_RES_ID_PARAM";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ICON_RES_ID_PARAM = "ICON_RES_ID_PARAM";
    public static final String LOCKED_CONTENT_HINT_REQUEST_KEY = "LOCKED_CONTENT_HINT_REQUEST_KEY";
    public static final String TAG = "LockedContentHint";
    private static final String TEXT_RES_ID_PARAM = "TEXT_RES_ID_PARAM";
    private LockedContentHintBinding _binding;

    private final LockedContentHintBinding getBinding() {
        LockedContentHintBinding lockedContentHintBinding = this._binding;
        Intrinsics.checkNotNull(lockedContentHintBinding);
        return lockedContentHintBinding;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = LockedContentHintBinding.inflate(inflater, container, false);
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
        int i = arguments != null ? arguments.getInt(ICON_RES_ID_PARAM) : R.drawable.ic_locked_content_glassy;
        Bundle arguments2 = getArguments();
        int i2 = arguments2 != null ? arguments2.getInt(TEXT_RES_ID_PARAM) : R.string.screen_journey_locked_content_hint_text;
        Bundle arguments3 = getArguments();
        int i3 = arguments3 != null ? arguments3.getInt(BUTTON_TEXT_RES_ID_PARAM) : R.string.common_continue;
        LockedContentHintBinding binding = getBinding();
        if (i == 0) {
            binding.icon.setVisibility(8);
        } else {
            binding.icon.setVisibility(0);
            binding.icon.setImageResource(i);
        }
        binding.message.setText(i2);
        if (i3 == 0) {
            binding.actionButton.setVisibility(8);
            return;
        }
        if (getContext() != null) {
            Button button = binding.actionButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        }
        binding.actionButton.setVisibility(0);
        binding.actionButton.setText(i3);
        binding.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.LockedContentHint$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LockedContentHint.configureView$lambda$0$0(LockedContentHint.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(LockedContentHint lockedContentHint, View view) {
        FragmentKt.setFragmentResult(lockedContentHint, LOCKED_CONTENT_HINT_REQUEST_KEY, BundleKt.bundleOf());
        lockedContentHint.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: LockedContentHint.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/LockedContentHint$Companion;", "", "<init>", "()V", "TAG", "", "LOCKED_CONTENT_HINT_REQUEST_KEY", "ICON_RES_ID_PARAM", "TEXT_RES_ID_PARAM", "BUTTON_TEXT_RES_ID_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/components/LockedContentHint;", "iconResId", "", "textResId", "buttonTextResId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ LockedContentHint newInstance$default(Companion companion, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 4) != 0) {
                i3 = 0;
            }
            return companion.newInstance(i, i2, i3);
        }

        public final LockedContentHint newInstance(int iconResId, int textResId, int buttonTextResId) {
            LockedContentHint lockedContentHint = new LockedContentHint();
            Bundle bundle = new Bundle();
            bundle.putInt(LockedContentHint.ICON_RES_ID_PARAM, iconResId);
            bundle.putInt(LockedContentHint.TEXT_RES_ID_PARAM, textResId);
            bundle.putInt(LockedContentHint.BUTTON_TEXT_RES_ID_PARAM, buttonTextResId);
            lockedContentHint.setArguments(bundle);
            return lockedContentHint;
        }
    }
}
