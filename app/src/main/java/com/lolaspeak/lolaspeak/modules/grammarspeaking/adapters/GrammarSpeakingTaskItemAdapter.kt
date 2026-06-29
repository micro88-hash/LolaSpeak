package com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarSpeakingTaskItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class GrammarSpeakingTaskItemAdapter {
    private var k: ,
    fun GrammarSpeakingTaskItemAdapter(onFavoritesClicked: Function1<GrammarSpeakingTaskItem, Unit>): public {
        super(ItemDiffCallBack())
        onFavoritesClicked = onFavoritesClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GrammarSpeakingTaskItemBinding = GrammarSpeakingTaskItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarSpeakingTaskItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GrammarSpeakingTaskItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((GrammarSpeakingTaskItemViewHolder) holder).bind(item)
    }
    fun GrammarSpeakingTaskItemViewHolder(grammarSpeakingTaskItemAdapter: GrammarSpeakingTaskItemAdapter, binding: GrammarSpeakingTaskItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarSpeakingTaskItemAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        taskBackground = BackgroundFactory.grammarSpeakingChatTask$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        correctBackground = BackgroundFactory.grammarSpeakingChatCorrect$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
        val backgroundFactory3: BackgroundFactory = BackgroundFactory.INSTANCE
        val context3: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)")
        incorrectBackground = BackgroundFactory.grammarSpeakingChatIncorrect$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: GrammarSpeakingTaskItem): Unit {
        val grammarSpeakingTaskItemBinding: GrammarSpeakingTaskItemBinding = binding
        val grammarSpeakingTaskItemAdapter: GrammarSpeakingTaskItemAdapter = this$0
        grammarSpeakingTaskItemBinding.taskContainer.setBackground(taskBackground)
        grammarSpeakingTaskItemBinding.favoritesButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingTaskItemAdapter.GrammarSpeakingTaskItemViewHolder.bind$lambda$0$0(GrammarSpeakingTaskItemAdapter.this, item, view)
        })
        grammarSpeakingTaskItemBinding.taskTextView.setText(item.getTextLocalized())
        grammarSpeakingTaskItemBinding.taskPhraseTextView.setText(item.getTextToShow())
        val favoritesButton: ImageView = grammarSpeakingTaskItemBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(0)
        val answerTextView: TextView = grammarSpeakingTaskItemBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(0)
        grammarSpeakingTaskItemBinding.answerTextView.setText(item.getRecognizedText())
        grammarSpeakingTaskItemBinding.answerTextView.setBackground(item.getCorrect() ? correctBackground : incorrectBackground)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GrammarSpeakingTaskItem, newItem: GrammarSpeakingTaskItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
