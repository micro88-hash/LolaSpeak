package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.content.res.Resources
import android.text.Editable
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.text.StringsKt
class FirstLaunchNameViewHolder {
    private var xi: ,
    private var item: FirstLaunchPageItem
    private val parentAdapter: FirstLaunchPageAdapter
    fun FirstLaunchNameViewHolder(r7: FirstLaunchNameViewBinding, r8: FirstLaunchPageAdapter): public {
        /*
        r6 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
        val r0: String = "parentAdapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
        val r0: ConstraintLayout = r7.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r6.<init>(r0)
        r6.binding = r7
        r6.parentAdapter = r8
        val r8: View = r6.itemView
        val r8: Context = r8.getContext()
        if (r8 == 0) goto L3e
        val r8: EditText = r7.nameInput
        val r0: BackgroundFactory = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
        val r1: View = r6.itemView
        val r1: Context = r1.getContext()
        val r2: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        r4 = 6
        r5 = 0
        r2 = 0
        r3 = 0
        val r0: Drawable = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.textInput$default(r0, r1, r2, r3, r4, r5)
        r8.setBackground(r0)
        L3e:
        val r8: EditText = r7.nameInput
        val r0: FirstLaunchNameViewHolder$$ExternalSyntheticLambda1 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$$ExternalSyntheticLambda1
        r0.<init>()
        r8.setOnEditorActionListener(r0)
        val r7: EditText = r7.nameInput
        val r8: String = "nameInput"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
        val r7: TextView = (android.widget.TextView) r7
        val r8: FirstLaunchNameViewHolder$_init_$lambda$0$$inlined$doOnTextChanged$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$_init_$lambda$0$$inlined$doOnTextChanged$1
        r8.<init>()
        val r8: TextWatcher = (android.text.TextWatcher) r8
        r7.addTextChangedListener(r8)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void")
    }
    private var text: Editable
    private var false: return
    private var true: return
    fun applyWindowInsets(): Unit {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val systemInsets: Insets = ContextExtKt.getSystemInsets(context)
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        itemView.setPadding(itemView.getPaddingLeft(), systemInsets.top, itemView.getPaddingRight(), systemInsets.bottom)
        ViewCompat.setOnApplyWindowInsetsListener(itemView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat applyWindowInsets$lambda$0
        applyWindowInsets$lambda$0 = FirstLaunchNameViewHolder.applyWindowInsets$lambda$0(FirstLaunchNameViewHolder.this, view, windowInsetsCompat)
        return applyWindowInsets$lambda$0
        })
    }
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var itemView: View
    private var insets: return
    private var itemView2: View
    private var insets: return
    fun bind(item: FirstLaunchPageItem): Unit {
        super.bind(item)
        item = item
        binding.nameInput.setText(item.getTextValue())
    }
    fun initialize(): Unit {
        String str
        Function1<String, Unit> onNameChanged = parentAdapter.getOnNameChanged()
        val firstLaunchPageItem: FirstLaunchPageItem = item
        if (firstLaunchPageItem == null || (str = firstLaunchPageItem.getTextValue()) == null) {
        str = ""
        onNameChanged.invoke(str)
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val firstLaunchNameViewBinding: FirstLaunchNameViewBinding = binding
        firstLaunchNameViewBinding.nameInput.setFocusable(true)
        firstLaunchNameViewBinding.nameInput.setFocusableInTouchMode(true)
        firstLaunchNameViewBinding.nameInput.post(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchNameViewHolder.initialize$lambda$0$0(FirstLaunchNameViewBinding.this, context)
        })
    }
    private var systemService: Any
    fun onKeyboardStateChanged(visible: Boolean): Unit {
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        itemView.addOnLayoutChangeListener(View.OnLayoutChangeListener() {             override // android.view.View.OnLayoutChangeListener
        void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        FirstLaunchNameViewBinding firstLaunchNameViewBinding
        view.removeOnLayoutChangeListener(this)
        val f: Float = Resources.getSystem().getDisplayMetrics().density
        val i: Int = (int) (42 * f)
        val i2: Int = (int) (48 * f)
        val i3: Int = (int) (74 * f)
        val i4: Int = (int) (440 * f)
        firstLaunchNameViewBinding = FirstLaunchNameViewHolder.binding
        if (visible && FirstLaunchNameViewHolder.itemView.getHeight() < i4) {
        val titleTextView: TextView = firstLaunchNameViewBinding.titleTextView
        Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView")
        val textView: TextView = titleTextView
        val layoutParams: LayoutParams = textView.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        layoutParams3.topMargin = i
        layoutParams3.bottomToTop = R.id.nameInput
        textView.setLayoutParams(layoutParams2)
        val nameInput: EditText = firstLaunchNameViewBinding.nameInput
        Intrinsics.checkNotNullExpressionValue(nameInput, "nameInput")
        val editText: EditText = nameInput
        val layoutParams4: LayoutParams = editText.getLayoutParams()
        if (layoutParams4 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams5: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams4
        val layoutParams6: LayoutParams = layoutParams5
        layoutParams6.topMargin = 0
        layoutParams6.bottomToBottom = 0
        editText.setLayoutParams(layoutParams5)
        return
        val titleTextView2: TextView = firstLaunchNameViewBinding.titleTextView
        Intrinsics.checkNotNullExpressionValue(titleTextView2, "titleTextView")
        val textView2: TextView = titleTextView2
        val layoutParams7: LayoutParams = textView2.getLayoutParams()
        if (layoutParams7 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams8: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams7
        val layoutParams9: LayoutParams = layoutParams8
        layoutParams9.topMargin = i3
        layoutParams9.bottomToTop = -1
        textView2.setLayoutParams(layoutParams8)
        val nameInput2: EditText = firstLaunchNameViewBinding.nameInput
        Intrinsics.checkNotNullExpressionValue(nameInput2, "nameInput")
        val editText2: EditText = nameInput2
        val layoutParams10: LayoutParams = editText2.getLayoutParams()
        if (layoutParams10 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams11: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams10
        val layoutParams12: LayoutParams = layoutParams11
        layoutParams12.topMargin = i2
        layoutParams12.bottomToBottom = -1
        editText2.setLayoutParams(layoutParams11)
        })
    }
}
