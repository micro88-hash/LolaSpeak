package com.lolaspeak.lolaspeak.modules.freespeaking.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryItemBinding;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingMyTopicsItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "holder", "FreeSpeakingMyTopicsItemViewHolder", "FreeSpeakingCategoryItemViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryItemAdapter extends ListAdapter<FreeSpeakingCategoryItem, RecyclerView.ViewHolder> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ITEM_TYPE_CATEGORY = 1;
    public static final int ITEM_TYPE_MY_TOPICS = 0;
    private final Function1<FreeSpeakingCategoryItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FreeSpeakingCategoryItemAdapter(Function1<? super FreeSpeakingCategoryItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            FreeSpeakingMyTopicsItemBinding inflate = FreeSpeakingMyTopicsItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new FreeSpeakingMyTopicsItemViewHolder(this, inflate);
        }
        FreeSpeakingCategoryItemBinding inflate2 = FreeSpeakingCategoryItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new FreeSpeakingCategoryItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !getCurrentList().get(position).isMyTopicsItem() ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FreeSpeakingCategoryItem item = getItem(position);
        if (holder instanceof FreeSpeakingMyTopicsItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((FreeSpeakingMyTopicsItemViewHolder) holder).bind(item);
        } else if (holder instanceof FreeSpeakingCategoryItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((FreeSpeakingCategoryItemViewHolder) holder).bind(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingCategoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter$FreeSpeakingMyTopicsItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingMyTopicsItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingMyTopicsItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FreeSpeakingMyTopicsItemViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingMyTopicsItemBinding binding;
        final /* synthetic */ FreeSpeakingCategoryItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeSpeakingMyTopicsItemViewHolder(FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter, FreeSpeakingMyTopicsItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingCategoryItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.highlightedButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter, FreeSpeakingCategoryItem freeSpeakingCategoryItem, View view) {
            freeSpeakingCategoryItemAdapter.onItemClicked.invoke(freeSpeakingCategoryItem);
        }

        public final void bind(final FreeSpeakingCategoryItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter$FreeSpeakingMyTopicsItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FreeSpeakingCategoryItemAdapter.FreeSpeakingMyTopicsItemViewHolder.bind$lambda$0(FreeSpeakingCategoryItemAdapter.this, item, view2);
                }
            });
            Companion companion = FreeSpeakingCategoryItemAdapter.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.alignItemAccordingToPosition(itemView, getBindingAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingCategoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter$FreeSpeakingCategoryItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingCategoryItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingCategoryItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FreeSpeakingCategoryItemViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingCategoryItemBinding binding;
        final /* synthetic */ FreeSpeakingCategoryItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeSpeakingCategoryItemViewHolder(FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter, FreeSpeakingCategoryItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingCategoryItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
                View view2 = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                view2.setBackground(backgroundFactory2.normalTextInput(context2, 6.0f, 1.0f));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter, FreeSpeakingCategoryItem freeSpeakingCategoryItem, View view) {
            freeSpeakingCategoryItemAdapter.onItemClicked.invoke(freeSpeakingCategoryItem);
        }

        public final void bind(final FreeSpeakingCategoryItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final FreeSpeakingCategoryItemAdapter freeSpeakingCategoryItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter$FreeSpeakingCategoryItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FreeSpeakingCategoryItemAdapter.FreeSpeakingCategoryItemViewHolder.bind$lambda$0(FreeSpeakingCategoryItemAdapter.this, item, view2);
                }
            });
            ImageView categoryImage = this.binding.categoryImage;
            Intrinsics.checkNotNullExpressionValue(categoryImage, "categoryImage");
            DownloadImageTask.execute$default(new DownloadImageTask(categoryImage), item.getImage(), null, 2, null);
            Companion companion = FreeSpeakingCategoryItemAdapter.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.alignItemAccordingToPosition(itemView, getBindingAdapterPosition());
            this.binding.categoryName.setText(item.getName());
            GradientProgress categoryProgress = this.binding.categoryProgress;
            Intrinsics.checkNotNullExpressionValue(categoryProgress, "categoryProgress");
            GradientProgress.setProgress$default(categoryProgress, (item.getCompletedTopics() / item.getTotalTopics()) * 100, 0L, null, 4, null);
        }
    }

    /* compiled from: FreeSpeakingCategoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FreeSpeakingCategoryItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FreeSpeakingCategoryItem oldItem, FreeSpeakingCategoryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FreeSpeakingCategoryItem oldItem, FreeSpeakingCategoryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    /* compiled from: FreeSpeakingCategoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingCategoryItemAdapter$Companion;", "", "<init>", "()V", "ITEM_TYPE_MY_TOPICS", "", "ITEM_TYPE_CATEGORY", "alignItemAccordingToPosition", "", "itemView", "Landroid/view/View;", "position", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void alignItemAccordingToPosition(View itemView, int position) {
            if (itemView.getContext() != null) {
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int dip2px = UIHelper.dip2px(context, 24.0f);
                Context context2 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int dip2px2 = UIHelper.dip2px(context2, 8.0f);
                if (position % 2 == 0) {
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                    marginLayoutParams2.setMarginStart(dip2px);
                    marginLayoutParams2.setMarginEnd(dip2px2);
                    itemView.setLayoutParams(marginLayoutParams);
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = itemView.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
                ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams3;
                marginLayoutParams4.setMarginEnd(dip2px);
                marginLayoutParams4.setMarginStart(dip2px2);
                itemView.setLayoutParams(marginLayoutParams3);
            }
        }
    }
}
