package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FirstLaunchNameViewHolder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\r\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchNameViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchNameViewBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchNameViewBinding;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "applyWindowInsets", "", "bind", "initialize", "onKeyboardStateChanged", "visible", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchNameViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchNameViewBinding binding;
    private FirstLaunchPageItem item;
    private final FirstLaunchPageAdapter parentAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchNameViewHolder(final com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding r7, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter r8) {
        /*
            r6 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r6.<init>(r0)
            r6.binding = r7
            r6.parentAdapter = r8
            android.view.View r8 = r6.itemView
            android.content.Context r8 = r8.getContext()
            if (r8 == 0) goto L3e
            android.widget.EditText r8 = r7.nameInput
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r0 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r1 = r6.itemView
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            android.graphics.drawable.Drawable r0 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.textInput$default(r0, r1, r2, r3, r4, r5)
            r8.setBackground(r0)
        L3e:
            android.widget.EditText r8 = r7.nameInput
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$$ExternalSyntheticLambda1 r0 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r8.setOnEditorActionListener(r0)
            android.widget.EditText r7 = r7.nameInput
            java.lang.String r8 = "nameInput"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            android.widget.TextView r7 = (android.widget.TextView) r7
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$_init_$lambda$0$$inlined$doOnTextChanged$1 r8 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$_init_$lambda$0$$inlined$doOnTextChanged$1
            r8.<init>()
            android.text.TextWatcher r8 = (android.text.TextWatcher) r8
            r7.addTextChangedListener(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void");
    }

    static final boolean lambda$0$0(FirstLaunchNameViewBinding firstLaunchNameViewBinding, FirstLaunchNameViewHolder firstLaunchNameViewHolder, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            Editable text = firstLaunchNameViewBinding.nameInput.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (StringsKt.trim(text).length() > 1) {
                firstLaunchNameViewHolder.parentAdapter.getOnNameEntered().invoke();
                return false;
            }
        }
        return true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    protected void applyWindowInsets() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Insets systemInsets = ContextExtKt.getSystemInsets(context);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setPadding(itemView.getPaddingLeft(), systemInsets.top, itemView.getPaddingRight(), systemInsets.bottom);
        ViewCompat.setOnApplyWindowInsetsListener(this.itemView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat applyWindowInsets$lambda$0;
                applyWindowInsets$lambda$0 = FirstLaunchNameViewHolder.applyWindowInsets$lambda$0(FirstLaunchNameViewHolder.this, view, windowInsetsCompat);
                return applyWindowInsets$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyWindowInsets$lambda$0(FirstLaunchNameViewHolder firstLaunchNameViewHolder, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (isVisible) {
            View itemView = firstLaunchNameViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemView.setPadding(itemView.getPaddingLeft(), insets2.top, itemView.getPaddingRight(), i);
            return insets;
        }
        View itemView2 = firstLaunchNameViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        itemView2.setPadding(itemView2.getPaddingLeft(), insets2.top, itemView2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(FirstLaunchPageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        this.item = item;
        this.binding.nameInput.setText(item.getTextValue());
    }

    public final void initialize() {
        String str;
        Function1<String, Unit> onNameChanged = this.parentAdapter.getOnNameChanged();
        FirstLaunchPageItem firstLaunchPageItem = this.item;
        if (firstLaunchPageItem == null || (str = firstLaunchPageItem.getTextValue()) == null) {
            str = "";
        }
        onNameChanged.invoke(str);
        final Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        final FirstLaunchNameViewBinding firstLaunchNameViewBinding = this.binding;
        firstLaunchNameViewBinding.nameInput.setFocusable(true);
        firstLaunchNameViewBinding.nameInput.setFocusableInTouchMode(true);
        firstLaunchNameViewBinding.nameInput.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchNameViewHolder.initialize$lambda$0$0(FirstLaunchNameViewBinding.this, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$0(FirstLaunchNameViewBinding firstLaunchNameViewBinding, Context context) {
        firstLaunchNameViewBinding.nameInput.requestFocus();
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(firstLaunchNameViewBinding.nameInput, 1);
    }

    public final void onKeyboardStateChanged(final boolean visible) {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder$onKeyboardStateChanged$$inlined$doOnNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                FirstLaunchNameViewBinding firstLaunchNameViewBinding;
                view.removeOnLayoutChangeListener(this);
                float f = Resources.getSystem().getDisplayMetrics().density;
                int i = (int) (42 * f);
                int i2 = (int) (48 * f);
                int i3 = (int) (74 * f);
                int i4 = (int) (440 * f);
                firstLaunchNameViewBinding = FirstLaunchNameViewHolder.this.binding;
                if (visible && FirstLaunchNameViewHolder.this.itemView.getHeight() < i4) {
                    TextView titleTextView = firstLaunchNameViewBinding.titleTextView;
                    Intrinsics.checkNotNullExpressionValue(titleTextView, "titleTextView");
                    TextView textView = titleTextView;
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
                    layoutParams3.topMargin = i;
                    layoutParams3.bottomToTop = R.id.nameInput;
                    textView.setLayoutParams(layoutParams2);
                    EditText nameInput = firstLaunchNameViewBinding.nameInput;
                    Intrinsics.checkNotNullExpressionValue(nameInput, "nameInput");
                    EditText editText = nameInput;
                    ViewGroup.LayoutParams layoutParams4 = editText.getLayoutParams();
                    if (layoutParams4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
                    ConstraintLayout.LayoutParams layoutParams6 = layoutParams5;
                    layoutParams6.topMargin = 0;
                    layoutParams6.bottomToBottom = 0;
                    editText.setLayoutParams(layoutParams5);
                    return;
                }
                TextView titleTextView2 = firstLaunchNameViewBinding.titleTextView;
                Intrinsics.checkNotNullExpressionValue(titleTextView2, "titleTextView");
                TextView textView2 = titleTextView2;
                ViewGroup.LayoutParams layoutParams7 = textView2.getLayoutParams();
                if (layoutParams7 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
                ConstraintLayout.LayoutParams layoutParams9 = layoutParams8;
                layoutParams9.topMargin = i3;
                layoutParams9.bottomToTop = -1;
                textView2.setLayoutParams(layoutParams8);
                EditText nameInput2 = firstLaunchNameViewBinding.nameInput;
                Intrinsics.checkNotNullExpressionValue(nameInput2, "nameInput");
                EditText editText2 = nameInput2;
                ViewGroup.LayoutParams layoutParams10 = editText2.getLayoutParams();
                if (layoutParams10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams11 = (ConstraintLayout.LayoutParams) layoutParams10;
                ConstraintLayout.LayoutParams layoutParams12 = layoutParams11;
                layoutParams12.topMargin = i2;
                layoutParams12.bottomToBottom = -1;
                editText2.setLayoutParams(layoutParams11);
            }
        });
    }
}
