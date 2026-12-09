package com.lolaspeak.lolaspeak.modules.userloginmodal.fragment

import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.FrameLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentUserLoginModalBinding
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.showKeyboard
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.userloginmodal.UserLoginModalConfigurator
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouterInput

class UserLoginModalFragment : KeyboardAwareBottomSheetDialogFragment(), UserLoginModalFragmentInput {

    private lateinit var interactor: UserLoginModalInteractorInput
    private lateinit var router: UserLoginModalRouterInput
    private var binding: FragmentUserLoginModalBinding? = null
    private var appearHandled = false

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.context.setTheme(R.style.UserLoginBottomSheetDialogTheme)
        dialog.setOnShowListener {
            val bottomSheet =
                dialog.findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
                    ?: return@setOnShowListener
            val behavior = BottomSheetBehavior.from(bottomSheet)
            if (behavior.state == BottomSheetBehavior.STATE_EXPANDED ||
                behavior.state == BottomSheetBehavior.STATE_HALF_EXPANDED ||
                behavior.state == BottomSheetBehavior.STATE_COLLAPSED
            ) {
                if (!appearHandled) {
                    appearHandled = true
                    onAppearAnimationFinished()
                }
            } else {
                behavior.addBottomSheetCallback(object : BottomSheetBehavior.BottomSheetCallback() {
                    override fun onStateChanged(bottomSheet: View, newState: Int) {
                        if (!appearHandled) {
                            if (newState == BottomSheetBehavior.STATE_EXPANDED ||
                                newState == BottomSheetBehavior.STATE_HALF_EXPANDED ||
                                newState == BottomSheetBehavior.STATE_COLLAPSED
                            ) {
                                appearHandled = true
                                onAppearAnimationFinished()
                            }
                        }
                    }

                    override fun onSlide(bottomSheet: View, slideOffset: Float) {
                    }
                })
            }
        }
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserLoginModalBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        UserLoginModalConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    private fun onAppearAnimationFinished() {
        binding?.textEdit?.postDelayed({
            binding?.textEdit?.showKeyboard()
        }, 300L)
    }

    fun configure(interactor: UserLoginModalInteractorInput, router: UserLoginModalRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val binding = binding ?: return
        binding.textEdit.background = BackgroundFactory.textInput(requireActivity())
        binding.textEdit.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submitEmail()
                true
            } else {
                false
            }
        }
        binding.actionButton.background = BackgroundFactory.primaryButton(requireActivity())
        binding.actionButton.setOnClickListener {
            submitEmail()
        }
        ViewCompat.setOnApplyWindowInsetsListener(requireActivity().window.decorView) { _, insets ->
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val navBottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
            handleKeyboardHeightChange(binding.root, 0, imeBottom, navBottom)
            WindowInsetsCompat.CONSUMED
        }
    }

    override fun displayHeaderUI(isLolaSpeakApp: Boolean) {
        val binding = binding ?: return
        if (isLolaSpeakApp) {
            binding.challengeIcon.visibility = View.GONE
            binding.challengeMessage.visibility = View.GONE
            binding.lolaspeakMessage.visibility = View.VISIBLE
        } else {
            binding.challengeIcon.visibility = View.VISIBLE
            binding.challengeMessage.visibility = View.VISIBLE
            binding.lolaspeakMessage.visibility = View.GONE
        }
        binding.actionButton.setText(getActionButtonText(isLolaSpeakApp))
    }

    override fun close() {
        router.close()
    }

    override fun displayButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean) {
        val binding = binding ?: return
        if (visible) {
            if (context != null) {
                binding.actionButton.background =
                    BackgroundFactory.primaryButtonLoading(requireActivity())
            }
            binding.progressButton.visibility = View.VISIBLE
            binding.actionButton.isEnabled = false
            binding.actionButton.text = ""
        } else {
            if (context != null) {
                binding.actionButton.background =
                    BackgroundFactory.primaryButton(requireActivity())
            }
            binding.progressButton.visibility = View.GONE
            binding.actionButton.isEnabled = true
            binding.actionButton.setText(getActionButtonText(isLolaSpeakApp))
        }
    }

    private fun getActionButtonText(isLolaSpeakApp: Boolean): Int {
        return if (isLolaSpeakApp) {
            R.string.common_sign_in
        } else {
            R.string.common_continue
        }
    }

    override fun displayHideKeyboard() {
        binding?.textEdit?.hideKeyboard()
    }

    override fun displaySuccessEmailSent(email: String) {
        val activity = activity ?: return
        val builder = AlertDialog.Builder(activity, R.style.FullscreenDialogBlack)
        val dialogBinding = SuccessSentEmailDialogBinding.inflate(
            LayoutInflater.from(activity),
            null,
            false
        )
        dialogBinding.root.minimumWidth = activity.getFullScreenSize().width
        dialogBinding.root.minimumHeight = activity.getFullScreenSize().height
        val root = dialogBinding.root
        val insets = activity.getSystemInsets()
        root.setPadding(
            root.paddingLeft,
            insets.top,
            root.paddingRight,
            insets.bottom
        )
        builder.setView(dialogBinding.root)
        val alertDialog = builder.create()
        if (context != null) {
            dialogBinding.openEmail.background =
                BackgroundFactory.primaryButton(requireContext())
        }
        dialogBinding.openEmail.setOnClickListener {
            try {
                startActivity(
                    Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_EMAIL)
                )
                alertDialog.dismiss()
                interactor.close()
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(
                    activity,
                    "There is no email client installed.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        alertDialog.window?.let { window ->
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        alertDialog.show()
        dialogBinding.emailLabel.text = email
        dialogBinding.closeDialog.setOnClickListener {
            alertDialog.dismiss()
        }
    }

    override fun displayIncorrectEmail() {
        binding?.textEdit?.performHapticFeedback()
    }

    override fun displayMainActivity() {
        router.openMainActivity()
    }

    private fun submitEmail() {
        val email = binding?.textEdit?.text?.toString() ?: ""
        val packageName = activity?.packageName ?: ""
        interactor.requestAuthorization(email, packageName)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        const val TAG = "UserLoginModalFragment"

        fun newInstance(): UserLoginModalFragment {
            return UserLoginModalFragment()
        }
    }
}
