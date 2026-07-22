package com.lolaspeak.lolaspeak.modules.favoritesadd.activity

import android.content.res.Resources
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.get
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFavoritesAddBinding
import com.lolaspeak.lolaspeak.extensions.groupEnabled
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.FavoritesAddConfigurator
import com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter
import com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.router.FavoritesAddRouterInput
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlin.math.min

class FavoritesAddActivity : LocalizedActivity(), FavoritesAddActivityInput {

    private lateinit var interactor: FavoritesAddInteractorInput
    private lateinit var router: FavoritesAddRouterInput
    private lateinit var binding: ActivityFavoritesAddBinding
    private var wordsAdapter: FavoritesAddWordsAdapter? = null
    private var textToSpeech: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoritesAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        FavoritesAddConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: FavoritesAddInteractorInput, router: FavoritesAddRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }
        textToSpeech!!.setOnUtteranceProgressListener(
            object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                }

                override fun onDone(utteranceId: String?) {
                    textToSpeechFinished()
                }

                override fun onError(utteranceId: String?) {
                    textToSpeechFinished()
                }
            }
        )
        with(binding) {
            closeButton.setOnClickListener { interactor.close() }
            addButton.background = BackgroundFactory.primaryButton(this@FavoritesAddActivity)
            addButton.setOnClickListener {
                addButton.groupEnabled = false
                interactor.requestAdd()
            }
            removeButton.setOnClickListener {
                removeButton.isEnabled = false
                interactor.requestRemove()
            }
            phraseTextView.setWordClickListener { _, index ->
                interactor.setCurrentWordByTextClick(index)
            }
            (wordsPager.getChildAt(0) as RecyclerView).overScrollMode = View.OVER_SCROLL_NEVER
            val transformer = CompositePageTransformer()
            transformer.addTransformer(
                MarginPageTransformer((16 * Resources.getSystem().displayMetrics.density).toInt())
            )
            transformer.addTransformer { page, position ->
                page.alpha = 1f - min(1f, abs(position)) * 0.7f
            }
            wordsPager.setPageTransformer(transformer)
            wordsPager.registerOnPageChangeCallback(
                object : ViewPager2.OnPageChangeCallback() {
                    override fun onPageSelected(position: Int) {
                        super.onPageSelected(position)
                        interactor.setCurrentWordIndex(position)
                        wordsPager.performHapticFeedback()
                        if (position == 0) {
                            prevWordButton.visibility = View.INVISIBLE
                        } else {
                            prevWordButton.visibility = View.VISIBLE
                        }
                        val lastIndex = (wordsPager.adapter?.itemCount ?: 0) - 1
                        if (position == lastIndex) {
                            nextWordButton.visibility = View.INVISIBLE
                        } else {
                            nextWordButton.visibility = View.VISIBLE
                        }
                    }
                }
            )
            prevWordButton.setOnTouchListener(
                TouchClickListener(
                    this@FavoritesAddActivity,
                    { wordsPager.dispatchTouchEvent(it) },
                    { wordsPager.currentItem = wordsPager.currentItem - 1 }
                )
            )
            nextWordButton.setOnTouchListener(
                TouchClickListener(
                    this@FavoritesAddActivity,
                    { wordsPager.dispatchTouchEvent(it) },
                    { wordsPager.currentItem = wordsPager.currentItem + 1 }
                )
            )
        }
    }

    private fun textToSpeechFinished() {
        interactor.requestSpeechFinished()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayPlay(text: String) {
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun displayStop() {
        textToSpeech?.stop()
    }

    override fun displayAddRemoveButtons(isAdded: Boolean) {
        with(binding) {
            if (isAdded) {
                addButton.visibility = View.GONE
                removeButton.visibility = View.VISIBLE
                removeButton.isEnabled = true
            } else {
                removeButton.visibility = View.GONE
                addButton.visibility = View.VISIBLE
                addButton.groupEnabled = true
            }
        }
    }

    override fun displayWords(words: List<SentenceToWordsItem>, showTranslation: Boolean) {
        if (words.isNotEmpty()) {
            binding.wordsPager.offscreenPageLimit = words.size
        }
        wordsAdapter = FavoritesAddWordsAdapter(
            words,
            showTranslation,
            { interactor.requestPlay() },
            { interactor.requestStop() }
        )
        binding.wordsPager.adapter = wordsAdapter
    }

    override fun displayPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>) {
        val spannable = SpannableString(phraseText)
        for (item in selectableWordItems) {
            val colorRes = when (item.state) {
                SelectableWordItem.State.DISABLED -> R.color.interface_int04
                SelectableWordItem.State.NORMAL -> R.color.text_label03
                SelectableWordItem.State.SELECTED -> R.color.text_label01
            }
            if (item.startIndex >= 0 && item.endIndex <= phraseText.length) {
                try {
                    spannable.setSpan(
                        ForegroundColorSpan(ContextCompat.getColor(this, colorRes)),
                        item.startIndex,
                        item.endIndex,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    )
                } catch (_: Exception) {
                }
            }
        }
        binding.phraseTextView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displayWordCard(position: Int, isAdded: Boolean) {
        getWordViewHolder(position)?.setViewState(isAdded)
    }

    override fun displayPlayButtons() {
        val adapter = wordsAdapter
        if (adapter != null) {
            for (index in 0 until adapter.itemCount) {
                getWordViewHolder(index)?.showPlayButton()
            }
        }
    }

    override fun displayWordStopButton(position: Int) {
        getWordViewHolder(position)?.showStopButton()
    }

    override fun displayWordByIndex(position: Int) {
        binding.wordsPager.currentItem = position
    }

    private fun getWordViewHolder(position: Int): FavoritesAddWordsAdapter.ViewHolder? {
        val recyclerView = binding.wordsPager[0] as RecyclerView
        return recyclerView.findViewHolderForAdapterPosition(position) as? FavoritesAddWordsAdapter.ViewHolder
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
    }

    companion object {
        const val PHRASE_TEXT_EXTRA = "PHRASE_TEXT_EXTRA"
        const val PHRASE_TRANSLATION_EXTRA = "PHRASE_TRANSLATION_EXTRA"
        const val PHRASE_ID_EXTRA = "PHRASE_ID_EXTRA"
        const val ENGLISH_LEVEL_EXTRA = "ENGLISH_LEVEL_EXTRA"
        const val WORDS_ADDED_SOURCE_EXTRA = "WORDS_ADDED_SOURCE_EXTRA"
        const val TOPIC_ID_EXTRA = "TOPIC_ID_EXTRA"
        const val SPEAKER_NAME_EXTRA = "SPEAKER_NAME_EXTRA"
        const val PRONUNCIATION_PACK_ID_EXTRA = "PRONUNCIATION_PACK_ID_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val COURSE_NAME_EXTRA = "COURSE_NAME_EXTRA"
        const val TIP_ID_EXTRA = "TIP_ID_EXTRA"
        const val WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA"
        const val WORDS_USER_PACK_ID_EXTRA = "WORDS_USER_PACK_ID_EXTRA"
    }
}
