package com.lolaspeak.lolaspeak.modules.settings.activity

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.DialogInterface
import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.app.NotificationManagerCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.FragmentResultListener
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
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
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
import java.io.Serializable
import java.util.List
import java.util.Locale
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.text.StringsKt
class SettingsActivity {
    private var k: ,
    private var adapter: SettingsViewAdapter
    private var binding: ActivitySettingsBinding
    private val englishLevelResultLauncher: ActivityResultLauncher<Intent>
    private val giveAGiftResultLauncher: ActivityResultLauncher<Intent>
    private var interactor: SettingsInteractorInput
    private val journeySettingsResultLauncher: ActivityResultLauncher<Intent>
    private val paywallResultLauncher: ActivityResultLauncher<Intent>
    private var router: SettingsRouterInput
    private val settingsResultLauncher: ActivityResultLauncher<Intent>
    fun displayAuthorizedUser(userEmail: String): Unit {
    }
    fun displayRecordingSwitch(enabled: Boolean): Unit {

    }
    fun SettingsActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SettingsActivity.settingsResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        settingsResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SettingsActivity.englishLevelResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        englishLevelResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SettingsActivity.giveAGiftResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        giveAGiftResultLauncher = registerForActivityResult3
        val registerForActivityResult4: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SettingsActivity.journeySettingsResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)")
        journeySettingsResultLauncher = registerForActivityResult4
        val registerForActivityResult5: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SettingsActivity.paywallResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult5, "registerForActivityResult(...)")
        paywallResultLauncher = registerForActivityResult5
    }
    private var data: Intent
    private var serializableExtra: Serializable
    private var settingsInteractorInput: SettingsInteractorInput
    private var englishLevel: EnglishLevel
    private var settingsInteractorInput2: SettingsInteractorInput
    private var settingsInteractorInput: SettingsInteractorInput
    private var duration: Builder
    private var string: String
    private var settingsInteractorInput: SettingsInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivitySettingsBinding = ActivitySettingsBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val settingsInteractorInput: SettingsInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        SettingsConfigurator.INSTANCE.configure(this)
        configureView()
        val areNotificationsEnabled: Boolean = NotificationManagerCompat.from(this).areNotificationsEnabled()
        val settingsInteractorInput2: SettingsInteractorInput = interactor
        if (settingsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        settingsInteractorInput = settingsInteractorInput2
        settingsInteractorInput.initialize(areNotificationsEnabled)
    }
    fun configureView(): Unit {
        val activitySettingsBinding: ActivitySettingsBinding = binding
        if (activitySettingsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activitySettingsBinding = null
        activitySettingsBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsActivity.configureView$lambda$0(SettingsActivity.this, view)
        })
        getSupportFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, this, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        SettingsActivity.configureView$lambda$1(SettingsActivity.this, str, bundle)
        })
    }
    private var settingsInteractorInput: SettingsInteractorInput
    private var z: Boolean
    private var settingsInteractorInput: SettingsInteractorInput
    fun configure(interactor: SettingsInteractorInput, router: SettingsRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun displayButtonLoader(loading: Boolean): Unit {
        val settingsViewAdapter: SettingsViewAdapter = adapter
        if (settingsViewAdapter != null) {
        settingsViewAdapter.displayAuthorizationButtonLoader(loading)
    }
    fun displaySuccessEmailSent(email: String): Unit {
        val settingsActivity: SettingsActivity = this
        val builder: Builder = AlertDialog.Builder(settingsActivity, R.style.FullscreenDialogBlack)
        val inflate: SuccessSentEmailDialogBinding = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(settingsActivity), null, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(settingsActivity).getWidth())
        inflate.getRoot().setMinimumHeight(ContextExtKt.getFullScreenSize(settingsActivity).getHeight())
        val root: LinearLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val linearLayout: LinearLayout = root
        linearLayout.setPadding(linearLayout.getPaddingLeft(), ContextExtKt.getSystemInsets(settingsActivity).top, linearLayout.getPaddingRight(), ContextExtKt.getSystemInsets(settingsActivity).bottom)
        inflate.openEmail.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, settingsActivity, 0.0f, 0.0f, 6, null))
        inflate.openEmail.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SettingsActivity.displaySuccessEmailSent$lambda$0(SettingsActivity.this, view)
        })
        builder.setView(inflate.getRoot())
        val create: AlertDialog = builder.create()
        Intrinsics.checkNotNullExpressionValue(create, "create(...)")
        if (create.getWindow() != null) {
        val window: Window = create.getWindow()
        Intrinsics.checkNotNull(window)
        WindowCompat.enableEdgeToEdge(window)
        val window2: Window = create.getWindow()
        Intrinsics.checkNotNull(window2)
        val window3: Window = create.getWindow()
        Intrinsics.checkNotNull(window3)
        val insetsController: WindowInsetsControllerCompat = WindowCompat.getInsetsController(window2, window3.getDecorView())
        insetsController.setAppearanceLightStatusBars(false)
        insetsController.setAppearanceLightNavigationBars(false)
        val window4: Window = create.getWindow()
        Intrinsics.checkNotNull(window4)
        window4.setNavigationBarContrastEnforced(false)
        create.show()
        inflate.closeDialog.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AlertDialog.dismiss()
        })
        inflate.emailLabel.setText(email)
    }
    private var intent: Intent
    fun displayLoaderState(showLoader: Boolean): Unit {
        val activitySettingsBinding: ActivitySettingsBinding = null
        if (showLoader) {
        val activitySettingsBinding2: ActivitySettingsBinding = binding
        if (activitySettingsBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activitySettingsBinding = activitySettingsBinding2
        activitySettingsBinding.loaderProfile.setVisibility(0)
        return
        val activitySettingsBinding3: ActivitySettingsBinding = binding
        if (activitySettingsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activitySettingsBinding = activitySettingsBinding3
        activitySettingsBinding.loaderProfile.setVisibility(8)
    }
    fun displayMainActivity(fromLogout: Boolean): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openMainActivity(fromLogout)
    }
    fun displayEnglishLevelActivity(currentEnglishLevel: EnglishLevel): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openEnglishLevelActivity(englishLevelResultLauncher, currentEnglishLevel)
    }
    fun displayLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openLanguagesScreen(screenType)
    }
    fun displayChangeLanguageScreen(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openChangeLanguageScreen()
    }
    fun displayJourneySettingsActivity(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openJourneySettingsActivity(journeySettingsResultLauncher)
    }
    fun displayMenu(data: List<SettingsItem>): Unit {
        val packageName: String = getPackageName()
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)")
        adapter = SettingsViewAdapter(data, packageName, this)
        val linearLayoutManager: LinearLayoutManager = LinearLayoutManager(this)
        val activitySettingsBinding: ActivitySettingsBinding = binding
        val activitySettingsBinding2: ActivitySettingsBinding = null
        if (activitySettingsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activitySettingsBinding = null
        activitySettingsBinding.settingRecyclerView.setLayoutManager(linearLayoutManager)
        val activitySettingsBinding3: ActivitySettingsBinding = binding
        if (activitySettingsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activitySettingsBinding2 = activitySettingsBinding3
        activitySettingsBinding2.settingRecyclerView.setAdapter(adapter)
    }
    fun requestNotification(): Unit {
        if (Build.VERSION.SDK_INT >= 33) {
        NotificationHelper.INSTANCE.requestPermission(this, true, Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit requestNotification$lambda$0
        requestNotification$lambda$0 = SettingsActivity.requestNotification$lambda$0(SettingsActivity.this, ((Boolean) obj).booleanValue())
        return requestNotification$lambda$0
        })
        return
        if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
        onNotificationsPermissionResult(true)
        return
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openSettings(settingsResultLauncher)
    }
    fun onNotificationsPermissionResult(granted: Boolean): Unit {
        if (granted) {
        val settingsActivity: SettingsActivity = this
        NotificationHelper.INSTANCE.createNotificationChannel(settingsActivity, BuildConfig.NOTIFICATION_CHANNEL_ID, "Lola Speak")
        ScheduledNotificationHelper.INSTANCE.scheduleDailyNotifications(settingsActivity)
        ScheduledNotificationHelper.INSTANCE.enableBootReceiver(settingsActivity)
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.notificationPermissionCompleted(granted)
    }
    fun onFamilyPlanButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestFamilyPlanListScreen()
    }
    fun onFamilyPlanToggleButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestFamilyPlanPaywall()
    }
    fun onGiveAGiftButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestGiftPurchaseScreen()
    }
    fun onPurchasedGiftsButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestGiftPurchaseList()
    }
    fun onGiftActivationButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestGiftActivationScreen()
    }
    fun disableNotification(): Unit {
        ScheduledNotificationHelper.INSTANCE.cancelDailyNotifications(this)
    }
    fun onChangeDifficultyButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestEnglishLevelActivity()
    }
    fun onChangeLanguageButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestChangeLanguageDialog()
    }
    fun onJourneySettingsButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestJourneySettingsActivity()
    }
    fun onAddWidgetButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestDailyWordsWidgetModal()
    }
    fun onLeaveReviewButtonClicked(): Unit {
        ContextExtKt.openGooglePlayAppDetails(this)
    }
    fun onFaqButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestFaqList()
    }
    fun onTermsButtonClicked(): Unit {
        startActivity(Intent("android.intent.action.VIEW", Uri.parse(BuildConfig.TERMS_LINK)))
    }
    fun onCancelSubscriptionButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.cancelSubscription()
    }
    fun onDeleteAccountButtonClicked(): Unit {
        showDeleteAccountAlert()
    }
    fun showDeleteAccountAlert(): Unit {
        val settingsActivity: SettingsActivity = this
        val negativeButton: Builder = AlertDialog.Builder(settingsActivity, R.style.Dialog).setTitle(R.string.screen_setting_delete_account).setMessage(R.string.screen_setting_delete_account_alert_message).setCancelable(false).setPositiveButton(R.string.common_confirm, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        SettingsActivity.showDeleteAccountAlert$lambda$0(dialogInterface, i)
        }).setNegativeButton(R.string.common_cancel, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        SettingsActivity.showDeleteAccountAlert$lambda$1(dialogInterface, i)
        })
        val inflate: DeleteAccountDialogFieldBinding = DeleteAccountDialogFieldBinding.inflate(LayoutInflater.from(settingsActivity), null, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        negativeButton.setView(inflate.getRoot())
        val create: AlertDialog = negativeButton.create()
        Intrinsics.checkNotNullExpressionValue(create, "create(...)")
        val function0: Function0 = Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit showDeleteAccountAlert$lambda$2
        showDeleteAccountAlert$lambda$2 = SettingsActivity.showDeleteAccountAlert$lambda$2(AlertDialog.this, this)
        return showDeleteAccountAlert$lambda$2
        }
        val function1: Function1 = Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        boolean showDeleteAccountAlert$lambda$3
        showDeleteAccountAlert$lambda$3 = SettingsActivity.showDeleteAccountAlert$lambda$3((String) obj)
        return Boolean.valueOf(showDeleteAccountAlert$lambda$3)
        }
        create.show()
        create.getButton(-1).setEnabled(false)
        create.getButton(-1).setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        Function0.invoke()
        })
        val editText: EditText = inflate.deleteAccountTextInputLayout.getEditText()
        if (editText != null) {
        editText.requestFocus()
        val editText2: EditText = inflate.deleteAccountTextInputLayout.getEditText()
        if (editText2 != null) {
        editText2.addTextChangedListener(TextWatcher() {                 override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        AlertDialog.getButton(-1).setEnabled(((Boolean) function1.invoke(String.valueOf(text))).booleanValue())
        })
        val editText3: EditText = inflate.deleteAccountTextInputLayout.getEditText()
        if (editText3 != null) {
        editText3.setOnEditorActionListener(TextView.OnEditorActionListener() {                 override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean showDeleteAccountAlert$lambda$5$1
        showDeleteAccountAlert$lambda$5$1 = SettingsActivity.showDeleteAccountAlert$lambda$5$1(Function1.this, function0, textView, i, keyEvent)
        return showDeleteAccountAlert$lambda$5$1
        })
        val window: Window = create.getWindow()
        if (window != null) {
        window.clearFlags(131080)
        if (window != null) {
        window.setSoftInputMode(5)
    }
    private var settingsInteractorInput: SettingsInteractorInput
    private var lowerCase: String
    private var false: return
    private var true: return
    private var true: return
    fun onIssueButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestIssueReportModal()
    }
    fun onInviteFriendButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestSharePopup()
    }
    fun displaySharePopup(): Unit {
        val intent: Intent = Intent()
        intent.setAction("android.intent.action.SEND")
        intent.putExtra("android.intent.extra.TEXT", "https://lolaspeak.onelink.me/lJ2C/friend")
        intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.screen_practice_my_records_settings_invite_message))
        intent.setType("text/plain")
        startActivity(Intent.createChooser(intent, null))
    }
    fun close(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.close()
    }
    fun displayIssueReportModal(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openIssueReportModal()
    }
    fun displayCancelSubscription(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openCancelSubscriptionActivity()
    }
    fun displayFaqList(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openFaqList()
    }
    fun displayDailyWordsWidgetModal(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openDailyWordsWidgetModal()
    }
    fun displayGiftPurchaseScreen(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openGiftPurchaseScreen(giveAGiftResultLauncher)
    }
    fun displayGiftPurchaseList(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openGiftPurchaseList()
    }
    fun displayGiftActivationScreen(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openGiftActivationScreen()
    }
    fun displayFamilyPlanListScreen(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openFamilyPlanListScreen()
    }
    fun displayPaywall(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openPaywall(paywallResultLauncher)
    }
    fun displayWinbackOffer(): Unit {
        val settingsRouterInput: SettingsRouterInput = router
        if (settingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        settingsRouterInput = null
        settingsRouterInput.openWinbackOffer(paywallResultLauncher)
    }
    fun onAuthorizeButtonClicked(email: String, packageName: String): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestAuthorization(email, packageName)
    }
    fun onLogoutButtonClicked(): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestLogout()
    }
    fun onNotificationToggleChanged(value: Boolean): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestNotificationStateChanged(value)
    }
    fun onNotificationTimeChanged(time: DailyNotificationTime): Unit {
        val settingsInteractorInput: SettingsInteractorInput = interactor
        if (settingsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        settingsInteractorInput = null
        settingsInteractorInput.requestNotificationTimeChanged(time)
    }
    fun onVersionClicked(text: String): Unit {
        val systemService: Any = getSystemService("clipboard")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager")
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Application info", text))
        if (Build.VERSION.SDK_INT <= 32) {
        Toast.makeText(this, R.string.common_copied_to_clipboard, 0).show()
    }
}
