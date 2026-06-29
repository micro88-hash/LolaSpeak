package com.lolaspeak.lolaspeak.modules.chatpractice.activity

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.util.Property
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.view.ViewPropertyAnimator
import android.view.animation.DecelerateInterpolator
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Space
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.LifecycleOwnerKt
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieAnimationView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.components.ShimmerLayout
import com.lolaspeak.lolaspeak.databinding.ActivityChatPracticeBinding
import com.lolaspeak.lolaspeak.databinding.ChatUserInputControlsViewBinding
import com.lolaspeak.lolaspeak.databinding.ChatUserInputHintBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.ChatPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent
import com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ResultHintBalloon
import com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView
import com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import com.permissionx.guolindev.request.ForwardScope
import com.skydoves.balloon.Balloon
import java.io.File
import java.io.Serializable
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.Locale
import java.util.Set
import java.util.UUID
import kotlin.Deprecated
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
class ChatPracticeActivity : LocalizedActivity implements ChatPracticeActivityInput {
    private var k: ,
    private val CHALLENGE_ID_EXTRA: String
    private val CHAT_DIFFICULTY_EXTRA: String
    private val CHAT_ID_EXTRA: String
    private val IS_FREE_SPEAKING_EXTRA: String
    private val IS_USER_GENERATED_EXTRA: String
    private var binding: ActivityChatPracticeBinding
    private var chatMessageAdapter: ChatMessageAdapter
    private var chatPartnerAudioPlayer: ExoPlayer
    private var chatPartnerTextToSpeech: TextToSpeech
    private var congratulateSound: MediaPlayer
    private var freeSpeakingErrorAnswerBackground: Drawable
    private val freeSpeakingRewardResultLauncher: ActivityResultLauncher<Intent>
    private var freeSpeakingTaskContainerNormal: Drawable
    private var grammarResultNormalBackground: Drawable
    private var grammarResultSelectedBackground: Drawable
    private val guidedSpeakingRewardResultLauncher: ActivityResultLauncher<Intent>
    private var hintExpandAnimator: Animator
    private var hintsTextToSpeech: TextToSpeech
    private var interactor: ChatPracticeInteractorInput
    private val languagesLauncher: ActivityResultLauncher<Intent>
    private var meaningResultNormalBackground: Drawable
    private var meaningResultSelectedBackground: Drawable
    private val readingChatRewardResultLauncher: ActivityResultLauncher<Intent>
    private var readingChatTaskContainerNormal: Drawable
    private var recordingProgressAnimator: ValueAnimator
    private var router: ChatPracticeRouterInput
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    fun onVideoPlay(): Unit {
        val chatPracticeInteractorInput: ChatPracticeInteractorInput = interactor
        val chatPracticeInteractorInput2: ChatPracticeInteractorInput = null
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.stopNativeAudio()
        val chatPracticeInteractorInput3: ChatPracticeInteractorInput = interactor
        if (chatPracticeInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput3 = null
        chatPracticeInteractorInput3.requestStopIntonationAudio()
        val chatPracticeInteractorInput4: ChatPracticeInteractorInput = interactor
        if (chatPracticeInteractorInput4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        chatPracticeInteractorInput2 = chatPracticeInteractorInput4
        chatPracticeInteractorInput2.requestPhraseButtonsState(false)
    }
    fun onVideoPause(): Unit {
        val chatPracticeInteractorInput: ChatPracticeInteractorInput = interactor
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.requestPhraseButtonsState(true)
    }
    fun onAnimationCompleted(itemIndex: Int, state: MessageViewState): Unit {
        if (state == MessageViewState.LARGE_VIDEO_PLAYER) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.chatRecyclerView.smoothScrollToPosition(itemIndex)
    }
    fun displayTextToSpeechInitialization(): Unit {
        val chatPracticeActivity: ChatPracticeActivity = this
        val textToSpeech: TextToSpeech = TextToSpeech(chatPracticeActivity, TextToSpeech.OnInitListener() {             override // android.speech.tts.TextToSpeech.OnInitListener
        void onInit(int i) {
        ChatPracticeActivity.displayTextToSpeechInitialization$lambda$0(ChatPracticeActivity.this, i)
        }, "com.google.android.tts")
        chatPartnerTextToSpeech = textToSpeech
        Intrinsics.checkNotNull(textToSpeech)
        textToSpeech.setOnUtteranceProgressListener(UtteranceProgressListener() {             override // android.speech.tts.UtteranceProgressListener
        void onStart(String utteranceId) {
        override // android.speech.tts.UtteranceProgressListener
        void onDone(String utteranceId) {
        ChatPracticeInteractorInput chatPracticeInteractorInput
        chatPracticeInteractorInput = ChatPracticeActivity.interactor
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.requestTtsCompleted()
        override // android.speech.tts.UtteranceProgressListener
        void onError(String utteranceId) {
        ChatPracticeInteractorInput chatPracticeInteractorInput
        chatPracticeInteractorInput = ChatPracticeActivity.interactor
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.requestTtsCompleted()
        })
        val build: ExoPlayer = ExoPlayer.Builder(chatPracticeActivity).build()
        chatPartnerAudioPlayer = build
        Intrinsics.checkNotNull(build)
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        ChatPracticeInteractorInput chatPracticeInteractorInput
        if (playbackState == 4) {
        chatPracticeInteractorInput = ChatPracticeActivity.interactor
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.requestTtsCompleted()
        })
    }
    fun showUserInputHint(r15: NextPhraseItem, r16: FreeSpeakingTask): Unit {
        /*
        Method dump skipped, instructions count: 433
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity.showUserInputHint(com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem, com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask):void")
    }
    fun bindUserInputTextView(textView: TextView, text: String): Unit {
        textView.setText("")
        textView.setAutoSizeTextTypeWithDefaults(0)
        textView.setTextSize(UIHelper.dip2px(this, 24.0f))
        textView.setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, 1)
        textView.setText(text)
        textView.setVisibility(0)
        textView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        textView.requestLayout()
        })
    }
    fun bindUserPronunciationView(text: String, targetSymbols: List<String>): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.transcriptionView.setText("")
        val pronunciationTranscriptionView: PronunciationTranscriptionView = chatUserInputControlsViewBinding.transcriptionView
        Intrinsics.checkNotNull(pronunciationTranscriptionView, "null cannot be cast to non-null type android.widget.TextView")
        pronunciationTranscriptionView.setAutoSizeTextTypeWithDefaults(0)
        chatUserInputControlsViewBinding.transcriptionView.setTextSize(UIHelper.dip2px(this, 24.0f))
        val pronunciationTranscriptionView2: PronunciationTranscriptionView = chatUserInputControlsViewBinding.transcriptionView
        Intrinsics.checkNotNull(pronunciationTranscriptionView2, "null cannot be cast to non-null type android.widget.TextView")
        pronunciationTranscriptionView2.setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, 1)
        chatUserInputControlsViewBinding.transcriptionView.setText(text)
        chatUserInputControlsViewBinding.transcriptionView.setVisibility(0)
        chatUserInputControlsViewBinding.transcriptionView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.bindUserPronunciationView$lambda$0$0(ChatUserInputControlsViewBinding.this, targetSymbols)
        })
    }
    private var transcriptionView: PronunciationTranscriptionView
    fun onLayoutChange(view: View, left: Int, top: Int, right: Int, bottom: Int, oldLeft: Int, oldTop: Int, oldRight: Int, oldBottom: Int): Unit {
        view.removeOnLayoutChangeListener(this)
        ChatUserInputControlsViewBinding.transcriptionView.setTargetSymbols(list)
    }
    fun displayUserInputControlsView(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.resetInitialState()
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding3 = null
        activityChatPracticeBinding3.userInputControlsView.userTranslationView.setVisibility(8)
        val activityChatPracticeBinding4: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding4 = null
        activityChatPracticeBinding4.userInputControlsView.guidedSpeakingTargetTextView.setVisibility(8)
        val activityChatPracticeBinding5: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding5 = null
        val partnerIsMessagingView: LinearLayout = activityChatPracticeBinding5.partnerIsMessagingView
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView")
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, true)
        val activityChatPracticeBinding6: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding6 = null
        val root: ConstraintLayout = activityChatPracticeBinding6.userInputControlsView.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        updateBottomPanelViewVisibility(root, true, true)
        val activityChatPracticeBinding7: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding7
        activityChatPracticeBinding2.bottomPanelView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.displayUserInputControlsView$lambda$0(ChatPracticeActivity.this)
        }, 300L)
    }
    fun Function1(): new {
        override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayUserInputControlsView$lambda$0$0
        displayUserInputControlsView$lambda$0$0 = ChatPracticeActivity.displayUserInputControlsView$lambda$0$0(ChatPracticeActivity.this, ((Boolean) obj).booleanValue())
        return displayUserInputControlsView$lambda$0$0
    }
    private var chatPracticeInteractorInput: ChatPracticeInteractorInput
    fun displayBottomPanelsHidden(withAnimation: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val root: ConstraintLayout = activityChatPracticeBinding.userInputControlsView.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        updateBottomPanelViewVisibility(root, false, withAnimation)
        val continueView: ConstraintLayout = activityChatPracticeBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, false, withAnimation)
        val partnerIsMessagingView: LinearLayout = activityChatPracticeBinding.partnerIsMessagingView
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView")
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, withAnimation)
    }
    fun checkPermission(permission: String, result: Function1<Boolean, Unit>): Unit {
        try {
        PermissionX.init(this).permissions(permission).onExplainRequestReason(ExplainReasonCallback() {                 override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        ChatPracticeActivity.checkPermission$lambda$0(ChatPracticeActivity.this, explainScope, list)
        }).onForwardToSettings(ForwardToSettingsCallback() {                 override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
        void onForwardToSettings(ForwardScope forwardScope, List list) {
        ChatPracticeActivity.checkPermission$lambda$1(ChatPracticeActivity.this, forwardScope, list)
        }).request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        ChatPracticeActivity.checkPermission$lambda$2(Function1.this, z, list, list2)
        })
        } catch (Exception unused) {
        result.invoke(false)
    }
    private var string: String
    private var string2: String
    private var string: String
    private var string2: String
    fun displayUserIsSpeaking(isSpeaking: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.onUserIsSpeaking(isSpeaking)
    }
    fun displayUserSpeechAmplitude(amplitude: Int): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.updateUserSpeechAmplitude(amplitude)
    }
    fun displayRecordingFinished(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.setRecordingFinished()
    }
    fun displayRecognitionError(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.resetInitialState()
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding3
        activityChatPracticeBinding2.userInputControlsView.replayUserAudioButton.setVisibility(8)
    }
    fun displayRecognitionPhrase(textSource: String, indices: List<WordIndex>): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val userTextView: TextView = activityChatPracticeBinding.userInputControlsView.userTextView
        Intrinsics.checkNotNullExpressionValue(userTextView, "userTextView")
        TextViewExtKt.setText(userTextView, textSource, indices, R.color.warnings_green)
    }
    fun showUserAnswerInProgressOverlay(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userAnswerInProgressOverlay.setVisibility(0)
    }
    fun hideUserAnswerInProgressOverlay(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userAnswerInProgressOverlay.setVisibility(8)
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding3
        activityChatPracticeBinding2.userInputControlsView.replayUserAudioButton.setVisibility(8)
    }
    fun displayPartnerIsTyping(withName: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = null
        if (withName) {
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding2 = null
        activityChatPracticeBinding2.partnerIsMessagingTextView.setVisibility(0)
        } else {
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding3 = null
        activityChatPracticeBinding3.partnerIsMessagingTextView.setVisibility(8)
        val activityChatPracticeBinding4: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding = activityChatPracticeBinding4
        val partnerIsMessagingView: LinearLayout = activityChatPracticeBinding.partnerIsMessagingView
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView")
        updateBottomPanelViewVisibility(partnerIsMessagingView, true, false)
    }
    fun displayFinishView(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.startOverButton.setVisibility(8)
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding3 = null
        activityChatPracticeBinding3.continueButton.setText(R.string.screen_practice_modal_exit_button_close)
        val activityChatPracticeBinding4: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding4 = null
        activityChatPracticeBinding4.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.displayFinishView$lambda$0(ChatPracticeActivity.this, view)
        })
        val activityChatPracticeBinding5: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding5 = null
        val partnerIsMessagingView: LinearLayout = activityChatPracticeBinding5.partnerIsMessagingView
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView")
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, false)
        val activityChatPracticeBinding6: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding6
        val continueView: ConstraintLayout = activityChatPracticeBinding2.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true, true)
    }
    private var chatPracticeInteractorInput: ChatPracticeInteractorInput
    fun displayUserAudioPreview(filepath: String, showAudioButton: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.chatAnswerComponent.recordingIsReadyToSend()
        chatUserInputControlsViewBinding.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_round_bg)
        val replayUserAudioButton: ImageView = chatUserInputControlsViewBinding.replayUserAudioButton
        Intrinsics.checkNotNullExpressionValue(replayUserAudioButton, "replayUserAudioButton")
        replayUserAudioButton.setVisibility(showAudioButton ? 0 : 8)
    }
    fun displayReplayUserAudioButtonState(isPlaying: Boolean): Unit {
        int i
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val imageView: ImageView = activityChatPracticeBinding.userInputControlsView.replayUserAudioButton
        if (isPlaying) {
        i = R.drawable.ic_stop_round_bg
        } else {
        i = R.drawable.ic_record_voice_over_round_bg
        imageView.setImageResource(i)
    }
    fun displayStartOverView(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.startOverButton.setVisibility(0)
        activityChatPracticeBinding.continueButton.setText(R.string.common_continue)
        activityChatPracticeBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.displayStartOverView$lambda$0$0(ChatPracticeActivity.this, view)
        })
        val continueView: ConstraintLayout = activityChatPracticeBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true, true)
    }
    private var chatPracticeInteractorInput: ChatPracticeInteractorInput
    fun displayContinueChat(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val continueView: ConstraintLayout = activityChatPracticeBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, false, true)
        displayUserInputControlsView()
    }
    fun displayTryAgainView(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.startOverButton.setVisibility(8)
        activityChatPracticeBinding.continueButton.setText(R.string.common_try_again)
        activityChatPracticeBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.displayTryAgainView$lambda$0$0(ChatPracticeActivity.this, view)
        })
        val continueView: ConstraintLayout = activityChatPracticeBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true, true)
    }
    private var chatPracticeInteractorInput: ChatPracticeInteractorInput
    fun displayReadingChatRewardScreen(quality: Int, chatId: Int, challengeId: Integer, showGuidedSpeakingButton: Boolean): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openReadingChatRewardScreen(readingChatRewardResultLauncher, quality, chatId, challengeId, showGuidedSpeakingButton)
    }
    fun displayFreeSpeakingRewardScreen(score: Int, totalTasks: Int, completedTasks: Int, wordsSpoken: Int, nativeness: Int, level: String, available: Boolean): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openFreeSpeakingRewardScreen(freeSpeakingRewardResultLauncher, score, totalTasks, completedTasks, wordsSpoken, nativeness, level, available)
    }
    fun displayGuidedSpeakingRewardScreen(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openGuidedSpeakingRewardScreen(guidedSpeakingRewardResultLauncher, score, phrasesCount, correctMeaning, correctGrammar)
    }
    fun displayCongratulation(): Unit {
        if (congratulateSound == null) {
        congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val drawable: Drawable = activityChatPracticeBinding.fire.getDrawable()
        if (drawable instanceof GifDrawable) {
        val gifDrawable: GifDrawable = (GifDrawable) drawable
        gifDrawable.stop()
        gifDrawable.startFromFirstFrame()
        val mediaPlayer: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.start()
        val fire: ImageView = activityChatPracticeBinding.fire
        Intrinsics.checkNotNullExpressionValue(fire, "fire")
        ViewExtKt.performHapticFeedback(fire)
        activityChatPracticeBinding.fire.post(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.displayCongratulation$lambda$0$0(ActivityChatPracticeBinding.this)
        })
        val mediaPlayer2: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer3) {
        ChatPracticeActivity.displayCongratulation$lambda$0$1(ActivityChatPracticeBinding.this, mediaPlayer3)
        })
    }
    fun displayNativeAudioAnimationPlay(slowMode: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = null
        if (slowMode) {
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding = activityChatPracticeBinding2
        activityChatPracticeBinding.userInputControlsView.playSlowAudioButton.setImageResource(R.drawable.ic_stop_glassy)
        return
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding = activityChatPracticeBinding3
        activityChatPracticeBinding.userInputControlsView.playAudioButton.setImageResource(R.drawable.ic_stop_glassy)
    }
    fun displayNativeAudioAnimationStop(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.playAudioButton.setImageResource(R.drawable.ic_sound_glassy)
        chatUserInputControlsViewBinding.playSlowAudioButton.setImageResource(R.drawable.ic_snail_glassy)
    }
    fun displayPhraseButtonsState(enabled: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.playAudioButton.setEnabled(enabled)
        chatUserInputControlsViewBinding.playAudioButton.setAlpha(enabled ? 1.0f : 0.5f)
        chatUserInputControlsViewBinding.playSlowAudioButton.setEnabled(enabled)
        chatUserInputControlsViewBinding.playSlowAudioButton.setAlpha(enabled ? 1.0f : 0.5f)
        chatUserInputControlsViewBinding.favoritesButton.setEnabled(enabled)
        chatUserInputControlsViewBinding.favoritesButton.setAlpha(enabled ? 1.0f : 0.5f)
        chatUserInputControlsViewBinding.translateButton.setEnabled(enabled)
        chatUserInputControlsViewBinding.translateButton.setAlpha(enabled ? 1.0f : 0.5f)
    }
    fun displayFavoritesScreen(phraseId: Int, phraseText: String, translation: String, chatDifficulty: String, topicId: Int, speakerName: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openFavoritesScreen(phraseId, phraseText, translation, chatDifficulty, topicId, speakerName, wordsCollectionKind, wordsUserPackId)
    }
    fun displayIntonationResult(audioSource: String, imageSource: String): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.userIntonationPlayer.setData(audioSource, imageSource)
    }
    fun displayUserIntonationPlayer(visible: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        if (visible) {
        chatUserInputControlsViewBinding.userIntonationPlayer.setVisibility(0)
        chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(8)
        } else {
        chatUserInputControlsViewBinding.userIntonationPlayer.clear()
        chatUserInputControlsViewBinding.userIntonationPlayer.setVisibility(8)
        chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(0)
    }
    fun displayEmptyIntonationPlayers(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.userIntonationPlayer.clear()
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding3
        activityChatPracticeBinding2.userInputControlsView.sampleIntonationPlayer.clear()
    }
    fun displayFreeSpeakingResult(recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>, nativeness: Nativeness, goalCompleted: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackground(freeSpeakingErrorAnswerBackground)
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0)
        displayPhraseLevelResult(nativeness)
        val freeAndGuidedSpeakingTextView: TextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView")
        TextViewExtKt.setText(freeAndGuidedSpeakingTextView, recognizedText, mistakeIndices, R.color.new_chats_error)
        chatUserInputControlsViewBinding.freeSpeakingGrammarButton.setVisibility(0)
    }
    fun displayPhraseLevelResult(nativeness: Nativeness): Unit {
        String level
        if (nativeness == null || (level = nativeness.getLevel()) == null || level.length() == 0) {
        return
        val string: String = getString(R.string.screen_chats_free_speaking_phrase_level, Object[]{nativeness.getLevel()})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val spannableString: SpannableString = SpannableString(string)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, nativeness.getLevel(), 0, false, 6, (Object) null)
        val length: Int = nativeness.getLevel().length() + indexOf$default
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(this, R.color.interface_int01)), indexOf$default, length, 33)
        spannableString.setSpan(StyleSpan(1), indexOf$default, length, 33)
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.phraseLevelTextView.setText(spannableString2, TextView.BufferType.SPANNABLE)
        chatUserInputControlsViewBinding.phraseLevelTextView.setVisibility(0)
    }
    fun displayGuidedSpeakingResult(targetText: String, correctMeaning: Boolean, recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>): Unit {
        val dip2px: Int = UIHelper.dip2px(this, 24.0f)
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        val freeAndGuidedSpeakingTextContainer: FrameLayout = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer, "freeAndGuidedSpeakingTextContainer")
        val frameLayout: FrameLayout = freeAndGuidedSpeakingTextContainer
        frameLayout.setPadding(frameLayout.getPaddingLeft(), dip2px, frameLayout.getPaddingRight(), dip2px)
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackground(freeSpeakingTaskContainerNormal)
        val z: Boolean = false
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0)
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8)
        chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(8)
        if (improvedIndices.isEmpty() && mistakeIndices.isEmpty()) {
        z = true
        displayMeaningResult(z, correctMeaning, targetText)
        displayGrammarResult(recognizedText, correctedText, improvedIndices, mistakeIndices)
    }
    fun displayGrammarResult(recognizedText: String, correctedText: String, improvedIndices: List<WordIndex>, mistakeIndices: List<WordIndex>): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(0)
        if (improvedIndices.isEmpty() && mistakeIndices.isEmpty()) {
        chatUserInputControlsViewBinding.grammarResultButton.setBackgroundResource(R.color.transparent)
        chatUserInputControlsViewBinding.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0)
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView.setText(recognizedText)
        chatUserInputControlsViewBinding.grammarResultButton.setOnClickListener(null)
        return
        chatUserInputControlsViewBinding.grammarResultButton.setBackground(grammarResultNormalBackground)
        chatUserInputControlsViewBinding.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0)
        val freeAndGuidedSpeakingTextView: TextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView")
        TextViewExtKt.setText(freeAndGuidedSpeakingTextView, recognizedText, mistakeIndices, R.color.new_chats_error)
        chatUserInputControlsViewBinding.grammarResultButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.displayGrammarResult$lambda$0$0(ChatUserInputControlsViewBinding.this, this, correctedText, improvedIndices, view)
        })
        showGrammarResultHint(correctedText, improvedIndices)
    }
    private var grammarResultButton: FrameLayout
    fun displayMeaningResult(correctGrammar: Boolean, correctMeaning: Boolean, targetText: String): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.meaningResultButton.setVisibility(0)
        if (correctMeaning) {
        chatUserInputControlsViewBinding.meaningResultButton.setBackgroundResource(R.color.transparent)
        chatUserInputControlsViewBinding.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0)
        chatUserInputControlsViewBinding.meaningResultButton.setOnClickListener(null)
        } else {
        chatUserInputControlsViewBinding.meaningResultButton.setBackground(meaningResultNormalBackground)
        chatUserInputControlsViewBinding.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0)
        chatUserInputControlsViewBinding.meaningResultButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.displayMeaningResult$lambda$0$0(ChatUserInputControlsViewBinding.this, this, targetText, view)
        })
        if (correctGrammar) {
        showMeaningResultHint(targetText)
    }
    private var meaningResultButton: FrameLayout
    fun showGrammarResultHint(correctedText: String, improvedIndices: List<WordIndex>): Unit {
        val resultGrammarBalloon: Balloon = getResultGrammarBalloon()
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val grammarResultButton: FrameLayout = activityChatPracticeBinding.userInputControlsView.grammarResultButton
        Intrinsics.checkNotNullExpressionValue(grammarResultButton, "grammarResultButton")
        showResultHint$default(this, resultGrammarBalloon, grammarResultButton, R.string.chats_conversation_guided_speaking_corrected_version, correctedText, improvedIndices, false, true, null, 128, null)
    }
    fun showMeaningResultHint(targetText: String): Unit {
        val resultMeaningBalloon: Balloon = getResultMeaningBalloon()
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val meaningResultButton: FrameLayout = activityChatPracticeBinding.userInputControlsView.meaningResultButton
        Intrinsics.checkNotNullExpressionValue(meaningResultButton, "meaningResultButton")
        showResultHint$default(this, resultMeaningBalloon, meaningResultButton, R.string.chats_conversation_guided_speaking_meaning_hint, targetText, emptyList(), false, false, null, 128, null)
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit unit
        unit = Unit
        return unit
    }
    fun showResultHint(resultBalloon: Balloon, anchor: View, titleRes: Int, text: String, improvedIndices: List<WordIndex>, playButtonVisible: Boolean, grammarButtonVisible: Boolean, onDismiss: Function0<Unit>): Unit {
        for (Balloon balloon : listOf((Object[]) Balloon[]{getResultGrammarBalloon(), getResultMeaningBalloon()})) {
        if (!Intrinsics.areEqual(balloon, resultBalloon) && balloon.getIsShowing()) {
        balloon.dismiss()
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        if (Intrinsics.areEqual(anchor, activityChatPracticeBinding.userInputControlsView.grammarResultButton)) {
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding2 = null
        activityChatPracticeBinding2.userInputControlsView.grammarResultButton.setBackground(grammarResultSelectedBackground)
        } else {
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding3 = null
        if (Intrinsics.areEqual(anchor, activityChatPracticeBinding3.userInputControlsView.meaningResultButton)) {
        val activityChatPracticeBinding4: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding4 = null
        activityChatPracticeBinding4.userInputControlsView.meaningResultButton.setBackground(meaningResultSelectedBackground)
        Balloon.showAlignTop$default(resultBalloon, anchor, 0, 0, 6, null)
        resultBalloon.setOnBalloonDismissListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit showResultHint$lambda$2
        showResultHint$lambda$2 = ChatPracticeActivity.showResultHint$lambda$2(anchor, this, onDismiss)
        return showResultHint$lambda$2
        })
        val findViewById: View = resultBalloon.getContentView().findViewById(R.id.closeButton)
        findViewById.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.showResultHint$lambda$3(findViewById, resultBalloon, view)
        })
        val findViewById2: View = resultBalloon.getContentView().findViewById(R.id.hintTitleContainer)
        ((TextView) resultBalloon.getContentView().findViewById(R.id.hintTitle)).setText(titleRes)
        val textView: TextView = (TextView) resultBalloon.getContentView().findViewById(R.id.hintText)
        Intrinsics.checkNotNull(textView)
        TextViewExtKt.setText(textView, text, improvedIndices, R.color.warnings_green)
        val lottieAnimationView: LottieAnimationView = (LottieAnimationView) resultBalloon.getContentView().findViewById(R.id.playButton)
        val findViewById3: View = resultBalloon.getContentView().findViewById(R.id.grammarButton)
        if (grammarButtonVisible) {
        findViewById3.setVisibility(0)
        findViewById3.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.showResultHint$lambda$4(findViewById3, this, view)
        })
        } else {
        findViewById3.setOnClickListener(null)
        findViewById3.setVisibility(8)
        val textToSpeech: TextToSpeech = hintsTextToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        lottieAnimationView.cancelAnimation()
        if (playButtonVisible) {
        lottieAnimationView.setAnimation("playback_static.json")
        lottieAnimationView.setRepeatMode(1)
        lottieAnimationView.setRepeatCount(-1)
        lottieAnimationView.setVisibility(0)
        val dip2px: Int = UIHelper.dip2px(this, 40.0f)
        Intrinsics.checkNotNull(findViewById2)
        val layoutParams: LayoutParams = findViewById2.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        val marginLayoutParams2: MarginLayoutParams = marginLayoutParams
        marginLayoutParams2.setMarginStart(dip2px)
        marginLayoutParams2.setMarginEnd(dip2px)
        findViewById2.setLayoutParams(marginLayoutParams)
        val function0: Function0 = Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        boolean showResultHint$lambda$6
        showResultHint$lambda$6 = ChatPracticeActivity.showResultHint$lambda$6(LottieAnimationView.this)
        return Boolean.valueOf(showResultHint$lambda$6)
        }
        val function02: Function0 = Function0() {                 override // kotlin.jvm.functions.Function0
        Object invoke() {
        boolean showResultHint$lambda$7
        showResultHint$lambda$7 = ChatPracticeActivity.showResultHint$lambda$7(LottieAnimationView.this)
        return Boolean.valueOf(showResultHint$lambda$7)
        }
        lottieAnimationView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatPracticeActivity.showResultHint$lambda$8(ChatPracticeActivity.this, text, view)
        })
        val textToSpeech2: TextToSpeech = hintsTextToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.setOnUtteranceProgressListener(UtteranceProgressListener() {                     override // android.speech.tts.UtteranceProgressListener
        void onStart(String utteranceId) {
        function02.invoke()
        override // android.speech.tts.UtteranceProgressListener
        void onDone(String utteranceId) {
        function0.invoke()
        override // android.speech.tts.UtteranceProgressListener
        void onError(String utteranceId) {
        function0.invoke()
        override // android.speech.tts.UtteranceProgressListener
        void onStop(String utteranceId, boolean interrupted) {
        super.onStop(utteranceId, interrupted)
        function0.invoke()
        })
        return
        return
        lottieAnimationView.setVisibility(4)
        Intrinsics.checkNotNull(findViewById2)
        val layoutParams2: LayoutParams = findViewById2.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams3: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        val marginLayoutParams4: MarginLayoutParams = marginLayoutParams3
        marginLayoutParams4.setMarginStart(0)
        marginLayoutParams4.setMarginEnd(0)
        findViewById2.setLayoutParams(marginLayoutParams3)
    }
    private var activityChatPracticeBinding: ActivityChatPracticeBinding
    private var activityChatPracticeBinding2: ActivityChatPracticeBinding
    private var activityChatPracticeBinding3: ActivityChatPracticeBinding
    private var activityChatPracticeBinding4: ActivityChatPracticeBinding
    private var activityChatPracticeBinding5: ActivityChatPracticeBinding
    private var chatPracticeInteractorInput: ChatPracticeInteractorInput
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.showResultHint$lambda$6$0(LottieAnimationView.this)
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.showResultHint$lambda$7$0(LottieAnimationView.this)
    }
    private var textToSpeech: TextToSpeech
    private var textToSpeech2: TextToSpeech
    private var uuid: String
    private var textToSpeech3: TextToSpeech
    fun displayGrammarSuggestions(recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openGrammarSuggestions(recognizedText, correctedText, mistakeIndices, improvedIndices)
    }
    fun displayEmptyFreeSpeakingResult(): Unit {
        if (getResultGrammarBalloon().getIsShowing()) {
        getResultGrammarBalloon().dismiss()
        val textToSpeech: TextToSpeech = hintsTextToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(8)
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(8)
        chatUserInputControlsViewBinding.phraseLevelTextView.setVisibility(8)
        val freeAndGuidedSpeakingTextView: TextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView")
        bindUserInputTextView(freeAndGuidedSpeakingTextView, "")
    }
    fun displayEmptyGuidedSpeakingResult(translationsEnabled: Boolean): Unit {
        if (getResultMeaningBalloon().getIsShowing()) {
        getResultMeaningBalloon().dismiss()
        if (getResultGrammarBalloon().getIsShowing()) {
        getResultGrammarBalloon().dismiss()
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        if (translationsEnabled) {
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(0)
        } else {
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8)
        chatUserInputControlsViewBinding.userInputHint.userInputHintTextView.setText(getString(R.string.chats_conversation_hint_guided_speaking_remember))
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(8)
        chatUserInputControlsViewBinding.meaningResultButton.setVisibility(8)
        chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(0)
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0)
        val freeAndGuidedSpeakingTextView: TextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView")
        bindUserInputTextView(freeAndGuidedSpeakingTextView, "")
        val dip2px: Int = UIHelper.dip2px(this, 8.0f)
        val freeAndGuidedSpeakingTextContainer: FrameLayout = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer, "freeAndGuidedSpeakingTextContainer")
        val frameLayout: FrameLayout = freeAndGuidedSpeakingTextContainer
        frameLayout.setPadding(frameLayout.getPaddingLeft(), dip2px, frameLayout.getPaddingRight(), dip2px)
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent)
    }
    fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8)
        if (translationsEnabled) {
        return
        chatUserInputControlsViewBinding.userInputHint.userInputHintTextView.setText(getString(R.string.chats_conversation_hint_guided_speaking_say))
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(8)
    }
    fun displayRecordingProgressStart(duration: Long): Unit {
        val ofFloat: ValueAnimator = ValueAnimator.ofFloat(0.0f, 100.0f)
        recordingProgressAnimator = ofFloat
        Intrinsics.checkNotNull(ofFloat)
        ofFloat.setInterpolator(LinearInterpolator())
        val valueAnimator: ValueAnimator = recordingProgressAnimator
        Intrinsics.checkNotNull(valueAnimator)
        valueAnimator.setDuration(duration)
        val valueAnimator2: ValueAnimator = recordingProgressAnimator
        Intrinsics.checkNotNull(valueAnimator2)
        valueAnimator2.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator3) {
        ChatPracticeActivity.displayRecordingProgressStart$lambda$0(ChatPracticeActivity.this, valueAnimator3)
        })
        val valueAnimator3: ValueAnimator = recordingProgressAnimator
        Intrinsics.checkNotNull(valueAnimator3)
        valueAnimator3.start()
    }
    private var animatedValue: Any
    private var floatValue: Float
    private var activityChatPracticeBinding: ActivityChatPracticeBinding
    fun displayRecordingProgressStop(): Unit {
        val valueAnimator: ValueAnimator = recordingProgressAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        recordingProgressAnimator = null
    }
    fun displayTextLengthLimitWarning(): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.WARNING).duration(5000L)
        val string: String = getString(R.string.screen_chats_free_speaking_text_length_limit_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val title: Builder = duration.title(string)
        val string2: String = getString(R.string.screen_chats_free_speaking_text_length_limit_message)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        title.message(string2).show()
    }
    fun displayFreeSpeakingHint(visible: Boolean, hintText: String): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputHintBinding: ChatUserInputHintBinding = activityChatPracticeBinding.userInputControlsView.userInputHint
        if (visible) {
        chatUserInputHintBinding.userInputExtraHintTextView.setText(hintText)
        chatUserInputHintBinding.userInputHintButtonChevron.animate().rotation(visible ? 180.0f : 0.0f).setDuration(300L).setInterpolator(DecelerateInterpolator()).start()
        val animator: Animator = hintExpandAnimator
        if (animator != null) {
        animator.cancel()
        val i: Int = (int) (100 * getResources().getDisplayMetrics().density)
        if (visible) {
        val valueOf: Integer = Integer.valueOf(chatUserInputHintBinding.getRoot().getWidth())
        val num: Integer = valueOf.intValue() > 0 ? valueOf : null
        chatUserInputHintBinding.userInputExtraHintTextView.measure(View.MeasureSpec.makeMeasureSpec(num != null ? num.intValue() : getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0))
        val max: Int = Math.max(chatUserInputHintBinding.userInputExtraHintTextView.getMeasuredHeight(), i)
        val userInputExtraHintTextView: TextView = chatUserInputHintBinding.userInputExtraHintTextView
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView, "userInputExtraHintTextView")
        if (userInputExtraHintTextView.getVisibility() == 0) {
        val max2: Int = Math.max(chatUserInputHintBinding.userInputExtraHintTextView.getHeight(), 1)
        val animatorSet: AnimatorSet = AnimatorSet()
        val ofInt: ValueAnimator = ValueAnimator.ofInt(max2, max)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {                     override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$1$0$0(ChatUserInputHintBinding.this, valueAnimator)
        })
        val unit: Unit = Unit
        animatorSet.playTogether(ofInt, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, chatUserInputHintBinding.userInputExtraHintTextView.getAlpha(), 1.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, chatUserInputHintBinding.userInputHintExpandedBackground.getAlpha(), 1.0f))
        animatorSet.setDuration(300L)
        animatorSet.setInterpolator(DecelerateInterpolator())
        animatorSet.addListener(AnimatorListenerAdapter() {                     private boolean cancelled
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animation) {
        cancelled = true
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animation) {
        if (cancelled) {
        return
        val userInputExtraHintTextView2: TextView = ChatUserInputHintBinding.userInputExtraHintTextView
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView2, "userInputExtraHintTextView")
        val textView: TextView = userInputExtraHintTextView2
        val layoutParams: LayoutParams = textView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = -2
        textView.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        })
        animatorSet.start()
        hintExpandAnimator = animatorSet
        return
        val userInputHintSkeleton: ShimmerLayout = chatUserInputHintBinding.userInputHintSkeleton
        Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton")
        val max3: Int = userInputHintSkeleton.getVisibility() == 0 ? Math.max(chatUserInputHintBinding.userInputHintSkeleton.getHeight(), 1) : 1
        val userInputExtraHintTextView2: TextView = chatUserInputHintBinding.userInputExtraHintTextView
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView2, "userInputExtraHintTextView")
        val textView: TextView = userInputExtraHintTextView2
        val layoutParams: LayoutParams = textView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = max3
        textView.setLayoutParams(layoutParams)
        val userInputHintSkeleton2: ShimmerLayout = chatUserInputHintBinding.userInputHintSkeleton
        Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton2, "userInputHintSkeleton")
        val shimmerLayout: ShimmerLayout = userInputHintSkeleton2
        val layoutParams2: LayoutParams = shimmerLayout.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = max3
        shimmerLayout.setLayoutParams(layoutParams2)
        chatUserInputHintBinding.userInputExtraHintTextView.setAlpha(0.0f)
        chatUserInputHintBinding.userInputHintExpandedBackground.setAlpha(0.0f)
        chatUserInputHintBinding.userInputHintExpandedBackground.setVisibility(0)
        chatUserInputHintBinding.userInputExtraHintTextView.setVisibility(0)
        val animatorSet2: AnimatorSet = AnimatorSet()
        val ofInt2: ValueAnimator = ValueAnimator.ofInt(max3, max)
        ofInt2.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {                         override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$4$0$0(ChatUserInputHintBinding.this, valueAnimator)
        })
        val unit2: Unit = Unit
        animatorSet2.playTogether(ofInt2, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, 0.0f, 1.0f))
        animatorSet2.setDuration(300L)
        animatorSet2.setInterpolator(DecelerateInterpolator())
        animatorSet2.addListener(AnimatorListenerAdapter() {                         private boolean cancelled
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animation) {
        cancelled = true
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animation) {
        if (cancelled) {
        return
        val userInputExtraHintTextView3: TextView = ChatUserInputHintBinding.userInputExtraHintTextView
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView3, "userInputExtraHintTextView")
        val textView2: TextView = userInputExtraHintTextView3
        val layoutParams3: LayoutParams = textView2.getLayoutParams()
        if (layoutParams3 != null) {
        layoutParams3.height = -2
        textView2.setLayoutParams(layoutParams3)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        })
        animatorSet2.start()
        hintExpandAnimator = animatorSet2
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        val height: Int = chatUserInputHintBinding.userInputExtraHintTextView.getHeight()
        val animatorSet3: AnimatorSet = AnimatorSet()
        val ofInt3: ValueAnimator = ValueAnimator.ofInt(height, 1)
        ofInt3.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$5$0$0(ChatUserInputHintBinding.this, valueAnimator)
        })
        val unit3: Unit = Unit
        animatorSet3.playTogether(ofInt3, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, chatUserInputHintBinding.userInputExtraHintTextView.getAlpha(), 0.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, chatUserInputHintBinding.userInputHintExpandedBackground.getAlpha(), 0.0f))
        animatorSet3.setDuration(300L)
        animatorSet3.setInterpolator(DecelerateInterpolator())
        animatorSet3.addListener(AnimatorListenerAdapter() {             private boolean cancelled
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animation) {
        cancelled = true
        override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animation) {
        if (cancelled) {
        return
        ChatUserInputHintBinding.userInputExtraHintTextView.setText(hintText)
        ChatUserInputHintBinding.userInputHintExpandedBackground.setVisibility(8)
        ChatUserInputHintBinding.userInputExtraHintTextView.setVisibility(8)
        ChatUserInputHintBinding.userInputExtraHintTextView.setAlpha(1.0f)
        val userInputExtraHintTextView3: TextView = ChatUserInputHintBinding.userInputExtraHintTextView
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView3, "userInputExtraHintTextView")
        val textView2: TextView = userInputExtraHintTextView3
        val layoutParams3: LayoutParams = textView2.getLayoutParams()
        if (layoutParams3 != null) {
        layoutParams3.height = -2
        textView2.setLayoutParams(layoutParams3)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        })
        animatorSet3.start()
        hintExpandAnimator = animatorSet3
    }
    private var userInputExtraHintTextView: TextView
    private var textView: TextView
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    private var userInputHintSkeleton: ShimmerLayout
    private var shimmerLayout: ShimmerLayout
    private var layoutParams2: LayoutParams
    private var animatedValue2: Any
    private var userInputExtraHintTextView: TextView
    private var textView: TextView
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    private var userInputHintSkeleton: ShimmerLayout
    private var shimmerLayout: ShimmerLayout
    private var layoutParams2: LayoutParams
    private var animatedValue2: Any
    private var userInputExtraHintTextView: TextView
    private var textView: TextView
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    private var userInputHintSkeleton: ShimmerLayout
    private var shimmerLayout: ShimmerLayout
    private var layoutParams2: LayoutParams
    private var animatedValue2: Any
    fun displayFreeSpeakingHintSkeleton(visible: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val userInputHintSkeleton: ShimmerLayout = activityChatPracticeBinding.userInputControlsView.userInputHint.userInputHintSkeleton
        Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton")
        userInputHintSkeleton.setVisibility(visible ? 0 : 8)
    }
    fun displayFreeSpeakingTranslationReady(itemIndex: Int): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val findViewHolderForAdapterPosition: Any = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(itemIndex)
        val translatableChatItemViewHolder: TranslatableChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.TranslatableChatItemViewHolder ? (ChatMessageAdapter.TranslatableChatItemViewHolder) findViewHolderForAdapterPosition : null
        if (translatableChatItemViewHolder != null) {
        translatableChatItemViewHolder.onTranslationReady()
    }
    fun displayShowAudioOnlyButton(showAudioOnly: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = null
        if (showAudioOnly) {
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding = activityChatPracticeBinding2
        activityChatPracticeBinding.showAudioOnlyButton.setImageResource(R.drawable.button_chat_show_text)
        return
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding = activityChatPracticeBinding3
        activityChatPracticeBinding.showAudioOnlyButton.setImageResource(R.drawable.button_chat_show_wave)
    }
    fun displayItemsShowAudioOnlyState(): Unit {
        val chatMessageAdapter: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter = null
        val itemCount: Int = chatMessageAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val findViewHolderForAdapterPosition: Any = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i)
        val showAudioOnlyChatItemViewHolder: ShowAudioOnlyChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder ? (ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder) findViewHolderForAdapterPosition : null
        if (showAudioOnlyChatItemViewHolder != null) {
        showAudioOnlyChatItemViewHolder.updateShowAudioOnlyState()
    }
    fun displayFreeSpeakingTooltips(): Unit {
        launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, ChatPracticeActivity$displayFreeSpeakingTooltips$1(this, null), 3, null)
    }
    fun displayTryAgainTooltip(visible: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        if (visible) {
        val root: LinearLayout = chatUserInputControlsViewBinding.tryAgainTooltip.getRoot()
        val width: Float = ContextExtKt.getFullScreenSize(this).getWidth() / 2.0f
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)")
        root.setTranslationX(width * ResourcesExtKt.getLayoutDirectionSign(r6))
        chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().setVisibility(0)
        chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().animate().translationX(0.0f).setDuration(200L).withLayer().start()
        return
        val animate: ViewPropertyAnimator = chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().animate()
        val width2: Float = ContextExtKt.getFullScreenSize(this).getWidth() / 2.0f
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)")
        animate.translationX(width2 * ResourcesExtKt.getLayoutDirectionSign(r6)).setDuration(200L).withLayer().withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatPracticeActivity.displayTryAgainTooltip$lambda$0$0(ChatUserInputControlsViewBinding.this)
        }).start()
    }
    fun displayTtsCompleted(): Unit {
        val chatMessageAdapter: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter = null
        val itemCount: Int = chatMessageAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val findViewHolderForAdapterPosition: Any = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i)
        val textToSpeechItemViewHolder: TextToSpeechItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.TextToSpeechItemViewHolder ? (ChatMessageAdapter.TextToSpeechItemViewHolder) findViewHolderForAdapterPosition : null
        if (textToSpeechItemViewHolder != null) {
        textToSpeechItemViewHolder.onTtsCompleted()
    }
    fun displayRemoteTextToSpeech(ttsFile: File): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.fromFile(ttsFile))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
    fun displayLocalTextToSpeech(text: String): Unit {
        val textToSpeech: TextToSpeech = chatPartnerTextToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(text, 0, null, UUID.randomUUID().toString())
    }
    fun displayTextToSpeechStop(): Unit {
        TextToSpeech textToSpeech
        ExoPlayer exoPlayer
        val exoPlayer2: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer2 != null && exoPlayer2.isPlaying() && (exoPlayer = chatPartnerAudioPlayer) != null) {
        exoPlayer.stop()
        val textToSpeech2: TextToSpeech = chatPartnerTextToSpeech
        if (textToSpeech2 == null || !textToSpeech2.isSpeaking() || (textToSpeech = chatPartnerTextToSpeech) == null) {
        return
        textToSpeech.stop()
    }
    fun displayWordsCollectionSelector(): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun displayLanguagesScreen(): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openLanguagesScreen(languagesLauncher)
    }
    fun displayRecognitionModel(visible: Boolean, type: String): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        val activityChatPracticeBinding2: ActivityChatPracticeBinding = null
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val recognitionModelText: TextView = activityChatPracticeBinding.userInputControlsView.recognitionModelText
        Intrinsics.checkNotNullExpressionValue(recognitionModelText, "recognitionModelText")
        recognitionModelText.setVisibility(visible ? 0 : 8)
        val activityChatPracticeBinding3: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatPracticeBinding2 = activityChatPracticeBinding3
        activityChatPracticeBinding2.userInputControlsView.recognitionModelText.setText("Recognition Model: " + type)
    }
    fun updateBottomPanelViewVisibility(view: View, visible: Boolean, withAnimation: Boolean): Unit {
        if (withAnimation) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val parent: ViewParent = activityChatPracticeBinding.bottomPanelView.getParent()
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup")
        TransitionManager.beginDelayedTransition((ViewGroup) parent, ChangeBounds())
        if (visible) {
        val layoutParams: LayoutParams = view.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        layoutParams3.topToBottom = -1
        layoutParams3.bottomToBottom = 0
        view.setLayoutParams(layoutParams2)
        return
        val layoutParams4: LayoutParams = view.getLayoutParams()
        if (layoutParams4 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams5: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams4
        val layoutParams6: LayoutParams = layoutParams5
        layoutParams6.topToBottom = 0
        layoutParams6.bottomToBottom = -1
        view.setLayoutParams(layoutParams5)
    }
    fun displayCleanText(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.userTextView.setText(chatUserInputControlsViewBinding.userTextView.getText().toString())
    }
    fun displayCleanTranscription(targetSymbols: List<String>): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.transcriptionView.clearFormatting()
        chatUserInputControlsViewBinding.transcriptionView.setTargetSymbols(targetSymbols)
    }
    fun close(): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.close()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val chatPracticeInteractorInput: ChatPracticeInteractorInput = interactor
        if (chatPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        chatPracticeInteractorInput = null
        chatPracticeInteractorInput.onDestroy()
        val textToSpeech: TextToSpeech = chatPartnerTextToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = chatPartnerTextToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        chatPartnerTextToSpeech = null
        val exoPlayer: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = chatPartnerAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        chatPartnerAudioPlayer = null
        val textToSpeech3: TextToSpeech = hintsTextToSpeech
        if (textToSpeech3 != null) {
        textToSpeech3.stop()
        val textToSpeech4: TextToSpeech = hintsTextToSpeech
        if (textToSpeech4 != null) {
        textToSpeech4.shutdown()
        hintsTextToSpeech = null
    }
    fun displayStopPlayingAllRecordings(): Unit {
        displayStopPlayingAllRecordingsExcluding(-1)
    }
    fun displayIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openIssueReportModal(chatId, chatDifficulty, isFreeSpeaking)
    }
    fun displayTranscriptionResult(result: ProcessedPronunciationResult): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        activityChatPracticeBinding.userInputControlsView.transcriptionView.setPronunciationResult(result)
    }
    fun displayLinkingResult(result: Boolean): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val userTextView: TextView = activityChatPracticeBinding.userInputControlsView.userTextView
        Intrinsics.checkNotNullExpressionValue(userTextView, "userTextView")
        TextViewExtKt.setLinkingResult(userTextView, result)
    }
    fun displayMessagesEnabledState(enabled: Boolean): Unit {
        val chatMessageAdapter: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter = null
        chatMessageAdapter.setEnabled(enabled)
        val chatMessageAdapter2: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter2 = null
        val itemCount: Int = chatMessageAdapter2.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val findViewHolderForAdapterPosition: Any = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i)
        val enabledStateChatItemViewHolder: EnabledStateChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.EnabledStateChatItemViewHolder ? (ChatMessageAdapter.EnabledStateChatItemViewHolder) findViewHolderForAdapterPosition : null
        if (enabledStateChatItemViewHolder != null) {
        enabledStateChatItemViewHolder.setEnabledState(enabled)
    }
    fun displayWatchVideo(watchVideoId: Int, showFavorites: Boolean): Unit {
        val chatPracticeRouterInput: ChatPracticeRouterInput = router
        if (chatPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        chatPracticeRouterInput = null
        chatPracticeRouterInput.openWatchVideo(watchVideoId, showFavorites)
    }
    fun displayCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit {
        val chatMessageAdapter: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter = null
        chatMessageAdapter.setCurrentPlaybackSpeed(speed)
    }
    fun displayStopPlayingAllRecordingsExcluding(excludingIndex: Int): Unit {
        val chatMessageAdapter: ChatMessageAdapter = chatMessageAdapter
        if (chatMessageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter")
        chatMessageAdapter = null
        val itemCount: Int = chatMessageAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val findViewHolderForAdapterPosition: Any = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i)
        val stopPlayingChatItemViewHolder: StopPlayingChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.StopPlayingChatItemViewHolder ? (ChatMessageAdapter.StopPlayingChatItemViewHolder) findViewHolderForAdapterPosition : null
        if (stopPlayingChatItemViewHolder != null) {
        stopPlayingChatItemViewHolder.stopPlaying(excludingIndex)
    }
    fun displayStopIntonationAudio(): Unit {
        val activityChatPracticeBinding: ActivityChatPracticeBinding = binding
        if (activityChatPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatPracticeBinding = null
        val chatUserInputControlsViewBinding: ChatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView
        chatUserInputControlsViewBinding.sampleIntonationPlayer.stopAudio()
        chatUserInputControlsViewBinding.userIntonationPlayer.stopAudio()
    }
}
