package com.lolaspeak.lolaspeak.modules.main.components;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.GiftForYouModalBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftForYouModal.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/components/GiftForYouModal;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/GiftForYouModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/GiftForYouModalBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftForYouModal extends EdgeToEdgeBottomSheetDialogFragment {
    public static final String ACTIVITY_SOURCE_PARAM = "ACTIVITY_SOURCE_PARAM";
    public static final String CONTINUE_RESULT_KEY = "CONTINUE_RESULT_KEY";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "GiftForYouModal";
    private GiftForYouModalBinding _binding;
    private ObjectAnimator starImageAnimator;

    private final GiftForYouModalBinding getBinding() {
        GiftForYouModalBinding giftForYouModalBinding = this._binding;
        Intrinsics.checkNotNull(giftForYouModalBinding);
        return giftForYouModalBinding;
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
        this._binding = GiftForYouModalBinding.inflate(inflater, container, false);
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
        Serializable serializable = arguments != null ? arguments.getSerializable(ACTIVITY_SOURCE_PARAM) : null;
        final Source source = serializable instanceof Source ? (Source) serializable : null;
        if (source == null) {
            source = Source.UNKNOWN;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getBinding().starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
        if (getContext() != null) {
            Button button = getBinding().continueButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        }
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftForYouModal.configureView$lambda$1(GiftForYouModal.this, source, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(GiftForYouModal giftForYouModal, Source source, View view) {
        FragmentKt.setFragmentResult(giftForYouModal, "CONTINUE_RESULT_KEY", BundleKt.bundleOf(TuplesKt.to(ACTIVITY_SOURCE_PARAM, source)));
        giftForYouModal.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ObjectAnimator objectAnimator = this.starImageAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this._binding = null;
    }

    /* compiled from: GiftForYouModal.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/components/GiftForYouModal$Companion;", "", "<init>", "()V", "TAG", "", "CONTINUE_RESULT_KEY", "ACTIVITY_SOURCE_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/main/components/GiftForYouModal;", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GiftForYouModal newInstance(Source source) {
            Intrinsics.checkNotNullParameter(source, "source");
            GiftForYouModal giftForYouModal = new GiftForYouModal();
            Bundle bundle = new Bundle();
            bundle.putSerializable(GiftForYouModal.ACTIVITY_SOURCE_PARAM, source);
            giftForYouModal.setArguments(bundle);
            return giftForYouModal;
        }
    }
}
