package com.lolaspeak.lolaspeak.modules.languagetest.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionImageButtonBinding;
import com.lolaspeak.lolaspeak.databinding.LanguageTestOptionTextButtonBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LanguageTestOptionAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguageTestOptionAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0014\u0015\u0016\u0017B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onOptionSelected", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnOptionSelected", "()Lkotlin/jvm/functions/Function1;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "holder", "ImageButtonItemViewHolder", "TextButtonItemViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestOptionAdapter extends ListAdapter<LanguageTestOption, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_IMAGE_BUTTON = 0;
    private static final int ITEM_TYPE_TEXT_BUTTON = 1;
    private final Function1<LanguageTestOption, Unit> onOptionSelected;

    /* compiled from: LanguageTestOptionAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LanguageTestOptionType.values().length];
            try {
                iArr[LanguageTestOptionType.IMAGE_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LanguageTestOptionType.NARROW_TEXT_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LanguageTestOptionType.TALL_TEXT_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Function1<LanguageTestOption, Unit> getOnOptionSelected() {
        return this.onOptionSelected;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LanguageTestOptionAdapter(Function1<? super LanguageTestOption, Unit> onOptionSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.onOptionSelected = onOptionSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            LanguageTestOptionImageButtonBinding inflate = LanguageTestOptionImageButtonBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ImageButtonItemViewHolder(this, inflate);
        }
        LanguageTestOptionTextButtonBinding inflate2 = LanguageTestOptionTextButtonBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new TextButtonItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getType().ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2 || i == 3) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LanguageTestOption item = getItem(position);
        if (holder instanceof ImageButtonItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((ImageButtonItemViewHolder) holder).bind(item);
        } else if (holder instanceof TextButtonItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((TextButtonItemViewHolder) holder).bind(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LanguageTestOptionAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter$ImageButtonItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LanguageTestOptionImageButtonBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;Lcom/lolaspeak/lolaspeak/databinding/LanguageTestOptionImageButtonBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ImageButtonItemViewHolder extends RecyclerView.ViewHolder {
        private final LanguageTestOptionImageButtonBinding binding;
        private final Drawable normalBackground;
        private final Drawable selectedBackground;
        final /* synthetic */ LanguageTestOptionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageButtonItemViewHolder(LanguageTestOptionAdapter languageTestOptionAdapter, LanguageTestOptionImageButtonBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = languageTestOptionAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
        }

        public final void bind(final LanguageTestOption item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final LanguageTestOptionAdapter languageTestOptionAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LanguageTestOptionAdapter$ImageButtonItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LanguageTestOptionAdapter.ImageButtonItemViewHolder.bind$lambda$0(LanguageTestOptionAdapter.this, item, view2);
                }
            });
            LanguageTestOptionImageButtonBinding languageTestOptionImageButtonBinding = this.binding;
            ImageView contentImage = languageTestOptionImageButtonBinding.contentImage;
            Intrinsics.checkNotNullExpressionValue(contentImage, "contentImage");
            DownloadImageTask.execute$default(new DownloadImageTask(contentImage), item.getImage(), null, 2, null);
            if (item.getSelected()) {
                languageTestOptionImageButtonBinding.contentContainer.setBackground(this.selectedBackground);
            } else {
                languageTestOptionImageButtonBinding.contentContainer.setBackground(this.normalBackground);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(LanguageTestOptionAdapter languageTestOptionAdapter, LanguageTestOption languageTestOption, View view) {
            languageTestOptionAdapter.getOnOptionSelected().invoke(languageTestOption);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LanguageTestOptionAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter$TextButtonItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LanguageTestOptionTextButtonBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;Lcom/lolaspeak/lolaspeak/databinding/LanguageTestOptionTextButtonBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class TextButtonItemViewHolder extends RecyclerView.ViewHolder {
        private final LanguageTestOptionTextButtonBinding binding;
        private final Drawable normalBackground;
        private final Drawable selectedBackground;
        final /* synthetic */ LanguageTestOptionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextButtonItemViewHolder(LanguageTestOptionAdapter languageTestOptionAdapter, LanguageTestOptionTextButtonBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = languageTestOptionAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
        }

        public final void bind(final LanguageTestOption item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            View view = this.itemView;
            final LanguageTestOptionAdapter languageTestOptionAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LanguageTestOptionAdapter$TextButtonItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LanguageTestOptionAdapter.TextButtonItemViewHolder.bind$lambda$0(LanguageTestOptionAdapter.this, item, view2);
                }
            });
            LanguageTestOptionTextButtonBinding languageTestOptionTextButtonBinding = this.binding;
            LanguageTestOptionAdapter languageTestOptionAdapter2 = this.this$0;
            languageTestOptionTextButtonBinding.contentText.setText(item.getText());
            if (item.getSelected()) {
                languageTestOptionTextButtonBinding.contentContainer.setBackground(this.selectedBackground);
            } else {
                languageTestOptionTextButtonBinding.contentContainer.setBackground(this.normalBackground);
            }
            int dip2px = UIHelper.dip2px(context, 64.0f);
            int dip2px2 = UIHelper.dip2px(context, 56.0f);
            if (item.getType() == LanguageTestOptionType.NARROW_TEXT_BUTTON) {
                if (ContextExtKt.isSmallScreen(context)) {
                    FrameLayout contentContainer = languageTestOptionTextButtonBinding.contentContainer;
                    Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
                    FrameLayout frameLayout = contentContainer;
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = dip2px2;
                        frameLayout.setLayoutParams(layoutParams);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                FrameLayout contentContainer2 = languageTestOptionTextButtonBinding.contentContainer;
                Intrinsics.checkNotNullExpressionValue(contentContainer2, "contentContainer");
                FrameLayout frameLayout2 = contentContainer2;
                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dip2px;
                    frameLayout2.setLayoutParams(layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            int dip2px3 = UIHelper.dip2px(context, 88.0f);
            int dip2px4 = UIHelper.dip2px(context, 100.0f);
            if (ContextExtKt.isSmallScreen(context)) {
                FrameLayout contentContainer3 = languageTestOptionTextButtonBinding.contentContainer;
                Intrinsics.checkNotNullExpressionValue(contentContainer3, "contentContainer");
                FrameLayout frameLayout3 = contentContainer3;
                ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = dip2px3;
                    frameLayout3.setLayoutParams(layoutParams3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                FrameLayout contentContainer4 = languageTestOptionTextButtonBinding.contentContainer;
                Intrinsics.checkNotNullExpressionValue(contentContainer4, "contentContainer");
                FrameLayout frameLayout4 = contentContainer4;
                ViewGroup.LayoutParams layoutParams4 = frameLayout4.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = dip2px4;
                    frameLayout4.setLayoutParams(layoutParams4);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            if (getBindingAdapterPosition() == languageTestOptionAdapter2.getItemCount() - 1) {
                if (ContextExtKt.isSmallScreen(context)) {
                    ConstraintLayout root = languageTestOptionTextButtonBinding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                    ConstraintLayout constraintLayout = root;
                    ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
                    if (layoutParams5 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
                        marginLayoutParams.bottomMargin = dip2px2;
                        constraintLayout.setLayoutParams(marginLayoutParams);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ConstraintLayout root2 = languageTestOptionTextButtonBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                ConstraintLayout constraintLayout2 = root2;
                ViewGroup.LayoutParams layoutParams6 = constraintLayout2.getLayoutParams();
                if (layoutParams6 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    marginLayoutParams2.bottomMargin = dip2px;
                    constraintLayout2.setLayoutParams(marginLayoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ConstraintLayout root3 = languageTestOptionTextButtonBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            ConstraintLayout constraintLayout3 = root3;
            ViewGroup.LayoutParams layoutParams7 = constraintLayout3.getLayoutParams();
            if (layoutParams7 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7;
                marginLayoutParams3.bottomMargin = 0;
                constraintLayout3.setLayoutParams(marginLayoutParams3);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(LanguageTestOptionAdapter languageTestOptionAdapter, LanguageTestOption languageTestOption, View view) {
            languageTestOptionAdapter.getOnOptionSelected().invoke(languageTestOption);
        }
    }

    /* compiled from: LanguageTestOptionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<LanguageTestOption> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(LanguageTestOption oldItem, LanguageTestOption newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(LanguageTestOption oldItem, LanguageTestOption newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
