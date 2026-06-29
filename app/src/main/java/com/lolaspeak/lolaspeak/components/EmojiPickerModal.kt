package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.core.util.Consumer
import androidx.emoji2.emojipicker.EmojiViewItem
import androidx.emoji2.emojipicker.RecentEmojiProvider
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EmojiPickerModalBinding
import java.util.ArrayList
import java.util.Collection
import java.util.List
import kotlin.TuplesKt
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.text.StringsKt
class EmojiPickerModal : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val EMOJI_PICKER_MODAL_RESULT_KEY: String
    private val EMOJI_PICKER_MODAL_RESULT_PARAM: String
    private val TAG: String
    private var _binding: EmojiPickerModalBinding
    fun getBinding(): EmojiPickerModalBinding {
        val emojiPickerModalBinding: EmojiPickerModalBinding = _binding
        Intrinsics.checkNotNull(emojiPickerModalBinding)
        return emojiPickerModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = EmojiPickerModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        val context: Context = getContext()
        if (context != null) {
        getBinding().emojiPickerView.setRecentEmojiProvider(NeverEmptyRecentEmojiProvider(context))
        getBinding().emojiPickerView.setOnEmojiPickedListener(Consumer() {             override // androidx.core.util.Consumer
        void accept(Object obj) {
        EmojiPickerModal.configureView$lambda$1(EmojiPickerModal.this, (EmojiViewItem) obj)
        })
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(): EmojiPickerModal {
        return EmojiPickerModal()
    }
    private var d2: ,
    private var k: ,
    private val PREF_KEY_RECENT_EMOJI: String
    private val RECENT_EMOJI_LIST_FILE_NAME: String
    private val SPLIT_CHAR: String
    private val recentEmojiList: List<String>
    private val sharedPreferences: SharedPreferences
    fun NeverEmptyRecentEmojiProvider(context: Context): public {
        List split$default
        val sharedPreferences: SharedPreferences = context.getSharedPreferences(context.getPackageName() + RECENT_EMOJI_LIST_FILE_NAME, 0)
        sharedPreferences = sharedPreferences
        val string: String = sharedPreferences.getString(PREF_KEY_RECENT_EMOJI, null)
        val arrayList: ArrayList = (string == null || (split$default = split$default((CharSequence) string, String[]{SPLIT_CHAR}, false, 0, 6, (Object) null)) == null || (arrayList = toMutableList((Collection) split$default)) == null) ? ArrayList() : arrayList
        recentEmojiList = arrayList
        if (arrayList.isEmpty()) {
        recordSelection(DEFAULT_RECENT_EMOJI)
    }
    override suspend fun getRecentEmojiList(continuation: Continuation<List<String>?>): Any {
        return recentEmojiList
    }
    fun recordSelection(emoji: String): Unit {
        recentEmojiList.remove(emoji)
        recentEmojiList.add(0, emoji)
        saveToPreferences()
    }
    fun saveToPreferences(): Unit {
        val sharedPreferences: SharedPreferences = sharedPreferences
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences")
        val edit: Editor = sharedPreferences.edit()
        edit.putString(PREF_KEY_RECENT_EMOJI, joinToString$default(recentEmojiList, SPLIT_CHAR, null, null, 0, null, null, 62, null))
        edit.commit()
    }
}
