package com.lolaspeak.lolaspeak.modules.feedback.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.login.widget.ToolTipPopup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper;
import com.lolaspeak.lolaspeak.modules.feedback.FeedbackConfigurator;
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouterInput;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: FeedbackFragment.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002CDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0013J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010&\u001a\u00020\u0018H\u0016J\u0016\u0010'\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010(\u001a\u00020\u0018H\u0003J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u000fH\u0002J\b\u0010+\u001a\u00020\u0018H\u0002J\b\u0010,\u001a\u00020\u0018H\u0016J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010.\u001a\u00020\u00182\b\b\u0001\u0010/\u001a\u0002002\b\b\u0001\u00101\u001a\u000200H\u0002J\b\u00102\u001a\u00020\u0018H\u0016J\b\u00103\u001a\u00020\u0018H\u0016J\b\u00104\u001a\u00020\u0018H\u0016J\b\u00105\u001a\u00020\u0018H\u0016J\b\u00106\u001a\u00020\u0018H\u0016J\b\u00107\u001a\u00020\u0018H\u0016J\u001c\u00108\u001a\u00020\u00182\b\b\u0001\u0010/\u001a\u0002002\b\b\u0001\u00101\u001a\u000200H\u0002J\b\u00109\u001a\u00020\u0018H\u0016J\b\u0010:\u001a\u00020\u0018H\u0016J\b\u0010;\u001a\u00020\u0018H\u0016J\b\u0010<\u001a\u00020\u0018H\u0016J\b\u0010=\u001a\u00020\u0018H\u0016J\b\u0010>\u001a\u00020\u0018H\u0016J\b\u0010?\u001a\u00020\u0018H\u0016J\u0010\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020BH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment;", "Lcom/lolaspeak/lolaspeak/components/KeyboardAwareBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragmentInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/feedback/interactor/FeedbackInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/feedback/router/FeedbackRouterInput;", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentFeedbackBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/FragmentFeedbackBinding;", "selectedReaction", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackEmoji;", "skipOnDismiss", "", "dismissListener", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment$DismissListener;", "reactionNormalBackground", "Landroid/graphics/drawable/Drawable;", "reactionSelectedBackground", "setOnDismissListener", "", "listener", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "configure", "configureView", "selectReaction", "reaction", "textInputsClearFocus", "close", "setSkipOnDismiss", "displayFeedbackUI", "titleRes", "", "placeholderRes", "displayFeedbackEpisodeUI", "displayFeedbackWordsUI", "displayFeedbackCourseUI", "displayFeedbackChatUI", "displayFeedbackStudyBuddyUI", "displayFeedbackGrammarUI", "displayIssueUI", "displayFeedbackNewJourneyUI", "displayReportIssueUI", "displayEmailUI", "displayInAppReview", "displayGratitudeBanner", "displayIncorrectEmailBanner", "displayEmailDialog", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "DismissListener", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackFragment extends KeyboardAwareBottomSheetDialogFragment implements FeedbackFragmentInput {
    public static final String CHAT_ID_PARAM = "CHAT_ID_PARAM";
    public static final String CONTENT_ID_PARAM = "CONTENT_ID_PARAM";
    public static final String CONTENT_TYPE_PARAM = "CONTENT_TYPE_PARAM";
    public static final String COURSE_ID_PARAM = "COURSE_ID_PARAM";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DIALOG_KIND_PARAM = "DIALOG_KIND_PARAM";
    public static final String ENGLISH_LEVEL_PARAM = "ENGLISH_LEVEL_PARAM";
    public static final String EPISODE_ID_PARAM = "EPISODE_ID_PARAM";
    public static final String EXTENDED_CONTENT_PARAM = "EXTENDED_CONTENT_PARAM";
    public static final String EXTENDED_TYPE_PARAM = "EXTENDED_TYPE_PARAM";
    public static final String NEW_JOURNEY_ITEM_FEEDBACK_PARAM = "NEW_JOURNEY_ITEM_FEEDBACK_PARAM";
    public static final String PHRASE_ID_PARAM = "PHRASE_ID_PARAM";
    public static final String TAG = "FeedbackFragment";
    public static final String WORD_ID_PARAM = "WORD_ID_PARAM";
    private FragmentFeedbackBinding _binding;
    private DismissListener dismissListener;
    private FeedbackInteractorInput interactor;
    private Drawable reactionNormalBackground;
    private Drawable reactionSelectedBackground;
    private FeedbackRouterInput router;
    private FeedbackEmoji selectedReaction;
    private boolean skipOnDismiss;

    /* compiled from: FeedbackFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment$DismissListener;", "", "onFeedbackDialogDismissed", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DismissListener {
        void onFeedbackDialogDismissed();
    }

    /* compiled from: FeedbackFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeedbackEmoji.values().length];
            try {
                iArr[FeedbackEmoji.MEH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackEmoji.OKAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackEmoji.SUPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final FragmentFeedbackBinding getBinding() {
        FragmentFeedbackBinding fragmentFeedbackBinding = this._binding;
        Intrinsics.checkNotNull(fragmentFeedbackBinding);
        return fragmentFeedbackBinding;
    }

    public final void setOnDismissListener(DismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dismissListener = listener;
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
        this._binding = FragmentFeedbackBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.lolaspeak.lolaspeak.components.AdaptivePeekHeightBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FeedbackConfigurator.INSTANCE.configure(this);
        configureView();
        FeedbackInteractorInput feedbackInteractorInput = this.interactor;
        if (feedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            feedbackInteractorInput = null;
        }
        feedbackInteractorInput.initialize();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void configure(FeedbackInteractorInput interactor, FeedbackRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.reactionNormalBackground = BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
        this.reactionSelectedBackground = BackgroundFactory.highlightedButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
        final FragmentFeedbackBinding binding = getBinding();
        binding.reactionMehBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        binding.reactionOkayBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        binding.reactionSuperBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        binding.reactionMeh.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.configureView$lambda$0$0(FeedbackFragment.this, view);
            }
        });
        binding.reactionOkay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.configureView$lambda$0$1(FeedbackFragment.this, view);
            }
        });
        binding.reactionSuper.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.configureView$lambda$0$2(FeedbackFragment.this, view);
            }
        });
        binding.messageInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f));
        binding.messageInput.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$0$3;
                configureView$lambda$0$3 = FeedbackFragment.configureView$lambda$0$3(view, motionEvent);
                return configureView$lambda$0$3;
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        ViewCompat.setOnApplyWindowInsetsListener(requireActivity().getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda7
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$4;
                configureView$lambda$0$4 = FeedbackFragment.configureView$lambda$0$4(Ref.ObjectRef.this, binding, this, view, windowInsetsCompat);
                return configureView$lambda$0$4;
            }
        });
        binding.getRoot().setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$0$5;
                configureView$lambda$0$5 = FeedbackFragment.configureView$lambda$0$5(FragmentFeedbackBinding.this, this, view, motionEvent);
                return configureView$lambda$0$5;
            }
        });
        binding.emailInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f));
        binding.emailInput.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$0$6;
                configureView$lambda$0$6 = FeedbackFragment.configureView$lambda$0$6(view, motionEvent);
                return configureView$lambda$0$6;
            }
        });
        binding.skipTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.configureView$lambda$0$7(FeedbackFragment.this, binding, view);
            }
        });
        binding.sendButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(context, 16.0f, 1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(FeedbackFragment feedbackFragment, View view) {
        feedbackFragment.selectReaction(FeedbackEmoji.MEH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(FeedbackFragment feedbackFragment, View view) {
        feedbackFragment.selectReaction(FeedbackEmoji.OKAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(FeedbackFragment feedbackFragment, View view) {
        feedbackFragment.selectReaction(FeedbackEmoji.SUPER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$3(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        if ((motionEvent.getAction() & 255) == 1) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0036, code lost:
    
        if (r5 == null) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.core.view.WindowInsetsCompat configureView$lambda$0$4(kotlin.jvm.internal.Ref.ObjectRef r2, com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding r3, com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment r4, android.view.View r5, androidx.core.view.WindowInsetsCompat r6) {
        /*
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r5 = "insets"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            int r5 = androidx.core.view.WindowInsetsCompat.Type.ime()
            boolean r5 = r6.isVisible(r5)
            int r0 = androidx.core.view.WindowInsetsCompat.Type.ime()
            androidx.core.graphics.Insets r0 = r6.getInsets(r0)
            int r0 = r0.bottom
            int r1 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            androidx.core.graphics.Insets r6 = r6.getInsets(r1)
            int r6 = r6.bottom
            if (r5 == 0) goto L4b
            android.widget.EditText r5 = r3.messageInput
            java.lang.CharSequence r5 = r5.getHint()
            java.lang.String r1 = ""
            if (r5 == 0) goto L38
            java.lang.String r5 = r5.toString()
            if (r5 != 0) goto L39
        L38:
            r5 = r1
        L39:
            r2.element = r5
            android.widget.EditText r2 = r3.messageInput
            r5 = r1
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2.setHint(r5)
            android.widget.EditText r2 = r3.emailInput
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2.setHint(r1)
            goto L65
        L4b:
            android.widget.EditText r5 = r3.messageInput
            T r2 = r2.element
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r5.setHint(r2)
            android.widget.EditText r2 = r3.messageInput
            r2.clearFocus()
            android.widget.EditText r2 = r3.emailInput
            int r5 = com.lolaspeak.lolaspeak.R.string.screen_setting_auth_error_empty_email
            r2.setHint(r5)
            android.widget.EditText r2 = r3.emailInput
            r2.clearFocus()
        L65:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r3.getRoot()
            java.lang.String r5 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            android.view.View r2 = (android.view.View) r2
            androidx.constraintlayout.widget.ConstraintLayout r5 = r3.getRoot()
            int r5 = r5.getHeight()
            android.widget.TextView r3 = r3.skipTextView
            int r3 = r3.getTop()
            int r5 = r5 - r3
            r4.handleKeyboardHeightChange(r2, r5, r0, r6)
            androidx.core.view.WindowInsetsCompat r2 = androidx.core.view.WindowInsetsCompat.CONSUMED
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment.configureView$lambda$0$4(kotlin.jvm.internal.Ref$ObjectRef, com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding, com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment, android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$5(FragmentFeedbackBinding fragmentFeedbackBinding, FeedbackFragment feedbackFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || (!fragmentFeedbackBinding.messageInput.isFocused() && !fragmentFeedbackBinding.emailInput.isFocused())) {
            return false;
        }
        feedbackFragment.textInputsClearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$6(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        if ((motionEvent.getAction() & 255) == 1) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(FeedbackFragment feedbackFragment, FragmentFeedbackBinding fragmentFeedbackBinding, View view) {
        feedbackFragment.textInputsClearFocus();
        FeedbackInteractorInput feedbackInteractorInput = feedbackFragment.interactor;
        if (feedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            feedbackInteractorInput = null;
        }
        feedbackInteractorInput.skipFeedback(feedbackFragment.selectedReaction, fragmentFeedbackBinding.messageInput.getText().toString());
    }

    private final void selectReaction(FeedbackEmoji reaction) {
        FrameLayout frameLayout;
        TextView textView;
        Drawable secondaryButton$default;
        this.selectedReaction = reaction;
        Context context = getContext();
        if (context == null) {
            return;
        }
        FragmentFeedbackBinding binding = getBinding();
        int i = WhenMappings.$EnumSwitchMapping$0[reaction.ordinal()];
        if (i == 1) {
            frameLayout = binding.reactionMehBackground;
        } else if (i == 2) {
            frameLayout = binding.reactionOkayBackground;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            frameLayout = binding.reactionSuperBackground;
        }
        FrameLayout frameLayout2 = frameLayout;
        Intrinsics.checkNotNull(frameLayout2);
        for (FrameLayout frameLayout3 : CollectionsKt.listOf((Object[]) new FrameLayout[]{binding.reactionMehBackground, binding.reactionOkayBackground, binding.reactionSuperBackground})) {
            if (Intrinsics.areEqual(frameLayout3, frameLayout2)) {
                secondaryButton$default = BackgroundFactory.highlightedButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
            } else {
                secondaryButton$default = BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null);
            }
            frameLayout3.setBackground(secondaryButton$default);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[reaction.ordinal()];
        if (i2 == 1) {
            textView = binding.reactionMehText;
        } else if (i2 == 2) {
            textView = binding.reactionOkayText;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            textView = binding.reactionSuperText;
        }
        Intrinsics.checkNotNull(textView);
        for (TextView textView2 : CollectionsKt.listOf((Object[]) new TextView[]{binding.reactionMehText, binding.reactionOkayText, binding.reactionSuperText})) {
            textView2.setAlpha(Intrinsics.areEqual(textView2, textView) ? 1.0f : 0.4f);
        }
    }

    private final void textInputsClearFocus() {
        FragmentFeedbackBinding binding = getBinding();
        EditText messageInput = binding.messageInput;
        Intrinsics.checkNotNullExpressionValue(messageInput, "messageInput");
        ViewExtKt.hideKeyboard(messageInput);
        binding.messageInput.clearFocus();
        EditText emailInput = binding.emailInput;
        Intrinsics.checkNotNullExpressionValue(emailInput, "emailInput");
        ViewExtKt.hideKeyboard(emailInput);
        binding.emailInput.clearFocus();
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void close() {
        FeedbackRouterInput feedbackRouterInput = this.router;
        if (feedbackRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            feedbackRouterInput = null;
        }
        feedbackRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void setSkipOnDismiss(boolean skipOnDismiss) {
        this.skipOnDismiss = skipOnDismiss;
    }

    private final void displayFeedbackUI(int titleRes, int placeholderRes) {
        final FragmentFeedbackBinding binding = getBinding();
        binding.emailUIContainer.setVisibility(8);
        binding.faceIcon.setImageResource(R.drawable.ic_face_feedback);
        binding.titleTextView.setText(titleRes);
        binding.reactionContainer.setVisibility(0);
        binding.messageInput.setHint(placeholderRes);
        binding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.displayFeedbackUI$lambda$0$0(FeedbackFragment.this, binding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFeedbackUI$lambda$0$0(FeedbackFragment feedbackFragment, FragmentFeedbackBinding fragmentFeedbackBinding, View view) {
        feedbackFragment.textInputsClearFocus();
        FeedbackInteractorInput feedbackInteractorInput = feedbackFragment.interactor;
        if (feedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            feedbackInteractorInput = null;
        }
        feedbackInteractorInput.sendFeedback(feedbackFragment.selectedReaction, fragmentFeedbackBinding.messageInput.getText().toString(), true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackEpisodeUI() {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackWordsUI() {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackCourseUI() {
        displayFeedbackUI(R.string.screen_episodes_modal_course_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackChatUI() {
        displayFeedbackUI(R.string.feedback_first_chat_completed_title, R.string.feedback_first_chat_completed_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackStudyBuddyUI() {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackGrammarUI() {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder);
    }

    private final void displayIssueUI(int titleRes, int placeholderRes) {
        final FragmentFeedbackBinding binding = getBinding();
        binding.emailUIContainer.setVisibility(8);
        binding.faceIcon.setImageResource(R.drawable.ic_face_issue);
        binding.titleTextView.setText(titleRes);
        binding.reactionContainer.setVisibility(8);
        binding.messageInput.setHint(placeholderRes);
        binding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.displayIssueUI$lambda$0$0(FeedbackFragment.this, binding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayIssueUI$lambda$0$0(FeedbackFragment feedbackFragment, FragmentFeedbackBinding fragmentFeedbackBinding, View view) {
        feedbackFragment.textInputsClearFocus();
        FeedbackInteractorInput feedbackInteractorInput = feedbackFragment.interactor;
        if (feedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            feedbackInteractorInput = null;
        }
        feedbackInteractorInput.sendFeedback(feedbackFragment.selectedReaction, fragmentFeedbackBinding.messageInput.getText().toString(), true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayFeedbackNewJourneyUI() {
        displayIssueUI(R.string.bottom_modal_did_not_enjoy_it, R.string.bottom_modal_new_journey_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayReportIssueUI() {
        displayIssueUI(R.string.bottom_modal_see_an_issue, R.string.bottom_modal_issue_placeholder);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayEmailUI() {
        final FragmentFeedbackBinding binding = getBinding();
        binding.emailUIContainer.setVisibility(0);
        binding.faceIcon.setVisibility(8);
        binding.titleTextView.setVisibility(8);
        binding.reactionContainer.setVisibility(8);
        binding.messageInput.setVisibility(8);
        binding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedbackFragment.displayEmailUI$lambda$0$0(FeedbackFragment.this, binding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayEmailUI$lambda$0$0(FeedbackFragment feedbackFragment, FragmentFeedbackBinding fragmentFeedbackBinding, View view) {
        feedbackFragment.textInputsClearFocus();
        FeedbackInteractorInput feedbackInteractorInput = feedbackFragment.interactor;
        if (feedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            feedbackInteractorInput = null;
        }
        feedbackInteractorInput.sendFeedback(feedbackFragment.selectedReaction, fragmentFeedbackBinding.emailInput.getText().toString(), true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayInAppReview() {
        try {
            InAppReviewHelper inAppReviewHelper = InAppReviewHelper.INSTANCE;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            inAppReviewHelper.launchReviewFlow(requireActivity, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayGratitudeBanner() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Button sendButton = getBinding().sendButton;
            Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
            ViewExtKt.performHapticFeedback(sendButton);
            InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(activity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
            String string = getString(R.string.banner_issue_gratitude_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            InnerNotificationBanner.Builder title = duration.title(string);
            String string2 = getString(R.string.banner_issue_gratitude_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            title.message(string2).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayIncorrectEmailBanner() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Button sendButton = getBinding().sendButton;
            Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
            ViewExtKt.performHapticFeedback(sendButton);
            InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(activity, getView()).type(InnerNotificationBanner.NotificationType.ERROR).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            String string = getString(R.string.screen_setting_auth_error_incorrect_email);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duration.title(string).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput
    public void displayEmailDialog() {
        FeedbackRouterInput feedbackRouterInput = this.router;
        if (feedbackRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            feedbackRouterInput = null;
        }
        feedbackRouterInput.openEmailDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.skipOnDismiss) {
            FeedbackInteractorInput feedbackInteractorInput = this.interactor;
            if (feedbackInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                feedbackInteractorInput = null;
            }
            feedbackInteractorInput.sendFeedback(this.selectedReaction, getBinding().messageInput.getText().toString(), false);
        }
        DismissListener dismissListener = this.dismissListener;
        if (dismissListener != null) {
            dismissListener.onFeedbackDialogDismissed();
        }
    }

    /* compiled from: FeedbackFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0097\u0001\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment$Companion;", "", "<init>", "()V", "TAG", "", "DIALOG_KIND_PARAM", "EPISODE_ID_PARAM", "COURSE_ID_PARAM", "CHAT_ID_PARAM", "CONTENT_TYPE_PARAM", "CONTENT_ID_PARAM", "ENGLISH_LEVEL_PARAM", "EXTENDED_TYPE_PARAM", "EXTENDED_CONTENT_PARAM", "NEW_JOURNEY_ITEM_FEEDBACK_PARAM", "WORD_ID_PARAM", "PHRASE_ID_PARAM", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment;", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "episodeId", "", "courseId", "chatId", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "contentId", "englishLevel", "extendedType", "extendedContent", "newJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "wordId", "phraseId", "(Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ FeedbackFragment newInstance$default(Companion companion, FeedbackDialogKind feedbackDialogKind, Integer num, Integer num2, Integer num3, IssueReportSource issueReportSource, Integer num4, String str, String str2, String str3, NewJourneyItemFeedback newJourneyItemFeedback, Integer num5, Integer num6, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                num2 = null;
            }
            if ((i & 8) != 0) {
                num3 = null;
            }
            if ((i & 16) != 0) {
                issueReportSource = null;
            }
            if ((i & 32) != 0) {
                num4 = null;
            }
            if ((i & 64) != 0) {
                str = null;
            }
            if ((i & 128) != 0) {
                str2 = null;
            }
            if ((i & 256) != 0) {
                str3 = null;
            }
            if ((i & 512) != 0) {
                newJourneyItemFeedback = null;
            }
            if ((i & 1024) != 0) {
                num5 = null;
            }
            if ((i & 2048) != 0) {
                num6 = null;
            }
            return companion.newInstance(feedbackDialogKind, num, num2, num3, issueReportSource, num4, str, str2, str3, newJourneyItemFeedback, num5, num6);
        }

        public final FeedbackFragment newInstance(FeedbackDialogKind dialogKind, Integer episodeId, Integer courseId, Integer chatId, IssueReportSource contentType, Integer contentId, String englishLevel, String extendedType, String extendedContent, NewJourneyItemFeedback newJourneyItemFeedback, Integer wordId, Integer phraseId) {
            Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
            FeedbackFragment feedbackFragment = new FeedbackFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(FeedbackFragment.DIALOG_KIND_PARAM, dialogKind);
            if (episodeId != null) {
                bundle.putInt(FeedbackFragment.EPISODE_ID_PARAM, episodeId.intValue());
            }
            if (courseId != null) {
                bundle.putInt(FeedbackFragment.COURSE_ID_PARAM, courseId.intValue());
            }
            if (chatId != null) {
                bundle.putInt(FeedbackFragment.CHAT_ID_PARAM, chatId.intValue());
            }
            bundle.putSerializable(FeedbackFragment.CONTENT_TYPE_PARAM, contentType);
            if (contentId != null) {
                bundle.putInt(FeedbackFragment.CONTENT_ID_PARAM, contentId.intValue());
            }
            if (englishLevel != null) {
                bundle.putString(FeedbackFragment.ENGLISH_LEVEL_PARAM, englishLevel);
            }
            if (extendedType != null) {
                bundle.putString(FeedbackFragment.EXTENDED_TYPE_PARAM, extendedType);
            }
            if (extendedContent != null) {
                bundle.putString(FeedbackFragment.EXTENDED_CONTENT_PARAM, extendedContent);
            }
            if (newJourneyItemFeedback != null) {
                bundle.putParcelable(FeedbackFragment.NEW_JOURNEY_ITEM_FEEDBACK_PARAM, newJourneyItemFeedback);
            }
            if (wordId != null) {
                bundle.putInt(FeedbackFragment.WORD_ID_PARAM, wordId.intValue());
            }
            if (phraseId != null) {
                bundle.putInt(FeedbackFragment.PHRASE_ID_PARAM, phraseId.intValue());
            }
            feedbackFragment.setArguments(bundle);
            return feedbackFragment;
        }
    }
}
