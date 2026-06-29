package com.lolaspeak.lolaspeak.components;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderBigBinding;
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderSmallBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScalingHeaderAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ScalingHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "textStyle", "Lcom/lolaspeak/lolaspeak/components/ScalingHeaderView$TextStyle;", "<init>", "(Lcom/lolaspeak/lolaspeak/components/ScalingHeaderView$TextStyle;)V", "headerView", "Lcom/lolaspeak/lolaspeak/components/ScalingHeaderView;", "titleText", "", "setTitleText", "", "value", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "onScrolled", "currentOffset", "ListHeaderViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ScalingHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private ScalingHeaderView headerView;
    private final ScalingHeaderView.TextStyle textStyle;
    private String titleText;

    /* compiled from: ScalingHeaderAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScalingHeaderView.TextStyle.values().length];
            try {
                iArr[ScalingHeaderView.TextStyle.BIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScalingHeaderView.TextStyle.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public ScalingHeaderAdapter(ScalingHeaderView.TextStyle textStyle) {
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        this.textStyle = textStyle;
        this.titleText = "";
    }

    public final void setTitleText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.titleText = value;
        notifyItemChanged(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ScalingHeaderView scalingHeaderView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = WhenMappings.$EnumSwitchMapping$0[this.textStyle.ordinal()];
        if (i == 1) {
            scalingHeaderView = ScalingRecyclerHeaderBigBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false).headerView;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            scalingHeaderView = ScalingRecyclerHeaderSmallBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false).headerView;
        }
        Intrinsics.checkNotNull(scalingHeaderView);
        return new ListHeaderViewHolder(this, scalingHeaderView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((ListHeaderViewHolder) holder).bind();
    }

    public final void onScrolled(int currentOffset) {
        ScalingHeaderView scalingHeaderView = this.headerView;
        if (scalingHeaderView != null) {
            scalingHeaderView.onScrolled(currentOffset);
        }
    }

    /* compiled from: ScalingHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ScalingHeaderAdapter$ListHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "scalingHeaderView", "Lcom/lolaspeak/lolaspeak/components/ScalingHeaderView;", "<init>", "(Lcom/lolaspeak/lolaspeak/components/ScalingHeaderAdapter;Lcom/lolaspeak/lolaspeak/components/ScalingHeaderView;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ListHeaderViewHolder extends RecyclerView.ViewHolder {
        private final ScalingHeaderView scalingHeaderView;
        final /* synthetic */ ScalingHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListHeaderViewHolder(ScalingHeaderAdapter scalingHeaderAdapter, ScalingHeaderView scalingHeaderView) {
            super(scalingHeaderView);
            Intrinsics.checkNotNullParameter(scalingHeaderView, "scalingHeaderView");
            this.this$0 = scalingHeaderAdapter;
            this.scalingHeaderView = scalingHeaderView;
            scalingHeaderAdapter.headerView = scalingHeaderView;
        }

        public final void bind() {
            this.scalingHeaderView.setTitleText(this.this$0.titleText);
        }
    }
}
