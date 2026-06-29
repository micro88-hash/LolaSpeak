package com.lolaspeak.lolaspeak.modules.custompractice.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptImageItemBinding;
import com.lolaspeak.lolaspeak.databinding.SpeakSearchPromptTextItemBinding;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchPromptItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "SpeakSearchPromptImageItemViewHolder", "SpeakSearchPromptTextItemViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SearchPromptItemAdapter extends ListAdapter<SearchPromptItem, RecyclerView.ViewHolder> {
    private static final int TYPE_CHAT_ITEM = 0;
    private static final int TYPE_PROMPT_ITEM = 1;
    private final Function1<SearchPromptItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchPromptItemAdapter(Function1<? super SearchPromptItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            SpeakSearchPromptImageItemBinding inflate = SpeakSearchPromptImageItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new SpeakSearchPromptImageItemViewHolder(this, inflate);
        }
        SpeakSearchPromptTextItemBinding inflate2 = SpeakSearchPromptTextItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new SpeakSearchPromptTextItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SearchPromptItem item = getItem(position);
        if (holder instanceof SpeakSearchPromptImageItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((SpeakSearchPromptImageItemViewHolder) holder).bind(item);
        } else if (holder instanceof SpeakSearchPromptTextItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((SpeakSearchPromptTextItemViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !getCurrentList().get(position).isContentItem() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SearchPromptItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter$SpeakSearchPromptImageItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakSearchPromptImageItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SpeakSearchPromptImageItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SpeakSearchPromptImageItemViewHolder extends RecyclerView.ViewHolder {
        private final SpeakSearchPromptImageItemBinding binding;
        final /* synthetic */ SearchPromptItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpeakSearchPromptImageItemViewHolder(SearchPromptItemAdapter searchPromptItemAdapter, SpeakSearchPromptImageItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = searchPromptItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SearchPromptItemAdapter searchPromptItemAdapter, SearchPromptItem searchPromptItem, View view) {
            searchPromptItemAdapter.onItemClicked.invoke(searchPromptItem);
        }

        public final void bind(final SearchPromptItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SearchPromptItemAdapter searchPromptItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter$SpeakSearchPromptImageItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SearchPromptItemAdapter.SpeakSearchPromptImageItemViewHolder.bind$lambda$0(SearchPromptItemAdapter.this, item, view2);
                }
            });
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 64.0f);
            int dip2px2 = UIHelper.dip2px(context, 96.0f);
            AiContentDisplayData contentDisplayData = item.getContentDisplayData();
            AiContentType type = contentDisplayData != null ? contentDisplayData.getType() : null;
            if (type != null) {
                if (type == AiContentType.AI_CHAT) {
                    ImageView generatedChatLogo = this.binding.generatedChatLogo;
                    Intrinsics.checkNotNullExpressionValue(generatedChatLogo, "generatedChatLogo");
                    ImageView imageView = generatedChatLogo;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = dip2px2;
                        layoutParams.width = dip2px2;
                        imageView.setLayoutParams(layoutParams);
                        ImageView generatedChatLogo2 = this.binding.generatedChatLogo;
                        Intrinsics.checkNotNullExpressionValue(generatedChatLogo2, "generatedChatLogo");
                        DownloadImageTask.execute$default(new DownloadImageTask(generatedChatLogo2), item.getContentDisplayData().getImage(), null, 2, null);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                ImageView generatedChatLogo3 = this.binding.generatedChatLogo;
                Intrinsics.checkNotNullExpressionValue(generatedChatLogo3, "generatedChatLogo");
                ImageView imageView2 = generatedChatLogo3;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dip2px;
                    layoutParams2.width = dip2px;
                    imageView2.setLayoutParams(layoutParams2);
                    this.binding.generatedChatLogo.setImageResource(type.getCoverImage());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            this.binding.generatedChatLogo.setImageResource(R.color.transparent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SearchPromptItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter$SpeakSearchPromptTextItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakSearchPromptTextItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SpeakSearchPromptTextItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SpeakSearchPromptTextItemViewHolder extends RecyclerView.ViewHolder {
        private final SpeakSearchPromptTextItemBinding binding;
        final /* synthetic */ SearchPromptItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpeakSearchPromptTextItemViewHolder(SearchPromptItemAdapter searchPromptItemAdapter, SpeakSearchPromptTextItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = searchPromptItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SearchPromptItemAdapter searchPromptItemAdapter, SearchPromptItem searchPromptItem, View view) {
            searchPromptItemAdapter.onItemClicked.invoke(searchPromptItem);
        }

        public final void bind(final SearchPromptItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SearchPromptItemAdapter searchPromptItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter$SpeakSearchPromptTextItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SearchPromptItemAdapter.SpeakSearchPromptTextItemViewHolder.bind$lambda$0(SearchPromptItemAdapter.this, item, view2);
                }
            });
            this.binding.promptTextView.setText(StringExtKt.getSplitInTwoLines(item.getPromptText()));
        }
    }

    /* compiled from: SearchPromptItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<SearchPromptItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SearchPromptItem oldItem, SearchPromptItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getPromptText(), newItem.getPromptText());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SearchPromptItem oldItem, SearchPromptItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
