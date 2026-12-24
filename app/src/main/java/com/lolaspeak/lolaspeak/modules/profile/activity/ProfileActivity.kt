package com.lolaspeak.lolaspeak.modules.profile.activity

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.WindowCompat
import androidx.core.view.doOnLayout
import androidx.lifecycle.lifecycleScope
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
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.database.LocalProgressBackup
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.settingsButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.openSettings()
        }
        binding.loginButton.root.background = BackgroundFactory.secondaryButton(this)
        binding.loginButton.textEdit.background = BackgroundFactory.textInput(this, 12f, 1f)
        binding.loginButton.textEdit.setOnEditorActionListener { _, actionId, _ ->
            if (actionId != EditorInfo.IME_ACTION_DONE) {
                return@setOnEditorActionListener false
            }
            submitEmail()
            true
        }
        binding.loginButton.arrowIcon.setOnClickListener {
            submitEmail()
        }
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
        binding.hallOfFameContainer.root.background = BackgroundFactory.cardViewNormal(this)
        binding.hallOfFameContainer.allButton.background =
            BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.hallOfFameContainer.allButton.setOnClickListener {
            interactor.requestHallOfFame()
        }
        hallOfFameCarousel = HallOfFameCarouselComponent(binding.hallOfFameContainer.itemsRecyclerView)
        hallOfFameCarousel.onItemClick = { item ->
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
        configureOfflineMode()
        supportFragmentManager.setFragmentResultListener(
            AppIconSelectorFragment.APP_ICON_SELECTOR_REQUEST_KEY,
            this
        ) { _, _ ->
            interactor.requestCurrentIconUpdate()
        }
    }

    /**
     * Offline mode: no email login, competition or social links (they need the server).
     * A "Save progress" button writes all progress into the local DB instead.
     */
    private fun configureOfflineMode() {
        if (!OfflineMode.enabled) return
        binding.loginButton.root.visibility = View.GONE
        binding.leaderboardUserDataContainer.root.visibility = View.GONE
        binding.leaderboardButtonContainer.root.visibility = View.GONE
        binding.socialContainer.root.visibility = View.GONE
        binding.saveProgressButton.visibility = View.VISIBLE
        binding.saveProgressButton.background = BackgroundFactory.primaryButton(this, 12f, 1f)
        binding.saveProgressButton.setOnClickListener { button ->
            button.performHapticFeedback()
            button.isEnabled = false
            lifecycleScope.launch {
                val localStorage = (application as com.lolaspeak.lolaspeak.Application).localStorage
                val result = withContext(Dispatchers.IO) {
                    runCatching { LocalProgressBackup.saveAll(applicationContext, localStorage) }
                }
                button.isEnabled = true
                val message = result.fold(
                    onSuccess = { "All progress saved to the DB" },
                    onFailure = { "Saving progress failed: ${it.message}" },
                )
                if (result.isSuccess) interactor.onResume()  // show the saved values
                Toast.makeText(this@ProfileActivity, message, Toast.LENGTH_LONG).show()
            }
        }
    }

    fun configure(interactor: ProfileInteractorInput, router: ProfileRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displaySettings() {
        router.openSettings()
    }

    override fun displayLoginButtons(isAnonymousUser: Boolean) {
        binding.loginButton.root.visibility = if (isAnonymousUser && !OfflineMode.enabled) View.VISIBLE else View.GONE
    }

    override fun displayUserStreak(
        streaksCount: Int,
        freezeCount: Int,
        streaks: List<StreakData>,
        challengeStreaksDays: List<Int>,
        challengeStreaksProgress: Int
    ) {
        binding.usersStreak.setData(
            streaksCount,
            freezeCount,
            streaks,
            challengeStreaksDays,
            challengeStreaksProgress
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
            val relativeTop = UIHelper.getRelativeTop(binding.usersStreak, binding.contentScrollView) -
                UIHelper.dip2px(this, 16f)
            binding.contentScrollView.smoothScrollTo(0, relativeTop)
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
        if (OfflineMode.enabled) return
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
                    0,
                    0,
                    R.drawable.ic_green_dot_8,
                    0
                )
                return
            }
            container.leaguePlace.text = leaderboardButtonsData.position.toString()
            val dotRes = when (leaderboardButtonsData.zone) {
                LeaderboardZone.PROMOTION -> R.drawable.ic_green_dot_8
                LeaderboardZone.MIDDLE -> R.drawable.ic_grey_dot_8
                LeaderboardZone.DEMOTION -> R.drawable.ic_red_dot_8
            }
            container.leaguePlace.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, dotRes, 0)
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

    private fun submitEmail() {
        binding.loginButton.textEdit.performHapticFeedback()
        binding.loginButton.textEdit.hideKeyboard()
        interactor.requestAuthorization(
            binding.loginButton.textEdit.text.toString(),
            packageName
        )
    }

    override fun displayLoginButtonEnabled(enabled: Boolean) {
        binding.loginButton.arrowIcon.isEnabled = enabled
        binding.loginButton.arrowIcon.isClickable = enabled
        binding.loginButton.arrowIcon.alpha = if (enabled) 1.0f else 0.5f
    }

    override fun displayMainActivity(fromLogout: Boolean) {
        router.openMainActivity(fromLogout)
    }

    override fun displaySuccessEmailSent(email: String) {
        val builder = AlertDialog.Builder(this, R.style.FullscreenDialogBlack)
        val dialogBinding = SuccessSentEmailDialogBinding.inflate(
            LayoutInflater.from(this),
            null,
            false
        )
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
        val alertDialog = builder.create()
        if (alertDialog.window != null) {
            val window = alertDialog.window!!
            WindowCompat.enableEdgeToEdge(window)
            val insetsController = WindowCompat.getInsetsController(window, window.decorView)
            insetsController.isAppearanceLightStatusBars = false
            insetsController.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        alertDialog.show()
        dialogBinding.closeDialog.setOnClickListener {
            alertDialog.dismiss()
        }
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
        binding.subscriptionContainer.visibility = if (!subscribed) View.VISIBLE else View.GONE
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    companion object {
        const val SCROLL_TO_STREAK_EXTRA = "SCROLL_TO_STREAK_EXTRA"
    }
}
