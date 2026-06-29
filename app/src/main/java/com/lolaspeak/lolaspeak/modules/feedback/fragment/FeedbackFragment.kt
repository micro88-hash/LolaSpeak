package com.lolaspeak.lolaspeak.modules.feedback.fragment

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentActivity
import androidx.media3.common.C
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.facebook.login.widget.ToolTipPopup
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.KeyboardAwareBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentFeedbackBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.modules.feedback.FeedbackConfigurator
import com.lolaspeak.lolaspeak.modules.feedback.interactor.FeedbackInteractorInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.feedback.router.FeedbackRouterInput
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Ref
class FeedbackFragment : KeyboardAwareBottomSheetDialogFragment implements FeedbackFragmentInput {
    private var k: ,
    private val CONTENT_ID_PARAM: String
    private val CONTENT_TYPE_PARAM: String
    private val COURSE_ID_PARAM: String
    private val INSTANCE: Companion
    private val DIALOG_KIND_PARAM: String
    private val ENGLISH_LEVEL_PARAM: String
    private val EPISODE_ID_PARAM: String
    private val EXTENDED_CONTENT_PARAM: String
    private val EXTENDED_TYPE_PARAM: String
    private val NEW_JOURNEY_ITEM_FEEDBACK_PARAM: String
    private val PHRASE_ID_PARAM: String
    private val TAG: String
    private val WORD_ID_PARAM: String
    private var _binding: FragmentFeedbackBinding
    private var dismissListener: DismissListener
    private var interactor: FeedbackInteractorInput
    private var reactionNormalBackground: Drawable
    private var reactionSelectedBackground: Drawable
    private var router: FeedbackRouterInput
    private var selectedReaction: FeedbackEmoji
    private var skipOnDismiss: Boolean
    private var d2: ,
    private var k: ,
    private var mv: 3,
    private var iArr: Array<Int>
    fun getBinding(): FragmentFeedbackBinding {
        val fragmentFeedbackBinding: FragmentFeedbackBinding = _binding
        Intrinsics.checkNotNull(fragmentFeedbackBinding)
        return fragmentFeedbackBinding
    }
    fun setOnDismissListener(listener: DismissListener): Unit {
        dismissListener = listener
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        FeedbackConfigurator.INSTANCE.configure(this)
        configureView()
        val feedbackInteractorInput: FeedbackInteractorInput = interactor
        if (feedbackInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        feedbackInteractorInput = null
        feedbackInteractorInput.initialize()
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    fun configure(interactor: FeedbackInteractorInput, router: FeedbackRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val context: Context = getContext()
        if (context == null) {
        return
        reactionNormalBackground = BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
        reactionSelectedBackground = BackgroundFactory.highlightedButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
        val binding: FragmentFeedbackBinding = getBinding()
        binding.reactionMehBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        binding.reactionOkayBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        binding.reactionSuperBackground.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        binding.reactionMeh.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.configureView$lambda$0$0(FeedbackFragment.this, view)
        })
        binding.reactionOkay.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.configureView$lambda$0$1(FeedbackFragment.this, view)
        })
        binding.reactionSuper.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.configureView$lambda$0$2(FeedbackFragment.this, view)
        })
        binding.messageInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f))
        binding.messageInput.setOnTouchListener(View.OnTouchListener() {             override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean configureView$lambda$0$3
        configureView$lambda$0$3 = FeedbackFragment.configureView$lambda$0$3(view, motionEvent)
        return configureView$lambda$0$3
        })
        val objectRef: ObjectRef = Ref.ObjectRef()
        objectRef.element = ""
        ViewCompat.setOnApplyWindowInsetsListener(requireActivity().getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$4
        configureView$lambda$0$4 = FeedbackFragment.configureView$lambda$0$4(Ref.ObjectRef.this, binding, this, view, windowInsetsCompat)
        return configureView$lambda$0$4
        })
        binding.getRoot().setOnTouchListener(View.OnTouchListener() {             override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean configureView$lambda$0$5
        configureView$lambda$0$5 = FeedbackFragment.configureView$lambda$0$5(FragmentFeedbackBinding.this, this, view, motionEvent)
        return configureView$lambda$0$5
        })
        binding.emailInput.setBackground(BackgroundFactory.INSTANCE.textInput(context, 16.0f, 1.0f))
        binding.emailInput.setOnTouchListener(View.OnTouchListener() {             override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean configureView$lambda$0$6
        configureView$lambda$0$6 = FeedbackFragment.configureView$lambda$0$6(view, motionEvent)
        return configureView$lambda$0$6
        })
        binding.skipTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.configureView$lambda$0$7(FeedbackFragment.this, binding, view)
        })
        binding.sendButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(context, 16.0f, 1.0f))
    }
    private var false: return
    private var L8: goto
    private var r0: String
    private var false: return
    private var false: return
    private var false: return
    private var feedbackInteractorInput: FeedbackInteractorInput
    fun selectReaction(reaction: FeedbackEmoji): Unit {
        FrameLayout frameLayout
        TextView textView
        Drawable secondaryButton$default
        selectedReaction = reaction
        val context: Context = getContext()
        if (context == null) {
        return
        val binding: FragmentFeedbackBinding = getBinding()
        val i: Int = WhenMappings.$EnumSwitchMapping$0[reaction.ordinal()]
        if (i == 1) {
        frameLayout = binding.reactionMehBackground
        } else if (i == 2) {
        frameLayout = binding.reactionOkayBackground
        } else {
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        frameLayout = binding.reactionSuperBackground
        val frameLayout2: FrameLayout = frameLayout
        Intrinsics.checkNotNull(frameLayout2)
        for (FrameLayout frameLayout3 : listOf((Object[]) FrameLayout[]{binding.reactionMehBackground, binding.reactionOkayBackground, binding.reactionSuperBackground})) {
        if (Intrinsics.areEqual(frameLayout3, frameLayout2)) {
        secondaryButton$default = BackgroundFactory.highlightedButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
        } else {
        secondaryButton$default = BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
        frameLayout3.setBackground(secondaryButton$default)
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[reaction.ordinal()]
        if (i2 == 1) {
        textView = binding.reactionMehText
        } else if (i2 == 2) {
        textView = binding.reactionOkayText
        } else {
        if (i2 != 3) {
        throw NoWhenBranchMatchedException()
        textView = binding.reactionSuperText
        Intrinsics.checkNotNull(textView)
        for (TextView textView2 : listOf((Object[]) TextView[]{binding.reactionMehText, binding.reactionOkayText, binding.reactionSuperText})) {
        textView2.setAlpha(Intrinsics.areEqual(textView2, textView) ? 1.0f : 0.4f)
    }
    fun textInputsClearFocus(): Unit {
        val binding: FragmentFeedbackBinding = getBinding()
        val messageInput: EditText = binding.messageInput
        Intrinsics.checkNotNullExpressionValue(messageInput, "messageInput")
        ViewExtKt.hideKeyboard(messageInput)
        binding.messageInput.clearFocus()
        val emailInput: EditText = binding.emailInput
        Intrinsics.checkNotNullExpressionValue(emailInput, "emailInput")
        ViewExtKt.hideKeyboard(emailInput)
        binding.emailInput.clearFocus()
    }
    fun close(): Unit {
        val feedbackRouterInput: FeedbackRouterInput = router
        if (feedbackRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        feedbackRouterInput = null
        feedbackRouterInput.close()
    }
    fun setSkipOnDismiss(skipOnDismiss: Boolean): Unit {
        skipOnDismiss = skipOnDismiss
    }
    fun displayFeedbackUI(titleRes: Int, placeholderRes: Int): Unit {
        val binding: FragmentFeedbackBinding = getBinding()
        binding.emailUIContainer.setVisibility(8)
        binding.faceIcon.setImageResource(R.drawable.ic_face_feedback)
        binding.titleTextView.setText(titleRes)
        binding.reactionContainer.setVisibility(0)
        binding.messageInput.setHint(placeholderRes)
        binding.sendButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.displayFeedbackUI$lambda$0$0(FeedbackFragment.this, binding, view)
        })
    }
    private var feedbackInteractorInput: FeedbackInteractorInput
    fun displayFeedbackEpisodeUI(): Unit {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder)
    }
    fun displayFeedbackWordsUI(): Unit {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder)
    }
    fun displayFeedbackCourseUI(): Unit {
        displayFeedbackUI(R.string.screen_episodes_modal_course_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder)
    }
    fun displayFeedbackChatUI(): Unit {
        displayFeedbackUI(R.string.feedback_first_chat_completed_title, R.string.feedback_first_chat_completed_placeholder)
    }
    fun displayFeedbackStudyBuddyUI(): Unit {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder)
    }
    fun displayFeedbackGrammarUI(): Unit {
        displayFeedbackUI(R.string.screen_episodes_modal_episode_feedback_title, R.string.screen_episodes_modal_episode_feedback_placeholder)
    }
    fun displayIssueUI(titleRes: Int, placeholderRes: Int): Unit {
        val binding: FragmentFeedbackBinding = getBinding()
        binding.emailUIContainer.setVisibility(8)
        binding.faceIcon.setImageResource(R.drawable.ic_face_issue)
        binding.titleTextView.setText(titleRes)
        binding.reactionContainer.setVisibility(8)
        binding.messageInput.setHint(placeholderRes)
        binding.sendButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.displayIssueUI$lambda$0$0(FeedbackFragment.this, binding, view)
        })
    }
    private var feedbackInteractorInput: FeedbackInteractorInput
    fun displayFeedbackNewJourneyUI(): Unit {
        displayIssueUI(R.string.bottom_modal_did_not_enjoy_it, R.string.bottom_modal_new_journey_placeholder)
    }
    fun displayReportIssueUI(): Unit {
        displayIssueUI(R.string.bottom_modal_see_an_issue, R.string.bottom_modal_issue_placeholder)
    }
    fun displayEmailUI(): Unit {
        val binding: FragmentFeedbackBinding = getBinding()
        binding.emailUIContainer.setVisibility(0)
        binding.faceIcon.setVisibility(8)
        binding.titleTextView.setVisibility(8)
        binding.reactionContainer.setVisibility(8)
        binding.messageInput.setVisibility(8)
        binding.sendButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FeedbackFragment.displayEmailUI$lambda$0$0(FeedbackFragment.this, binding, view)
        })
    }
    private var feedbackInteractorInput: FeedbackInteractorInput
    fun displayInAppReview(): Unit {
        try {
        val inAppReviewHelper: InAppReviewHelper = InAppReviewHelper.INSTANCE
        val requireActivity: FragmentActivity = requireActivity()
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)")
        inAppReviewHelper.launchReviewFlow(requireActivity, Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit unit
        unit = Unit
        return unit
        })
        } catch (Exception unused) {
    }
    fun displayGratitudeBanner(): Unit {
        val activity: FragmentActivity = getActivity()
        if (activity != null) {
        val sendButton: Button = getBinding().sendButton
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton")
        ViewExtKt.performHapticFeedback(sendButton)
        val duration: Builder = InnerNotificationBanner.Builder(activity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
        val string: String = getString(R.string.banner_issue_gratitude_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val title: Builder = duration.title(string)
        val string2: String = getString(R.string.banner_issue_gratitude_subtitle)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        title.message(string2).show()
    }
    fun displayIncorrectEmailBanner(): Unit {
        val activity: FragmentActivity = getActivity()
        if (activity != null) {
        val sendButton: Button = getBinding().sendButton
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton")
        ViewExtKt.performHapticFeedback(sendButton)
        val duration: Builder = InnerNotificationBanner.Builder(activity, getView()).type(InnerNotificationBanner.NotificationType.ERROR).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
        val string: String = getString(R.string.screen_setting_auth_error_incorrect_email)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        duration.title(string).show()
    }
    fun displayEmailDialog(): Unit {
        val feedbackRouterInput: FeedbackRouterInput = router
        if (feedbackRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        feedbackRouterInput = null
        feedbackRouterInput.openEmailDialog()
    }
    fun onDismiss(dialog: DialogInterface): Unit {
        super.onDismiss(dialog)
        if (!skipOnDismiss) {
        val feedbackInteractorInput: FeedbackInteractorInput = interactor
        if (feedbackInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        feedbackInteractorInput = null
        feedbackInteractorInput.sendFeedback(selectedReaction, getBinding().messageInput.getText().toString(), false)
        val dismissListener: DismissListener = dismissListener
        if (dismissListener != null) {
        dismissListener.onFeedbackDialogDismissed()
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(dialogKind: FeedbackDialogKind, episodeId: Integer, courseId: Integer, chatId: Integer, contentType: IssueReportSource, contentId: Integer, englishLevel: String, extendedType: String, extendedContent: String, newJourneyItemFeedback: NewJourneyItemFeedback, wordId: Integer, phraseId: Integer): FeedbackFragment {
        val feedbackFragment: FeedbackFragment = FeedbackFragment()
        val bundle: Bundle = Bundle()
        bundle.putSerializable(FeedbackFragment.DIALOG_KIND_PARAM, dialogKind)
        if (episodeId != null) {
        bundle.putInt(FeedbackFragment.EPISODE_ID_PARAM, episodeId.intValue())
        if (courseId != null) {
        bundle.putInt(FeedbackFragment.COURSE_ID_PARAM, courseId.intValue())
        if (chatId != null) {
        bundle.putInt(FeedbackFragment.CHAT_ID_PARAM, chatId.intValue())
        bundle.putSerializable(FeedbackFragment.CONTENT_TYPE_PARAM, contentType)
        if (contentId != null) {
        bundle.putInt(FeedbackFragment.CONTENT_ID_PARAM, contentId.intValue())
        if (englishLevel != null) {
        bundle.putString(FeedbackFragment.ENGLISH_LEVEL_PARAM, englishLevel)
        if (extendedType != null) {
        bundle.putString(FeedbackFragment.EXTENDED_TYPE_PARAM, extendedType)
        if (extendedContent != null) {
        bundle.putString(FeedbackFragment.EXTENDED_CONTENT_PARAM, extendedContent)
        if (newJourneyItemFeedback != null) {
        bundle.putParcelable(FeedbackFragment.NEW_JOURNEY_ITEM_FEEDBACK_PARAM, newJourneyItemFeedback)
        if (wordId != null) {
        bundle.putInt(FeedbackFragment.WORD_ID_PARAM, wordId.intValue())
        if (phraseId != null) {
        bundle.putInt(FeedbackFragment.PHRASE_ID_PARAM, phraseId.intValue())
        feedbackFragment.setArguments(bundle)
        return feedbackFragment
    }
}
