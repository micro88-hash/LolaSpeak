package com.lolaspeak.lolaspeak.modules.pronunciation.activity

import android.animation.Animator
import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import android.widget.ImageButton
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewGroupKt
import androidx.lifecycle.LifecycleOwnerKt
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieAnimationView
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewGroupExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.PronunciationConfigurator
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.skydoves.balloon.BalloonAlign
import java.io.Serializable
import java.util.ArrayList
import java.util.List
import java.util.Locale
import java.util.UUID
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
import kotlinx.coroutines.BuildersKt
class PronunciationActivity : LocalizedActivity implements PronunciationActivityInput {
    private var d2: ,
    private var k: ,
    private val COMPLETED_PHRASES_COUNT_EXTRA: String
    private val EPISODE_ID_EXTRA: String
    private val IS_AI_CONTENT_EXTRA: String
    private val PACK_ID_EXTRA: String
    private val PROGRESS_ANIMATION_DURATION: Int
    private val PRONUNCIATION_SCORE_EXTRA: String
    private val UNIT_ID_EXTRA: String
    private var adapter: PronunciationPhrasesAdapter
    private var binding: ActivityPronunciationBinding
    private var congratulationAudioPlayer: MediaPlayer
    private val congratulationHandler: Handler
    private var gradientButtonBackground: Drawable
    private var interactor: PronunciationInteractorInput
    private var micAnimationAmplitude: Boolean
    private var player: ExoPlayer
    private val requestPermissionLauncher: ActivityResultLauncher<String>
    private var router: PronunciationRouterInput
    private var scale: Animation
    private var speechAnimationActive: Boolean
    private var textToSpeech: TextToSpeech
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    private var yellowButtonBackground: Drawable
    fun PronunciationActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<String> = registerForActivityResult(ActivityResultContracts.RequestPermission(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        PronunciationActivity.requestPermissionLauncher$lambda$0(PronunciationActivity.this, ((Boolean) obj).booleanValue())
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        requestPermissionLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        PronunciationActivity.wordsCollectionSelectorLauncher$lambda$0(PronunciationActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult2
        congratulationHandler = Handler(Looper.getMainLooper())
    }
    fun getViewHolder(position: Int): ViewHolder {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val phrasePager: ViewPager2 = activityPronunciationBinding.phrasePager
        Intrinsics.checkNotNullExpressionValue(phrasePager, "phrasePager")
        val view: View = ViewGroupKt.get(phrasePager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof PronunciationPhrasesAdapter.ViewHolder) {
        return (PronunciationPhrasesAdapter.ViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun displayRecognitionPhrase(phrase: String, indices: List<WordIndex>): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewHolder: ViewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem())
        if (viewHolder != null) {
        viewHolder.setRecognitionPhrase(phrase, indices)
    }
    fun displayFavoritesAdd(phraseId: Int, phraseText: String, translation: String, wordsAddedSource: FavoritesWordsAddedSource, packId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val pronunciationRouterInput: PronunciationRouterInput = router
        if (pronunciationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationRouterInput = null
        pronunciationRouterInput.openFavoritesAdd(phraseId, phraseText, translation, wordsAddedSource, packId, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun displayWordsCollectionSelector(): Unit {
        val pronunciationRouterInput: PronunciationRouterInput = router
        if (pronunciationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationRouterInput = null
        pronunciationRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun stopVideo(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
    }
    fun playVideo(coverVideo: String): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewHolder: ViewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem())
        val videoTexture: TextureView = viewHolder != null ? viewHolder.getVideoTexture() : null
        if (videoTexture != null) {
        videoTexture.setVisibility(0)
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setVideoTextureView(videoTexture)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.setMediaItem(MediaItem.fromUri(Uri.parse(coverVideo)))
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.prepare()
        val exoPlayer4: ExoPlayer = player
        if (exoPlayer4 != null) {
        exoPlayer4.play()
    }
    fun playLocalVideo(index: Int): Unit {
        val uri: String = Uri.Builder().scheme("android.resource").path(String.valueOf(index % 2 == 0 ? R.raw.video_mouth_even : R.raw.video_mouth_odd)).build().toString()
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)")
        playVideo(uri)
    }
    fun displayTapAndSpeakTooltip(): Unit {
        val pronunciationActivity: PronunciationActivity = this
        val pronunciationActivity2: PronunciationActivity = this
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val recordButton: ImageButton = activityPronunciationBinding.recordButton
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton")
        ModalTextTooltip(pronunciationActivity, pronunciationActivity2, recordButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_pronunciation_tooltips_mic_tooltip).show()
    }
    fun displayFirstResultTooltips(): Unit {
        launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, PronunciationActivity$displayFirstResultTooltips$1(this, null), 3, null)
    }
    fun displaySecondPhraseTooltips(translationsEnabled: Boolean): Unit {
        launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, PronunciationActivity$displaySecondPhraseTooltips$1(this, translationsEnabled, null), 3, null)
    }
    fun displayReplayButtonTooltip(): Unit {
        val pronunciationActivity: PronunciationActivity = this
        val pronunciationActivity2: PronunciationActivity = this
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val replayButtonPlay: ImageButton = activityPronunciationBinding.replayButtonPlay
        Intrinsics.checkNotNullExpressionValue(replayButtonPlay, "replayButtonPlay")
        ModalTextTooltip(pronunciationActivity, pronunciationActivity2, replayButtonPlay, BalloonAlign.END, 200, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_pronunciation_tooltips_listen_record_tooltip).show()
    }
    fun releaseResources(): Unit {
        val itemCount: Int = adapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: ViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.releaseResources()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = textToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        textToSpeech = null
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        player = null
        stopCongratulation()
    }
    fun close(): Unit {
        val pronunciationRouterInput: PronunciationRouterInput = router
        if (pronunciationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationRouterInput = null
        pronunciationRouterInput.close()
    }
    fun displayPhases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean): Unit {
        val pronunciationPhrasesAdapter: PronunciationPhrasesAdapter = PronunciationPhrasesAdapter(phrases, translationsEnabled)
        adapter = pronunciationPhrasesAdapter
        pronunciationPhrasesAdapter.setOnFavoritesClicked(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPhases$lambda$0
        displayPhases$lambda$0 = PronunciationActivity.displayPhases$lambda$0(PronunciationActivity.this)
        return displayPhases$lambda$0
        })
        adapter.setOnNativeSpeakerNormal(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPhases$lambda$1
        displayPhases$lambda$1 = PronunciationActivity.displayPhases$lambda$1(PronunciationActivity.this)
        return displayPhases$lambda$1
        })
        adapter.setOnNativeSpeakerSlow(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPhases$lambda$2
        displayPhases$lambda$2 = PronunciationActivity.displayPhases$lambda$2(PronunciationActivity.this)
        return displayPhases$lambda$2
        })
        adapter.setOnTranslationViewed(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPhases$lambda$3
        displayPhases$lambda$3 = PronunciationActivity.displayPhases$lambda$3(PronunciationActivity.this)
        return displayPhases$lambda$3
        })
        adapter.setOnWordClicked(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayPhases$lambda$4
        displayPhases$lambda$4 = PronunciationActivity.displayPhases$lambda$4(PronunciationActivity.this, (String) obj)
        return displayPhases$lambda$4
        })
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.phrasePager.setAdapter(adapter)
        val activityPronunciationBinding2: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding2 = null
        val segmentedProgressBar: SegmentedProgressBar = activityPronunciationBinding2.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        SegmentedProgressBar.initialize$default(segmentedProgressBar, phrases.size(), 0, 2, null)
    }
    private var pronunciationInteractorInput: PronunciationInteractorInput
    private var pronunciationInteractorInput: PronunciationInteractorInput
    private var pronunciationInteractorInput: PronunciationInteractorInput
    private var pronunciationInteractorInput: PronunciationInteractorInput
    private var pronunciationInteractorInput: PronunciationInteractorInput
    fun stopNativeSpeakerPlayer(): Unit {
        val itemCount: Int = adapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: ViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.stopAudioPlayer()
    }
    fun displayRecognitionResult(recognitionResult: ProcessedPronunciationResult): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewHolder: ViewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem())
        if (viewHolder != null) {
        viewHolder.setTranscriptionResult(recognitionResult)
    }
    fun displayInitialState(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val recordButton: ImageButton = activityPronunciationBinding.recordButton
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton")
        ViewExtKt.performHapticFeedback(recordButton)
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation()
        activityPronunciationBinding.micAnimation.setVisibility(4)
        activityPronunciationBinding.recordButton.setImageResource(R.drawable.ic_mic)
        activityPronunciationBinding.recordButton.setBackground(yellowButtonBackground)
        activityPronunciationBinding.recordButtonProgress.setVisibility(4)
        setPronunciationCardSoundsEnabled(true)
        val nextButton: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        ViewGroupExtKt.setGroupEnabled(nextButton, false)
        activityPronunciationBinding.prevButton.setEnabled(true)
    }
    fun displayStoppedState(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val recordButton: ImageButton = activityPronunciationBinding.recordButton
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton")
        ViewExtKt.performHapticFeedback(recordButton)
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation()
        activityPronunciationBinding.micAnimation.setVisibility(4)
        activityPronunciationBinding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black)
        activityPronunciationBinding.recordButton.setBackground(gradientButtonBackground)
        activityPronunciationBinding.recordButtonProgress.setVisibility(4)
        setPronunciationCardSoundsEnabled(true)
        val nextButton: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        ViewGroupExtKt.setGroupEnabled(nextButton, true)
        activityPronunciationBinding.prevButton.setEnabled(true)
    }
    fun setPronunciationCardSoundsEnabled(value: Boolean): Unit {
        TextToSpeech textToSpeech
        val itemCount: Int = adapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: ViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.setPronunciationCardSoundsEnabled(value)
        if (value || (textToSpeech = textToSpeech) == null) {
        return
        textToSpeech.stop()
    }
    fun setActivityResult(pronunciationScore: Int, completedCount: Int): Unit {
        val intent: Intent = Intent()
        intent.putExtra("PRONUNCIATION_SCORE_EXTRA", pronunciationScore)
        intent.putExtra(COMPLETED_PHRASES_COUNT_EXTRA, completedCount)
        setResult(-1, intent)
    }
    fun displayScrollProgress(progress: Int): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.segmentedProgressBar.setProgress(progress)
    }
    fun displayNextPhrase(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewPager2: ViewPager2 = activityPronunciationBinding.phrasePager
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1)
    }
    fun displayPrevPhrase(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.phrasePager.setCurrentItem(r1.getCurrentItem() - 1)
    }
    fun displayNextButtonText(isLast: Boolean): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = null
        if (isLast) {
        val activityPronunciationBinding2: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationBinding = activityPronunciationBinding2
        activityPronunciationBinding.nextButtonText.setText(R.string.screen_practice_modal_exit_button_close)
        return
        val activityPronunciationBinding3: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationBinding = activityPronunciationBinding3
        activityPronunciationBinding.nextButtonText.setText(R.string.screen_practice_guide_control_next)
    }
    fun displayBottomButtons(isFirst: Boolean): Unit {
        val dip2px: Int = UIHelper.dip2px(this, 10.0f)
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        if (isFirst) {
        val nextButton: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        val frameLayout: FrameLayout = nextButton
        val layoutParams: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        layoutParams3.startToStart = activityPronunciationBinding.bottomButtonsContainer.getId()
        layoutParams3.setMarginStart(0)
        frameLayout.setLayoutParams(layoutParams2)
        activityPronunciationBinding.prevButton.setAlpha(0.0f)
        val prevButton: FrameLayout = activityPronunciationBinding.prevButton
        Intrinsics.checkNotNullExpressionValue(prevButton, "prevButton")
        val frameLayout2: FrameLayout = prevButton
        val layoutParams4: LayoutParams = frameLayout2.getLayoutParams()
        if (layoutParams4 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams5: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams4
        val layoutParams6: LayoutParams = layoutParams5
        layoutParams6.endToEnd = activityPronunciationBinding.bottomButtonsContainer.getId()
        layoutParams6.setMarginEnd(0)
        frameLayout2.setLayoutParams(layoutParams5)
        return
        val nextButton2: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton2, "nextButton")
        val frameLayout3: FrameLayout = nextButton2
        val layoutParams7: LayoutParams = frameLayout3.getLayoutParams()
        if (layoutParams7 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams8: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams7
        val layoutParams9: LayoutParams = layoutParams8
        layoutParams9.startToStart = activityPronunciationBinding.bottomButtonsGuideLine.getId()
        layoutParams9.setMarginStart(dip2px)
        frameLayout3.setLayoutParams(layoutParams8)
        activityPronunciationBinding.prevButton.setAlpha(1.0f)
        val prevButton2: FrameLayout = activityPronunciationBinding.prevButton
        Intrinsics.checkNotNullExpressionValue(prevButton2, "prevButton")
        val frameLayout4: FrameLayout = prevButton2
        val layoutParams10: LayoutParams = frameLayout4.getLayoutParams()
        if (layoutParams10 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams11: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams10
        val layoutParams12: LayoutParams = layoutParams11
        layoutParams12.endToEnd = activityPronunciationBinding.bottomButtonsGuideLine.getId()
        layoutParams12.setMarginEnd(dip2px)
        frameLayout4.setLayoutParams(layoutParams11)
    }
    fun textToSpeech(word: String): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(word, 0, null, UUID.randomUUID().toString())
    }
    fun displayCongratulation(progressDelta: Int): Unit {
        val j: Long = (progressDelta * 1500) / 100
        congratulationHandler.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        PronunciationActivity.displayCongratulation$lambda$0(PronunciationActivity.this)
        }, j)
        congratulationHandler.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        PronunciationActivity.displayCongratulation$lambda$1(PronunciationActivity.this)
        }, j + 200)
    }
    private var create: MediaPlayer
    private var mediaPlayer: MediaPlayer
    private var activityPronunciationBinding: ActivityPronunciationBinding
    private var activityPronunciationBinding2: ActivityPronunciationBinding
    private var activityPronunciationBinding3: ActivityPronunciationBinding
    fun displayIssueReportModal(phraseId: Int): Unit {
        val pronunciationRouterInput: PronunciationRouterInput = router
        if (pronunciationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationRouterInput = null
        pronunciationRouterInput.openIssueReportModal(phraseId)
    }
    fun displayDifficulty(isBeginnerModel: Boolean): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        if (isBeginnerModel) {
        activityPronunciationBinding.regularDifficultyView.setTextColor(getColor(R.color.interface_int02))
        val pronunciationActivity: PronunciationActivity = this
        activityPronunciationBinding.regularDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemSelected(pronunciationActivity, 16.0f, 1.0f))
        activityPronunciationBinding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int03))
        activityPronunciationBinding.advancedDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemNormal(pronunciationActivity, 16.0f, 1.0f))
        return
        activityPronunciationBinding.regularDifficultyView.setTextColor(getColor(R.color.interface_int03))
        val pronunciationActivity2: PronunciationActivity = this
        activityPronunciationBinding.regularDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemNormal(pronunciationActivity2, 16.0f, 1.0f))
        activityPronunciationBinding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int02))
        activityPronunciationBinding.advancedDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemSelected(pronunciationActivity2, 16.0f, 1.0f))
    }
    fun displayRecordingState(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val recordButton: ImageButton = activityPronunciationBinding.recordButton
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton")
        ViewExtKt.performHapticFeedback(recordButton)
        activityPronunciationBinding.scalingAmplitudeCirclesView.startAnimation()
        activityPronunciationBinding.micAnimation.setVisibility(0)
        activityPronunciationBinding.recordButton.setImageResource(R.color.transparent)
        activityPronunciationBinding.recordButton.setBackground(gradientButtonBackground)
        activityPronunciationBinding.recordButtonProgress.setVisibility(4)
        setPronunciationCardSoundsEnabled(false)
        hideResults()
        val nextButton: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        ViewGroupExtKt.setGroupEnabled(nextButton, false)
        activityPronunciationBinding.prevButton.setEnabled(false)
    }
    fun hideResults(): Unit {
        hideReplayButtonPlay()
        hideReplayButtonStop()
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewHolder: ViewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem())
        if (viewHolder != null) {
        viewHolder.clearTranscriptionFormatting()
    }
    fun displayRecognitionState(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val recordButton: ImageButton = activityPronunciationBinding.recordButton
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton")
        ViewExtKt.performHapticFeedback(recordButton)
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation()
        activityPronunciationBinding.micAnimation.setVisibility(4)
        activityPronunciationBinding.recordButton.setImageResource(R.color.transparent)
        activityPronunciationBinding.recordButton.setBackground(gradientButtonBackground)
        activityPronunciationBinding.recordButtonProgress.setVisibility(0)
        clearRecognitionPhraseFormatting()
        val nextButton: FrameLayout = activityPronunciationBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        ViewGroupExtKt.setGroupEnabled(nextButton, false)
        activityPronunciationBinding.prevButton.setEnabled(false)
    }
    fun clearRecognitionPhraseFormatting(): Unit {
        val itemCount: Int = adapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: ViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.clearRecognitionPhraseFormatting()
    }
    fun displayScoreResult(score: Int, previousScore: Int): Unit {
        val abs: Int = (Math.abs(score - previousScore) * 1500) / 100
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        val viewHolder: ViewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem())
        if (viewHolder != null) {
        viewHolder.showPronunciationProgress(score, abs)
    }
    fun displayUserIsSpeaking(value: Boolean): Unit {
        speechAnimationActive = value
        if (!value || micAnimationAmplitude) {
        return
        micAnimationAmplitude = true
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        val activityPronunciationBinding2: ActivityPronunciationBinding = null
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.micAnimation.setAnimation("Amplitude_Black.json")
        val activityPronunciationBinding3: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationBinding2 = activityPronunciationBinding3
        activityPronunciationBinding2.micAnimation.playAnimation()
    }
    fun displayUserSpeechAmplitude(value: Int): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.scalingAmplitudeCirclesView.setAmplitude(value)
    }
    fun displayReplayButtonPlay(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.replayButtonPlay.setVisibility(0)
    }
    fun hideReplayButtonPlay(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.replayButtonPlay.setVisibility(8)
    }
    fun displayReplayButtonStop(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.replayButtonStop.setVisibility(0)
    }
    fun hideReplayButtonStop(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.replayButtonStop.setVisibility(8)
    }
    fun showLoader(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.loader.setVisibility(0)
    }
    fun hideLoader(): Unit {
        val activityPronunciationBinding: ActivityPronunciationBinding = binding
        if (activityPronunciationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationBinding = null
        activityPronunciationBinding.loader.setVisibility(8)
    }
}
