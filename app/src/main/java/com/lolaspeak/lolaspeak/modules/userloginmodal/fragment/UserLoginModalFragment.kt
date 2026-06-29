package com.lolaspeak.lolaspeak.modules.userloginmodal.fragment;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.FragmentUserLoginModalBinding;
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.userloginmodal.UserLoginModalConfigurator;
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput;
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouterInput;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserLoginModalFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\fH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010$\u001a\u00020\u0018H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0018H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragment;", "Lcom/lolaspeak/lolaspeak/components/KeyboardAwareBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragmentInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/interactor/UserLoginModalInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/router/UserLoginModalRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentUserLoginModalBinding;", "appearHandled", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "onAppearAnimationFinished", "configure", "configureView", "displayHeaderUI", "isLolaSpeakApp", "close", "displayButtonLoader", "visible", "getActionButtonText", "", "displayHideKeyboard", "displaySuccessEmailSent", "email", "", "displayIncorrectEmail", "displayMainActivity", "submitEmail", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLoginModalFragment extends KeyboardAwareBottomSheetDialogFragment implements UserLoginModalFragmentInput {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "UserLoginModalFragment";
    private boolean appearHandled;
    private FragmentUserLoginModalBinding binding;
    private UserLoginModalInteractorInput interactor;
    private UserLoginModalRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.getContext().setTheme(R.style.UserLoginBottomSheetDialogTheme);
        onCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UserLoginModalFragment.onCreateDialog$lambda$0(onCreateDialog, this, dialogInterface);
            }
        });
        return onCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(Dialog dialog, final UserLoginModalFragment userLoginModalFragment, DialogInterface dialogInterface) {
        FrameLayout frameLayout = (FrameLayout) dialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (frameLayout == null) {
            return;
        }
        BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        if (from.getState() == 3 || from.getState() == 6 || from.getState() == 4) {
            if (userLoginModalFragment.appearHandled) {
                return;
            }
            userLoginModalFragment.appearHandled = true;
            userLoginModalFragment.onAppearAnimationFinished();
            return;
        }
        from.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$onCreateDialog$1$1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View bottomSheet, int newState) {
                boolean z;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                z = UserLoginModalFragment.this.appearHandled;
                if (z) {
                    return;
                }
                if (newState == 3 || newState == 6 || newState == 4) {
                    UserLoginModalFragment.this.appearHandled = true;
                    UserLoginModalFragment.this.onAppearAnimationFinished();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentUserLoginModalBinding inflate = FragmentUserLoginModalBinding.inflate(inflater, container, false);
        this.binding = inflate;
        Intrinsics.checkNotNull(inflate);
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.lolaspeak.lolaspeak.components.AdaptivePeekHeightBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UserLoginModalConfigurator.INSTANCE.configure(this);
        configureView();
        UserLoginModalInteractorInput userLoginModalInteractorInput = this.interactor;
        if (userLoginModalInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            userLoginModalInteractorInput = null;
        }
        userLoginModalInteractorInput.initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAppearAnimationFinished() {
        EditText editText;
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding == null || (editText = fragmentUserLoginModalBinding.textEdit) == null) {
            return;
        }
        editText.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                UserLoginModalFragment.onAppearAnimationFinished$lambda$0(UserLoginModalFragment.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppearAnimationFinished$lambda$0(UserLoginModalFragment userLoginModalFragment) {
        EditText editText;
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = userLoginModalFragment.binding;
        if (fragmentUserLoginModalBinding == null || (editText = fragmentUserLoginModalBinding.textEdit) == null) {
            return;
        }
        ViewExtKt.showKeyboard(editText);
    }

    public final void configure(UserLoginModalInteractorInput interactor, UserLoginModalRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding != null) {
            EditText editText = fragmentUserLoginModalBinding.textEdit;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            editText.setBackground(BackgroundFactory.textInput$default(backgroundFactory, requireActivity, 0.0f, 0.0f, 6, null));
            fragmentUserLoginModalBinding.textEdit.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda4
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean configureView$lambda$0$0;
                    configureView$lambda$0$0 = UserLoginModalFragment.configureView$lambda$0$0(UserLoginModalFragment.this, textView, i, keyEvent);
                    return configureView$lambda$0$0;
                }
            });
            Button button = fragmentUserLoginModalBinding.actionButton;
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            FragmentActivity requireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
            button.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory2, requireActivity2, 0.0f, 0.0f, 6, null));
            fragmentUserLoginModalBinding.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserLoginModalFragment.this.submitEmail();
                }
            });
            ViewCompat.setOnApplyWindowInsetsListener(requireActivity().getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda6
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat configureView$lambda$0$2;
                    configureView$lambda$0$2 = UserLoginModalFragment.configureView$lambda$0$2(UserLoginModalFragment.this, fragmentUserLoginModalBinding, view, windowInsetsCompat);
                    return configureView$lambda$0$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$0(UserLoginModalFragment userLoginModalFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        userLoginModalFragment.submitEmail();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$2(UserLoginModalFragment userLoginModalFragment, FragmentUserLoginModalBinding fragmentUserLoginModalBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        int i2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        ConstraintLayout root = fragmentUserLoginModalBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        userLoginModalFragment.handleKeyboardHeightChange(root, 0, i, i2);
        return WindowInsetsCompat.CONSUMED;
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displayHeaderUI(boolean isLolaSpeakApp) {
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding != null) {
            if (isLolaSpeakApp) {
                fragmentUserLoginModalBinding.challengeIcon.setVisibility(8);
                fragmentUserLoginModalBinding.challengeMessage.setVisibility(8);
                fragmentUserLoginModalBinding.lolaspeakMessage.setVisibility(0);
            } else {
                fragmentUserLoginModalBinding.challengeIcon.setVisibility(0);
                fragmentUserLoginModalBinding.challengeMessage.setVisibility(0);
                fragmentUserLoginModalBinding.lolaspeakMessage.setVisibility(8);
            }
            fragmentUserLoginModalBinding.actionButton.setText(getActionButtonText(isLolaSpeakApp));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void close() {
        UserLoginModalRouterInput userLoginModalRouterInput = this.router;
        if (userLoginModalRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            userLoginModalRouterInput = null;
        }
        userLoginModalRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displayButtonLoader(boolean visible, boolean isLolaSpeakApp) {
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding != null) {
            if (visible) {
                if (getContext() != null) {
                    Button button = fragmentUserLoginModalBinding.actionButton;
                    BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                    FragmentActivity requireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    button.setBackground(BackgroundFactory.primaryButtonLoading$default(backgroundFactory, requireActivity, 0.0f, 0.0f, 6, null));
                }
                fragmentUserLoginModalBinding.progressButton.setVisibility(0);
                fragmentUserLoginModalBinding.actionButton.setEnabled(false);
                fragmentUserLoginModalBinding.actionButton.setText("");
                return;
            }
            if (getContext() != null) {
                Button button2 = fragmentUserLoginModalBinding.actionButton;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                FragmentActivity requireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity2, "requireActivity(...)");
                button2.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory2, requireActivity2, 0.0f, 0.0f, 6, null));
            }
            fragmentUserLoginModalBinding.progressButton.setVisibility(8);
            fragmentUserLoginModalBinding.actionButton.setEnabled(true);
            fragmentUserLoginModalBinding.actionButton.setText(getActionButtonText(isLolaSpeakApp));
        }
    }

    private final int getActionButtonText(boolean isLolaSpeakApp) {
        return isLolaSpeakApp ? R.string.common_sign_in : R.string.common_continue;
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displayHideKeyboard() {
        EditText editText;
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding == null || (editText = fragmentUserLoginModalBinding.textEdit) == null) {
            return;
        }
        ViewExtKt.hideKeyboard(editText);
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displaySuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        FragmentActivity fragmentActivity = activity;
        AlertDialog.Builder builder = new AlertDialog.Builder(fragmentActivity, R.style.FullscreenDialogBlack);
        SuccessSentEmailDialogBinding inflate = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(fragmentActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(fragmentActivity).getWidth());
        inflate.getRoot().setMinimumHeight(ContextExtKt.getFullScreenSize(fragmentActivity).getHeight());
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), ContextExtKt.getSystemInsets(fragmentActivity).top, linearLayout.getPaddingRight(), ContextExtKt.getSystemInsets(fragmentActivity).bottom);
        builder.setView(inflate.getRoot());
        final AlertDialog create = builder.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        if (getContext() != null) {
            Button button = inflate.openEmail;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            button.setBackground(BackgroundFactory.primaryButton$default(backgroundFactory, requireContext, 0.0f, 0.0f, 6, null));
        }
        inflate.openEmail.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserLoginModalFragment.displaySuccessEmailSent$lambda$0(UserLoginModalFragment.this, create, activity, view);
            }
        });
        if (create.getWindow() != null) {
            Window window = create.getWindow();
            Intrinsics.checkNotNull(window);
            WindowCompat.enableEdgeToEdge(window);
            Window window2 = create.getWindow();
            Intrinsics.checkNotNull(window2);
            Window window3 = create.getWindow();
            Intrinsics.checkNotNull(window3);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window2, window3.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            Window window4 = create.getWindow();
            Intrinsics.checkNotNull(window4);
            window4.setNavigationBarContrastEnforced(false);
        }
        create.show();
        inflate.emailLabel.setText(email);
        inflate.closeDialog.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialog.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySuccessEmailSent$lambda$0(UserLoginModalFragment userLoginModalFragment, AlertDialog alertDialog, FragmentActivity fragmentActivity, View view) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.APP_EMAIL");
            userLoginModalFragment.startActivity(intent);
            alertDialog.dismiss();
            UserLoginModalInteractorInput userLoginModalInteractorInput = userLoginModalFragment.interactor;
            if (userLoginModalInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                userLoginModalInteractorInput = null;
            }
            userLoginModalInteractorInput.close();
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(fragmentActivity, "There is no email client installed.", 0).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displayIncorrectEmail() {
        EditText editText;
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        if (fragmentUserLoginModalBinding == null || (editText = fragmentUserLoginModalBinding.textEdit) == null) {
            return;
        }
        ViewExtKt.performHapticFeedback(editText);
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
    public void displayMainActivity() {
        UserLoginModalRouterInput userLoginModalRouterInput = this.router;
        if (userLoginModalRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            userLoginModalRouterInput = null;
        }
        userLoginModalRouterInput.openMainActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void submitEmail() {
        String str;
        String packageName;
        FragmentUserLoginModalBinding fragmentUserLoginModalBinding = this.binding;
        UserLoginModalInteractorInput userLoginModalInteractorInput = null;
        String str2 = "";
        if ((fragmentUserLoginModalBinding != null ? fragmentUserLoginModalBinding.textEdit : null) != null) {
            FragmentUserLoginModalBinding fragmentUserLoginModalBinding2 = this.binding;
            EditText editText = fragmentUserLoginModalBinding2 != null ? fragmentUserLoginModalBinding2.textEdit : null;
            Intrinsics.checkNotNull(editText);
            str = editText.getText().toString();
        } else {
            str = "";
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (packageName = activity.getPackageName()) != null) {
            str2 = packageName;
        }
        UserLoginModalInteractorInput userLoginModalInteractorInput2 = this.interactor;
        if (userLoginModalInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            userLoginModalInteractorInput = userLoginModalInteractorInput2;
        }
        userLoginModalInteractorInput.requestAuthorization(str, str2);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    /* compiled from: UserLoginModalFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserLoginModalFragment newInstance() {
            return new UserLoginModalFragment();
        }
    }
}
