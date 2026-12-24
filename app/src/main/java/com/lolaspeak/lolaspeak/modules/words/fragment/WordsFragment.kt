package com.lolaspeak.lolaspeak.modules.words.fragment

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.ViewBindingAdapter
import com.lolaspeak.lolaspeak.databinding.FragmentWordsBinding
import com.lolaspeak.lolaspeak.databinding.WordsHeaderViewBinding
import com.lolaspeak.lolaspeak.databinding.WordsUserCollectionsViewBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.words.WordsConfigurator
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter
import com.lolaspeak.lolaspeak.modules.words.components.WordsCountModal
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.skydoves.balloon.BalloonAlign

class WordsFragment : Fragment(), WordsFragmentInput, BadgesAwareComponent {

    private lateinit var interactor: WordsInteractorInput
    private lateinit var router: WordsRouterInput
    private var achievementAdapter: WordsAchievementAdapter? = null
    private var userPacksAdapter: WordsPackAdapter? = null
    private var wordsHeaderAdapter: ViewBindingAdapter<WordsHeaderViewBinding>? = null
    private var wordsUserCollectionsAdapter: ViewBindingAdapter<WordsUserCollectionsViewBinding>? = null
    private var wordsCategoryAdapter: WordsCategoryAdapter? = null
    private var binding: FragmentWordsBinding? = null
    private val wordsTimer = CountDownTimerHelper()
    private var preloadingEnabled = false
    private val mainHandler = Handler(Looper.getMainLooper())

    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val data = result.data!!
            if (data.getBooleanExtra(WordsToLearnActivity.PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, false)) {
                interactor.requestAlreadyLearnedWordsPractice()
                return@registerForActivityResult
            }
            val words = data.getIntArrayExtra(WordsToLearnActivity.WORDS_TO_LEARN_EXTRA)
            if (words != null && words.isNotEmpty()) {
                val launchedFromWidget = data.getBooleanExtra(WordsToLearnActivity.LAUNCHED_FROM_WIDGET_EXTRA, false)
                interactor.requestSelectedWordsPractice(words.toList(), launchedFromWidget)
            }
        }

    private val wordsPracticeResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val words = result.data!!.getIntArrayExtra(WordsToLearnActivity.WORDS_TO_LEARN_EXTRA)
            val list = words?.toList() ?: return@registerForActivityResult
            interactor.requestFeedback(list)
        }

    private val languageTestResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                if (result.data!!.getBooleanExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)) {
                    interactor.requestWordsToLearnAfterTest()
                }
            }
            interactor.closeVocabularyTestInvitation()
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWordsBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        WordsConfigurator.configure(this)
        configureView()
    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }

    override fun onResume() {
        super.onResume()
        if (context != null) {
            interactor.setCanShowWidgetPicker(DailyWordsWidget.canShowWidgetPicker(requireContext()))
        }
        interactor.onResume()
    }

    override fun onDestroy() {
        super.onDestroy()
        wordsTimer.stop()
    }

    fun configure(interactor: WordsInteractorInput, router: WordsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        val fragmentBinding = binding ?: return

        ViewCompat.setOnApplyWindowInsetsListener(fragmentBinding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val bottomPadding = UIHelper.dip2px(context, 60f)
            fragmentBinding.wordsRecyclerView.setPadding(
                fragmentBinding.wordsRecyclerView.paddingLeft,
                fragmentBinding.wordsRecyclerView.paddingTop,
                fragmentBinding.wordsRecyclerView.paddingRight,
                systemInsets.bottom + bottomPadding
            )
            insets
        }

        wordsHeaderAdapter = ViewBindingAdapter(WordsHeaderViewBinding::inflate) { headerBinding ->
            headerBinding.paywallBadge.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestPaywallFromBadge()
            }
            headerBinding.giftBadge.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestGiftPurchaseScreen()
            }
            headerBinding.profileButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestProfile()
            }
            headerBinding.achievementRecyclerView.layoutManager =
                LinearLayoutManager(context, RecyclerView.HORIZONTAL, false)
            achievementAdapter = WordsAchievementAdapter { achievement ->
                interactor.openAchievement(achievement)
            }
            headerBinding.achievementRecyclerView.adapter = achievementAdapter
            // an empty strip would still pull the stats cards up by its -56dp margin, over the "Words" title
            headerBinding.achievementsContainer.visibility = View.GONE
            val practiceUi = headerBinding.wordsStartPracticeUiContainer
            practiceUi.learnedButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestLearnedWordsList()
            }
            practiceUi.inProgressButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestInProgressWordsList()
            }
            practiceUi.wordsCountButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestWordsCountModal()
            }
            practiceUi.startButton.background = BackgroundFactory.primaryButton(context)
            practiceUi.wordsCountButton.background = BackgroundFactory.secondaryButton(context)
            practiceUi.learnedButton.background = BackgroundFactory.secondaryButton(context)
            practiceUi.inProgressButton.background = BackgroundFactory.secondaryButton(context)
            practiceUi.startButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestWordsToLearn()
            }
        }

        wordsUserCollectionsAdapter = ViewBindingAdapter(WordsUserCollectionsViewBinding::inflate) { collectionsBinding ->
            collectionsBinding.seeAllButton.background = BackgroundFactory.secondaryButton(context, 16f, 1f)
            collectionsBinding.seeAllButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestWordsCollectionList()
            }
            collectionsBinding.addCollectionButtonSmall.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestWordsCollectionAdd()
            }
            collectionsBinding.addCollectionButtonBig.setOnClickListener {
                it.performHapticFeedback()
                interactor.requestWordsCollectionAdd()
            }
            collectionsBinding.userPacksRecyclerView.itemAnimator = null
            collectionsBinding.userPacksRecyclerView.layoutManager =
                LinearLayoutManager(context, RecyclerView.HORIZONTAL, false)
            collectionsBinding.userPacksRecyclerView.addItemDecoration(
                RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12f), false)
            )
            userPacksAdapter = WordsPackAdapter { pack ->
                collectionsBinding.userPacksRecyclerView.performHapticFeedback()
                interactor.requestWordsUserPack(pack)
            }
            collectionsBinding.userPacksRecyclerView.adapter = userPacksAdapter
        }

        wordsCategoryAdapter = WordsCategoryAdapter { pack ->
            interactor.requestWordsBuiltInPack(pack)
        }

        fragmentBinding.wordsRecyclerView.itemAnimator = null
        fragmentBinding.wordsRecyclerView.layoutManager = object : LinearLayoutManager(context) {
            private var firstLayoutTime: Long? = null

            override fun calculateExtraLayoutSpace(state: RecyclerView.State, extraLayoutSpace: IntArray) {
                if (preloadingEnabled && firstLayoutTime == null) {
                    firstLayoutTime = System.currentTimeMillis()
                    extraLayoutSpace[0] = 0
                    extraLayoutSpace[1] = context.getFullScreenSize().height * 4
                } else {
                    super.calculateExtraLayoutSpace(state, extraLayoutSpace)
                }
            }
        }
        fragmentBinding.wordsRecyclerView.adapter = ConcatAdapter(
            wordsHeaderAdapter,
            wordsUserCollectionsAdapter,
            wordsCategoryAdapter
        )
        fragmentBinding.startVocabularyTestButton.background =
            BackgroundFactory.primaryButton(context)
        fragmentBinding.startVocabularyTestButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestVocabularyTest(false)
        }

        childFragmentManager.setFragmentResultListener(
            WordsCountModal.WORDS_COUNT_RESULT_KEY,
            viewLifecycleOwner
        ) { _, bundle ->
            val item = bundle.getParcelable<WordsCountItem>(WordsCountModal.SELECTED_WORDS_COUNT_ITEM_PARAM)
                ?: WordsCountItem(2, true, true)
            interactor.requestWordsCount(item)
        }
        childFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY,
            viewLifecycleOwner
        ) { _, bundle ->
            interactor.sendFiveStarRateResult(bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1))
        }
        childFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_SKIP_KEY,
            viewLifecycleOwner
        ) { _, _ ->
            interactor.sendFiveStarRateSkip()
        }
        childFragmentManager.setFragmentResultListener(
            DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY,
            viewLifecycleOwner
        ) { _, bundle ->
            val result = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false)
            interactor.trackDailyWordsWidgetModalResult(result)
            interactor.showFeedback()
        }
    }

    override fun displayLoaderState(visible: Boolean) {
        binding?.loader?.visibility = if (visible) View.VISIBLE else View.GONE
        binding?.loaderProgress?.isIndeterminate = visible
    }

    override fun displayProfile() {
        router.openProfile()
    }

    override fun displayAchievement(achievement: AchievementItem, isNew: Boolean) {
        router.openAchievement(achievement, isNew)
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun displayAchievements(achievements: List<AchievementItem>) {
        achievementAdapter?.submitList(achievements)
        val headerBinding = wordsHeaderAdapter?.binding ?: return
        headerBinding.achievementsContainer.visibility = if (achievements.isEmpty()) View.GONE else View.VISIBLE
        val position = achievementAdapter?.inProgressItemPosition ?: return
        smoothScrollToPosition(headerBinding.achievementRecyclerView, position)
    }

    private fun smoothScrollToPosition(recyclerView: RecyclerView, position: Int) {
        if (context == null) return
        val smoothScroller = object : LinearSmoothScroller(requireContext()) {
            override fun getHorizontalSnapPreference(): Int = SNAP_TO_START

            override fun calculateSpeedPerPixel(displayMetrics: DisplayMetrics): Float =
                100f / displayMetrics.densityDpi
        }
        recyclerView.postDelayed({
            smoothScroller.targetPosition = position
            (recyclerView.layoutManager as? LinearLayoutManager)?.startSmoothScroll(smoothScroller)
        }, 300L)
    }

    override fun displayLearnedCount(totalCompleted: Int, totalTodayCompleted: Int) {
        val practiceUi = wordsHeaderAdapter?.binding?.wordsStartPracticeUiContainer ?: return
        practiceUi.learnedTextView.text = totalCompleted.toString()
        practiceUi.learnedTodayTextView.text = "+$totalTodayCompleted"
    }

    override fun displayInProgressCount(totalInProgress: Int, totalTodayInProgress: Int) {
        val practiceUi = wordsHeaderAdapter?.binding?.wordsStartPracticeUiContainer ?: return
        practiceUi.inProgressTextView.text = totalInProgress.toString()
        practiceUi.inProgressTodayTextView.text = "+$totalTodayInProgress"
    }

    override fun displayStartButton(practiceAvailable: Boolean, expiresInMillis: Long) {
        val practiceUi = wordsHeaderAdapter?.binding?.wordsStartPracticeUiContainer ?: return
        if (practiceAvailable) {
            practiceUi.startButtonLockIcon.gone()
            practiceUi.startButtonText.setText(R.string.personalizing_button_start)
            practiceUi.wordsTimerTextView.gone()
            wordsTimer.stop()
            return
        }
        practiceUi.startButtonLockIcon.visible()
        practiceUi.startButtonText.setText(R.string.screen_journey_unlock)
        practiceUi.wordsTimerTextView.visible()
        wordsTimer.setOnFinishListener { interactor.wordsTimerFinished() }
        wordsTimer.setOnTickListener { hours, minutes, seconds, _ ->
            val time = "$hours:$minutes:$seconds"
            val label = context?.getString(R.string.screen_words_widget_my_words_timer_label, time).orEmpty()
            practiceUi.wordsTimerTextView.text = label
        }
        wordsTimer.start(expiresInMillis, 0L)
    }

    override fun displayWordsCountModal(wordsCountItems: List<WordsCountItem>) {
        WordsCountModal.newInstance(wordsCountItems)
            .show(childFragmentManager, WordsCountModal.TAG)
    }

    override fun displayPaywall(source: Source) {
        router.openPaywall(source)
    }

    override fun displayUserPacks(userPacks: List<WordsPack>) {
        wordsUserCollectionsAdapter?.binding?.let { collectionsBinding ->
            if (userPacks.size > 1) {
                collectionsBinding.seeAllButton.visible()
                collectionsBinding.addCollectionButtonSmall.visible()
                collectionsBinding.addCollectionButtonBig.gone()
            } else {
                collectionsBinding.seeAllButton.gone()
                collectionsBinding.addCollectionButtonSmall.gone()
                collectionsBinding.addCollectionButtonBig.visible()
            }
        }
        userPacksAdapter?.submitList(userPacks)
    }

    override fun displayWordsCategories(categories: List<WordsCategory>) {
        wordsCategoryAdapter?.submitList(categories)
        preloadingEnabled = true
    }

    override fun displayWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    ) {
        router.openWordsList(
            wordsCollectionKind,
            packId,
            packTitle,
            packCover,
            packEmoji,
            difficulty,
            wordsCount
        )
    }

    override fun displayWordsToLearn(useWordFromWidget: Boolean) {
        router.openWordsToLearn(wordsToLearnResultLauncher, useWordFromWidget)
    }

    override fun displayWordsPractice(
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        difficulty: String,
        wordsCount: Int
    ) {
        router.openWordsPractice(
            wordsPracticeResultLauncher,
            wordsCollectionKind,
            selectedWords,
            difficulty,
            wordsCount
        )
    }

    override fun displayFiveStarRateModal() {
        router.openFiveStarRateModal()
    }

    override fun displayFirstWordsFeedbackModal() {
        router.openFirstWordsFeedbackModal()
    }

    override fun displayVocabularyTestInvitation(visible: Boolean) {
        binding?.vocabularyTestInvitation?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayLanguageTest(startPracticeAfter: Boolean) {
        router.openLanguageTest(languageTestResultLauncher, startPracticeAfter)
    }

    override fun displayDailyWordsWidgetModal() {
        router.openDailyWordsWidgetModal()
    }

    override fun displayWordsAddedNotification() {
        mainHandler.postDelayed({
            wordsHeaderAdapter?.binding?.wordsStartPracticeUiContainer?.inProgressTextView?.performHapticFeedback()
            val activity = activity ?: return@postDelayed
            InnerNotificationBanner.Builder(activity)
                .type(InnerNotificationBanner.NotificationType.SUCCESS)
                .duration(5000L)
                .title(getString(R.string.banner_words_added_for_learning))
                .show()
        }, 300L)
    }

    override suspend fun displayStartButtonTooltip() {
        val headerBinding = wordsHeaderAdapter?.binding ?: return
        if (context == null) return
        ModalTextTooltip(
            requireContext(),
            this,
            headerBinding.wordsStartPracticeUiContainer.startButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_first_entrance
        ).await()
    }

    override suspend fun displayInProgressTooltips() {
        val practiceUi = wordsHeaderAdapter?.binding?.wordsStartPracticeUiContainer ?: return
        if (context == null) return
        val ctx = requireContext()
        ModalTextTooltip(
            ctx,
            this,
            practiceUi.inProgressButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_in_progress_see_what_to_learn
        ).await()
        ModalTextTooltip(
            ctx,
            this,
            practiceUi.wordsCountButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_in_progress_more_words
        ).await()
        ModalTextTooltip(
            ctx,
            this,
            practiceUi.startButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_in_progress_review
        ).await()
    }

    override suspend fun displayLearnedTooltip() {
        val headerBinding = wordsHeaderAdapter?.binding ?: return
        if (context == null) return
        ModalTextTooltip(
            requireContext(),
            this,
            headerBinding.wordsStartPracticeUiContainer.learnedButton,
            BalloonAlign.TOP,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.words_tooltip_learned_check
        ).await()
    }

    override fun displayWordsCollectionList() {
        router.openWordsCollectionList()
    }

    override fun displayWordsCollectionAdd() {
        router.openWordsCollectionAdd()
    }

    override fun displayLeaderboardResult(data: LeaderboardResultData) {
        router.openLeaderboardResult(data)
    }

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen()
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        val headerBinding = wordsHeaderAdapter?.binding ?: return
        headerBinding.paywallBadge.visible()
        headerBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }

    override fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean) {
        wordsHeaderAdapter?.binding?.paywallBadge?.updateTimer(hours, minutes, seconds, warning)
    }

    override fun hidePaywallBadge() {
        val paywallBadge = wordsHeaderAdapter?.binding?.paywallBadge ?: return
        paywallBadge.gone()
        paywallBadge.setData(PaywallType.NONE, false, 0L, 0)
    }

    override fun showGiftBadge(image: String, text: String) {
        val giftBadge = wordsHeaderAdapter?.binding?.giftBadge ?: return
        giftBadge.visible()
        giftBadge.setData(image, text)
    }

    override fun hideGiftBadge() {
        wordsHeaderAdapter?.binding?.giftBadge?.gone()
    }
}
