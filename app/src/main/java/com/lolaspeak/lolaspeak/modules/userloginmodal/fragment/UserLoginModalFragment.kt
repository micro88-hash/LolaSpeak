package com.lolaspeak.lolaspeak.modules.userloginmodal.fragment

import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.FragmentActivity
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentUserLoginModalBinding
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.userloginmodal.UserLoginModalConfigurator
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouterInput
class UserLoginModalFragment : KeyboardAwareBottomSheetDialogFragment implements UserLoginModalFragmentInput {
    private var k: ,
    private val TAG: String
    private var appearHandled: Boolean
    private var binding: FragmentUserLoginModalBinding
    private var interactor: UserLoginModalInteractorInput
    private var router: UserLoginModalRouterInput
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.UserLoginBottomSheetDialogTheme)
        onCreateDialog.setOnShowListener(DialogInterface.OnShowListener() {             override // android.content.DialogInterface.OnShowListener
        void onShow(DialogInterface dialogInterface) {
        UserLoginModalFragment.onCreateDialog$lambda$0(onCreateDialog, this, dialogInterface)
        })
        return onCreateDialog
    }
    fun onAppearAnimationFinished(): Unit {
        EditText editText
        val fragmentUserLoginModalBinding: FragmentUserLoginModalBinding = binding
        if (fragmentUserLoginModalBinding == null || (editText = fragmentUserLoginModalBinding.textEdit) == null) {
        return
        editText.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        UserLoginModalFragment.onAppearAnimationFinished$lambda$0(UserLoginModalFragment.this)
        }, 300L)
    }
    fun submitEmail(): Unit {
        String str
        String packageName
        val fragmentUserLoginModalBinding: FragmentUserLoginModalBinding = binding
        val userLoginModalInteractorInput: UserLoginModalInteractorInput = null
        val str2: String = ""
        if ((fragmentUserLoginModalBinding != null ? fragmentUserLoginModalBinding.textEdit : null) != null) {
        val fragmentUserLoginModalBinding2: FragmentUserLoginModalBinding = binding
        val editText: EditText = fragmentUserLoginModalBinding2 != null ? fragmentUserLoginModalBinding2.textEdit : null
        Intrinsics.checkNotNull(editText)
        str = editText.getText().toString()
        } else {
        str = ""
        val activity: FragmentActivity = getActivity()
        if (activity != null && (packageName = activity.getPackageName()) != null) {
        str2 = packageName
        val userLoginModalInteractorInput2: UserLoginModalInteractorInput = interactor
        if (userLoginModalInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        userLoginModalInteractorInput = userLoginModalInteractorInput2
        userLoginModalInteractorInput.requestAuthorization(str, str2)
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(): UserLoginModalFragment {
        return UserLoginModalFragment()
    }
}
