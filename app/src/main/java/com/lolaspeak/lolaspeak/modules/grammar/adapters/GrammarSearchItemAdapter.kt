package com.lolaspeak.lolaspeak.modules.grammar.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.GrammarSearchLevelItemBinding;
import com.lolaspeak.lolaspeak.databinding.GrammarSearchTopicItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarSearchItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSearchItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0015\u0016\u0017\u0018B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "GrammarSearchLevelItemViewHolder", "GrammarSearchTopicItemViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSearchItemAdapter extends ListAdapter<GrammarSearchItem, RecyclerView.ViewHolder> {
    private static final int TYPE_ITEM = 1;
    private static final int TYPE_LEVEL = 0;
    private final Function1<GrammarSearchItem, Unit> onItemSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrammarSearchItemAdapter(Function1<? super GrammarSearchItem, Unit> onItemSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        this.onItemSelected = onItemSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            GrammarSearchLevelItemBinding inflate = GrammarSearchLevelItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new GrammarSearchLevelItemViewHolder(this, inflate);
        }
        GrammarSearchTopicItemBinding inflate2 = GrammarSearchTopicItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new GrammarSearchTopicItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarSearchItem item = getItem(position);
        if (holder instanceof GrammarSearchLevelItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((GrammarSearchLevelItemViewHolder) holder).bind(item);
        } else if (holder instanceof GrammarSearchTopicItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((GrammarSearchTopicItemViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).getTopic() == null ? 0 : 1;
    }

    /* compiled from: GrammarSearchItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter$GrammarSearchLevelItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarSearchLevelItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarSearchLevelItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class GrammarSearchLevelItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarSearchLevelItemBinding binding;
        final /* synthetic */ GrammarSearchItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarSearchLevelItemViewHolder(GrammarSearchItemAdapter grammarSearchItemAdapter, GrammarSearchLevelItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarSearchItemAdapter;
            this.binding = binding;
        }

        public final void bind(GrammarSearchItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.levelTitle.setText(item.getLevelName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarSearchItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter$GrammarSearchTopicItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarSearchTopicItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarSearchTopicItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class GrammarSearchTopicItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarSearchTopicItemBinding binding;
        final /* synthetic */ GrammarSearchItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarSearchTopicItemViewHolder(GrammarSearchItemAdapter grammarSearchItemAdapter, GrammarSearchTopicItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarSearchItemAdapter;
            this.binding = binding;
            Context context = this.itemView.getContext();
            if (context != null) {
                this.itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
            }
        }

        public final void bind(final GrammarSearchItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final GrammarSearchItemAdapter grammarSearchItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarSearchItemAdapter$GrammarSearchTopicItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GrammarSearchItemAdapter.GrammarSearchTopicItemViewHolder.bind$lambda$0(GrammarSearchItemAdapter.this, item, view2);
                }
            });
            GrammarSearchTopicItemBinding grammarSearchTopicItemBinding = this.binding;
            GrammarTopic topic = item.getTopic();
            if (topic == null) {
                return;
            }
            grammarSearchTopicItemBinding.topicDescriptionCollapsed.setText(topic.getName());
            grammarSearchTopicItemBinding.topicDescriptionExpanded.setText(topic.getName());
            if (topic.getAvailable()) {
                grammarSearchTopicItemBinding.lockIcon.setVisibility(8);
                grammarSearchTopicItemBinding.topicDescriptionCollapsed.setAlpha(1.0f);
                grammarSearchTopicItemBinding.topicProgress.setVisibility(0);
                grammarSearchTopicItemBinding.topicTick.setVisibility(0);
                grammarSearchTopicItemBinding.topicProgress.setDashCount(topic.getTotal());
                grammarSearchTopicItemBinding.topicProgress.setProgress(topic.getCompleted());
                grammarSearchTopicItemBinding.topicTick.setImageResource(topic.getCompleted() >= topic.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey);
                return;
            }
            grammarSearchTopicItemBinding.lockIcon.setVisibility(0);
            grammarSearchTopicItemBinding.topicDescriptionCollapsed.setAlpha(0.3f);
            grammarSearchTopicItemBinding.topicProgress.setVisibility(8);
            grammarSearchTopicItemBinding.topicTick.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(GrammarSearchItemAdapter grammarSearchItemAdapter, GrammarSearchItem grammarSearchItem, View view) {
            grammarSearchItemAdapter.onItemSelected.invoke(grammarSearchItem);
        }
    }

    /* compiled from: GrammarSearchItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarSearchItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarSearchItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarSearchItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarSearchItem oldItem, GrammarSearchItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getLevelId() != newItem.getLevelId()) {
                return false;
            }
            GrammarTopic topic = oldItem.getTopic();
            Integer valueOf = topic != null ? Integer.valueOf(topic.getId()) : null;
            GrammarTopic topic2 = newItem.getTopic();
            return Intrinsics.areEqual(valueOf, topic2 != null ? Integer.valueOf(topic2.getId()) : null);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarSearchItem oldItem, GrammarSearchItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
