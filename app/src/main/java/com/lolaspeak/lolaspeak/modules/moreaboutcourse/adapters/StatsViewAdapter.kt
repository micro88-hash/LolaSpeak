package com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.StatsRecyclerRowBinding;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.StatsViewAdapter;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatsViewAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/adapters/StatsViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/model/StatsItem;", "<init>", "(Ljava/util/List;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "StatsViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StatsViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<StatsItem> items;

    public StatsViewAdapter(List<StatsItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StatsRecyclerRowBinding inflate = StatsRecyclerRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new StatsViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((StatsViewHolder) holder).bind(this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StatsViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/adapters/StatsViewAdapter$StatsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/StatsRecyclerRowBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/StatsRecyclerRowBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/model/StatsItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class StatsViewHolder extends RecyclerView.ViewHolder {
        private final StatsRecyclerRowBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatsViewHolder(StatsRecyclerRowBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(final StatsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.statLabel.setText(item.getLabelId());
            this.binding.statValue.setText(String.valueOf(item.getValue()));
            this.binding.statProgress.setGradientDrawable(item.getGradientId());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.StatsViewAdapter$StatsViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StatsViewAdapter.StatsViewHolder.bind$lambda$0(StatsViewAdapter.StatsViewHolder.this, item);
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(StatsViewHolder statsViewHolder, StatsItem statsItem) {
            GradientProgress statProgress = statsViewHolder.binding.statProgress;
            Intrinsics.checkNotNullExpressionValue(statProgress, "statProgress");
            GradientProgress.setProgress$default(statProgress, statsItem.getPercentage(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, null, 4, null);
        }
    }
}
