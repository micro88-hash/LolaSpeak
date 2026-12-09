package com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EmojiPickerModal
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionDataBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.WordsCollectionDataConfigurator
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouterInput

class WordsCollectionDataActivity : LocalizedActivity(), WordsCollectionDataActivityInput {

    private lateinit var interactor: WordsCollectionDataInteractorInput
    private lateinit var router: WordsCollectionDataRouterInput
    private lateinit var binding: ActivityWordsCollectionDataBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsCollectionDataBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsCollectionDataConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: WordsCollectionDataInteractorInput,
        router: WordsCollectionDataRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            if (imeVisible) {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    systemBars.top,
                    binding.root.paddingRight,
                    imeBottom
                )
            } else {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    systemBars.top,
                    binding.root.paddingRight,
                    systemBars.bottom
                )
            }
            insets
        }
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.collectionTitleInput.background =
            BackgroundFactory.textInput(this, 16f, 1f)
        binding.collectionTitleInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                processUserPackData()
                false
            } else {
                true
            }
        }
        binding.collectionTitleInput.doOnTextChanged { text, _, _, _ ->
            interactor.collectionTitleChanged((text ?: "").toString())
        }
        binding.saveButton.background = BackgroundFactory.primaryButton(this)
        binding.saveButton.setOnClickListener {
            processUserPackData()
        }
        binding.collectionEmojiView.background =
            BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.collectionEmojiView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestEmojiPicker()
        }
        supportFragmentManager.setFragmentResultListener(
            EmojiPickerModal.EMOJI_PICKER_MODAL_RESULT_KEY,
            this
        ) { _, bundle ->
            binding.collectionEmojiView.performHapticFeedback()
            val emoji = bundle.getString(EmojiPickerModal.EMOJI_PICKER_MODAL_RESULT_PARAM, "")
            interactor.emojiSelected(emoji)
        }
    }

    private fun processUserPackData() {
        binding.collectionTitleInput.performHapticFeedback()
        binding.collectionTitleInput.hideKeyboard()
        val title = (binding.collectionTitleInput.text ?: "").trim().toString()
        if (title.isNotEmpty()) {
            interactor.requestWordsUserPackCreateOrUpdate(
                title,
                binding.collectionEmojiView.text.toString()
            )
        }
    }

    override fun close() {
        router.close()
    }

    override fun displaySaveButtonLoadingState(loading: Boolean) {
        if (loading) {
            binding.collectionTitleInput.isEnabled = false
            binding.saveButtonProgress.visibility = View.VISIBLE
            binding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.transparent))
        } else {
            binding.collectionTitleInput.isEnabled = true
            binding.saveButtonProgress.visibility = View.GONE
            binding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.m_black))
        }
    }

    override fun displaySaveButtonEnabledState(enabled: Boolean) {
        binding.saveButton.isEnabled = enabled
    }

    override fun displayCollectionEmoji(emoji: String) {
        binding.collectionEmojiView.text = emoji
    }

    override fun displayCollectionTitle(title: String) {
        binding.collectionTitleInput.setText(title)
    }

    override fun displayEmojiPicker() {
        binding.collectionTitleInput.hideKeyboard()
        router.openEmojiPicker()
    }

    override fun displayEditMode(editMode: Boolean) {
        if (editMode) {
            binding.saveButton.setText(R.string.common_save)
            binding.titleTextView.setText(R.string.words_collections_adding_collection_edit_header)
        } else {
            binding.saveButton.setText(R.string.common_create)
            binding.titleTextView.setText(R.string.words_collections_adding_collection_new_header)
        }
    }

    override fun displayActivityResult(packId: Int, packTitle: String, packEmoji: String) {
        val intent = Intent()
        intent.putExtra(PACK_ID_EXTRA, packId)
        intent.putExtra(PACK_TITLE_EXTRA, packTitle)
        intent.putExtra(PACK_EMOJI_EXTRA, packEmoji)
        setResult(RESULT_OK, intent)
    }

    companion object {
        const val PACK_ID_EXTRA = "PACK_ID_EXTRA"
        const val PACK_EMOJI_EXTRA = "PACK_EMOJI_EXTRA"
        const val PACK_TITLE_EXTRA = "PACK_TITLE_EXTRA"
    }
}
