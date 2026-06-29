package com.lolaspeak.lolaspeak.modules.languagetest.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionImageButtonBinding
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionTextButtonBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LanguageTestOptionAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class LanguageTestOptionAdapter {
    private var xi: ,
    private val ITEM_TYPE_TEXT_BUTTON: Int
    private var onOptionSelected: Unit>
    fun LanguageTestOptionAdapter(onOptionSelected: Function1<LanguageTestOption, Unit>): public {
        super(ItemDiffCallBack())
        onOptionSelected = onOptionSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: LanguageTestOptionImageButtonBinding = LanguageTestOptionImageButtonBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ImageButtonItemViewHolder(this, inflate)
        val inflate2: LanguageTestOptionTextButtonBinding = LanguageTestOptionTextButtonBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return TextButtonItemViewHolder(this, inflate2)
    }
    fun getItemViewType(position: Int): Int {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getType().ordinal()]
        if (i == 1) {
        return 0
        if (i == 2 || i == 3) {
        return 1
        throw NoWhenBranchMatchedException()
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: LanguageTestOption = getItem(position)
        if (holder instanceof ImageButtonItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((ImageButtonItemViewHolder) holder).bind(item)
        } else if (holder instanceof TextButtonItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((TextButtonItemViewHolder) holder).bind(item)
    }
    fun ImageButtonItemViewHolder(languageTestOptionAdapter: LanguageTestOptionAdapter, binding: LanguageTestOptionImageButtonBinding): public {
        super(binding.getRoot())
        this$0 = languageTestOptionAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: LanguageTestOption): Unit {
        val view: View = itemView
        val languageTestOptionAdapter: LanguageTestOptionAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        LanguageTestOptionAdapter.ImageButtonItemViewHolder.bind$lambda$0(LanguageTestOptionAdapter.this, item, view2)
        })
        val languageTestOptionImageButtonBinding: LanguageTestOptionImageButtonBinding = binding
        val contentImage: ImageView = languageTestOptionImageButtonBinding.contentImage
        Intrinsics.checkNotNullExpressionValue(contentImage, "contentImage")
        DownloadImageTask.execute$default(DownloadImageTask(contentImage), item.getImage(), null, 2, null)
        if (item.getSelected()) {
        languageTestOptionImageButtonBinding.contentContainer.setBackground(selectedBackground)
        } else {
        languageTestOptionImageButtonBinding.contentContainer.setBackground(normalBackground)
    }
    fun TextButtonItemViewHolder(languageTestOptionAdapter: LanguageTestOptionAdapter, binding: LanguageTestOptionTextButtonBinding): public {
        super(binding.getRoot())
        this$0 = languageTestOptionAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: LanguageTestOption): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val view: View = itemView
        val languageTestOptionAdapter: LanguageTestOptionAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        LanguageTestOptionAdapter.TextButtonItemViewHolder.bind$lambda$0(LanguageTestOptionAdapter.this, item, view2)
        })
        val languageTestOptionTextButtonBinding: LanguageTestOptionTextButtonBinding = binding
        val languageTestOptionAdapter2: LanguageTestOptionAdapter = this$0
        languageTestOptionTextButtonBinding.contentText.setText(item.getText())
        if (item.getSelected()) {
        languageTestOptionTextButtonBinding.contentContainer.setBackground(selectedBackground)
        } else {
        languageTestOptionTextButtonBinding.contentContainer.setBackground(normalBackground)
        val dip2px: Int = UIHelper.dip2px(context, 64.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 56.0f)
        if (item.getType() == LanguageTestOptionType.NARROW_TEXT_BUTTON) {
        if (ContextExtKt.isSmallScreen(context)) {
        val contentContainer: FrameLayout = languageTestOptionTextButtonBinding.contentContainer
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer")
        val frameLayout: FrameLayout = contentContainer
        val layoutParams: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px2
        frameLayout.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        val contentContainer2: FrameLayout = languageTestOptionTextButtonBinding.contentContainer
        Intrinsics.checkNotNullExpressionValue(contentContainer2, "contentContainer")
        val frameLayout2: FrameLayout = contentContainer2
        val layoutParams2: LayoutParams = frameLayout2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = dip2px
        frameLayout2.setLayoutParams(layoutParams2)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        val dip2px3: Int = UIHelper.dip2px(context, 88.0f)
        val dip2px4: Int = UIHelper.dip2px(context, 100.0f)
        if (ContextExtKt.isSmallScreen(context)) {
        val contentContainer3: FrameLayout = languageTestOptionTextButtonBinding.contentContainer
        Intrinsics.checkNotNullExpressionValue(contentContainer3, "contentContainer")
        val frameLayout3: FrameLayout = contentContainer3
        val layoutParams3: LayoutParams = frameLayout3.getLayoutParams()
        if (layoutParams3 != null) {
        layoutParams3.height = dip2px3
        frameLayout3.setLayoutParams(layoutParams3)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        } else {
        val contentContainer4: FrameLayout = languageTestOptionTextButtonBinding.contentContainer
        Intrinsics.checkNotNullExpressionValue(contentContainer4, "contentContainer")
        val frameLayout4: FrameLayout = contentContainer4
        val layoutParams4: LayoutParams = frameLayout4.getLayoutParams()
        if (layoutParams4 != null) {
        layoutParams4.height = dip2px4
        frameLayout4.setLayoutParams(layoutParams4)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        if (getBindingAdapterPosition() == languageTestOptionAdapter2.getItemCount() - 1) {
        if (ContextExtKt.isSmallScreen(context)) {
        val root: ConstraintLayout = languageTestOptionTextButtonBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val constraintLayout: ConstraintLayout = root
        val layoutParams5: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams5 != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5
        marginLayoutParams.bottomMargin = dip2px2
        constraintLayout.setLayoutParams(marginLayoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val root2: ConstraintLayout = languageTestOptionTextButtonBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        val constraintLayout2: ConstraintLayout = root2
        val layoutParams6: LayoutParams = constraintLayout2.getLayoutParams()
        if (layoutParams6 != null) {
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6
        marginLayoutParams2.bottomMargin = dip2px
        constraintLayout2.setLayoutParams(marginLayoutParams2)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val root3: ConstraintLayout = languageTestOptionTextButtonBinding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)")
        val constraintLayout3: ConstraintLayout = root3
        val layoutParams7: LayoutParams = constraintLayout3.getLayoutParams()
        if (layoutParams7 != null) {
        val marginLayoutParams3: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7
        marginLayoutParams3.bottomMargin = 0
        constraintLayout3.setLayoutParams(marginLayoutParams3)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: LanguageTestOption, newItem: LanguageTestOption): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
