package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity

import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.view.ViewGroupKt
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.components.SliderLayoutManager
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationDetailsBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.PronunciationDetailsConfigurator
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationSymbolsAdapter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.io.Serializable
import java.util.ArrayList
import java.util.List
import java.util.Locale
import java.util.UUID
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class PronunciationDetailsActivity : LocalizedActivity implements PronunciationDetailsActivityInput {
    private var k: ,
    private val PHRASE_TEXT_EXTRA: String
    private val PRONUNCIATION_RESULTS_EXTRA: String
    private val SENSITIVITY_EXTRA: String
    private val TRANSCRIPTION_ELEMENTS_EXTRA: String
    private val TRANSCRIPTION_EXTRA: String
    private var binding: ActivityPronunciationDetailsBinding
    private var interactor: PronunciationDetailsInteractorInput
    private var mainHandler: Handler
    private var router: PronunciationDetailsRouterInput
    private var symbolAudioPlayer: ExoPlayer
    private var symbolWatchCoverPlayer: ExoPlayer
    private var symbolsAdapter: PronunciationSymbolsAdapter
    private var textToSpeech: TextToSpeech
    private var wordsAdapter: PronunciationWordsAdapter
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    fun PronunciationDetailsActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        PronunciationDetailsActivity.wordsCollectionSelectorLauncher$lambda$0(PronunciationDetailsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult
    }
    fun showPlayButton(): Unit {
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        PronunciationDetailsActivity.showPlayButton$lambda$0(PronunciationDetailsActivity.this)
        })
    }
    fun showStopButton(): Unit {
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        PronunciationDetailsActivity.showStopButton$lambda$0(PronunciationDetailsActivity.this)
        })
    }
    private var activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding
    private var wordViewHolder: ViewHolder
    fun getWordViewHolder(position: Int): ViewHolder {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        val wordsPager: ViewPager2 = activityPronunciationDetailsBinding.wordsPager
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager")
        val view: View = ViewGroupKt.get(wordsPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof PronunciationWordsAdapter.ViewHolder) {
        return (PronunciationWordsAdapter.ViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val pronunciationDetailsInteractorInput: PronunciationDetailsInteractorInput = interactor
        if (pronunciationDetailsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        pronunciationDetailsInteractorInput = null
        pronunciationDetailsInteractorInput.stopSymbolAudio()
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = textToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        textToSpeech = null
        val exoPlayer: ExoPlayer = symbolAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = symbolAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        symbolAudioPlayer = null
        val exoPlayer3: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.stop()
        val exoPlayer4: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer4 != null) {
        exoPlayer4.release()
        symbolWatchCoverPlayer = null
    }
    fun close(): Unit {
        val pronunciationDetailsRouterInput: PronunciationDetailsRouterInput = router
        if (pronunciationDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationDetailsRouterInput = null
        pronunciationDetailsRouterInput.close()
    }
    fun displayScrollProgress(progress: Int): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        val segmentedProgressBar: SegmentedProgressBar = activityPronunciationDetailsBinding.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        ViewExtKt.performHapticFeedback(segmentedProgressBar)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        activityPronunciationDetailsBinding2.segmentedProgressBar.setProgress(progress)
    }
    fun displayNextWord(): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        val viewPager2: ViewPager2 = activityPronunciationDetailsBinding.wordsPager
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1)
    }
    fun displayWordByIndex(index: Int): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.wordsPager.setCurrentItem(index)
    }
    fun textToSpeech(word: String): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(word, 0, null, UUID.randomUUID().toString())
    }
    fun stopTextToSpeech(): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
    }
    fun displayPhraseText(phraseText: String): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.phraseTextView.setText(phraseText)
    }
    fun displayWords(words: List<PronunciationDetailsItem>): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.wordsPager.setOffscreenPageLimit(words.size())
        wordsAdapter = PronunciationWordsAdapter(words, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayWords$lambda$0
        displayWords$lambda$0 = PronunciationDetailsActivity.displayWords$lambda$0(PronunciationDetailsActivity.this)
        return displayWords$lambda$0
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayWords$lambda$1
        displayWords$lambda$1 = PronunciationDetailsActivity.displayWords$lambda$1(PronunciationDetailsActivity.this)
        return displayWords$lambda$1
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayWords$lambda$2
        displayWords$lambda$2 = PronunciationDetailsActivity.displayWords$lambda$2(PronunciationDetailsActivity.this)
        return displayWords$lambda$2
        })
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding2 = null
        val viewPager2: ViewPager2 = activityPronunciationDetailsBinding2.wordsPager
        val pronunciationWordsAdapter: PronunciationWordsAdapter = wordsAdapter
        if (pronunciationWordsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter")
        pronunciationWordsAdapter = null
        viewPager2.setAdapter(pronunciationWordsAdapter)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding3 = null
        val segmentedProgressBar: SegmentedProgressBar = activityPronunciationDetailsBinding3.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        SegmentedProgressBar.initialize$default(segmentedProgressBar, words.size(), 0, 2, null)
    }
    private var pronunciationDetailsInteractorInput: PronunciationDetailsInteractorInput
    private var pronunciationDetailsInteractorInput: PronunciationDetailsInteractorInput
    private var pronunciationDetailsInteractorInput: PronunciationDetailsInteractorInput
    fun displayPhraseTextSelectedWord(startIndex: Int, endIndex: Int): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        val spannableString: SpannableString = SpannableString(activityPronunciationDetailsBinding.phraseTextView.getText().toString())
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)), startIndex, endIndex, 33)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        activityPronunciationDetailsBinding2.phraseTextView.setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun displaySymbols(symbols: List<TranscriptionElementItem>): Unit {
        val pronunciationSymbolsAdapter: PronunciationSymbolsAdapter = symbolsAdapter
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = null
        if (pronunciationSymbolsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("symbolsAdapter")
        pronunciationSymbolsAdapter = null
        pronunciationSymbolsAdapter.setData(ArrayList<>(symbols))
        val pronunciationDetailsInteractorInput: PronunciationDetailsInteractorInput = interactor
        if (pronunciationDetailsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        pronunciationDetailsInteractorInput = null
        pronunciationDetailsInteractorInput.stopSymbolAudio()
        val pronunciationDetailsInteractorInput2: PronunciationDetailsInteractorInput = interactor
        if (pronunciationDetailsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        pronunciationDetailsInteractorInput2 = null
        pronunciationDetailsInteractorInput2.setCurrentSymbolIndex(0)
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding = activityPronunciationDetailsBinding2
        activityPronunciationDetailsBinding.symbolsRecyclerView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        PronunciationDetailsActivity.displaySymbols$lambda$0(PronunciationDetailsActivity.this)
        })
    }
    private var activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding
    fun displaySymbolSoundButtonPlay(): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.symbolSoundButtonPlay.setVisibility(0)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        activityPronunciationDetailsBinding2.symbolSoundButtonStop.setVisibility(8)
    }
    fun displaySymbolSoundButtonStop(): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.symbolSoundButtonStop.setVisibility(0)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        activityPronunciationDetailsBinding2.symbolSoundButtonPlay.setVisibility(8)
    }
    fun displaySymbolAudioPlay(audio: String): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(audio))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = symbolAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = symbolAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = symbolAudioPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
    fun displaySymbolAudioStop(): Unit {
        val exoPlayer: ExoPlayer = symbolAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
    }
    fun displaySymbolWatchButton(imageCover: String, videoCover: String): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.symbolWatchButtonCover.setVisibility(0)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        val symbolWatchButtonCover: ImageView = activityPronunciationDetailsBinding2.symbolWatchButtonCover
        Intrinsics.checkNotNullExpressionValue(symbolWatchButtonCover, "symbolWatchButtonCover")
        DownloadImageTask(symbolWatchButtonCover).execute(imageCover, false, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displaySymbolWatchButton$lambda$0
        displaySymbolWatchButton$lambda$0 = PronunciationDetailsActivity.displaySymbolWatchButton$lambda$0(PronunciationDetailsActivity.this)
        return displaySymbolWatchButton$lambda$0
        })
        if (videoCover.length() > 0) {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(videoCover))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
    private var activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding
    fun hideSymbolWatchButton(): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        val activityPronunciationDetailsBinding2: ActivityPronunciationDetailsBinding = null
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.symbolWatchButtonContainer.setVisibility(4)
        val activityPronunciationDetailsBinding3: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3
        activityPronunciationDetailsBinding2.symbolWatchButtonCover.setImageResource(R.color.transparent)
        val exoPlayer: ExoPlayer = symbolWatchCoverPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
    }
    fun displaySymbolWatchVideo(watchVideoId: Int): Unit {
        val pronunciationDetailsRouterInput: PronunciationDetailsRouterInput = router
        if (pronunciationDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationDetailsRouterInput = null
        pronunciationDetailsRouterInput.openSymbolWatchVideo(watchVideoId)
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityPronunciationDetailsBinding: ActivityPronunciationDetailsBinding = binding
        if (activityPronunciationDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPronunciationDetailsBinding = null
        activityPronunciationDetailsBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayWordsCollectionSelector(): Unit {
        val pronunciationDetailsRouterInput: PronunciationDetailsRouterInput = router
        if (pronunciationDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        pronunciationDetailsRouterInput = null
        pronunciationDetailsRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun displayWordAddedNotification(word: String): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
        val string: String = getString(R.string.words_collections_adding_word_success, Object[]{word})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        duration.title(string).show()
    }
}
