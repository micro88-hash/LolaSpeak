package com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentResultListener
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EmojiPickerModal
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionDataBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.WordsCollectionDataConfigurator
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouterInput
import kotlin.text.StringsKt
class WordsCollectionDataActivity : LocalizedActivity implements WordsCollectionDataActivityInput {
    private var xi: ,
    private val PACK_ID_EXTRA: String
    private val PACK_TITLE_EXTRA: String
    private var binding: ActivityWordsCollectionDataBinding
    private var interactor: WordsCollectionDataInteractorInput
    private var router: WordsCollectionDataRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsCollectionDataBinding = ActivityWordsCollectionDataBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val wordsCollectionDataInteractorInput: WordsCollectionDataInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsCollectionDataConfigurator.INSTANCE.configure(this)
        configureView()
        val wordsCollectionDataInteractorInput2: WordsCollectionDataInteractorInput = interactor
        if (wordsCollectionDataInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsCollectionDataInteractorInput = wordsCollectionDataInteractorInput2
        wordsCollectionDataInteractorInput.initialize()
    }
    fun configure(interactor: WordsCollectionDataInteractorInput, router: WordsCollectionDataRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = WordsCollectionDataActivity.configureView$lambda$0$0(ActivityWordsCollectionDataBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityWordsCollectionDataBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsCollectionDataActivity.configureView$lambda$0$1(WordsCollectionDataActivity.this, view)
        })
        val wordsCollectionDataActivity: WordsCollectionDataActivity = this
        activityWordsCollectionDataBinding.collectionTitleInput.setBackground(BackgroundFactory.INSTANCE.textInput(wordsCollectionDataActivity, 16.0f, 1.0f))
        activityWordsCollectionDataBinding.collectionTitleInput.setOnEditorActionListener(TextView.OnEditorActionListener() {             override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean configureView$lambda$0$2
        configureView$lambda$0$2 = WordsCollectionDataActivity.configureView$lambda$0$2(WordsCollectionDataActivity.this, textView, i, keyEvent)
        return configureView$lambda$0$2
        })
        val collectionTitleInput: EditText = activityWordsCollectionDataBinding.collectionTitleInput
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput")
        collectionTitleInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput
        wordsCollectionDataInteractorInput = WordsCollectionDataActivity.interactor
        if (wordsCollectionDataInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsCollectionDataInteractorInput = null
        if (text == null) {
        wordsCollectionDataInteractorInput.collectionTitleChanged(text.toString())
        })
        activityWordsCollectionDataBinding.saveButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsCollectionDataActivity, 0.0f, 0.0f, 6, null))
        activityWordsCollectionDataBinding.saveButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsCollectionDataActivity.processUserPackData()
        })
        activityWordsCollectionDataBinding.collectionEmojiView.setBackground(BackgroundFactory.INSTANCE.secondaryButton(wordsCollectionDataActivity, 16.0f, 1.0f))
        activityWordsCollectionDataBinding.collectionEmojiView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsCollectionDataActivity.configureView$lambda$0$5(WordsCollectionDataActivity.this, view)
        })
        getSupportFragmentManager().setFragmentResultListener(EmojiPickerModal.EMOJI_PICKER_MODAL_RESULT_KEY, this, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsCollectionDataActivity.configureView$lambda$0$6(ActivityWordsCollectionDataBinding.this, this, str, bundle)
        })
    }
    fun processUserPackData(): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        val activityWordsCollectionDataBinding2: ActivityWordsCollectionDataBinding = null
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        val collectionTitleInput: EditText = activityWordsCollectionDataBinding.collectionTitleInput
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput")
        ViewExtKt.performHapticFeedback(collectionTitleInput)
        val activityWordsCollectionDataBinding3: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding3 = null
        val collectionTitleInput2: EditText = activityWordsCollectionDataBinding3.collectionTitleInput
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput2, "collectionTitleInput")
        ViewExtKt.hideKeyboard(collectionTitleInput2)
        val activityWordsCollectionDataBinding4: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding4 = null
        val text: CharSequence = activityWordsCollectionDataBinding4.collectionTitleInput.getText()
        if (text == null) {
        text = ""
        val obj: String = trim(text).toString()
        if (obj.length() > 0) {
        val wordsCollectionDataInteractorInput: WordsCollectionDataInteractorInput = interactor
        if (wordsCollectionDataInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsCollectionDataInteractorInput = null
        val activityWordsCollectionDataBinding5: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsCollectionDataBinding2 = activityWordsCollectionDataBinding5
        wordsCollectionDataInteractorInput.requestWordsUserPackCreateOrUpdate(obj, activityWordsCollectionDataBinding2.collectionEmojiView.getText().toString())
    }
    fun close(): Unit {
        val wordsCollectionDataRouterInput: WordsCollectionDataRouterInput = router
        if (wordsCollectionDataRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsCollectionDataRouterInput = null
        wordsCollectionDataRouterInput.close()
    }
    fun displaySaveButtonLoadingState(loading: Boolean): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        if (loading) {
        activityWordsCollectionDataBinding.collectionTitleInput.setEnabled(false)
        activityWordsCollectionDataBinding.saveButtonProgress.setVisibility(0)
        activityWordsCollectionDataBinding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.transparent))
        } else {
        activityWordsCollectionDataBinding.collectionTitleInput.setEnabled(true)
        activityWordsCollectionDataBinding.saveButtonProgress.setVisibility(8)
        activityWordsCollectionDataBinding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.m_black))
    }
    fun displaySaveButtonEnabledState(enabled: Boolean): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        activityWordsCollectionDataBinding.saveButton.setEnabled(enabled)
    }
    fun displayCollectionEmoji(emoji: String): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        activityWordsCollectionDataBinding.collectionEmojiView.setText(emoji)
    }
    fun displayCollectionTitle(title: String): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        activityWordsCollectionDataBinding.collectionTitleInput.setText(title)
    }
    fun displayEmojiPicker(): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = binding
        val wordsCollectionDataRouterInput: WordsCollectionDataRouterInput = null
        if (activityWordsCollectionDataBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding = null
        val collectionTitleInput: EditText = activityWordsCollectionDataBinding.collectionTitleInput
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput")
        ViewExtKt.hideKeyboard(collectionTitleInput)
        val wordsCollectionDataRouterInput2: WordsCollectionDataRouterInput = router
        if (wordsCollectionDataRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        wordsCollectionDataRouterInput = wordsCollectionDataRouterInput2
        wordsCollectionDataRouterInput.openEmojiPicker()
    }
    fun displayEditMode(editMode: Boolean): Unit {
        val activityWordsCollectionDataBinding: ActivityWordsCollectionDataBinding = null
        if (editMode) {
        val activityWordsCollectionDataBinding2: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding2 = null
        activityWordsCollectionDataBinding2.saveButton.setText(R.string.common_save)
        val activityWordsCollectionDataBinding3: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsCollectionDataBinding = activityWordsCollectionDataBinding3
        activityWordsCollectionDataBinding.titleTextView.setText(R.string.words_collections_adding_collection_edit_header)
        return
        val activityWordsCollectionDataBinding4: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionDataBinding4 = null
        activityWordsCollectionDataBinding4.saveButton.setText(R.string.common_create)
        val activityWordsCollectionDataBinding5: ActivityWordsCollectionDataBinding = binding
        if (activityWordsCollectionDataBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsCollectionDataBinding = activityWordsCollectionDataBinding5
        activityWordsCollectionDataBinding.titleTextView.setText(R.string.words_collections_adding_collection_new_header)
    }
    fun displayActivityResult(packId: Int, packTitle: String, packEmoji: String): Unit {
        val intent: Intent = Intent()
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("PACK_TITLE_EXTRA", packTitle)
        intent.putExtra("PACK_EMOJI_EXTRA", packEmoji)
        setResult(-1, intent)
    }
}
