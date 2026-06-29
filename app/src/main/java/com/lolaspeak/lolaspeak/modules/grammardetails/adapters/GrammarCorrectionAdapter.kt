package com.lolaspeak.lolaspeak.modules.grammardetails.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.GrammarCorrectionItemBinding;
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarCorrectionAdapter.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarCorrectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem$Correction;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarCorrectionAdapter$GrammarCorrectionViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "GrammarCorrectionViewHolder", "GrammarCorrectionDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarCorrectionAdapter extends ListAdapter<GrammarDetailsItem.Correction, GrammarCorrectionViewHolder> {
    public GrammarCorrectionAdapter() {
        super(new GrammarCorrectionDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public GrammarCorrectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarCorrectionItemBinding inflate = GrammarCorrectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarCorrectionViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(GrammarCorrectionViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarDetailsItem.Correction item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: GrammarCorrectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarCorrectionAdapter$GrammarCorrectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarCorrectionItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarCorrectionAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarCorrectionItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem$Correction;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GrammarCorrectionViewHolder extends RecyclerView.ViewHolder {
        private final GrammarCorrectionItemBinding binding;
        final /* synthetic */ GrammarCorrectionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarCorrectionViewHolder(GrammarCorrectionAdapter grammarCorrectionAdapter, GrammarCorrectionItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarCorrectionAdapter;
            this.binding = binding;
        }

        public final void bind(GrammarDetailsItem.Correction item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.correctTextView.setText(item.getCorrect());
            this.binding.wrongTextView.setText(item.getWrong());
        }
    }

    /* compiled from: GrammarCorrectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/adapters/GrammarCorrectionAdapter$GrammarCorrectionDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem$Correction;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class GrammarCorrectionDiffCallBack extends DiffUtil.ItemCallback<GrammarDetailsItem.Correction> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarDetailsItem.Correction oldItem, GrammarDetailsItem.Correction newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getCorrect(), newItem.getCorrect()) && Intrinsics.areEqual(oldItem.getWrong(), newItem.getWrong());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarDetailsItem.Correction oldItem, GrammarDetailsItem.Correction newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
