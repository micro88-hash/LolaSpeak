package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import android.content.Context
import android.graphics.PorterDuff
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPairsAudioOptionBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
class SingleChoiceAudioAdapter {
    private var xi: ,
    private var onOptionSelected: Unit>
    fun SingleChoiceAudioAdapter(z: Boolean, onOptionSelected: Function1<Integer, Unit>): public {
        super(SingleChoiceOptionDiffCallBack())
        allowTwoLinesText = z
        onOptionSelected = onOptionSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsPairsAudioOptionBinding = WordsPairsAudioOptionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SingleChoiceOptionViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SingleChoiceOption = getItem(position)
        Intrinsics.checkNotNull(item)
        ((SingleChoiceOptionViewHolder) holder).bind(item)
    }
    fun SingleChoiceOptionViewHolder(singleChoiceAudioAdapter: SingleChoiceAudioAdapter, binding: WordsPairsAudioOptionBinding): public {
        super(binding.getRoot())
        this$0 = singleChoiceAudioAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
        val backgroundFactory3: BackgroundFactory = BackgroundFactory.INSTANCE
        val context3: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)")
        correctBackground = BackgroundFactory.listItemCorrect$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null)
        val backgroundFactory4: BackgroundFactory = BackgroundFactory.INSTANCE
        val context4: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)")
        incorrectBackground = BackgroundFactory.listItemIncorrect$default(backgroundFactory4, context4, 0.0f, 0.0f, 6, null)
        waveImageList = listOf((Object[]) Integer[]{Integer.valueOf(R.drawable.audio_wave_short_1), Integer.valueOf(R.drawable.audio_wave_short_2), Integer.valueOf(R.drawable.audio_wave_short_3), Integer.valueOf(R.drawable.audio_wave_short_4), Integer.valueOf(R.drawable.audio_wave_short_5)})
        currentState = SingleChoiceOption.State.NORMAL
        binding.waveAnimation.setAnimation("audio_wave_medium.json")
        binding.waveAnimation.setRepeatMode(1)
        binding.waveAnimation.setRepeatCount(-1)
    }
    fun bind(item: SingleChoiceOption): Unit {
        int i
        itemView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.bind$lambda$0(SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.this, item, view)
        })
        val textView: TextView = binding.optionText
        val word: String = item.getWord()
        val i2: Int = 0
        while (true) {
        if (i2 >= word.length()) {
        break
        if (word.charAt(i2) != ' ') {
        i2++
        } else if (this$0.allowTwoLinesText) {
        i = 2
        i = 1
        textView.setMaxLines(i)
        binding.optionText.setText(item.getWord())
        binding.waveImage.setImageResource(waveImageList.get(item.getPosition() % waveImageList.size()).intValue())
        bindOptionState(item.getState())
    }
    fun onOptionClick(id: Int): Unit {
        if (currentState == SingleChoiceOption.State.NORMAL || currentState == SingleChoiceOption.State.SELECTED) {
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        ViewExtKt.performHapticFeedback(itemView)
        this$0.onOptionSelected.invoke(Integer.valueOf(id))
    }
    fun bindOptionState(state: State): Unit {
        currentState = state
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val wordsPairsAudioOptionBinding: WordsPairsAudioOptionBinding = binding
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
        case 1:
        itemView.setBackground(normalBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN)
        return
        case 2:
        itemView.setBackground(selectedBackground)
        wordsPairsAudioOptionBinding.waveAnimation.postDelayed(Runnable() {                         override // java.lang.Runnable
        void run() {
        SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.bindOptionState$lambda$0$0(WordsPairsAudioOptionBinding.this)
        }, 100L)
        return
        case 3:
        itemView.setBackground(selectedBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN)
        return
        case 4:
        itemView.setBackground(correctBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.warnings_green), PorterDuff.Mode.SRC_IN)
        return
        case 5:
        itemView.setBackground(correctBackground)
        wordsPairsAudioOptionBinding.optionText.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.optionText.setTextColor(context.getColor(R.color.warnings_green))
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f)
        return
        case 6:
        itemView.setBackground(incorrectBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.warnings_red), PorterDuff.Mode.SRC_IN)
        return
        case 7:
        itemView.setBackground(correctBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f)
        return
        case 8:
        itemView.setBackground(normalBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f)
        return
        case 9:
        itemView.setBackground(normalBackground)
        wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f)
        wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation()
        wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f)
        wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN)
        return
        default:
        throw NoWhenBranchMatchedException()
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SingleChoiceOption, newItem: SingleChoiceOption): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
