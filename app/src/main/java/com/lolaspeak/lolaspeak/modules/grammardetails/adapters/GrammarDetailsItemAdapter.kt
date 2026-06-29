package com.lolaspeak.lolaspeak.modules.grammardetails.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsItemAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u001c\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsItemAdapter$GrammarDetailsItemViewHolder;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "<init>", "(Ljava/util/List;)V", "expandedPosition", "", "initialBinding", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "GrammarDetailsItemViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsItemAdapter extends RecyclerView.Adapter<GrammarDetailsItemViewHolder> {
    private int expandedPosition;
    private boolean initialBinding;
    private final List<GrammarDetailsItem> items;

    public GrammarDetailsItemAdapter(List<GrammarDetailsItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        Iterator<GrammarDetailsItem> it = items.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().isExpanded()) {
                break;
            } else {
                i++;
            }
        }
        this.expandedPosition = i;
        this.initialBinding = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public GrammarDetailsItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarDetailsItemBinding inflate = GrammarDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarDetailsItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(GrammarDetailsItemViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* compiled from: GrammarDetailsItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsItemAdapter$GrammarDetailsItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarDetailsItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarDetailsItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarDetailsItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GrammarDetailsItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarDetailsItemBinding binding;
        final /* synthetic */ GrammarDetailsItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarDetailsItemViewHolder(final GrammarDetailsItemAdapter grammarDetailsItemAdapter, GrammarDetailsItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarDetailsItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
            binding.headerContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsItemAdapter$GrammarDetailsItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GrammarDetailsItemAdapter.GrammarDetailsItemViewHolder._init_$lambda$0(GrammarDetailsItemAdapter.this, this, view2);
                }
            });
            binding.correctionRecyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(GrammarDetailsItemAdapter grammarDetailsItemAdapter, GrammarDetailsItemViewHolder grammarDetailsItemViewHolder, View view) {
            grammarDetailsItemAdapter.initialBinding = false;
            int bindingAdapterPosition = grammarDetailsItemViewHolder.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                if (grammarDetailsItemAdapter.expandedPosition == bindingAdapterPosition) {
                    ((GrammarDetailsItem) grammarDetailsItemAdapter.items.get(bindingAdapterPosition)).setExpanded(false);
                    grammarDetailsItemAdapter.notifyItemChanged(bindingAdapterPosition);
                    grammarDetailsItemAdapter.expandedPosition = -1;
                } else {
                    if (grammarDetailsItemAdapter.expandedPosition >= 0) {
                        ((GrammarDetailsItem) grammarDetailsItemAdapter.items.get(grammarDetailsItemAdapter.expandedPosition)).setExpanded(false);
                        grammarDetailsItemAdapter.notifyItemChanged(grammarDetailsItemAdapter.expandedPosition);
                    }
                    ((GrammarDetailsItem) grammarDetailsItemAdapter.items.get(bindingAdapterPosition)).setExpanded(true);
                    grammarDetailsItemAdapter.notifyItemChanged(bindingAdapterPosition);
                    grammarDetailsItemAdapter.expandedPosition = bindingAdapterPosition;
                }
                ViewParent parent = grammarDetailsItemViewHolder.itemView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.beginDelayedTransition((ViewGroup) parent, new ChangeBounds());
            }
        }

        public final void bind(GrammarDetailsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GrammarDetailsItemBinding grammarDetailsItemBinding = this.binding;
            GrammarDetailsItemAdapter grammarDetailsItemAdapter = this.this$0;
            grammarDetailsItemBinding.headerTextView.setText(item.getItem().getExplanations());
            grammarDetailsItemBinding.contentTextView.setText(item.getItem().getExplanations());
            GrammarCorrectionAdapter grammarCorrectionAdapter = new GrammarCorrectionAdapter();
            grammarDetailsItemBinding.correctionRecyclerView.setAdapter(grammarCorrectionAdapter);
            grammarCorrectionAdapter.submitList(item.getItem().getCorrections());
            if (item.isExpanded()) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    itemView.setLayoutParams(layoutParams);
                    if (grammarDetailsItemAdapter.initialBinding) {
                        grammarDetailsItemBinding.headerTextView.setAlpha(0.0f);
                        grammarDetailsItemBinding.contentContainer.setAlpha(1.0f);
                        grammarDetailsItemBinding.chevronIcon.setRotation(180.0f);
                        grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.setAlpha(0.0f);
                        return;
                    }
                    grammarDetailsItemBinding.headerTextView.animate().alpha(0.0f).setDuration(300L).withLayer().start();
                    grammarDetailsItemBinding.contentContainer.animate().alpha(1.0f).setDuration(300L).withLayer().start();
                    grammarDetailsItemBinding.chevronIcon.animate().rotation(180.0f).setDuration(300L).withLayer().start();
                    grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.animate().alpha(0.0f).setDuration(300L).withLayer().start();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            ViewGroup.LayoutParams layoutParams2 = itemView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = (int) (68 * Resources.getSystem().getDisplayMetrics().density);
                itemView2.setLayoutParams(layoutParams2);
                if (grammarDetailsItemAdapter.initialBinding) {
                    grammarDetailsItemBinding.headerTextView.setAlpha(1.0f);
                    grammarDetailsItemBinding.contentContainer.setAlpha(0.0f);
                    grammarDetailsItemBinding.chevronIcon.setRotation(0.0f);
                    grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.setAlpha(1.0f);
                    return;
                }
                grammarDetailsItemBinding.headerTextView.animate().alpha(1.0f).setDuration(300L).withLayer().start();
                grammarDetailsItemBinding.contentContainer.animate().alpha(0.0f).setDuration(300L).withLayer().start();
                grammarDetailsItemBinding.chevronIcon.animate().rotation(0.0f).setDuration(300L).withLayer().start();
                grammarDetailsItemBinding.grammarDetailsHeaderTextGradient.animate().alpha(1.0f).setDuration(300L).withLayer().start();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}
