package com.lolaspeak.lolaspeak.modules.custompractice.activity

import android.animation.ValueAnimator
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.inputmethod.EditorInfo
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityCustomPracticeBinding
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.showKeyboard
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.CustomPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

class CustomPracticeActivity : LocalizedActivity(), CustomPracticeActivityInput {

    private lateinit var interactor: CustomPracticeInteractorInput
    private lateinit var router: CustomPracticeRouterInput
    private lateinit var binding: ActivityCustomPracticeBinding
    private lateinit var searchHistoryItemAdapter: SearchHistoryItemAdapter
    private lateinit var promptsTopAdapter: SearchPromptItemAdapter
    private lateinit var promptsBottomAdapter: SearchPromptItemAdapter

    private val practiceResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.requestCurrentPageUpdate()
        }

    private val grammarExerciseResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val nextPractice = result.data!!.getParcelableExtra<GrammarNextPractice>(
                    GrammarFragment.NEXT_PRACTICE_EXTRA
                )
                if (nextPractice != null) {
                    interactor.requestGrammarNextPractice(nextPractice)
                    return@registerForActivityResult
                }
            }
            interactor.requestCurrentPageUpdate()
        }

    private val wordsToLearnResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != RESULT_OK || result.data == null) return@registerForActivityResult
            val words = result.data!!.getIntArrayExtra(WordsToLearnActivity.WORDS_TO_LEARN_EXTRA)
            if (words != null && words.isNotEmpty()) {
                interactor.requestSelectedWordsPractice(words.toList())
            }
        }

    private val paywallResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.updateAfterPaywall()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomPracticeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        CustomPracticeConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: CustomPracticeInteractorInput, router: CustomPracticeRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val historyBottomPadding = UIHelper.dip2px(this, 6f)
        val promptsBottomPadding = UIHelper.dip2px(this, 24f)
        val rootBottomPadding = UIHelper.dip2px(this, 48f)

        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.topButtonsContainer.setPadding(
                binding.topButtonsContainer.paddingLeft,
                systemInsets.top,
                binding.topButtonsContainer.paddingRight,
                binding.topButtonsContainer.paddingBottom
            )
            if (imeVisible) {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    imeBottom
                )
                binding.searchHistoryRecyclerView.setPadding(
                    binding.searchHistoryRecyclerView.paddingLeft,
                    binding.searchHistoryRecyclerView.paddingTop,
                    binding.searchHistoryRecyclerView.paddingRight,
                    historyBottomPadding
                )
                binding.promptsRecyclerViewBottom.setPadding(
                    binding.promptsRecyclerViewBottom.paddingLeft,
                    binding.promptsRecyclerViewBottom.paddingTop,
                    binding.promptsRecyclerViewBottom.paddingRight,
                    promptsBottomPadding
                )
                interactor.onKeyboardShown()
            } else {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    0
                )
                binding.searchHistoryRecyclerView.setPadding(
                    binding.searchHistoryRecyclerView.paddingLeft,
                    binding.searchHistoryRecyclerView.paddingTop,
                    binding.searchHistoryRecyclerView.paddingRight,
                    systemInsets.bottom + historyBottomPadding
                )
                binding.promptsRecyclerViewBottom.setPadding(
                    binding.promptsRecyclerViewBottom.paddingLeft,
                    binding.promptsRecyclerViewBottom.paddingTop,
                    binding.promptsRecyclerViewBottom.paddingRight,
                    systemInsets.bottom + rootBottomPadding
                )
            }
            insets
        }

        binding.closeButton.setOnClickListener { interactor.close() }
        binding.historyButton.background = BackgroundFactory.greenButton(this, 16f, 1f)
        binding.historyButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.onHistoryButtonClicked()
        }
        binding.startGeneratedAiContentButton.background =
            BackgroundFactory.primaryButton(this)
        binding.generatedAiContentClickableArea.setOnClickListener {
            interactor.requestLastGeneratedAiContent()
        }
        binding.startGeneratedAiContentButton.setOnClickListener {
            interactor.requestLastGeneratedAiContent()
        }

        binding.searchTextInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
            override fun afterTextChanged(s: Editable?) {
                interactor.searchTextChanged(s?.toString().orEmpty())
            }
        })
        binding.searchTextInput.setOnEditorActionListener { textView, actionId, _ ->
            if (actionId != EditorInfo.IME_ACTION_SEARCH) return@setOnEditorActionListener false
            textView.performHapticFeedback()
            interactor.requestSearchQuerySubmit(binding.searchTextInput.text.toString())
            true
        }
        binding.sendRequestButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestSearchQuerySubmit(binding.searchTextInput.text.toString())
        }
        binding.clearTextButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestClearText()
        }
        binding.searchTypeTabLayout.setOnTabSelectedListener { index, _ ->
            binding.searchTypeTabLayout.performHapticFeedback()
            interactor.selectedTabChanged(index)
        }

        binding.searchHistoryRecyclerView.layoutManager = LinearLayoutManager(this)
        searchHistoryItemAdapter = SearchHistoryItemAdapter { item ->
            binding.searchHistoryRecyclerView.performHapticFeedback()
            interactor.requestSearchHistoryItem(item)
        }
        binding.searchHistoryRecyclerView.adapter = searchHistoryItemAdapter
        binding.searchHistoryRecyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy > 0) {
                    interactor.onHistoryScrolledUp()
                }
                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                interactor.checkNewPageNeeded(layoutManager.findLastVisibleItemPosition())
            }
        })

        promptsTopAdapter = SearchPromptItemAdapter { item ->
            binding.promptsRecyclerViewTop.performHapticFeedback()
            interactor.onPromptItemClicked(item)
        }
        binding.promptsRecyclerViewTop.layoutManager =
            LinearLayoutManager(this, RecyclerView.HORIZONTAL, false)
        binding.promptsRecyclerViewTop.addItemDecoration(
            RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(this, 12f), false)
        )
        binding.promptsRecyclerViewTop.adapter = promptsTopAdapter

        promptsBottomAdapter = SearchPromptItemAdapter { item ->
            binding.promptsRecyclerViewBottom.performHapticFeedback()
            interactor.onPromptItemClicked(item)
        }
        binding.promptsRecyclerViewBottom.layoutManager =
            LinearLayoutManager(this, RecyclerView.HORIZONTAL, false)
        binding.promptsRecyclerViewBottom.addItemDecoration(
            RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(this, 12f), false)
        )
        binding.promptsRecyclerViewBottom.adapter = promptsBottomAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayHistoryItems(historyItems: List<SearchHistoryItem>) {
        searchHistoryItemAdapter.submitList(historyItems)
    }

    override fun displayPaywall() {
        router.openPaywall(paywallResultLauncher)
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer(paywallResultLauncher)
    }

    override fun displayChatPractice(chatId: Int, chatDifficulty: String) {
        router.openChatPractice(practiceResultLauncher, chatId, chatDifficulty)
    }

    override fun displayGrammarExercise(aiContentId: Int) {
        router.openGrammarExercise(grammarExerciseResultLauncher, aiContentId)
    }

    override fun displayGrammarSpeaking(aiContentId: Int) {
        router.openGrammarSpeaking(practiceResultLauncher, aiContentId)
    }

    override fun displayPhrasePack(packId: Int) {
        router.openPhrasePack(practiceResultLauncher, packId)
    }

    override fun displayWordsPractice(selectedWords: List<Int>) {
        router.openWordsPractice(practiceResultLauncher, selectedWords)
    }

    override fun displayWordsToLearn(aiContentId: Int) {
        router.openWordsToLearn(wordsToLearnResultLauncher, aiContentId)
    }

    override fun displaySkeletonVisibility(show: Boolean) {
        binding.skeletonView.root.isVisible = show
    }

    override fun displayGeneratedAiContentData(data: AiContentDisplayData, available: Boolean) {
        val logoSize = UIHelper.dip2px(this, 132f)
        val chatLogoSize = UIHelper.dip2px(this, 200f)
        if (data.type == AiContentType.AI_CHAT) {
            binding.generatedAiContentLogo.layoutParams =
                binding.generatedAiContentLogo.layoutParams.apply {
                    height = chatLogoSize
                    width = chatLogoSize
                }
            DownloadImageTask(binding.generatedAiContentLogo).execute(data.image)
        } else {
            binding.generatedAiContentLogo.layoutParams =
                binding.generatedAiContentLogo.layoutParams.apply {
                    height = logoSize
                    width = logoSize
                }
            binding.generatedAiContentLogo.setImageResource(data.type.coverImage)
        }
        binding.generatedAiContentTypeIcon.setImageResource(data.type.inactiveIcon)
        binding.generatedAiContentTypeText.setText(data.type.titleRes)
        binding.generatedAiContentTitle.text = data.title
        binding.generatedAiContentProgress.setDashCount(data.total)
        if (data.started) {
            binding.generatedAiContentProgress.isVisible = true
            binding.generatedAiContentGoalsStar.isVisible = true
            binding.generatedAiContentProgress.setProgress(data.completed)
            binding.generatedAiContentGoalsStar.setImageResource(
                if (data.completed > 0) R.drawable.ic_star_24_yellow else R.drawable.ic_star_24_label03_70
            )
        } else {
            binding.generatedAiContentProgress.isVisible = false
            binding.generatedAiContentGoalsStar.isVisible = false
        }
        if (available) {
            binding.startGeneratedAiContentButtonLockIcon.isVisible = false
            binding.startGeneratedAiContentButtonText.setText(
                if (data.started) R.string.common_continue else R.string.personalizing_button_start
            )
        } else {
            binding.startGeneratedAiContentButtonLockIcon.isVisible = true
            binding.startGeneratedAiContentButtonText.setText(R.string.screen_journey_unlock)
        }
    }

    override fun displayGeneratedAiContentVisibility(show: Boolean, animate: Boolean) {
        val targetHeight = if (show) UIHelper.dip2px(this, 246f) else 0
        if (binding.generatedAiContentContainer.height == targetHeight) return
        if (animate) {
            ValueAnimator.ofInt(binding.generatedAiContentContainer.height, targetHeight).apply {
                addUpdateListener { animator ->
                    binding.generatedAiContentContainer.layoutParams =
                        binding.generatedAiContentContainer.layoutParams.apply {
                            height = animator.animatedValue as Int
                        }
                }
                duration = 250L
                start()
            }
        } else {
            binding.generatedAiContentContainer.layoutParams =
                binding.generatedAiContentContainer.layoutParams.apply {
                    height = targetHeight
                }
        }
    }

    override fun displaySendButtonVisibility(show: Boolean) {
        if (show) {
            binding.sendRequestButton.visible(animate = false)
        } else {
            binding.sendRequestButton.gone(animate = false)
        }
    }

    override fun displaySearchTypeIcon(type: AiTabLayoutItemType) {
        binding.searchTypeIcon.setImageResource(type.aiContentType.activeIcon)
    }

    override fun displaySearchTypeTab(type: AiTabLayoutItemType) {
        binding.searchTypeTabLayout.selectTab(type.tabPosition, false, false)
    }

    override fun displayTopPromptItems(items: List<SearchPromptItem>) {
        promptsTopAdapter.submitList(items) {
            binding.promptsRecyclerViewTop.post {
                binding.promptsRecyclerViewTop.scrollToPosition(0)
            }
        }
    }

    override fun displayBottomPromptItems(items: List<SearchPromptItem>) {
        promptsBottomAdapter.submitList(items) {
            binding.promptsRecyclerViewBottom.post {
                binding.promptsRecyclerViewBottom.scrollToPosition(0)
            }
        }
    }

    override fun displaySearchText(text: String) {
        binding.searchTextInput.setText(text)
        binding.searchTextInput.setSelection(text.length)
    }

    override fun displayNotFoundVisibility(show: Boolean) {
        binding.notFoundTextView.isVisible = show
    }

    override fun displaySearchNotFoundText(searchTerm: String) {
        binding.notFoundTextView.text =
            getString(R.string.screen_speak_search_no_results, searchTerm)
        displayNotFoundVisibility(true)
    }

    override fun displayShowKeyboard() {
        binding.searchTextInput.showKeyboard()
    }

    override fun displayHideKeyboard() {
        binding.searchTextInput.hideKeyboard()
    }

    override fun displayHistoryButtonVisibility(show: Boolean) {
        if (show) {
            binding.historyButton.visible(animate = false)
        } else {
            binding.historyButton.gone(animate = false)
        }
    }

    override fun displayHistoryItemsVisibility(show: Boolean) {
        binding.searchHistoryRecyclerView.isVisible = show
    }

    override fun displayTopPromptsVisibility(show: Boolean) {
        binding.promptsRecyclerViewTop.isVisible = show
    }

    override fun displayBottomPromptsVisibility(show: Boolean) {
        if (show) {
            binding.promptsRecyclerViewBottom.visible(animate = false)
        } else {
            binding.promptsRecyclerViewBottom.gone(animate = false)
        }
    }

    override fun displaySearchTypeVisibility(show: Boolean) {
        binding.searchTypeContainer.isVisible = show
    }

    override fun displaySearchErrorState(show: Boolean) {
        if (show) {
            binding.searchBorder.setBorderDrawable(
                AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_red)
            )
            binding.searchGlow.setImageResource(R.drawable.speak_search_glow_red)
        } else {
            binding.searchBorder.setBorderDrawable(
                AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_green)
            )
            binding.searchGlow.setImageResource(R.drawable.speak_search_glow_green)
        }
    }

    override fun displayClearButtonVisibility(show: Boolean) {
        if (show) {
            binding.clearTextButton.visible(animate = false)
        } else {
            binding.clearTextButton.gone(animate = false)
        }
    }

    companion object {
        const val SEARCH_TEXT_EXTRA = "SEARCH_TEXT_EXTRA"
        const val SELECTED_TAB_EXTRA = "SELECTED_TAB_EXTRA"
    }
}
