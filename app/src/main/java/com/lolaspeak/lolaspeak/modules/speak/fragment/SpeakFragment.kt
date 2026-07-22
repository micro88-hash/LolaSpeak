package com.lolaspeak.lolaspeak.modules.speak.fragment

import android.animation.ValueAnimator
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.FragmentSpeakBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.isRtlText
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.speak.SpeakConfigurator
import com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.skydoves.balloon.BalloonAlign

class SpeakFragment : Fragment(), SpeakFragmentInput, BadgesAwareComponent {

    private lateinit var interactor: SpeakInteractorInput
    private lateinit var router: SpeakRouterInput
    private lateinit var headerPromptsItemAdapter: SearchPromptItemAdapter
    private var binding: FragmentSpeakBinding? = null

    private val studyBuddyLanguagesLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                interactor.onStudyBuddyLanguageSelected()
            }
        }

    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val words = result.data!!.getIntArrayExtra(WordsToLearnActivity.WORDS_TO_LEARN_EXTRA)
            if (words != null) {
                if (words.isEmpty()) return@registerForActivityResult
                interactor.requestSelectedWordsPractice(words.toList())
            }
        }

    private val grammarExerciseResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != Activity.RESULT_OK || result.data == null) return@registerForActivityResult
            val nextPractice = result.data!!.getParcelableExtra(GrammarFragment.NEXT_PRACTICE_EXTRA) as? GrammarNextPractice
            if (nextPractice != null) {
                interactor.requestGrammarNextPractice(nextPractice)
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSpeakBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        SpeakConfigurator.configure(this)
        configureView()
        interactor.requestPreviewImages()
    }

    fun configure(interactor: SpeakInteractorInput, router: SpeakRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        val fragmentBinding = binding ?: return
        ViewCompat.setOnApplyWindowInsetsListener(fragmentBinding.root) { _, insets ->
            insets.isVisible(WindowInsetsCompat.Type.ime())
            insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val headerParams = fragmentBinding.headerContainer.layoutParams as ViewGroup.MarginLayoutParams
            headerParams.topMargin = systemBars.top
            fragmentBinding.headerContainer.layoutParams = headerParams
            val studyBuddyBottom = UIHelper.dip2px(context, 92f)
            val studyBuddyParams = fragmentBinding.studyBuddyButton.root.layoutParams as ViewGroup.MarginLayoutParams
            studyBuddyParams.bottomMargin = systemBars.bottom + studyBuddyBottom
            fragmentBinding.studyBuddyButton.root.layoutParams = studyBuddyParams
            insets
        }
        fragmentBinding.paywallBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestPaywallFromBadge()
        }
        fragmentBinding.giftBadge.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGiftPurchaseScreen()
        }
        fragmentBinding.profileButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestProfile()
        }
        fragmentBinding.freeSpeakingSection.setOnAllClickListener {
            interactor.requestFreeSpeakingList()
        }
        fragmentBinding.freeSpeakingSection.setOnItemClickListener {
            interactor.requestFreeSpeaking(it)
        }
        fragmentBinding.readingChatsSection.setOnAllClickListener {
            interactor.requestReadingChats()
        }
        fragmentBinding.readingChatsSection.setOnItemClickListener {
            interactor.requestReadingChat(it)
        }
        fragmentBinding.experiencesSection.setOnAllClickListener {
            interactor.requestCourseList()
        }
        fragmentBinding.experiencesSection.setOnItemClickListener {
            interactor.requestCourse(it)
        }
        fragmentBinding.pronunciationSection.setOnAllClickListener {
            interactor.requestPhrasePackList()
        }
        fragmentBinding.pronunciationSection.setOnItemClickListener {
            interactor.requestPhrasePack(it)
        }
        fragmentBinding.headerSearchContainer.startGeneratedAiContentButton.background =
            BackgroundFactory.primaryButton(context)
        fragmentBinding.headerSearchContainer.generatedAiContentClickableArea.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestLastGeneratedAiContent()
        }
        headerPromptsItemAdapter = SearchPromptItemAdapter { item ->
            fragmentBinding.headerSearchContainer.promptsRecyclerView.performHapticFeedback()
            interactor.onPromptItemClickedFromHeader(item)
        }
        fragmentBinding.headerSearchContainer.promptsRecyclerView.apply {
            itemAnimator = DefaultItemAnimator().apply {
                addDuration = 250L
                removeDuration = 250L
            }
            layoutManager = LinearLayoutManager(context, RecyclerView.HORIZONTAL, false)
            addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12f), false))
            adapter = headerPromptsItemAdapter
        }
        fragmentBinding.headerSearchContainer.searchTypeIcon.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchHistory()
        }
        fragmentBinding.headerSearchContainer.searchTextView.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchHistory()
        }
        fragmentBinding.headerSearchContainer.clearTextButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchHistory()
        }
        fragmentBinding.studyBuddyButton.root.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestStudyBuddy()
        }
    }

    override fun preloadPreviewImages(urls: List<String>) {
        for (url in urls) {
            if (context != null) {
                DownloadImageTask.preload(requireContext(), url)
            }
        }
    }

    override fun displayLoaderState(visible: Boolean) {
        binding?.loader?.visibility = if (visible) View.VISIBLE else View.GONE
        binding?.loaderProgress?.isIndeterminate = visible
    }

    override fun displayCourse(id: Int) {
        router.openCourse(id)
    }

    override fun displayAchievement(achievement: AchievementItem) {
        router.openAchievement(achievement)
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }

    override fun displayProfile() {
        router.openProfile()
    }

    override fun displayCourseList() {
        router.openCourseList()
    }

    override fun displayPhrasePackList() {
        router.openPhrasePackList()
    }

    override fun displayFreeSpeakingList() {
        router.openFreeSpeakingList()
    }

    override fun displayReadingChats() {
        router.openReadingChats()
    }

    override fun displaySectionsOrder(sectionPositions: List<SpeakPracticeType>) {
        val fragmentBinding = binding ?: return
        for (type in sectionPositions) {
            when (type) {
                SpeakPracticeType.FREE_SPEAKING ->
                    fragmentBinding.sectionsContainer.removeView(fragmentBinding.freeSpeakingSection)
                SpeakPracticeType.READING_CHATS ->
                    fragmentBinding.sectionsContainer.removeView(fragmentBinding.readingChatsSection)
                SpeakPracticeType.EXPERIENCES ->
                    fragmentBinding.sectionsContainer.removeView(fragmentBinding.experiencesSection)
                SpeakPracticeType.PRONUNCIATION ->
                    fragmentBinding.sectionsContainer.removeView(fragmentBinding.pronunciationSection)
            }
        }
        for (type in sectionPositions) {
            when (type) {
                SpeakPracticeType.FREE_SPEAKING ->
                    fragmentBinding.sectionsContainer.addView(fragmentBinding.freeSpeakingSection)
                SpeakPracticeType.READING_CHATS ->
                    fragmentBinding.sectionsContainer.addView(fragmentBinding.readingChatsSection)
                SpeakPracticeType.EXPERIENCES ->
                    fragmentBinding.sectionsContainer.addView(fragmentBinding.experiencesSection)
                SpeakPracticeType.PRONUNCIATION ->
                    fragmentBinding.sectionsContainer.addView(fragmentBinding.pronunciationSection)
            }
        }
    }

    override fun displayFreeSpeakingItems(items: List<SpeakListItem>) {
        binding?.freeSpeakingSection?.setItems(items)
    }

    override fun displayReadingChatItems(items: List<SpeakListItem>) {
        binding?.readingChatsSection?.setItems(items)
    }

    override fun displayCourseItems(items: List<SpeakListItem>) {
        binding?.experiencesSection?.setItems(items)
    }

    override fun displayPronunciationItems(items: List<SpeakListItem>) {
        binding?.pronunciationSection?.setItems(items)
    }

    override fun displayChatPractice(
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean,
        isUserGenerated: Boolean
    ) {
        router.openChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated)
    }

    override fun displayLeaderboardResult(data: LeaderboardResultData) {
        router.openLeaderboardResult(data)
    }

    override fun displayGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean) {
        val context = context ?: return
        val logoHeight = UIHelper.dip2px(context, 132f)
        val chatLogoSize = UIHelper.dip2px(context, 200f)
        val fragmentBinding = binding ?: return
        if (aiContent.type == AiContentType.AI_CHAT) {
            val logo = fragmentBinding.headerSearchContainer.generatedAiContentLogo
            val layoutParams = logo.layoutParams
                ?: throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
            layoutParams.height = chatLogoSize
            layoutParams.width = chatLogoSize
            logo.layoutParams = layoutParams
            DownloadImageTask(fragmentBinding.headerSearchContainer.generatedAiContentLogo)
                .execute(aiContent.image, null)
        } else {
            val logo = fragmentBinding.headerSearchContainer.generatedAiContentLogo
            val layoutParams = logo.layoutParams
                ?: throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
            layoutParams.height = logoHeight
            layoutParams.width = logoHeight
            logo.layoutParams = layoutParams
            fragmentBinding.headerSearchContainer.generatedAiContentLogo
                .setImageResource(aiContent.type.coverImage)
        }
        fragmentBinding.headerSearchContainer.generatedAiContentTypeIcon
            .setImageResource(aiContent.type.inactiveIcon)
        fragmentBinding.headerSearchContainer.generatedAiContentTypeText
            .setText(aiContent.type.titleRes)
        fragmentBinding.headerSearchContainer.generatedAiContentTitle.text = aiContent.title
        fragmentBinding.headerSearchContainer.generatedAiContentProgress.setDashCount(aiContent.total)
        if (aiContent.started) {
            fragmentBinding.headerSearchContainer.generatedAiContentProgress.visibility = View.VISIBLE
            fragmentBinding.headerSearchContainer.generatedAiContentGoalsStar.visibility = View.VISIBLE
            fragmentBinding.headerSearchContainer.generatedAiContentProgress.setProgress(aiContent.completed)
            fragmentBinding.headerSearchContainer.generatedAiContentGoalsStar.setImageResource(
                if (aiContent.completed > 0) R.drawable.ic_star_24_yellow else R.drawable.ic_star_24_label03_70
            )
        } else {
            fragmentBinding.headerSearchContainer.generatedAiContentProgress.visibility = View.GONE
            fragmentBinding.headerSearchContainer.generatedAiContentGoalsStar.visibility = View.GONE
        }
        if (available) {
            fragmentBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon.visibility = View.GONE
            if (aiContent.started) {
                fragmentBinding.headerSearchContainer.startGeneratedAiContentButtonText
                    .setText(R.string.common_continue)
            } else {
                fragmentBinding.headerSearchContainer.startGeneratedAiContentButtonText
                    .setText(R.string.personalizing_button_start)
            }
        } else {
            fragmentBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon.visibility = View.VISIBLE
            fragmentBinding.headerSearchContainer.startGeneratedAiContentButtonText
                .setText(R.string.screen_journey_unlock)
        }
    }

    override fun displayHeaderPromptItems(items: List<SearchPromptItem>) {
        headerPromptsItemAdapter.submitList(items) {
            binding?.headerSearchContainer?.promptsRecyclerView?.post {
                binding?.headerSearchContainer?.promptsRecyclerView?.scrollToPosition(0)
            }
        }
    }

    override fun displayGeneratedAiContentVisibility(visible: Boolean, animate: Boolean) {
        val container = binding?.headerSearchContainer?.generatedAiContentContainer ?: return
        val context = context ?: return
        val targetHeight = if (visible) UIHelper.dip2px(context, 246f) else 0
        if (animate) {
            animateContainerHeight(container, targetHeight)
        } else {
            setContainerHeight(container, targetHeight)
        }
    }

    private fun animateContainerHeight(container: View, toHeightPx: Int) {
        ValueAnimator.ofInt(container.height, toHeightPx).apply {
            addUpdateListener { animation ->
                val heightPx = animation.animatedValue as Int
                val layoutParams = container.layoutParams
                    ?: throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
                layoutParams.height = heightPx
                container.layoutParams = layoutParams
            }
            duration = 250L
            start()
        }
    }

    private fun setContainerHeight(container: View, heightPx: Int) {
        val layoutParams = container.layoutParams
            ?: throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        layoutParams.height = heightPx
        container.layoutParams = layoutParams
    }

    override fun displayHeaderPromptsVisibility(visible: Boolean) {
        binding?.headerSearchContainer?.promptsContainer?.visibility =
            if (visible) View.VISIBLE else View.GONE
    }

    override fun displaySkeletonVisibility(visible: Boolean) {
        binding?.headerSearchContainer?.skeletonView?.root?.visibility =
            if (visible) View.VISIBLE else View.GONE
    }

    override fun displayHeaderSearchText(text: String) {
        if (context == null) return
        val fragmentBinding = binding ?: return
        if (text.isEmpty()) {
            fragmentBinding.headerSearchContainer.searchTextView.setText(R.string.screen_speak_search_placeholder)
        } else {
            fragmentBinding.headerSearchContainer.searchTextView.text = text
        }
        fragmentBinding.headerSearchContainer.clearTextButton.visibility =
            if (text.isNotEmpty()) View.VISIBLE else View.GONE
        fragmentBinding.headerSearchContainer.textGradientView.visibility = View.GONE
        val fitsInView = fragmentBinding.headerSearchContainer.searchTextView.paint.measureText(text) <
            fragmentBinding.headerSearchContainer.searchTextView.width.toFloat()
        if (resources.isRtl) {
            if (text.isRtlText) {
                fragmentBinding.headerSearchContainer.textGradientView.visibility =
                    if (text.isNotEmpty()) View.VISIBLE else View.GONE
                fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_CENTER
            } else if (fitsInView) {
                fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_CENTER
            } else {
                fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_VIEW_END
            }
        } else if (text.isRtlText) {
            if (fitsInView) {
                fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_CENTER
            } else {
                fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_VIEW_END
            }
        } else {
            fragmentBinding.headerSearchContainer.textGradientView.visibility =
                if (text.isNotEmpty()) View.VISIBLE else View.GONE
            fragmentBinding.headerSearchContainer.searchTextView.textAlignment = View.TEXT_ALIGNMENT_CENTER
        }
    }

    override fun displayLanguagesForStudyBuddy() {
        router.openLanguagesScreen(studyBuddyLanguagesLauncher)
    }

    override fun displayStudyBuddy() {
        router.openStudyBuddy()
    }

    override fun displayLimitExceededMessage() {
        if (!lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED) || activity == null) return
        InnerNotificationBanner.Builder(requireActivity())
            .type(InnerNotificationBanner.NotificationType.INFORMATION)
            .duration(5000L)
            .title(getString(R.string.screen_speak_search_daily_limit_reached))
            .show()
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun displayPaywall(source: Source) {
        router.openPaywall(source)
    }

    override fun displayPhrasePack(packId: Int, isAiContent: Boolean) {
        router.openPhrasePack(packId, isAiContent)
    }

    override fun displayAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType) {
        binding?.headerSearchContainer?.searchTypeIcon?.setImageResource(
            aiTabLayoutItemType.aiContentType.activeIcon
        )
    }

    override fun displayWordsToLearn(aiContentId: Int) {
        router.openWordsToLearn(wordsToLearnResultLauncher, aiContentId)
    }

    override fun displayWordsPractice(selectedWords: List<Int>) {
        router.openWordsPractice(selectedWords)
    }

    override fun displayGenerateCustomPracticeTooltip() {
        if (context == null) return
        val header = binding?.headerSearchContainer ?: return
        ModalTextTooltip(
            requireContext(),
            this,
            header.searchBorder,
            BalloonAlign.BOTTOM,
            -2,
            ModalTextTooltip.HighlightShape.ROUND_RECT,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.screen_speak_tooltip_generate_custom_practice
        )
            .setClickableViews(
                listOf(header.searchTypeIcon, header.searchTextView, header.clearTextButton)
            )
            .show()
    }

    override fun displayGrammarExercise(aiContentId: Int) {
        router.openGrammarExercise(grammarExerciseResultLauncher, aiContentId)
    }

    override fun displayGrammarSpeaking(aiContentId: Int) {
        router.openGrammarSpeaking(aiContentId)
    }

    override fun displaySearchHistory(searchText: String, selectedTab: Int) {
        router.openSearchHistory(searchText, selectedTab)
    }

    override fun displaySearchHistoryButton(visible: Boolean) = Unit

    override fun displayGiftPurchaseScreen() {
        router.openGiftPurchaseScreen()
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
}
