package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchListItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0015\u0016\u0017\u0018\u0019B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$ViewHolder;", "itemsMatchParentWidth", "", "multiselect", "onItemSelected", "Lkotlin/Function1;", "", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "ViewHolder", "WrapContentViewHolder", "MatchParentViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchListItemAdapter extends ListAdapter<FirstLaunchListItem, ViewHolder> {
    private static final int ITEM_TYPE_MATCH_PARENT = 0;
    private static final int ITEM_TYPE_WRAP_CONTENT = 1;
    private final boolean itemsMatchParentWidth;
    private final boolean multiselect;
    private final Function1<FirstLaunchListItem, Unit> onItemSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FirstLaunchListItemAdapter(boolean z, boolean z2, Function1<? super FirstLaunchListItem, Unit> onItemSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        this.itemsMatchParentWidth = z;
        this.multiselect = z2;
        this.onItemSelected = onItemSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            FirstLaunchListItemMatchParentBinding inflate = FirstLaunchListItemMatchParentBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new MatchParentViewHolder(this, inflate);
        }
        FirstLaunchListItemWrapContentBinding inflate2 = FirstLaunchListItemWrapContentBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new WrapContentViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FirstLaunchListItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.itemsMatchParentWidth ? 1 : 0;
    }

    /* compiled from: FirstLaunchListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ViewHolder extends RecyclerView.ViewHolder {
        public abstract void bind(FirstLaunchListItem item);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FirstLaunchListItemAdapter.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0092\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0017R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$WrapContentViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;Landroid/view/View;)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemMatchParentBinding;", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemMatchParentBinding;)V", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemWrapContentBinding;", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemWrapContentBinding;)V", "itemIcon", "Landroid/widget/ImageView;", "itemStateIcon", "itemLabel", "Landroid/widget/TextView;", "getItemLabel", "()Landroid/widget/TextView;", "setItemLabel", "(Landroid/widget/TextView;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    class WrapContentViewHolder extends ViewHolder {
        private ImageView itemIcon;
        protected TextView itemLabel;
        private ImageView itemStateIcon;
        private final Drawable normalBackground;
        private final Drawable selectedBackground;

        private WrapContentViewHolder(View view) {
            super(view);
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
        }

        protected final TextView getItemLabel() {
            TextView textView = this.itemLabel;
            if (textView != null) {
                return textView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("itemLabel");
            return null;
        }

        protected final void setItemLabel(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.itemLabel = textView;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public WrapContentViewHolder(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter r3, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                r2.<init>(r0)
                android.widget.ImageView r3 = r4.itemIcon
                java.lang.String r0 = "itemIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.itemIcon = r3
                android.widget.ImageView r3 = r4.itemStateIcon
                java.lang.String r0 = "itemStateIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.itemStateIcon = r3
                android.widget.TextView r3 = r4.itemLabel
                java.lang.String r4 = "itemLabel"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.setItemLabel(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.WrapContentViewHolder.<init>(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding):void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public WrapContentViewHolder(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter r3, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                r2.<init>(r0)
                android.widget.ImageView r3 = r4.itemIcon
                java.lang.String r0 = "itemIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.itemIcon = r3
                android.widget.ImageView r3 = r4.itemStateIcon
                java.lang.String r0 = "itemStateIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.itemStateIcon = r3
                android.widget.TextView r3 = r4.itemLabel
                java.lang.String r4 = "itemLabel"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.setItemLabel(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.WrapContentViewHolder.<init>(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding):void");
        }

        @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.ViewHolder
        public void bind(final FirstLaunchListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final FirstLaunchListItemAdapter firstLaunchListItemAdapter = FirstLaunchListItemAdapter.this;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter$WrapContentViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FirstLaunchListItemAdapter.WrapContentViewHolder.bind$lambda$0(FirstLaunchListItemAdapter.WrapContentViewHolder.this, firstLaunchListItemAdapter, item, view2);
                }
            });
            ImageView imageView = this.itemIcon;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemIcon");
                imageView = null;
            }
            imageView.setVisibility(item.getShowIcon() ? 0 : 8);
            if (item.getIconResource() != 0) {
                ImageView imageView3 = this.itemIcon;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemIcon");
                    imageView3 = null;
                }
                imageView3.setImageResource(item.getIconResource());
            } else if (item.getIconUrl().length() > 0) {
                ImageView imageView4 = this.itemIcon;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemIcon");
                    imageView4 = null;
                }
                DownloadImageTask.execute$default(new DownloadImageTask(imageView4), item.getIconUrl(), false, null, 4, null);
            } else {
                ImageView imageView5 = this.itemIcon;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemIcon");
                    imageView5 = null;
                }
                imageView5.setImageResource(R.color.transparent);
            }
            if (item.getLabelResource() != 0) {
                getItemLabel().setText(item.getLabelResource());
            } else {
                getItemLabel().setText(item.getLabel());
            }
            if (item.getSelected()) {
                this.itemView.setBackground(this.selectedBackground);
            } else {
                this.itemView.setBackground(this.normalBackground);
            }
            ImageView imageView6 = this.itemStateIcon;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon");
                imageView6 = null;
            }
            imageView6.setVisibility(item.getShowCheckBox() ? 0 : 8);
            if (item.getSelected()) {
                if (FirstLaunchListItemAdapter.this.multiselect) {
                    ImageView imageView7 = this.itemStateIcon;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon");
                    } else {
                        imageView2 = imageView7;
                    }
                    imageView2.setImageResource(R.drawable.list_icon_multiselect_selected_32);
                    return;
                }
                ImageView imageView8 = this.itemStateIcon;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon");
                } else {
                    imageView2 = imageView8;
                }
                imageView2.setImageResource(R.drawable.list_icon_selected_32);
                return;
            }
            if (FirstLaunchListItemAdapter.this.multiselect) {
                ImageView imageView9 = this.itemStateIcon;
                if (imageView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon");
                } else {
                    imageView2 = imageView9;
                }
                imageView2.setImageResource(R.drawable.list_icon_multiselect_unselected_32);
                return;
            }
            ImageView imageView10 = this.itemStateIcon;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon");
            } else {
                imageView2 = imageView10;
            }
            imageView2.setImageResource(R.color.transparent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WrapContentViewHolder wrapContentViewHolder, FirstLaunchListItemAdapter firstLaunchListItemAdapter, FirstLaunchListItem firstLaunchListItem, View view) {
            View itemView = wrapContentViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtKt.performHapticFeedback(itemView);
            firstLaunchListItemAdapter.onItemSelected.invoke(firstLaunchListItem);
        }
    }

    /* compiled from: FirstLaunchListItemAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$MatchParentViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$WrapContentViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemMatchParentBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchListItemMatchParentBinding;)V", "itemLabelCentered", "Landroid/widget/TextView;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class MatchParentViewHolder extends WrapContentViewHolder {
        private final TextView itemLabelCentered;
        final /* synthetic */ FirstLaunchListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MatchParentViewHolder(FirstLaunchListItemAdapter firstLaunchListItemAdapter, FirstLaunchListItemMatchParentBinding binding) {
            super(firstLaunchListItemAdapter, binding);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = firstLaunchListItemAdapter;
            TextView itemLabelCentered = binding.itemLabelCentered;
            Intrinsics.checkNotNullExpressionValue(itemLabelCentered, "itemLabelCentered");
            this.itemLabelCentered = itemLabelCentered;
        }

        @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.WrapContentViewHolder, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.ViewHolder
        public void bind(FirstLaunchListItem item) {
            TextView itemLabel;
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item);
            if (item.getCenterText()) {
                getItemLabel().setText("");
                itemLabel = this.itemLabelCentered;
            } else {
                this.itemLabelCentered.setText("");
                itemLabel = getItemLabel();
            }
            if (item.getLabelResource() != 0) {
                itemLabel.setText(item.getLabelResource());
            } else {
                itemLabel.setText(item.getLabel());
            }
        }
    }

    /* compiled from: FirstLaunchListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FirstLaunchListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FirstLaunchListItem oldItem, FirstLaunchListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId() && Intrinsics.areEqual(oldItem.getValue(), newItem.getValue());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FirstLaunchListItem oldItem, FirstLaunchListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
