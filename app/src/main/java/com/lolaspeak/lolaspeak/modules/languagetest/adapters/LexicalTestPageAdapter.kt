package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LexicalTestCombinePageBinding
import com.lolaspeak.lolaspeak.databinding.LexicalTestNegativePositivePageBinding
import com.lolaspeak.lolaspeak.databinding.LexicalTestSingleChoicePageBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemOption
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemType
import java.util.ArrayList
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class LexicalTestPageAdapter {
    private var xi: ,
    private val ITEM_TYPE_NEGATIVE_POSITIVE: Int
    private val ITEM_TYPE_SINGLE_CHOICE: Int
    private var onResultReceived: Unit>
    fun LexicalTestPageAdapter(onResultReceived: Function2<Integer, Boolean, Unit>): public {
        super(ItemDiffCallBack())
        onResultReceived = onResultReceived
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == 0) {
        val inflate: LexicalTestSingleChoicePageBinding = LexicalTestSingleChoicePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SingleChoiceItemViewHolder(this, inflate)
        if (viewType == 1) {
        val inflate2: LexicalTestCombinePageBinding = LexicalTestCombinePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return CombineItemViewHolder(this, inflate2)
        val inflate3: LexicalTestNegativePositivePageBinding = LexicalTestNegativePositivePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return NegativePositiveItemViewHolder(this, inflate3)
    }
    fun getItemViewType(position: Int): Int {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getType().ordinal()]
        if (i == 1 || i == 2 || i == 3) {
        return 0
        if (i == 4) {
        return 1
        if (i == 5) {
        return 2
        throw NoWhenBranchMatchedException()
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: LexicalTestItem = getItem(position)
        if (holder instanceof SingleChoiceItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((SingleChoiceItemViewHolder) holder).bind(item)
        } else if (holder instanceof CombineItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((CombineItemViewHolder) holder).bind(item)
        } else if (holder instanceof NegativePositiveItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((NegativePositiveItemViewHolder) holder).bind(item)
    }
    fun SingleChoiceItemViewHolder(lexicalTestPageAdapter: LexicalTestPageAdapter, binding: LexicalTestSingleChoicePageBinding): public {
        super(binding.getRoot())
        this$0 = lexicalTestPageAdapter
        binding = binding
    }
    fun bind(item: LexicalTestItem): Unit {
        isAnswered = false
        val lexicalTestSingleChoicePageBinding: LexicalTestSingleChoicePageBinding = binding
        val context: Context = lexicalTestSingleChoicePageBinding.getRoot().getContext()
        if (context == null) {
        return
        lexicalTestSingleChoicePageBinding.taskText.setText(item.getTitle())
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        val wordByImagesContainer: ConstraintLayout = lexicalTestSingleChoicePageBinding.wordByImagesContainer
        Intrinsics.checkNotNullExpressionValue(wordByImagesContainer, "wordByImagesContainer")
        wordByImagesContainer.setVisibility(8)
        val singleLargeImage: ImageView = lexicalTestSingleChoicePageBinding.singleLargeImage
        Intrinsics.checkNotNullExpressionValue(singleLargeImage, "singleLargeImage")
        singleLargeImage.setVisibility(0)
        val singleLargeImage2: ImageView = lexicalTestSingleChoicePageBinding.singleLargeImage
        Intrinsics.checkNotNullExpressionValue(singleLargeImage2, "singleLargeImage")
        DownloadImageTask.execute$default(DownloadImageTask(singleLargeImage2), item.getImage(), null, 2, null)
        val singleSmallImage: ImageView = lexicalTestSingleChoicePageBinding.singleSmallImage
        Intrinsics.checkNotNullExpressionValue(singleSmallImage, "singleSmallImage")
        singleSmallImage.setVisibility(8)
        val singleText: TextView = lexicalTestSingleChoicePageBinding.singleText
        Intrinsics.checkNotNullExpressionValue(singleText, "singleText")
        singleText.setVisibility(8)
        } else if (i == 2) {
        val wordByImagesContainer2: ConstraintLayout = lexicalTestSingleChoicePageBinding.wordByImagesContainer
        Intrinsics.checkNotNullExpressionValue(wordByImagesContainer2, "wordByImagesContainer")
        wordByImagesContainer2.setVisibility(0)
        val wordByImagesFirstImage: ImageView = lexicalTestSingleChoicePageBinding.wordByImagesFirstImage
        Intrinsics.checkNotNullExpressionValue(wordByImagesFirstImage, "wordByImagesFirstImage")
        val downloadImageTask: DownloadImageTask = DownloadImageTask(wordByImagesFirstImage)
        val images: List<String> = item.getImages()
        DownloadImageTask.execute$default(downloadImageTask, images != null ? (String) getOrNull(images, 0) : null, null, 2, null)
        val wordByImagesSecondImage: ImageView = lexicalTestSingleChoicePageBinding.wordByImagesSecondImage
        Intrinsics.checkNotNullExpressionValue(wordByImagesSecondImage, "wordByImagesSecondImage")
        val downloadImageTask2: DownloadImageTask = DownloadImageTask(wordByImagesSecondImage)
        val images2: List<String> = item.getImages()
        DownloadImageTask.execute$default(downloadImageTask2, images2 != null ? (String) getOrNull(images2, 1) : null, null, 2, null)
        val singleLargeImage3: ImageView = lexicalTestSingleChoicePageBinding.singleLargeImage
        Intrinsics.checkNotNullExpressionValue(singleLargeImage3, "singleLargeImage")
        singleLargeImage3.setVisibility(8)
        val singleSmallImage2: ImageView = lexicalTestSingleChoicePageBinding.singleSmallImage
        Intrinsics.checkNotNullExpressionValue(singleSmallImage2, "singleSmallImage")
        singleSmallImage2.setVisibility(8)
        val singleText2: TextView = lexicalTestSingleChoicePageBinding.singleText
        Intrinsics.checkNotNullExpressionValue(singleText2, "singleText")
        singleText2.setVisibility(8)
        } else {
        if (i != 3) {
        return
        val wordByImagesContainer3: ConstraintLayout = lexicalTestSingleChoicePageBinding.wordByImagesContainer
        Intrinsics.checkNotNullExpressionValue(wordByImagesContainer3, "wordByImagesContainer")
        wordByImagesContainer3.setVisibility(8)
        val singleLargeImage4: ImageView = lexicalTestSingleChoicePageBinding.singleLargeImage
        Intrinsics.checkNotNullExpressionValue(singleLargeImage4, "singleLargeImage")
        singleLargeImage4.setVisibility(8)
        val singleSmallImage3: ImageView = lexicalTestSingleChoicePageBinding.singleSmallImage
        Intrinsics.checkNotNullExpressionValue(singleSmallImage3, "singleSmallImage")
        singleSmallImage3.setVisibility(0)
        val singleSmallImage4: ImageView = lexicalTestSingleChoicePageBinding.singleSmallImage
        Intrinsics.checkNotNullExpressionValue(singleSmallImage4, "singleSmallImage")
        DownloadImageTask.execute$default(DownloadImageTask(singleSmallImage4), item.getImage(), null, 2, null)
        val singleText3: TextView = lexicalTestSingleChoicePageBinding.singleText
        Intrinsics.checkNotNullExpressionValue(singleText3, "singleText")
        singleText3.setVisibility(0)
        lexicalTestSingleChoicePageBinding.singleText.setText(item.getWord())
        lexicalTestSingleChoicePageBinding.optionsRecycler.setLayoutManager(LinearLayoutManager(context))
        optionAdapter = LanguageTestOptionAdapter(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0$0
        bind$lambda$0$0 = LexicalTestPageAdapter.SingleChoiceItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.SingleChoiceItemViewHolder.this, item, (LanguageTestOption) obj)
        return bind$lambda$0$0
        })
        lexicalTestSingleChoicePageBinding.optionsRecycler.setAdapter(optionAdapter)
        val languageTestOptionAdapter: LanguageTestOptionAdapter = optionAdapter
        if (languageTestOptionAdapter != null) {
        languageTestOptionAdapter.submitList(getOptions(item, null))
    }
    fun CombineItemViewHolder(lexicalTestPageAdapter: LexicalTestPageAdapter, binding: LexicalTestCombinePageBinding): public {
        super(binding.getRoot())
        this$0 = lexicalTestPageAdapter
        binding = binding
        val view: View = binding.firstImageBg
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f))
        val view2: View = binding.secondImageBg
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        view2.setBackground(backgroundFactory2.listItemNormal(context2, 16.0f, 1.0f))
    }
    fun bind(item: LexicalTestItem): Unit {
        firstSelectedOption = null
        secondSelectedOption = null
        val lexicalTestCombinePageBinding: LexicalTestCombinePageBinding = binding
        val context: Context = lexicalTestCombinePageBinding.getRoot().getContext()
        if (context == null) {
        return
        lexicalTestCombinePageBinding.taskText.setText(item.getTitle())
        lexicalTestCombinePageBinding.singleText.setText(item.getWord())
        val firstImageClose: View = lexicalTestCombinePageBinding.firstImageClose
        Intrinsics.checkNotNullExpressionValue(firstImageClose, "firstImageClose")
        firstImageClose.setVisibility(8)
        lexicalTestCombinePageBinding.firstImage.setImageResource(R.drawable.ic_question_64)
        lexicalTestCombinePageBinding.firstImage.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        LexicalTestPageAdapter.CombineItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.CombineItemViewHolder.this, lexicalTestCombinePageBinding, item, view)
        })
        val secondImageClose: View = lexicalTestCombinePageBinding.secondImageClose
        Intrinsics.checkNotNullExpressionValue(secondImageClose, "secondImageClose")
        secondImageClose.setVisibility(8)
        lexicalTestCombinePageBinding.secondImage.setImageResource(R.drawable.ic_question_64)
        lexicalTestCombinePageBinding.optionsRecycler.setLayoutManager(GridLayoutManager(context, 2))
        optionAdapter = LanguageTestOptionAdapter(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit bind$lambda$0$1
        bind$lambda$0$1 = LexicalTestPageAdapter.CombineItemViewHolder.bind$lambda$0$1(LexicalTestPageAdapter.CombineItemViewHolder.this, item, (LanguageTestOption) obj)
        return bind$lambda$0$1
        })
        lexicalTestCombinePageBinding.optionsRecycler.setAdapter(optionAdapter)
        val languageTestOptionAdapter: LanguageTestOptionAdapter = optionAdapter
        if (languageTestOptionAdapter != null) {
        languageTestOptionAdapter.submitList(getOptions(item, null, null))
    }
    fun NegativePositiveItemViewHolder(lexicalTestPageAdapter: LexicalTestPageAdapter, binding: LexicalTestNegativePositivePageBinding): public {
        super(binding.getRoot())
        this$0 = lexicalTestPageAdapter
        binding = binding
    }
    fun bind(item: LexicalTestItem): Unit {
        isAnswered = false
        val lexicalTestNegativePositivePageBinding: LexicalTestNegativePositivePageBinding = binding
        val lexicalTestPageAdapter: LexicalTestPageAdapter = this$0
        val context: Context = lexicalTestNegativePositivePageBinding.getRoot().getContext()
        if (context == null) {
        return
        lexicalTestNegativePositivePageBinding.taskText.setText(item.getTitle())
        lexicalTestNegativePositivePageBinding.singleText.setText(item.getWord())
        val drawable: Drawable = AppCompatResources.getDrawable(context, R.drawable.secondary_button_border)
        val drawable2: Drawable = AppCompatResources.getDrawable(context, R.drawable.text_input_border_normal)
        lexicalTestNegativePositivePageBinding.positiveBorderView.setBorderDrawable(drawable)
        lexicalTestNegativePositivePageBinding.positiveBackgroundImage.setAlpha(1.0f)
        lexicalTestNegativePositivePageBinding.negativeBorderView.setBorderDrawable(drawable)
        lexicalTestNegativePositivePageBinding.negativeBackgroundImage.setAlpha(1.0f)
        lexicalTestNegativePositivePageBinding.positiveButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        LexicalTestPageAdapter.NegativePositiveItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.NegativePositiveItemViewHolder.this, lexicalTestNegativePositivePageBinding, drawable2, lexicalTestPageAdapter, item, view)
        })
        lexicalTestNegativePositivePageBinding.negativeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        LexicalTestPageAdapter.NegativePositiveItemViewHolder.bind$lambda$0$1(LexicalTestPageAdapter.NegativePositiveItemViewHolder.this, lexicalTestNegativePositivePageBinding, drawable2, lexicalTestPageAdapter, item, view)
        })
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: LexicalTestItem, newItem: LexicalTestItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
}
