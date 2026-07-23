package com.lolaspeak.lolaspeak.modules.settings.activity

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.app.NotificationManagerCompat
import androidx.core.view.WindowCompat
import androidx.core.widget.doOnTextChanged
import androidx.media3.common.C
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivitySettingsBinding
import com.lolaspeak.lolaspeak.databinding.DeleteAccountDialogFieldBinding
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.openGooglePlayAppDetails
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.settings.SettingsConfigurator
import com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter
import com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem
import com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput
import com.lolaspeak.lolaspeak.notifications.NotificationHelper
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime
import com.r0adkll.slidr.Slidr
import java.util.Locale

class SettingsActivity : LocalizedActivity(), SettingsActivityInput, SettingsViewAdapter.Listener {

    private lateinit var interactor: SettingsInteractorInput
    private lateinit var router: SettingsRouterInput
    private lateinit var binding: ActivitySettingsBinding

    private var adapter: SettingsViewAdapter? = null

    private val settingsResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            onNotificationsPermissionResult(NotificationManagerCompat.from(this).areNotificationsEnabled())
        }

    private val englishLevelResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != RESULT_OK || result.data == null) {
                return@registerForActivityResult
            }
            val data = result.data!!
            val level = data.getSerializableExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA) as? EnglishLevel
            if (level != null) {
                interactor.setSelectedEnglishLevel(level)
            }
        }

    private val giveAGiftResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.updateGiftPurchases()
        }

    private val journeySettingsResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                InnerNotificationBanner.Builder(this)
                    .type(InnerNotificationBanner.NotificationType.SUCCESS)
                    .duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
                    .title(getString(R.string.screen_journey_settings_changes_saved))
                    .show()
            }
        }

    private val paywallResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.updateSubscriptionData()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        SettingsConfigurator.configure(this)
        configureView()
        interactor.initialize(NotificationManagerCompat.from(this).areNotificationsEnabled())
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        supportFragmentManager.setFragmentResultListener(
            DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY,
            this
        ) { _, bundle ->
            val result = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false)
            interactor.trackDailyWordsWidgetModalResult(result)
        }
    }

    fun configure(interactor: SettingsInteractorInput, router: SettingsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    override fun displayRecordingSwitch(enabled: Boolean) {
    }

    override fun displayButtonLoader(loading: Boolean) {
        adapter?.displayAuthorizationButtonLoader(loading)
    }

    override fun displaySuccessEmailSent(email: String) {
        val builder = AlertDialog.Builder(this, R.style.FullscreenDialogBlack)
        val dialogBinding = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(this), null, false)
        dialogBinding.root.minimumWidth = getFullScreenSize().width
        dialogBinding.root.minimumHeight = getFullScreenSize().height
        dialogBinding.root.setPadding(
            dialogBinding.root.paddingLeft,
            getSystemInsets().top,
            dialogBinding.root.paddingRight,
            getSystemInsets().bottom
        )
        dialogBinding.openEmail.background = BackgroundFactory.primaryButton(this)
        dialogBinding.openEmail.setOnClickListener {
            try {
                val intent = Intent(Intent.ACTION_MAIN)
                intent.addCategory(Intent.CATEGORY_APP_EMAIL)
                startActivity(intent)
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, "There is no email client installed.", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setView(dialogBinding.root)
        val dialog = builder.create()
        if (dialog.window != null) {
            val window = dialog.window!!
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            window.isNavigationBarContrastEnforced = false
        }
        dialog.show()
        dialogBinding.closeDialog.setOnClickListener {
            dialog.dismiss()
        }
        dialogBinding.emailLabel.text = email
    }

    override fun displayAuthorizedUser(userEmail: String) {
    }

    override fun displayLoaderState(showLoader: Boolean) {
        if (showLoader) {
            binding.loaderProfile.visibility = View.VISIBLE
        } else {
            binding.loaderProfile.visibility = View.GONE
        }
    }

    override fun displayMainActivity(fromLogout: Boolean) {
        router.openMainActivity(fromLogout)
    }

    override fun displayEnglishLevelActivity(currentEnglishLevel: EnglishLevel) {
        router.openEnglishLevelActivity(englishLevelResultLauncher, currentEnglishLevel)
    }

    override fun displayLanguagesScreen(screenType: LanguagesScreenType) {
        router.openLanguagesScreen(screenType)
    }

    override fun displayChangeLanguageScreen() {
        router.openChangeLanguageScreen()
    }

    override fun displayJourneySettingsActivity() {
        router.openJourneySettingsActivity(journeySettingsResultLauncher)
    }

    override fun displayMenu(data: List<SettingsItem>) {
        adapter = SettingsViewAdapter(data, packageName, this)
        binding.settingRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.settingRecyclerView.adapter = adapter
    }

    override fun requestNotification() {
        if (Build.VERSION.SDK_INT >= 33) {
            NotificationHelper.requestPermission(this, true) { granted ->
                onNotificationsPermissionResult(granted)
            }
        } else if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            onNotificationsPermissionResult(true)
        } else {
            router.openSettings(settingsResultLauncher)
        }
    }

    private fun onNotificationsPermissionResult(granted: Boolean) {
        if (granted) {
            NotificationHelper.createNotificationChannel(
                this,
                BuildConfig.NOTIFICATION_CHANNEL_ID,
                "Lola Speak"
            )
            ScheduledNotificationHelper.scheduleDailyNotifications(this)
            ScheduledNotificationHelper.enableBootReceiver(this)
        }
        interactor.notificationPermissionCompleted(granted)
    }

    override fun onFamilyPlanButtonClicked() {
        interactor.requestFamilyPlanListScreen()
    }

    override fun onFamilyPlanToggleButtonClicked() {
        interactor.requestFamilyPlanPaywall()
    }

    override fun onGiveAGiftButtonClicked() {
        interactor.requestGiftPurchaseScreen()
    }

    override fun onPurchasedGiftsButtonClicked() {
        interactor.requestGiftPurchaseList()
    }

    override fun onGiftActivationButtonClicked() {
        interactor.requestGiftActivationScreen()
    }

    override fun disableNotification() {
        ScheduledNotificationHelper.cancelDailyNotifications(this)
    }

    override fun onChangeDifficultyButtonClicked() {
        interactor.requestEnglishLevelActivity()
    }

    override fun onChangeLanguageButtonClicked() {
        interactor.requestChangeLanguageDialog()
    }

    override fun onJourneySettingsButtonClicked() {
        interactor.requestJourneySettingsActivity()
    }

    override fun onAddWidgetButtonClicked() {
        interactor.requestDailyWordsWidgetModal()
    }

    override fun onLeaveReviewButtonClicked() {
        openGooglePlayAppDetails()
    }

    override fun onFaqButtonClicked() {
        interactor.requestFaqList()
    }

    override fun onTermsButtonClicked() {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(BuildConfig.TERMS_LINK)))
    }

    override fun onCancelSubscriptionButtonClicked() {
        interactor.cancelSubscription()
    }

    override fun onDeleteAccountButtonClicked() {
        showDeleteAccountAlert()
    }

    private fun showDeleteAccountAlert() {
        val fieldBinding = DeleteAccountDialogFieldBinding.inflate(LayoutInflater.from(this), null, false)
        val dialog = AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_setting_delete_account)
            .setMessage(R.string.screen_setting_delete_account_alert_message)
            .setCancelable(false)
            .setPositiveButton(R.string.common_confirm) { _, _ -> }
            .setNegativeButton(R.string.common_cancel) { _, _ -> }
            .setView(fieldBinding.root)
            .create()
        val confirmDelete = {
            dialog.dismiss()
            interactor.deleteAccount()
        }
        val isValidInput: (String) -> Boolean = { text ->
            text.lowercase(Locale.ROOT).trim() == "delete account"
        }
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).isEnabled = false
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            confirmDelete()
        }
        fieldBinding.deleteAccountTextInputLayout.editText?.requestFocus()
        fieldBinding.deleteAccountTextInputLayout.editText?.doOnTextChanged { text, _, _, _ ->
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).isEnabled =
                isValidInput(text?.toString().orEmpty())
        }
        fieldBinding.deleteAccountTextInputLayout.editText?.setOnEditorActionListener { textView, actionId, _ ->
            if (actionId != EditorInfo.IME_ACTION_DONE) {
                return@setOnEditorActionListener false
            }
            if (!isValidInput(textView.text.toString())) {
                return@setOnEditorActionListener true
            }
            confirmDelete()
            true
        }
        dialog.window?.clearFlags(131080)
        dialog.window?.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE)
    }

    override fun onIssueButtonClicked() {
        interactor.requestIssueReportModal()
    }

    override fun onInviteFriendButtonClicked() {
        interactor.requestSharePopup()
    }

    override fun displaySharePopup() {
        val intent = Intent()
        intent.action = Intent.ACTION_SEND
        intent.putExtra(Intent.EXTRA_TEXT, "https://lolaspeak.onelink.me/lJ2C/friend")
        intent.putExtra(
            Intent.EXTRA_SUBJECT,
            getString(R.string.screen_practice_my_records_settings_invite_message)
        )
        intent.type = "text/plain"
        startActivity(Intent.createChooser(intent, null))
    }

    override fun close() {
        router.close()
    }

    override fun displayIssueReportModal() {
        router.openIssueReportModal()
    }

    override fun displayCancelSubscription() {
        router.openCancelSubscriptionActivity()
    }

    override fun displayFaqList() {
        router.openFaqList()
    }

    override fun displayDailyWordsWidgetModal() {
        router.openDailyWordsWidgetModal()
    }

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen(giveAGiftResultLauncher)
    }

    override fun displayGiftPurchaseList() {
        router.openGiftPurchaseList()
    }

    override fun displayGiftActivationScreen() {
        router.openGiftActivationScreen()
    }

    override fun displayFamilyPlanListScreen() {
        router.openFamilyPlanListScreen()
    }

    override fun displayPaywall() {
        router.openPaywall(paywallResultLauncher)
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer(paywallResultLauncher)
    }

    override fun onAuthorizeButtonClicked(email: String, packageName: String) {
        interactor.requestAuthorization(email, packageName)
    }

    override fun onLogoutButtonClicked() {
        interactor.requestLogout()
    }

    override fun onNotificationToggleChanged(value: Boolean) {
        interactor.requestNotificationStateChanged(value)
    }

    override fun onNotificationTimeChanged(time: DailyNotificationTime) {
        interactor.requestNotificationTimeChanged(time)
    }

    override fun onVersionClicked(text: String) {
        val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Application info", text))
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(this, R.string.common_copied_to_clipboard, Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        const val MENU_TYPE_EXTRA = "MENU_TYPE_EXTRA"
    }
}
