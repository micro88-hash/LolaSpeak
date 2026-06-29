package com.lolaspeak.lolaspeak.modules.profile.activity

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.widget.NestedScrollView
import androidx.fragment.app.FragmentResultListener
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.UsersStreakComponent
import com.lolaspeak.lolaspeak.databinding.ActivityProfileBinding
import com.lolaspeak.lolaspeak.databinding.ProfileLeaderboardButtonContainerBinding
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.profile.ProfileConfigurator
import com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractorInput
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import io.sentry.protocol.User
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class ProfileActivity : LocalizedActivity implements ProfileActivityInput {
    private var k: ,
    private var binding: ActivityProfileBinding
    private var hallOfFameCarousel: HallOfFameCarouselComponent
    private var interactor: ProfileInteractorInput
    private var router: ProfileRouterInput
    fun submitEmail(): Unit {
        val activityProfileBinding: ActivityProfileBinding = binding
        val profileInteractorInput: ProfileInteractorInput = null
        if (activityProfileBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding = null
        val textEdit: EditText = activityProfileBinding.loginButton.textEdit
        Intrinsics.checkNotNullExpressionValue(textEdit, "textEdit")
        ViewExtKt.performHapticFeedback(textEdit)
        val activityProfileBinding2: ActivityProfileBinding = binding
        if (activityProfileBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding2 = null
        val textEdit2: EditText = activityProfileBinding2.loginButton.textEdit
        Intrinsics.checkNotNullExpressionValue(textEdit2, "textEdit")
        ViewExtKt.hideKeyboard(textEdit2)
        val activityProfileBinding3: ActivityProfileBinding = binding
        if (activityProfileBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding3 = null
        val obj: String = activityProfileBinding3.loginButton.textEdit.getText().toString()
        val profileInteractorInput2: ProfileInteractorInput = interactor
        if (profileInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        profileInteractorInput = profileInteractorInput2
        val packageName: String = getPackageName()
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)")
        profileInteractorInput.requestAuthorization(obj, packageName)
    }
    fun displayLoginButtonEnabled(enabled: Boolean): Unit {
        val activityProfileBinding: ActivityProfileBinding = binding
        val activityProfileBinding2: ActivityProfileBinding = null
        if (activityProfileBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding = null
        activityProfileBinding.loginButton.arrowIcon.setEnabled(enabled)
        val activityProfileBinding3: ActivityProfileBinding = binding
        if (activityProfileBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding3 = null
        activityProfileBinding3.loginButton.arrowIcon.setClickable(enabled)
        val activityProfileBinding4: ActivityProfileBinding = binding
        if (activityProfileBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityProfileBinding2 = activityProfileBinding4
        activityProfileBinding2.loginButton.arrowIcon.setAlpha(enabled ? 1.0f : 0.5f)
    }
    fun displayMainActivity(fromLogout: Boolean): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openMainActivity(fromLogout)
    }
    fun displaySuccessEmailSent(email: String): Unit {
        val profileActivity: ProfileActivity = this
        val builder: Builder = AlertDialog.Builder(profileActivity, R.style.FullscreenDialogBlack)
        val inflate: SuccessSentEmailDialogBinding = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(profileActivity), null, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(profileActivity).getWidth())
        inflate.getRoot().setMinimumHeight(ContextExtKt.getFullScreenSize(profileActivity).getHeight())
        val root: LinearLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val linearLayout: LinearLayout = root
        linearLayout.setPadding(linearLayout.getPaddingLeft(), ContextExtKt.getSystemInsets(profileActivity).top, linearLayout.getPaddingRight(), ContextExtKt.getSystemInsets(profileActivity).bottom)
        inflate.openEmail.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, profileActivity, 0.0f, 0.0f, 6, null))
        inflate.openEmail.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ProfileActivity.displaySuccessEmailSent$lambda$0(ProfileActivity.this, view)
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
    fun displayHallOfFameCarousel(achievements: List<AchievementItem>): Unit {
        val hallOfFameCarouselComponent: HallOfFameCarouselComponent = hallOfFameCarousel
        if (hallOfFameCarouselComponent == null) {
        Intrinsics.throwUninitializedPropertyAccessException("hallOfFameCarousel")
        hallOfFameCarouselComponent = null
        hallOfFameCarouselComponent.setItems(achievements)
    }
    fun displayHallOfFame(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openHallOfFame()
    }
    fun displayYoutube(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openYoutube()
    }
    fun displayTiktok(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openTiktok()
    }
    fun displayFacebook(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openFacebook()
    }
    fun displayInstagram(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openInstagram()
    }
    fun displayYourSubscription(subscribed: Boolean): Unit {
        val activityProfileBinding: ActivityProfileBinding = binding
        if (activityProfileBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityProfileBinding = null
        val subscriptionContainer: LinearLayout = activityProfileBinding.subscriptionContainer
        Intrinsics.checkNotNullExpressionValue(subscriptionContainer, "subscriptionContainer")
        subscriptionContainer.setVisibility(!subscribed ? 0 : 8)
    }
    fun displayPaywall(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val profileRouterInput: ProfileRouterInput = router
        if (profileRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        profileRouterInput = null
        profileRouterInput.openWinbackOffer()
    }
    fun onResume(): Unit {
        super.onResume()
        val profileInteractorInput: ProfileInteractorInput = interactor
        if (profileInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        profileInteractorInput = null
        profileInteractorInput.onResume()
    }
}
