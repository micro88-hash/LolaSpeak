package com.lolaspeak.lolaspeak.modules.episodeinfo.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowBinding;
import com.lolaspeak.lolaspeak.databinding.EpisodeInfoRecyclerRowRecordingBinding;
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoViewAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u0016\u0010\u0015\u001a\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "data", "", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "listener", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter$OnItemClickListener;", "<init>", "(Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter$OnItemClickListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "getItemViewType", "update", "OnItemClickListener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private List<EpisodeInfoItem> data;
    private final OnItemClickListener listener;

    /* compiled from: EpisodeInfoViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter$OnItemClickListener;", "", "onPracticeRequested", "", "onOscarRequested", "onTipsRequested", "onPronunciationRequested", "onRecordingRequested", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemClickListener {
        void onOscarRequested();

        void onPracticeRequested();

        void onPronunciationRequested();

        void onRecordingRequested();

        void onTipsRequested();
    }

    /* compiled from: EpisodeInfoViewAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EpisodeInfoItem.ButtonType.values().length];
            try {
                iArr[EpisodeInfoItem.ButtonType.TRAINING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonType.PRONUNCIATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonType.TIPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonType.ACTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EpisodeInfoItem.ButtonType.RECORDING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EpisodeInfoViewAdapter(List<EpisodeInfoItem> data, OnItemClickListener listener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.data = data;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == EpisodeInfoItem.ButtonType.RECORDING.getItemViewType()) {
            EpisodeInfoRecyclerRowRecordingBinding inflate = EpisodeInfoRecyclerRowRecordingBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new EpisodeInfoRecordingViewHolder(inflate);
        }
        EpisodeInfoRecyclerRowBinding inflate2 = EpisodeInfoRecyclerRowBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new EpisodeInfoButtonViewHolder(inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof EpisodeInfoButtonViewHolder) {
            EpisodeInfoButtonViewHolder episodeInfoButtonViewHolder = (EpisodeInfoButtonViewHolder) holder;
            episodeInfoButtonViewHolder.configure(this.data.get(position));
            episodeInfoButtonViewHolder.setOnClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onBindViewHolder$lambda$0;
                    onBindViewHolder$lambda$0 = EpisodeInfoViewAdapter.onBindViewHolder$lambda$0(EpisodeInfoViewAdapter.this, position);
                    return onBindViewHolder$lambda$0;
                }
            });
        }
        if (holder instanceof EpisodeInfoRecordingViewHolder) {
            ((EpisodeInfoRecordingViewHolder) holder).setOnClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onBindViewHolder$lambda$1;
                    onBindViewHolder$lambda$1 = EpisodeInfoViewAdapter.onBindViewHolder$lambda$1(EpisodeInfoViewAdapter.this);
                    return onBindViewHolder$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(EpisodeInfoViewAdapter episodeInfoViewAdapter, int i) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[episodeInfoViewAdapter.data.get(i).getType().ordinal()];
        if (i2 == 1) {
            episodeInfoViewAdapter.listener.onPracticeRequested();
        } else if (i2 == 2) {
            episodeInfoViewAdapter.listener.onPronunciationRequested();
        } else if (i2 == 3) {
            episodeInfoViewAdapter.listener.onTipsRequested();
        } else if (i2 == 4) {
            episodeInfoViewAdapter.listener.onOscarRequested();
        } else if (i2 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$1(EpisodeInfoViewAdapter episodeInfoViewAdapter) {
        episodeInfoViewAdapter.listener.onRecordingRequested();
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.data.get(position).getType().getItemViewType();
    }

    public final void update(List<EpisodeInfoItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        notifyDataSetChanged();
    }
}
