package com.lolaspeak.lolaspeak.modules.feedback.fragment

import android.app.Dialog
import android.content.DialogInterface
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.modules.feedback.FeedbackConfigurator
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouterInput
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback

class FeedbackFragment : KeyboardAwareBottomSheetDialogFragment(), FeedbackFragmentInput {

    private lateinit var interactor: FeedbackInteractorInput
    private lateinit var router: FeedbackRouterInput
    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private var selectedReaction: FeedbackEmoji? = null
    private var skipOnDismiss = false
    private var dismissListener: DismissListener? = null
    private var reactionNormalBackground: Drawable? = null
    private var reactionSelectedBackground: Drawable? = null

    fun setOnDismissListener(listener: DismissListener) {
        dismissListener = listener
    }

    /**
     * The feedback questionnaire ("What did you like? What would you change?") is removed: it is not shown and
     * nothing is sent. The caller's flow continues as if it had been dismissed. Explicit issue reports stay.
     */
    override fun show(manager: androidx.fragment.app.FragmentManager, tag: String?) {
        val kind = arguments?.getSerializable(DIALOG_KIND_PARAM) as? FeedbackDialogKind
        if (kind != null && kind != FeedbackDialogKind.REPORT) {
            dismissListener?.onFeedbackDialogDismissed()
            return
        }
        super.show(manager, tag)
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.context.setTheme(R.style.BottomSheetDialogTheme)
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        FeedbackConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun configure(interactor: FeedbackInteractorInput, router: FeedbackRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val context = context ?: return
        reactionNormalBackground = BackgroundFactory.secondaryButton(context)
        reactionSelectedBackground = BackgroundFactory.highlightedButton(context)
        binding.reactionMehBackground.background = BackgroundFactory.secondaryButton(context)
        binding.reactionOkayBackground.background = BackgroundFactory.secondaryButton(context)
        binding.reactionSuperBackground.background = BackgroundFactory.secondaryButton(context)
        binding.reactionMeh.setOnClickListener { selectReaction(FeedbackEmoji.MEH) }
        binding.reactionOkay.setOnClickListener { selectReaction(FeedbackEmoji.OKAY) }
        binding.reactionSuper.setOnClickListener { selectReaction(FeedbackEmoji.SUPER) }
        binding.messageInput.background = BackgroundFactory.textInput(context, 16f, 1f)
        binding.messageInput.setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            if (event.action and MotionEvent.ACTION_MASK == MotionEvent.ACTION_UP) {
                v.parent.requestDisallowInterceptTouchEvent(false)
            }
            false
        }
        var savedMessageHint: CharSequence = ""
        ViewCompat.setOnApplyWindowInsetsListener(requireActivity().window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val navBottom = insets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
            if (imeVisible) {
                savedMessageHint = binding.messageInput.hint?.toString() ?: ""
                binding.messageInput.hint = ""
                binding.emailInput.hint = ""
            } else {
                binding.messageInput.hint = savedMessageHint
                binding.messageInput.clearFocus()
                binding.emailInput.setHint(R.string.screen_setting_auth_error_empty_email)
                binding.emailInput.clearFocus()
            }
            val imeOverlayBottom = binding.root.height - binding.skipTextView.top
            handleKeyboardHeightChange(binding.root, imeOverlayBottom, imeBottom, navBottom)
            WindowInsetsCompat.CONSUMED
        }
        binding.root.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN &&
                (binding.messageInput.isFocused || binding.emailInput.isFocused)
            ) {
                textInputsClearFocus()
            }
            false
        }
        binding.emailInput.background = BackgroundFactory.textInput(context, 16f, 1f)
        binding.emailInput.setOnTouchListener { v, event ->
            v.parent.requestDisallowInterceptTouchEvent(true)
            if (event.action and MotionEvent.ACTION_MASK == MotionEvent.ACTION_UP) {
                v.parent.requestDisallowInterceptTouchEvent(false)
            }
            false
        }
        binding.skipTextView.setOnClickListener {
            textInputsClearFocus()
            interactor.skipFeedback(selectedReaction, binding.messageInput.text.toString())
        }
        binding.sendButton.background = BackgroundFactory.primaryButton(context, 16f, 1f)
    }

    private fun selectReaction(reaction: FeedbackEmoji) {
        selectedReaction = reaction
        val context = context ?: return
        val selectedBackground = when (reaction) {
            FeedbackEmoji.MEH -> binding.reactionMehBackground
            FeedbackEmoji.OKAY -> binding.reactionOkayBackground
            FeedbackEmoji.SUPER -> binding.reactionSuperBackground
        }
        listOf(
            binding.reactionMehBackground,
            binding.reactionOkayBackground,
            binding.reactionSuperBackground
        ).forEach { frame ->
            frame.background = if (frame == selectedBackground) {
                BackgroundFactory.highlightedButton(context)
            } else {
                BackgroundFactory.secondaryButton(context)
            }
        }
        val selectedText = when (reaction) {
            FeedbackEmoji.MEH -> binding.reactionMehText
            FeedbackEmoji.OKAY -> binding.reactionOkayText
            FeedbackEmoji.SUPER -> binding.reactionSuperText
        }
        listOf(
            binding.reactionMehText,
            binding.reactionOkayText,
            binding.reactionSuperText
        ).forEach { textView ->
            textView.alpha = if (textView == selectedText) 1f else 0.4f
        }
    }

    private fun textInputsClearFocus() {
        binding.messageInput.hideKeyboard()
        binding.messageInput.clearFocus()
        binding.emailInput.hideKeyboard()
        binding.emailInput.clearFocus()
    }

    override fun close() {
        router.close()
    }

    override fun setSkipOnDismiss(skipOnDismiss: Boolean) {
        this.skipOnDismiss = skipOnDismiss
    }

    private fun displayFeedbackUI(titleRes: Int, placeholderRes: Int) {
        binding.emailUIContainer.visibility = View.GONE
        binding.faceIcon.setImageResource(R.drawable.ic_face_feedback)
        binding.titleTextView.setText(titleRes)
        binding.reactionContainer.visibility = View.VISIBLE
        binding.messageInput.setHint(placeholderRes)
        binding.sendButton.setOnClickListener {
            textInputsClearFocus()
            interactor.sendFeedback(selectedReaction, binding.messageInput.text.toString(), true)
        }
    }

    override fun displayFeedbackEpisodeUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder
        )
    }

    override fun displayFeedbackWordsUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder
        )
    }

    override fun displayFeedbackCourseUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_course_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder
        )
    }

    override fun displayFeedbackChatUI() {
        displayFeedbackUI(
            R.string.feedback_first_chat_completed_title,
            R.string.feedback_first_chat_completed_placeholder
        )
    }

    override fun displayFeedbackStudyBuddyUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder
        )
    }

    override fun displayFeedbackGrammarUI() {
        displayFeedbackUI(
            R.string.screen_episodes_modal_episode_feedback_title,
            R.string.screen_episodes_modal_episode_feedback_placeholder
        )
    }

    private fun displayIssueUI(titleRes: Int, placeholderRes: Int) {
        binding.emailUIContainer.visibility = View.GONE
        binding.faceIcon.setImageResource(R.drawable.ic_face_issue)
        binding.titleTextView.setText(titleRes)
        binding.reactionContainer.visibility = View.GONE
        binding.messageInput.setHint(placeholderRes)
        binding.sendButton.setOnClickListener {
            textInputsClearFocus()
            interactor.sendFeedback(selectedReaction, binding.messageInput.text.toString(), true)
        }
    }

    override fun displayFeedbackNewJourneyUI() {
        displayIssueUI(
            R.string.bottom_modal_did_not_enjoy_it,
            R.string.bottom_modal_new_journey_placeholder
        )
    }

    override fun displayReportIssueUI() {
        displayIssueUI(
            R.string.bottom_modal_see_an_issue,
            R.string.bottom_modal_issue_placeholder
        )
    }

    override fun displayEmailUI() {
        binding.emailUIContainer.visibility = View.VISIBLE
        binding.faceIcon.visibility = View.GONE
        binding.titleTextView.visibility = View.GONE
        binding.reactionContainer.visibility = View.GONE
        binding.messageInput.visibility = View.GONE
        binding.sendButton.setOnClickListener {
            textInputsClearFocus()
            interactor.sendFeedback(selectedReaction, binding.emailInput.text.toString(), true)
        }
    }

    override fun displayInAppReview() {
        try {
            InAppReviewHelper.launchReviewFlow(requireActivity()) {}
        } catch (_: Exception) {
        }
    }

    override fun displayGratitudeBanner() {
        val activity = activity ?: return
        binding.sendButton.performHapticFeedback()
        InnerNotificationBanner.Builder(activity)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
            .title(getString(R.string.banner_issue_gratitude_title))
            .message(getString(R.string.banner_issue_gratitude_subtitle))
            .show()
    }

    override fun displayIncorrectEmailBanner() {
        val activity = activity ?: return
        binding.sendButton.performHapticFeedback()
        InnerNotificationBanner.Builder(activity, view)
            .type(InnerNotificationBanner.NotificationType.ERROR)
            .duration(3_000L)
            .title(getString(R.string.screen_setting_auth_error_incorrect_email))
            .show()
    }

    override fun displayEmailDialog() {
        router.openEmailDialog()
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        if (!skipOnDismiss) {
            interactor.sendFeedback(
                selectedReaction,
                binding.messageInput.text.toString(),
                false
            )
        }
        dismissListener?.onFeedbackDialogDismissed()
    }

    interface DismissListener {
        fun onFeedbackDialogDismissed()
    }

    companion object {
        const val TAG = "FeedbackFragment"
        const val DIALOG_KIND_PARAM = "DIALOG_KIND_PARAM"
        const val EPISODE_ID_PARAM = "EPISODE_ID_PARAM"
        const val COURSE_ID_PARAM = "COURSE_ID_PARAM"
        const val CHAT_ID_PARAM = "CHAT_ID_PARAM"
        const val CONTENT_TYPE_PARAM = "CONTENT_TYPE_PARAM"
        const val CONTENT_ID_PARAM = "CONTENT_ID_PARAM"
        const val ENGLISH_LEVEL_PARAM = "ENGLISH_LEVEL_PARAM"
        const val EXTENDED_TYPE_PARAM = "EXTENDED_TYPE_PARAM"
        const val EXTENDED_CONTENT_PARAM = "EXTENDED_CONTENT_PARAM"
        const val NEW_JOURNEY_ITEM_FEEDBACK_PARAM = "NEW_JOURNEY_ITEM_FEEDBACK_PARAM"
        const val WORD_ID_PARAM = "WORD_ID_PARAM"
        const val PHRASE_ID_PARAM = "PHRASE_ID_PARAM"

        fun newInstance(
            dialogKind: FeedbackDialogKind,
            episodeId: Int? = null,
            courseId: Int? = null,
            chatId: Int? = null,
            contentType: IssueReportSource? = null,
            contentId: Int? = null,
            englishLevel: String? = null,
            extendedType: String? = null,
            extendedContent: String? = null,
            newJourneyItemFeedback: NewJourneyItemFeedback? = null,
            wordId: Int? = null,
            phraseId: Int? = null
        ): FeedbackFragment {
            val fragment = FeedbackFragment()
            val bundle = Bundle()
            bundle.putSerializable(DIALOG_KIND_PARAM, dialogKind)
            if (episodeId != null) {
                bundle.putInt(EPISODE_ID_PARAM, episodeId)
            }
            if (courseId != null) {
                bundle.putInt(COURSE_ID_PARAM, courseId)
            }
            if (chatId != null) {
                bundle.putInt(CHAT_ID_PARAM, chatId)
            }
            bundle.putSerializable(CONTENT_TYPE_PARAM, contentType)
            if (contentId != null) {
                bundle.putInt(CONTENT_ID_PARAM, contentId)
            }
            if (englishLevel != null) {
                bundle.putString(ENGLISH_LEVEL_PARAM, englishLevel)
            }
            if (extendedType != null) {
                bundle.putString(EXTENDED_TYPE_PARAM, extendedType)
            }
            if (extendedContent != null) {
                bundle.putString(EXTENDED_CONTENT_PARAM, extendedContent)
            }
            if (newJourneyItemFeedback != null) {
                bundle.putParcelable(NEW_JOURNEY_ITEM_FEEDBACK_PARAM, newJourneyItemFeedback)
            }
            if (wordId != null) {
                bundle.putInt(WORD_ID_PARAM, wordId)
            }
            if (phraseId != null) {
                bundle.putInt(PHRASE_ID_PARAM, phraseId)
            }
            fragment.arguments = bundle
            return fragment
        }
    }
}
