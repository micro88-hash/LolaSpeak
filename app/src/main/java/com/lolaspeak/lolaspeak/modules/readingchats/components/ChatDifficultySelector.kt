package com.lolaspeak.lolaspeak.modules.readingchats.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.ChatDifficultySelectorBinding
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import java.io.Serializable
import kotlin.NoWhenBranchMatchedException
import kotlin.TuplesKt
class ChatDifficultySelector : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val DIFFICULTY_PARAM: String
    private val DIFFICULTY_REQUEST_KEY: String
    private val TAG: String
    private var _binding: ChatDifficultySelectorBinding
    private var selectedDifficulty: ChatDifficulty
    private var mv: 3,
    private var iArr: Array<Int>
    fun getBinding(): ChatDifficultySelectorBinding {
        val chatDifficultySelectorBinding: ChatDifficultySelectorBinding = _binding
        Intrinsics.checkNotNull(chatDifficultySelectorBinding)
        return chatDifficultySelectorBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = ChatDifficultySelectorBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        val arguments: Bundle = getArguments()
        val serializable: Serializable = arguments != null ? arguments.getSerializable(DIFFICULTY_PARAM) : null
        val chatDifficulty: ChatDifficulty = serializable instanceof ChatDifficulty ? (ChatDifficulty) serializable : null
        if (chatDifficulty == null) {
        chatDifficulty = ChatDifficulty.INTERMEDIATE
        selectedDifficulty = chatDifficulty
        getBinding().difficultyBeginnerButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatDifficultySelector.configureView$lambda$0(ChatDifficultySelector.this, view)
        })
        getBinding().difficultyIntermediateButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatDifficultySelector.configureView$lambda$1(ChatDifficultySelector.this, view)
        })
        getBinding().difficultyAdvancedButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatDifficultySelector.configureView$lambda$2(ChatDifficultySelector.this, view)
        })
        getBinding().difficultyGuidedButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChatDifficultySelector.configureView$lambda$3(ChatDifficultySelector.this, view)
        })
        showCurrentDifficulty()
    }
    fun selectDifficulty(difficulty: ChatDifficulty): Unit {
        selectedDifficulty = difficulty
        FragmentKt.setFragmentResult(this, DIFFICULTY_REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to(DIFFICULTY_PARAM, difficulty)))
        showCurrentDifficulty()
        dismiss()
    }
    fun showCurrentDifficulty(): Unit {
        ImageView imageView
        val binding: ChatDifficultySelectorBinding = getBinding()
        binding.difficultyBeginnerTick.setImageResource(R.color.transparent)
        binding.difficultyIntermediateTick.setImageResource(R.color.transparent)
        binding.difficultyAdvancedTick.setImageResource(R.color.transparent)
        binding.difficultyGuidedTick.setImageResource(R.color.transparent)
        val i: Int = WhenMappings.$EnumSwitchMapping$0[selectedDifficulty.ordinal()]
        if (i == 1) {
        imageView = binding.difficultyBeginnerTick
        } else if (i == 2) {
        imageView = binding.difficultyIntermediateTick
        } else if (i == 3) {
        imageView = binding.difficultyAdvancedTick
        } else {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        imageView = binding.difficultyGuidedTick
        imageView.setImageResource(R.drawable.list_icon_selected_24)
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(difficulty: ChatDifficulty): ChatDifficultySelector {
        val chatDifficultySelector: ChatDifficultySelector = ChatDifficultySelector()
        val bundle: Bundle = Bundle()
        bundle.putSerializable(ChatDifficultySelector.DIFFICULTY_PARAM, difficulty)
        chatDifficultySelector.setArguments(bundle)
        return chatDifficultySelector
    }
}
