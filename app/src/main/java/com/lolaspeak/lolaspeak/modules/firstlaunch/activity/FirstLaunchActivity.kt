package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.get
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFirstLaunchBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.FirstLaunchConfigurator
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.notifications.NotificationHelper
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper

class FirstLaunchActivity : LocalizedActivity(), FirstLaunchActivityInput {

    private lateinit var interactor: FirstLaunchInteractorInput
    private lateinit var router: FirstLaunchRouterInput
    private lateinit var binding: ActivityFirstLaunchBinding

    private val tipsResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        var finishedTipsCount = 0
        if (result.resultCode == RESULT_OK && result.data != null) {
            finishedTipsCount = result.data!!.getIntExtra(TipsActivity.FINISHED_TIPS_COUNT_EXTRA, 0)
        }
        interactor.struggleTipsCompleted(finishedTipsCount)
    }

    private val languageTestResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                interactor.vocabularyTestCompleted(
                    result.data!!.getBooleanExtra(LanguageTestActivity.VOCABULARY_TEST_COMPLETED_EXTRA, false)
                )
            } else {
                interactor.vocabularyTestCompleted(false)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirstLaunchBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        FirstLaunchConfigurator.configure(this)
        interactor.initialize()
    }

    fun configure(interactor: FirstLaunchInteractorInput, router: FirstLaunchRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.framesContainer.offscreenPageLimit = 1
        binding.framesContainer.isUserInputEnabled = false
        binding.framesContainer.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    interactor.onPageSelected(position)
                }
            }
        )
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            binding.continueButton.hideKeyboard()
            binding.continueButton.performHapticFeedback()
            interactor.requestNextStep()
        }
        binding.skipTextView.setOnClickListener {
            binding.skipTextView.hideKeyboard()
            binding.skipTextView.performHapticFeedback()
            interactor.requestSkipToNextStep()
        }
        binding.prevButton.setOnClickListener {
            binding.prevButton.performHapticFeedback()
            interactor.prevStep()
        }
        val normalBackground = BackgroundFactory.segmentedProgressNormal(this)
        val currentBackground = BackgroundFactory.segmentedProgressCurrent(this)
        binding.progressBar.setNormalBackground(normalBackground)
        binding.progressBar.setCurrentBackground(currentBackground)
        binding.progressBar.setPassedBackground(currentBackground)
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            if (imeVisible) {
                val extraPadding = UIHelper.dip2px(this, 10f)
                binding.buttonsContainer.setPadding(
                    binding.buttonsContainer.paddingLeft,
                    systemInsets.top,
                    binding.buttonsContainer.paddingRight,
                    imeBottom + extraPadding
                )
            } else {
                binding.buttonsContainer.setPadding(
                    binding.buttonsContainer.paddingLeft,
                    systemInsets.top,
                    binding.buttonsContainer.paddingRight,
                    systemInsets.bottom
                )
            }
            interactor.onKeyboardStateChanged(imeVisible)
            insets
        }
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    interactor.prevStep()
                }
            }
        )
    }

    override fun displayPager(pages: List<FirstLaunchPageItem>) {
        val adapter = FirstLaunchPageAdapter(
            pages,
            { pageType, selectedItems -> interactor.onListItemsSelected(pageType, selectedItems) },
            { hour, minute -> interactor.onChangeTime(hour, minute) },
            { name -> interactor.onNameChanged(name) },
            { interactor.requestNextStep() },
            { binding.continueButton.visible(animate = false) }
        )
        binding.framesContainer.adapter = adapter
        binding.progressBar.initialize(pages.size - 1, 0)
        updateTopProgress(0)
        binding.loader.visibility = View.GONE
    }

    override fun displayScreen(step: Int) {
        binding.framesContainer.setCurrentItem(step)
        updateTopProgress(step)
    }

    private fun updateTopProgress(step: Int) {
        binding.progressBar.setProgress(step + 1)
    }

    override fun requestNotification() {
        NotificationHelper.INSTANCE.requestPermission(this, false) { granted ->
            if (granted) {
                NotificationHelper.INSTANCE.createNotificationChannel(
                    this,
                    "lola.lola.local",
                    "Lola Speak"
                )
                ScheduledNotificationHelper.INSTANCE.scheduleDailyNotifications(this)
                ScheduledNotificationHelper.INSTANCE.enableBootReceiver(this)
            }
            interactor.notificationPermissionCompleted(granted)
        }
    }

    override fun displayHowDidYouFindStep() {
        binding.continueButton.hideKeyboard()
    }

    override fun displayPersonalizingStep(position: Int, topics: List<Topic>) {
        binding.continueButton.visibility = View.GONE
        binding.progressBar.visibility = View.GONE
        for (topic in topics) {
            DownloadImageTask.Companion.preload(this, topic.coverImage)
        }
        val viewHolder = getViewHolder(position)
        val personalizationViewHolder = if (viewHolder is FirstLaunchPersonalizationViewHolder) {
            viewHolder
        } else {
            null
        }
        personalizationViewHolder?.startPersonalizing(topics)
        Handler(Looper.getMainLooper()).postDelayed({
            try {
                InAppReviewHelper.launchReviewFlow(this) { }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, 1000L)
    }

    override fun displayNameStep(position: Int) {
        val viewHolder = getViewHolder(position)
        val nameViewHolder = if (viewHolder is FirstLaunchNameViewHolder) {
            viewHolder
        } else {
            null
        }
        nameViewHolder?.initialize()
    }

    override fun displayWelcomeAboardHeader(position: Int, name: String) {
        val viewHolder = getViewHolder(position)
        val welcomeAboardViewHolder = if (viewHolder is FirstLaunchWelcomeAboardViewHolder) {
            viewHolder
        } else {
            null
        }
        welcomeAboardViewHolder?.updateWelcomeText(name)
    }

    override fun displayWelcomeVideoPlay(position: Int) {
        val viewHolder = getViewHolder(position)
        val welcomeAboardViewHolder = if (viewHolder is FirstLaunchWelcomeAboardViewHolder) {
            viewHolder
        } else {
            null
        }
        welcomeAboardViewHolder?.playVideo()
    }

    override fun displayWelcomeVideoPause(position: Int) {
        val viewHolder = getViewHolder(position)
        val welcomeAboardViewHolder = if (viewHolder is FirstLaunchWelcomeAboardViewHolder) {
            viewHolder
        } else {
            null
        }
        welcomeAboardViewHolder?.pauseVideo()
    }

    override fun displayGoodHandsStep(position: Int) {
        val viewHolder = getViewHolder(position)
        val goodHandsViewHolder = if (viewHolder is FirstLaunchGoodHandsViewHolder) {
            viewHolder
        } else {
            null
        }
        goodHandsViewHolder?.startPlayback()
    }

    override fun displayGoodHandsVideoPause(position: Int) {
        val viewHolder = getViewHolder(position)
        val goodHandsViewHolder = if (viewHolder is FirstLaunchGoodHandsViewHolder) {
            viewHolder
        } else {
            null
        }
        goodHandsViewHolder?.pausePlayback()
    }

    override fun displayGoodCompanyStep(position: Int) {
        val viewHolder = getViewHolder(position)
        val goodCompanyViewHolder = if (viewHolder is FirstLaunchGoodCompanyViewHolder) {
            viewHolder
        } else {
            null
        }
        goodCompanyViewHolder?.playAnimation()
    }

    override fun displaySummaryStep(
        position: Int,
        username: String,
        englishLevel: EnglishLevel,
        practiceGoal: PracticeGoal,
        currentLanguage: String,
        currentLanguageName: String,
        struggleItems: List<FirstLaunchSummaryListItem>,
        whysItems: List<FirstLaunchSummaryListItem>,
        topicItems: List<FirstLaunchSummaryListItem>,
        howsItems: List<FirstLaunchSummaryListItem>
    ) {
        val viewHolder = getViewHolder(position)
        val summaryViewHolder = if (viewHolder is FirstLaunchSummaryViewHolder) {
            viewHolder
        } else {
            null
        }
        summaryViewHolder?.setSummaryData(
            username,
            englishLevel,
            practiceGoal,
            currentLanguage,
            currentLanguageName,
            struggleItems,
            whysItems,
            topicItems,
            howsItems
        )
    }

    override fun displayContinueButtonAsStart(showStartText: Boolean) {
        binding.continueButton.setText(
            if (showStartText) {
                R.string.personalizing_button_start
            } else {
                R.string.screen_practice_guide_control_next
            }
        )
    }

    override fun displayContinueButtonEnabled(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displaySkipButtonVisible(visible: Boolean) {
        binding.skipTextView.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayBackButtonVisible(visible: Boolean) {
        binding.prevButton.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayTips(tips: List<TipData>) {
        router.openTips(tipsResultLauncher, tips)
    }

    override fun displayLanguageTest(showExtendedTest: Boolean) {
        router.openLanguageTest(languageTestResultLauncher, showExtendedTest)
    }

    override fun displayEstimatedResults(
        practiceGoal: PracticeGoal,
        engagementRate: Float,
        ageTitle: String?,
        howId: Int?,
        userLevel: String
    ) {
        router.openEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel)
    }

    override fun displayKeyboardStateChanged(position: Int, visible: Boolean) {
        val viewHolder = getViewHolder(position)
        val nameViewHolder = if (viewHolder is FirstLaunchNameViewHolder) {
            viewHolder
        } else {
            null
        }
        nameViewHolder?.onKeyboardStateChanged(visible)
    }

    override fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel) {
        val intent = Intent(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)
        intent.putExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA, englishLevel)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    private fun getViewHolder(position: Int): FirstLaunchPageAdapter.FirstLaunchPageViewHolder? {
        val recyclerView = binding.framesContainer[0] as RecyclerView
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return if (holder is FirstLaunchPageAdapter.FirstLaunchPageViewHolder) {
            holder
        } else {
            null
        }
    }
}
