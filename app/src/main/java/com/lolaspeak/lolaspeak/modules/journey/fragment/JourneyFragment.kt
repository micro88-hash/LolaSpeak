package com.lolaspeak.lolaspeak.modules.journey.fragment

import com.lolaspeak.lolaspeak.networking.OfflineMode
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal.JourneyItemTypeSettingsMode
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding
import com.lolaspeak.lolaspeak.extensions.getDrawableFromUrl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.JourneyConfigurator
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter
import com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class JourneyFragment : Fragment(), JourneyFragmentInput, BadgesAwareComponent {

    private lateinit var interactor: JourneyInteractorInput
    private lateinit var router: JourneyRouterInput
    private lateinit var journeyItemsAdapter: JourneyItemsAdapter
    private lateinit var journeyNextSectionAdapter: JourneyNextSectionAdapter
    private var binding: FragmentJourneyBinding? = null
    private var player: ExoPlayer? = null
    private var unitScrollTopOffsetNormal = 0
    private var unitScrollTopOffsetWithBadge = 0
    private var itemScrollTopOffsetNormal = 0
    private var itemScrollTopOffsetWithBadge = 0
    private val mainHandler = Handler(Looper.getMainLooper())

    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val words = result.data!!.getIntArrayExtra(WordsToLearnActivity.WORDS_TO_LEARN_EXTRA)
                ?: return@registerForActivityResult
            if (words.isEmpty()) return@registerForActivityResult
            interactor.requestSelectedWordsPractice(words.map { java.lang.Integer(it) })
        }

    private val practiceResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.setReturnedFromPractice()
        }

    private val sectionsListResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val sectionId = result.data!!.getIntExtra(JourneySectionsListActivity.SELECTED_SECTION_ID_EXTRA, -1)
            interactor.setCurrentSectionId(sectionId)
        }

    private val journeySettingsResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || activity == null) return@registerForActivityResult
            InnerNotificationBanner.Builder(requireActivity())
                .type(InnerNotificationBanner.NotificationType.SUCCESS)
                .duration(3_000L)
                .title(getString(R.string.screen_journey_settings_changes_saved))
                .show()
        }

    private val localBroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            when (intent.action) {
                EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED ->
                    interactor.selectedEnglishLevelChanged()
                PaywallActivity.FIRST_PAYWALL_CLOSED_ACTION ->
                    interactor.onFirstPaywallClosed()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        registerLocalBroadcastReceiver()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentJourneyBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        JourneyConfigurator.configure(this)
        configureView()
        interactor.onViewCreated()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    override fun onPause() {
        super.onPause()
        interactor.onPause()
        player?.pause()
    }

    override fun onResume() {
        super.onResume()
        context?.let {
            interactor.setCanShowWidgetPicker(DailyWordsWidget.canShowWidgetPicker(requireContext()))
        }
        interactor.onResume()
        player?.play()
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.stop()
        player?.release()
        player = null
        context?.let {
            LocalBroadcastManager.getInstance(it).unregisterReceiver(localBroadcastReceiver)
        }
    }

    fun configure(interactor: JourneyInteractorInput, router: JourneyRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun registerLocalBroadcastReceiver() {
        context ?: return
        val intentFilter = IntentFilter().apply {
            addAction(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)
            addAction(PaywallActivity.FIRST_PAYWALL_CLOSED_ACTION)
        }
        LocalBroadcastManager.getInstance(requireContext()).registerReceiver(localBroadcastReceiver, intentFilter)
    }

    private fun configureView() {
        val b = binding ?: return
        val context = context ?: return
        if (OfflineMode.enabled) {
            b.leaderboardButton.visibility = View.INVISIBLE
            b.leaderboardButtonBorder.visibility = View.INVISIBLE
        }
        player = ExoPlayer.Builder(context).build().apply {
            repeatMode = Player.REPEAT_MODE_ONE
            volume = 0f
        }
        unitScrollTopOffsetNormal = -UIHelper.dip2px(context, 32f)
        unitScrollTopOffsetWithBadge = -UIHelper.dip2px(context, 96f)
        itemScrollTopOffsetNormal = UIHelper.dip2px(context, 48f)
        itemScrollTopOffsetWithBadge = UIHelper.dip2px(context, 16f)
        ViewCompat.setOnApplyWindowInsetsListener(b.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            b.headerContainer.setPadding(
                b.headerContainer.paddingLeft,
                systemBars.top,
                b.headerContainer.paddingRight,
                b.headerContainer.paddingBottom
            )
            val bottomPadding = systemBars.bottom + UIHelper.dip2px(context, 92f)
            b.journeyItemsRecyclerView.setPadding(
                b.journeyItemsRecyclerView.paddingLeft,
                b.journeyItemsRecyclerView.paddingTop,
                b.journeyItemsRecyclerView.paddingRight,
                bottomPadding
            )
            insets
        }
        b.paywallBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPaywall(Source.PAYWALL_BADGE)
        }
        b.giftBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGiftPurchaseScreen()
        }
        b.streakButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestProfile(scrollToStreak = true)
        }
        b.profileButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestProfile(scrollToStreak = false)
        }
        b.sectionsButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSectionsList()
        }
        journeyItemsAdapter = JourneyItemsAdapter(
            player,
            { item ->
                b.journeyItemsRecyclerView.performHapticFeedback()
                interactor.openJourneyItem(item)
            },
            {
                b.journeyItemsRecyclerView.performHapticFeedback()
                interactor.requestJourneySettingsActivity()
            }
        )
        journeyNextSectionAdapter = JourneyNextSectionAdapter(
            { item ->
                b.journeyItemsRecyclerView.performHapticFeedback()
                interactor.requestNextSection(item)
            },
            {
                b.journeyItemsRecyclerView.performHapticFeedback()
                interactor.requestSectionsList()
            }
        )
        b.journeyItemsRecyclerView.adapter = ConcatAdapter(journeyItemsAdapter, journeyNextSectionAdapter)
        b.journeyItemsRecyclerView.layoutManager = LinearLayoutManager(context)
        b.journeyItemsRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val layoutManager = recyclerView.layoutManager as? LinearLayoutManager ?: return
                interactor.requestSectionDataOld(layoutManager.findFirstVisibleItemPosition())
            }
        })
        childFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY,
            viewLifecycleOwner
        ) { _, bundle ->
            interactor.sendFiveStarRateResult(
                bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1),
                bundle.getBoolean(FiveStarRateModal.REQUEST_JOURNEY_SETTINGS_RESULT_PARAM, false),
                bundle.getBoolean(FiveStarRateModal.REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM, false)
            )
        }
        childFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_SKIP_KEY,
            viewLifecycleOwner
        ) { _, _ ->
            interactor.sendFiveStarRateSkip()
        }
        childFragmentManager.setFragmentResultListener(
            FiveStarRateModal.FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY,
            viewLifecycleOwner
        ) { _, _ ->
            interactor.trackFiveStarRateExtendedUIEvent()
        }
        childFragmentManager.setFragmentResultListener(
            JourneyLockedItemHint.JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY,
            viewLifecycleOwner
        ) { _, _ ->
            interactor.requestPaywall(Source.JOURNEY)
        }
        childFragmentManager.setFragmentResultListener(
            DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY,
            viewLifecycleOwner
        ) { _, bundle ->
            val result = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false)
            interactor.trackDailyWordsWidgetModalResult(result)
            interactor.showFiveStarRateFeedback()
        }
    }

    override fun displayCurrentPosition() {
        mainHandler.post {
            val b = binding ?: return@post
            val layoutManager = b.journeyItemsRecyclerView.layoutManager as? LinearLayoutManager ?: return@post
            val centerPosition = (
                layoutManager.findFirstVisibleItemPosition() +
                    layoutManager.findLastVisibleItemPosition()
                ) / 2
            interactor.requestScrollToCurrentItem(centerPosition)
        }
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun notifyFirstLoadStarted() {
        router.notifyFirstLoadStarted()
    }

    override fun notifyFirstLoadCompleted() {
        router.notifyFirstLoadCompleted()
    }

    override fun displayProfile(scrollToStreak: Boolean) {
        router.openProfile(scrollToStreak)
    }

    override fun displayDailyWordsWidgetModal() {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openDailyWordsWidgetModal()
        }
    }

    override fun displayCurrentSectionName(currentSectionName: String) {
        binding?.sectionNameTextNew?.text = currentSectionName
    }

    override fun displaySectionsList() {
        router.openSectionsList(sectionsListResultLauncher)
    }

    override fun displayJourneySettingsActivity() {
        router.openJourneySettingsActivity(journeySettingsResultLauncher)
    }

    override fun displayLeaderboardButton(data: LeaderboardButtonsData, xpDelta: Int?) {
        val b = binding ?: return
        val activity = activity ?: return
        if (OfflineMode.enabled) {
            // offline mode: no competition / leaderboard (needs the server)
            b.leaderboardButton.visibility = View.INVISIBLE
            b.leaderboardButtonBorder.visibility = View.INVISIBLE
            return
        }
        if (data.assigned) {
            b.leaderboardButton.setOnClickListener {
                b.leaderboardButton.performHapticFeedback()
                interactor.requestLeaderboard()
            }
            val updateLeaderboardTitle = {
                if (data.xp > 0) {
                    b.leaderboardButtonIndicator.visibility = View.VISIBLE
                    b.leaderboardButtonIndicator.setBackgroundResource(
                        when (data.zone) {
                            LeaderboardZone.PROMOTION -> R.drawable.ic_green_dot_8
                            LeaderboardZone.MIDDLE -> R.drawable.ic_grey_dot_8
                            LeaderboardZone.DEMOTION -> R.drawable.ic_red_dot_8
                        }
                    )
                    b.leaderboardButtonTitle.text = activity.getString(
                        R.string.screen_leaderboard_position,
                        data.position
                    )
                } else {
                    b.leaderboardButtonIndicator.visibility = View.GONE
                    b.leaderboardButtonTitle.setText(R.string.screen_leaderboard_league)
                }
            }
            if (xpDelta != null) {
                b.leaderboardButtonXpLabel.text = activity.getString(R.string.screen_leaderboard_plus_xp, xpDelta)
                b.leaderboardButtonXpLabel.translationY = 0f
                val titleHeight = b.leaderboardButtonTitle.height
                b.leaderboardButtonTitle.animate()
                    .translationY(-titleHeight.toFloat())
                    .setStartDelay(500L)
                    .setDuration(500L)
                    .withEndAction {
                        updateLeaderboardTitle()
                        b.leaderboardButtonTitle.post { b.leaderboardButtonTitle.requestLayout() }
                    }
                    .withLayer()
                    .start()
                b.leaderboardButtonXpLabel.animate()
                    .translationY(-titleHeight.toFloat())
                    .setStartDelay(500L)
                    .setDuration(500L)
                    .withEndAction {
                        b.leaderboardButtonXpLabel.animate()
                            .scaleX(1.2f)
                            .scaleY(1.2f)
                            .setDuration(300L)
                            .withEndAction {
                                b.leaderboardButtonXpLabel.animate()
                                    .scaleX(1f)
                                    .scaleY(1f)
                                    .setDuration(300L)
                                    .withEndAction {
                                        b.leaderboardButtonTitle.animate()
                                            .translationY(0f)
                                            .setStartDelay(1000L)
                                            .setDuration(500L)
                                            .withLayer()
                                            .start()
                                        b.leaderboardButtonXpLabel.animate()
                                            .translationY(0f)
                                            .setStartDelay(1000L)
                                            .setDuration(500L)
                                            .withLayer()
                                            .start()
                                    }
                                    .withLayer()
                                    .start()
                            }
                            .withLayer()
                            .start()
                    }
                    .withLayer()
                    .start()
            } else {
                updateLeaderboardTitle()
                b.leaderboardButtonTitle.post { b.leaderboardButtonTitle.requestLayout() }
            }
            DownloadImageTask(b.leaderboardButtonIcon).execute(data.leagueImage, false) { }
            activity.getDrawableFromUrl(data.leagueBackground) { drawable ->
                drawable?.let { b.leaderboardButtonBorder.setBorderDrawable(it) }
            }
        } else {
            b.leaderboardButton.setOnClickListener {
                b.leaderboardButton.performHapticFeedback()
                interactor.requestCompetitionStart(LeaderboardSource.JOURNEY_HEADER)
            }
            b.leaderboardButtonIndicator.visibility = View.GONE
            b.leaderboardButtonTitle.setText(R.string.screen_leaderboard_start_competition)
            b.leaderboardButtonIcon.setImageResource(R.drawable.leaderboard_cup_40)
            AppCompatResources.getDrawable(activity, R.drawable.gradient_border_yellow_blue_pink)
                ?.let { b.leaderboardButtonBorder.setBorderDrawable(it) }
            b.leaderboardButtonTitle.post { b.leaderboardButtonTitle.requestLayout() }
        }
    }

    override fun displayLeaderboard() {
        router.openLeaderboard()
    }

    override fun displayCompetitionStart() {
        router.openCompetitionStart()
    }

    override fun displayLeaderboardResult(data: LeaderboardResultData) {
        router.openLeaderboardResult(data)
    }

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen()
    }

    override fun displayJourneyItems(items: List<JourneyItem>) {
        journeyItemsAdapter.submitList(items)
    }

    override fun displayNextSections(items: List<JourneyNextSectionItem>) {
        journeyNextSectionAdapter.submitList(items)
    }

    override fun displayPronunciation(packId: Int, unitId: Int?) {
        router.openPronunciation(practiceResultLauncher, packId, unitId)
    }

    override fun displayEpisode(
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    ) {
        router.openEpisode(
            practiceResultLauncher,
            episodeId,
            unitId,
            nonPauseMode,
            useReadAndSpeakMode,
            improveEpisodesPronunciation
        )
    }

    override fun displayEpisodeTips(episodeId: Int, unitId: Int?) {
        router.openEpisodeTips(practiceResultLauncher, episodeId, unitId)
    }

    override fun displayWatchVideo(videoId: Int, unitId: Int?) {
        router.openWatchVideo(practiceResultLauncher, videoId, unitId)
    }

    override fun displayChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean) {
        router.openChatPractice(practiceResultLauncher, chatId, chatDifficulty, isFreeSpeaking)
    }

    override fun displayWordsToLearn(journeyItemId: Int) {
        router.openWordsToLearn(wordsToLearnResultLauncher, journeyItemId)
    }

    override fun displayWordsPractice(journeyItemId: Int, journeyWordsType: String) {
        router.openWordsPractice(practiceResultLauncher, journeyItemId, journeyWordsType)
    }

    override fun displayLoaderState(visible: Boolean) {
        binding?.loader?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun preloadPreviewImages(imageUrls: List<String>) {
        val context = context ?: return
        imageUrls.forEach { url ->
            DownloadImageTask.preload(context, url)
        }
    }

    override fun hideParentLoader() {
        router.hideParentLoader()
    }

    override fun displayFiveStarRateModal(
        journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode,
        journeyItemType: JourneyItemType?
    ) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFiveStarRateModal(journeyItemTypeSettingsMode, journeyItemType)
        }
    }

    override fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal(dialogKind, episodeId, courseId)
        }
    }

    override fun displayNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openNewJourneyItemTextFeedback(feedbackData)
        }
    }

    override fun displayJourneyFlowNotification(type: JourneyItemType) {
        mainHandler.postDelayed({
            val activity = activity ?: return@postDelayed
            val stringRes = when (type) {
                JourneyItemType.EPISODES -> R.string.screen_today_start_first_episode
                JourneyItemType.TIPS -> R.string.screen_today_check_out_helpful_tips
                JourneyItemType.PHRASES -> R.string.screen_today_improve_your_accent
                JourneyItemType.WATCH_VIDEO -> R.string.screen_today_learn_from_natives
                else -> 0
            }
            if (stringRes == 0 || !activity.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) return@postDelayed
            InnerNotificationBanner.Builder(activity)
                .type(InnerNotificationBanner.NotificationType.POINTER)
                .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
                .title(getString(stringRes))
                .show()
        }, 300L)
    }

    override fun displayStreakButton(currentStreak: Int, streakActivated: Boolean) {
        binding?.apply {
            streakButtonText.text = currentStreak.toString()
            streakButtonIcon.setImageResource(
                if (streakActivated) R.drawable.ic_flame_40 else R.drawable.ic_flame_gray_40
            )
        }
    }

    override fun displayHeader(isNewFlow: Boolean) {
        binding?.apply {
            if (isNewFlow) {
                sectionNumberTextOld.visibility = View.GONE
                sectionNameTextOld.visibility = View.GONE
                sectionNameTextNew.visibility = View.VISIBLE
                sectionsButton.visibility = View.VISIBLE
            } else {
                sectionNumberTextOld.visibility = View.VISIBLE
                sectionNameTextOld.visibility = View.VISIBLE
                sectionNameTextNew.visibility = View.GONE
                sectionsButton.visibility = View.GONE
            }
        }
    }

    override fun displaySectionDataOld(sectionNumber: Int, sectionName: String, withHapticFeedback: Boolean) {
        val b = binding ?: return
        b.sectionNumberTextOld.text = "Section $sectionNumber"
        b.sectionNameTextOld.animate()
            .alpha(0f)
            .setDuration(200L)
            .withLayer()
            .withEndAction {
                b.sectionNameTextOld.text = sectionName
                context?.let {
                    b.sectionNameTextOld.setTextColor(
                        it.getColor(JourneySectionResourcesHelper.getColorResource(sectionNumber))
                    )
                }
                b.sectionNameTextOld.animate().alpha(1f).setDuration(200L).withLayer().start()
            }
            .start()
        b.sectionGlowViewBack.setImageResource(
            JourneySectionResourcesHelper.getSectionGlowResource(sectionNumber)
        )
        b.sectionGlowViewBack.animate()
            .alpha(1f)
            .setDuration(300L)
            .withLayer()
            .withEndAction {
                b.sectionGlowViewFront.setImageResource(
                    JourneySectionResourcesHelper.getSectionGlowResource(sectionNumber)
                )
                b.sectionGlowViewBack.alpha = 0f
            }
            .start()
        b.sectionGlowViewFront.animate()
            .alpha(0f)
            .setDuration(300L)
            .withLayer()
            .withEndAction {
                b.sectionGlowViewFront.alpha = 1f
            }
            .start()
        if (withHapticFeedback) {
            b.sectionNumberTextOld.performHapticFeedback()
        }
    }

    override fun displaySmoothScrollToPosition(index: Int, isUnitItem: Boolean) {
        try {
            val b = binding ?: return
            val layoutManager = b.journeyItemsRecyclerView.layoutManager as? LinearLayoutManager ?: return
            val context = context ?: return
            val scroller = object : LinearSmoothScroller(context) {
                override fun getVerticalSnapPreference(): Int = SNAP_TO_START

                override fun calculateDyToMakeVisible(view: View, snapPreference: Int): Int {
                    val offset = scrollTopOffset(isUnitItem)
                    return super.calculateDyToMakeVisible(view, snapPreference) + offset
                }
            }
            scroller.targetPosition = index
            layoutManager.startSmoothScroll(scroller)
        } catch (_: Exception) {
        }
    }

    override fun displayInstantScrollToPosition(index: Int, isUnitItem: Boolean) {
        try {
            val b = binding ?: return
            val layoutManager = b.journeyItemsRecyclerView.layoutManager as? LinearLayoutManager ?: return
            layoutManager.scrollToPositionWithOffset(index, scrollTopOffset(isUnitItem))
        } catch (_: Exception) {
        }
    }

    override fun displayUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    ) {
        router.openUnitCompleted(
            unitNumber,
            showSectionCompleted,
            sectionNumber,
            sectionName,
            sectionImage,
            sectionLessons
        )
    }

    override fun displayAchievement(achievement: AchievementItem) {
        router.openAchievement(achievement)
    }

    override fun displayFutureJourneyContentHint() {
        router.openFutureJourneyContentHint()
    }

    override fun displayLockedJourneyContentHint() {
        router.openLockedJourneyContentHint()
    }

    override fun displayPaywall(source: Source) {
        router.openPaywall(source)
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        binding?.paywallBadge?.apply {
            visibility = View.VISIBLE
            setData(currentPaywallType, trialAvailable, expirationMillis, discount)
        }
    }

    override fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean) {
        binding?.paywallBadge?.updateTimer(hours, minutes, seconds, warning)
    }

    override fun hidePaywallBadge() {
        binding?.paywallBadge?.apply {
            visibility = View.GONE
            setData(PaywallType.NONE)
        }
    }

    override fun showGiftBadge(image: String, text: String) {
        binding?.giftBadge?.apply {
            visibility = View.VISIBLE
            setData(image, text)
        }
    }

    override fun hideGiftBadge() {
        binding?.giftBadge?.visibility = View.GONE
    }

    private fun scrollTopOffset(isUnitItem: Boolean): Int {
        val b = binding ?: return 0
        val badgeVisible = b.paywallBadge.visibility == View.VISIBLE || b.giftBadge.visibility == View.VISIBLE
        return when {
            badgeVisible && isUnitItem -> unitScrollTopOffsetWithBadge
            badgeVisible -> itemScrollTopOffsetWithBadge
            isUnitItem -> unitScrollTopOffsetNormal
            else -> itemScrollTopOffsetNormal
        }
    }
}
