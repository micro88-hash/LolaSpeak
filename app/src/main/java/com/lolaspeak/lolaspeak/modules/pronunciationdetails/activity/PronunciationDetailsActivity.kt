package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity

import android.content.res.Resources
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.view.get
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SliderLayoutManager
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationDetailsBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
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
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlin.math.min
import com.lolaspeak.lolaspeak.networking.OfflineMode

class PronunciationDetailsActivity : LocalizedActivity(), PronunciationDetailsActivityInput {

    private lateinit var interactor: PronunciationDetailsInteractorInput
    private lateinit var router: PronunciationDetailsRouterInput
    private lateinit var binding: ActivityPronunciationDetailsBinding
    private lateinit var wordsAdapter: PronunciationWordsAdapter
    private lateinit var symbolsAdapter: PronunciationSymbolsAdapter

    private var textToSpeech: TextToSpeech? = null
    private var mainHandler = Handler(Looper.getMainLooper())
    private var symbolAudioPlayer: ExoPlayer? = null
    private var symbolWatchCoverPlayer: ExoPlayer? = null

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val packId = result.data!!.getIntExtra(
                    WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA,
                    0
                )
                val collectionKind = result.data!!.getSerializableExtra(
                    WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA
                ) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.addToFavorites(collectionKind, packId)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPronunciationDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        PronunciationDetailsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: PronunciationDetailsInteractorInput,
        router: PronunciationDetailsRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }
        textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                showStopButton()
            }

            override fun onDone(utteranceId: String?) {
                showPlayButton()
            }

            override fun onError(utteranceId: String?) {
                showPlayButton()
            }

            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                super.onStop(utteranceId, interrupted)
                showPlayButton()
            }
        })

        val normalBackground = BackgroundFactory.segmentedProgressNormal(this)
        val currentBackground = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(normalBackground)
        binding.segmentedProgressBar.setCurrentBackground(currentBackground)
        binding.segmentedProgressBar.setPassedBackground(currentBackground)

        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.phraseTextView.setWordClickListener { _, index ->
            interactor.setCurrentWordByTextClick(index)
        }

        (binding.wordsPager.getChildAt(0) as RecyclerView).overScrollMode = View.OVER_SCROLL_NEVER
        val pageTransformer = CompositePageTransformer()
        pageTransformer.addTransformer(
            MarginPageTransformer((16 * Resources.getSystem().displayMetrics.density).toInt())
        )
        pageTransformer.addTransformer { page, position ->
            page.alpha = 1f - (min(1f, abs(position)) * 0.7f)
        }
        binding.wordsPager.setPageTransformer(pageTransformer)
        binding.wordsPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                interactor.stopSymbolAudio()
                interactor.stopCurrentWordSound()
                interactor.setCurrentWordIndex(position)
            }
        })
        binding.prevWordButton.setOnClickListener {
            binding.wordsPager.currentItem = binding.wordsPager.currentItem - 1
        }
        binding.nextWordButton.setOnClickListener {
            binding.wordsPager.currentItem = binding.wordsPager.currentItem + 1
        }

        val sidePadding = (getFullScreenSize().width / 2) - UIHelper.dip2px(this, 36f)
        binding.symbolsRecyclerView.setPadding(sidePadding, 0, sidePadding, 0)
        binding.symbolsRecyclerView.layoutManager = SliderLayoutManager(this) { index ->
            binding.symbolsRecyclerView.performHapticFeedback()
            interactor.stopSymbolAudio()
            interactor.setCurrentSymbolIndex(index)
        }
        symbolsAdapter = PronunciationSymbolsAdapter { index ->
            binding.symbolsRecyclerView.smoothScrollToPosition(index)
        }
        binding.symbolsRecyclerView.adapter = symbolsAdapter
        symbolsAdapter.setData(ArrayList())

        binding.nextButton.setOnClickListener {
            interactor.requestNextWord()
        }
        binding.symbolSoundButtonPlay.setOnClickListener {
            interactor.playSymbolAudio()
        }
        binding.symbolSoundButtonStop.setOnClickListener {
            interactor.stopSymbolAudio()
        }

        symbolAudioPlayer = ExoPlayer.Builder(this).build()
        symbolAudioPlayer!!.addListener(object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    displaySymbolSoundButtonPlay()
                }
            }
        })

        binding.symbolWatchButtonContainer.setOnClickListener {
            interactor.openSymbolWatchVideo()
        }
        symbolWatchCoverPlayer = ExoPlayer.Builder(this).build()
        symbolWatchCoverPlayer?.setVideoTextureView(binding.symbolWatchTextureView)
        symbolWatchCoverPlayer?.repeatMode = Player.REPEAT_MODE_ONE
        symbolWatchCoverPlayer?.volume = 0f
        symbolWatchCoverPlayer?.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                if (isPlaying) {
                    binding.symbolWatchButtonCover.visibility = View.GONE
                }
            }
        })
    }

    private fun showPlayButton() {
        mainHandler.post {
            for (i in 0 until wordsAdapter.itemCount) {
                getWordViewHolder(i)?.showPlayButton()
            }
        }
    }

    private fun showStopButton() {
        mainHandler.post {
            getWordViewHolder(binding.wordsPager.currentItem)?.showStopButton()
        }
    }

    private fun getWordViewHolder(position: Int): PronunciationWordsAdapter.ViewHolder? {
        val recyclerView = binding.wordsPager[0] as RecyclerView
        val holder = recyclerView.findViewHolderForAdapterPosition(position)
        return holder as? PronunciationWordsAdapter.ViewHolder
    }

    override fun onDestroy() {
        super.onDestroy()
        interactor.stopSymbolAudio()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        symbolAudioPlayer?.stop()
        symbolAudioPlayer?.release()
        symbolAudioPlayer = null
        symbolWatchCoverPlayer?.stop()
        symbolWatchCoverPlayer?.release()
        symbolWatchCoverPlayer = null
    }

    override fun close() {
        router.close()
    }

    override fun displayScrollProgress(progress: Int) {
        binding.segmentedProgressBar.performHapticFeedback()
        binding.segmentedProgressBar.setProgress(progress)
    }

    override fun displayNextWord() {
        binding.wordsPager.currentItem = binding.wordsPager.currentItem + 1
    }

    override fun displayWordByIndex(index: Int) {
        binding.wordsPager.currentItem = index
    }

    override fun textToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun stopTextToSpeech() {
        textToSpeech?.stop()
    }

    override fun displayPhraseText(phraseText: String) {
        binding.phraseTextView.text = phraseText
    }

    override fun displayWords(words: List<PronunciationDetailsItem>) {
        binding.wordsPager.offscreenPageLimit = words.size
        wordsAdapter = PronunciationWordsAdapter(
            words,
            { interactor.playCurrentWordSound() },
            { interactor.stopCurrentWordSound() },
            { interactor.requestWordsCollectionSelector() }
        )
        binding.wordsPager.adapter = wordsAdapter
        binding.segmentedProgressBar.initialize(words.size)
    }

    override fun displayPhraseTextSelectedWord(startIndex: Int, endIndex: Int) {
        val spannable = SpannableString(binding.phraseTextView.text.toString())
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)),
            startIndex,
            endIndex,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        binding.phraseTextView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displaySymbols(symbols: List<TranscriptionElementItem>) {
        symbolsAdapter.setData(ArrayList(symbols))
        interactor.stopSymbolAudio()
        interactor.setCurrentSymbolIndex(0)
        binding.symbolsRecyclerView.post {
            binding.symbolsRecyclerView.smoothScrollToPosition(0)
        }
    }

    override fun displaySymbolSoundButtonPlay() {
        binding.symbolSoundButtonPlay.visibility = View.VISIBLE
        binding.symbolSoundButtonStop.visibility = View.GONE
    }

    override fun displaySymbolSoundButtonStop() {
        binding.symbolSoundButtonStop.visibility = View.VISIBLE
        binding.symbolSoundButtonPlay.visibility = View.GONE
    }

    override fun displaySymbolAudioPlay(audio: String) {
        val mediaItem = MediaItem.fromUri(Uri.parse(audio))
        symbolAudioPlayer?.setMediaItem(mediaItem)
        symbolAudioPlayer?.prepare()
        symbolAudioPlayer?.play()
    }

    override fun displaySymbolAudioStop() {
        symbolAudioPlayer?.stop()
    }

    override fun displaySymbolWatchButton(imageCover: String, videoCover: String) {
        binding.symbolWatchButtonCover.visibility = View.VISIBLE
        DownloadImageTask(binding.symbolWatchButtonCover).execute(imageCover, false) {
            binding.symbolWatchButtonContainer.visibility = View.VISIBLE
        }
        if (videoCover.isNotEmpty() && !OfflineMode.isRemoteUrl(videoCover)) {
            val mediaItem = MediaItem.fromUri(Uri.parse(videoCover))
            symbolWatchCoverPlayer?.setMediaItem(mediaItem)
            symbolWatchCoverPlayer?.prepare()
            symbolWatchCoverPlayer?.play()
        }
    }

    override fun hideSymbolWatchButton() {
        binding.symbolWatchButtonContainer.visibility = View.INVISIBLE
        binding.symbolWatchButtonCover.setImageResource(R.color.transparent)
        symbolWatchCoverPlayer?.stop()
    }

    override fun displaySymbolWatchVideo(watchVideoId: Int) {
        router.openSymbolWatchVideo(watchVideoId)
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayWordAddedNotification(word: String) {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(3000L)
            .title(getString(R.string.words_collections_adding_word_success, word))
            .show()
    }

    companion object {
        const val PHRASE_TEXT_EXTRA = "PHRASE_TEXT_EXTRA"
        const val PHRASE_ID_EXTRA = "PHRASE_ID_EXTRA"
        const val TRANSCRIPTION_EXTRA = "TRANSCRIPTION_EXTRA"
        const val PRONUNCIATION_RESULTS_EXTRA = "PRONUNCIATION_RESULTS_EXTRA"
        const val SENSITIVITY_EXTRA = "SENSITIVITY_EXTRA"
        const val TRANSCRIPTION_ELEMENTS_EXTRA = "TRANSCRIPTION_ELEMENTS_EXTRA"
    }
}
