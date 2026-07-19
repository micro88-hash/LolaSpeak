package com.lolaspeak.lolaspeak.modules.profile.activity

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.WindowCompat
import androidx.core.view.doOnLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityProfileBinding
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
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

class ProfileActivity : LocalizedActivity(), ProfileActivityInput {

    private lateinit var interactor: ProfileInteractorInput
    private lateinit var router: ProfileRouterInput
    private lateinit var binding: ActivityProfileBinding
    private lateinit var hallOfFameCarousel: HallOfFameCarouselComponent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ProfileConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: ProfileInteractorInput, router: ProfileRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.settingsButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.openSettings()
        }
        binding.loginButton.root.background = BackgroundFactory.secondaryButton(this)
        binding.loginButton.textEdit.background = BackgroundFactory.textInput(this, 12f, 1f)
        binding.loginButton.textEdit.setOnEditorActionListener { _, actionId, _ ->
            if (actionId != EditorInfo.IME_ACTION_DONE) return@setOnEditorActionListener false
            submitEmail()
            true
        }
        binding.loginButton.arrowIcon.setOnClickListener { submitEmail() }
        binding.leaderboardUserDataContainer.userAvatarView.background =
            BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.leaderboardUserDataContainer.editUserDataView.background =
            BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.leaderboardUserDataContainer.root.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestLeaderboardUserEdit()
        }
        binding.leaderboardButtonContainer.root.background =
            BackgroundFactory.secondaryButton(this)
        binding.leaderboardButtonContainer.leaguePlace.background =
            BackgroundFactory.normalTextInput(this, 12f, 1f)
        binding.leaderboardButtonContainer.startText.background =
            BackgroundFactory.primaryButton(this, 12f, 1f)
        binding.usersStreak.setOnShareClickListener {
            binding.usersStreak.performHapticFeedback()
            interactor.requestShareStreak()
        }
        binding.usersStreak.setOnChangeIconClickListener {
            binding.usersStreak.performHapticFeedback()
            interactor.requestChangeIcon()
        }
        binding.hallOfFameContainer.root.background =
            BackgroundFactory.cardViewNormal(this)
        binding.hallOfFameContainer.allButton.background =
            BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.hallOfFameContainer.allButton.setOnClickListener { interactor.requestHallOfFame() }
        hallOfFameCarousel = HallOfFameCarouselComponent(binding.hallOfFameContainer.itemsRecyclerView)
        hallOfFameCarousel.setOnItemClick { item ->
            binding.hallOfFameContainer.itemsRecyclerView.performHapticFeedback()
            interactor.requestAchievement(item)
        }
        binding.hallOfFameContainer.buttonPrev.setOnClickListener {
            it.performHapticFeedback()
            hallOfFameCarousel.scrollToPrevious()
        }
        binding.hallOfFameContainer.buttonNext.setOnClickListener {
            it.performHapticFeedback()
            hallOfFameCarousel.scrollToNext()
        }
        binding.socialContainer.facebookButton.background =
            BackgroundFactory.secondaryButton(this)
        binding.socialContainer.facebookButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestFacebook()
        }
        binding.socialContainer.instagramButton.background =
            BackgroundFactory.secondaryButton(this)
        binding.socialContainer.instagramButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestInstagram()
        }
        binding.socialContainer.tiktokButton.background =
            BackgroundFactory.secondaryButton(this)
        binding.socialContainer.tiktokButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestTiktok()
        }
        binding.socialContainer.youtubeButton.background =
            BackgroundFactory.secondaryButton(this)
        binding.socialContainer.youtubeButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestYoutube()
        }
        binding.subscriptionContainer.background = BackgroundFactory.cardViewNormal(this)
        binding.subscriptionButton.background = BackgroundFactory.primaryButton(this, 12f, 1f)
        binding.subscriptionButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPaywall()
        }
        supportFragmentManager.setFragmentResultListener(
            AppIconSelectorFragment.APP_ICON_SELECTOR_REQUEST_KEY,
            this,
        ) { _, _ ->
            interactor.requestCurrentIconUpdate()
        }
    }

    private fun submitEmail() {
        binding.loginButton.textEdit.performHapticFeedback()
        binding.loginButton.textEdit.hideKeyboard()
        interactor.requestAuthorization(binding.loginButton.textEdit.text.toString(), packageName)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displaySettings() {
        router.openSettings()
    }

    override fun displayLoginButtons(isAnonymousUser: Boolean) {
        binding.loginButton.root.visibility = if (isAnonymousUser) View.VISIBLE else View.GONE
    }

    override fun displayUserStreak(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int,
    ) {
        binding.usersStreak.setData(
            streaksCount,
            freezeCount,
            streaks,
            challengeStreaksDays,
            challengeStreaksProgress,
        )
    }

    override fun displayActivityTime(time: Int) {
        binding.activityTime.setData(time.toString())
    }

    override fun displayWordsSpoken(wordsCount: Int) {
        binding.wordsSpoken.setData(wordsCount.toString())
    }

    override fun displayCourse(courseId: Int) {
        router.openCourse(courseId)
    }

    override fun displayAchievement(item: AchievementItem, isNew: Boolean) {
        router.openAchievement(item, isNew)
    }

    override fun displayScrollToStreak() {
        binding.contentScrollView.doOnLayout {
            val top = UIHelper.getRelativeTop(binding.usersStreak, binding.contentScrollView) -
                UIHelper.dip2px(this, 16f)
            binding.contentScrollView.smoothScrollTo(0, top)
        }
    }

    override fun displayShareStreak(currentStreakCount: Int) {
        router.openShareStreak(currentStreakCount)
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun displayUserStreakIconButtonShow(iconResId: Int) {
        binding.usersStreak.showIconButton(iconResId)
    }

    override fun displayUserStreakIconButtonHide() {
        binding.usersStreak.hideIconButton()
    }

    override fun displayIconChangeModal(lastAvailableIconNumber: Int) {
        router.openIconChangeModal(lastAvailableIconNumber)
    }

    override fun displayClose() {
        router.close()
    }

    override fun displayLeaderboard() {
        router.openLeaderboard()
    }

    override fun displayCompetitionStart() {
        router.openCompetitionStart()
    }

    override fun displayLeaderboardButtons(leaderboardButtonsData: LeaderboardButtonsData) {
        if (leaderboardButtonsData.assigned) {
            binding.leaderboardUserDataContainer.root.visibility = View.VISIBLE
            binding.leaderboardUserDataContainer.usernameView.text = leaderboardButtonsData.username
            DownloadImageTask(binding.leaderboardUserDataContainer.userAvatarView)
                .execute(leaderboardButtonsData.avatar)
            val container = binding.leaderboardButtonContainer
            container.root.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestLeaderboard()
            }
            DownloadImageTask(container.leagueIcon).execute(leaderboardButtonsData.leagueImage)
            container.leagueTitle.text = leaderboardButtonsData.leagueName
            container.startText.visibility = View.GONE
            container.leaguePlace.visibility = View.VISIBLE
            if (leaderboardButtonsData.xp == 0) {
                container.leaguePlace.text = "--"
                container.leaguePlace.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    0, 0, R.drawable.ic_green_dot_8, 0,
                )
            } else {
                container.leaguePlace.text = leaderboardButtonsData.position.toString()
                val dotRes = when (leaderboardButtonsData.zone) {
                    LeaderboardZone.PROMOTION -> R.drawable.ic_green_dot_8
                    LeaderboardZone.MIDDLE -> R.drawable.ic_grey_dot_8
                    LeaderboardZone.DEMOTION -> R.drawable.ic_red_dot_8
                }
                container.leaguePlace.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, dotRes, 0)
            }
            return
        }
        binding.leaderboardUserDataContainer.root.visibility = View.GONE
        val container = binding.leaderboardButtonContainer
        container.root.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestCompetitionStart()
        }
        container.leagueIcon.setImageResource(R.drawable.leaderboard_cup_40)
        container.leagueTitle.setText(R.string.screen_leaderboard_competition)
        container.startText.visibility = View.VISIBLE
        container.leaguePlace.visibility = View.GONE
    }

    override fun displayLeaderboardUserEdit(avatar: String, username: String) {
        router.openLeaderboardUserEdit(avatar, username)
    }

    override fun displayLoginButtonEnabled(enabled: Boolean) {
        binding.loginButton.arrowIcon.isEnabled = enabled
        binding.loginButton.arrowIcon.isClickable = enabled
        binding.loginButton.arrowIcon.alpha = if (enabled) 1f else 0.5f
    }

    override fun displayMainActivity(fromLogout: Boolean) {
        router.openMainActivity(fromLogout)
    }

    override fun displaySuccessEmailSent(email: String) {
        val dialogBinding = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(this), null, false)
        dialogBinding.root.minimumWidth = getFullScreenSize().width
        dialogBinding.root.minimumHeight = getFullScreenSize().height
        dialogBinding.root.setPadding(
            dialogBinding.root.paddingLeft,
            getSystemInsets().top,
            dialogBinding.root.paddingRight,
            getSystemInsets().bottom,
        )
        dialogBinding.openEmail.background = BackgroundFactory.primaryButton(this)
        dialogBinding.openEmail.setOnClickListener {
            try {
                startActivity(Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_EMAIL))
            } catch (_: ActivityNotFoundException) {
                Toast.makeText(this, "There is no email client installed.", Toast.LENGTH_SHORT).show()
            }
        }
        val dialog = AlertDialog.Builder(this, R.style.FullscreenDialogBlack)
            .setView(dialogBinding.root)
            .create()
        dialog.window?.let { window ->
            WindowCompat.enableEdgeToEdge(window)
            val controller = WindowCompat.getInsetsController(window, window.decorView)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
            window.isNavigationBarContrastEnforced = false
        }
        dialog.show()
        dialogBinding.closeDialog.setOnClickListener { dialog.dismiss() }
        dialogBinding.emailLabel.text = email
    }

    override fun displayHallOfFameCarousel(achievements: List<AchievementItem>) {
        hallOfFameCarousel.setItems(achievements)
    }

    override fun displayHallOfFame() {
        router.openHallOfFame()
    }

    override fun displayYoutube() {
        router.openYoutube()
    }

    override fun displayTiktok() {
        router.openTiktok()
    }

    override fun displayFacebook() {
        router.openFacebook()
    }

    override fun displayInstagram() {
        router.openInstagram()
    }

    override fun displayYourSubscription(subscribed: Boolean) {
        binding.subscriptionContainer.visibility = View.VISIBLE
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    companion object {
        const val SCROLL_TO_STREAK_EXTRA = "SCROLL_TO_STREAK_EXTRA"
    }
}
