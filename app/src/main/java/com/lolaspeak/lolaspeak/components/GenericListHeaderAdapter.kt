package com.lolaspeak.lolaspeak.components;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter;
import com.lolaspeak.lolaspeak.databinding.GenericListHeaderBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GenericListHeaderAdapter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001b\u001cB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rJ\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCloseClickListener", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "titlePaddingTop", "", "titleText", "", "closeButtonType", "Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter$CloseButtonType;", "setTitleText", "value", "setTitlePaddingTop", "setCloseButtonType", "type", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "ListHeaderViewHolder", "CloseButtonType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GenericListHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private CloseButtonType closeButtonType;
    private final Function0<Unit> onCloseClickListener;
    private int titlePaddingTop;
    private String titleText;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public GenericListHeaderAdapter(Function0<Unit> onCloseClickListener) {
        Intrinsics.checkNotNullParameter(onCloseClickListener, "onCloseClickListener");
        this.onCloseClickListener = onCloseClickListener;
        this.titleText = "";
        this.closeButtonType = CloseButtonType.ARROW;
    }

    public final void setTitleText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.titleText = value;
        notifyItemChanged(0);
    }

    public final void setTitlePaddingTop(int value) {
        this.titlePaddingTop = value;
        notifyItemChanged(0);
    }

    public final void setCloseButtonType(CloseButtonType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.closeButtonType = type;
        notifyItemChanged(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GenericListHeaderBinding inflate = GenericListHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ListHeaderViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((ListHeaderViewHolder) holder).bind();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GenericListHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter$ListHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GenericListHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/GenericListHeaderBinding;)V", "bind", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ListHeaderViewHolder extends RecyclerView.ViewHolder {
        private final GenericListHeaderBinding binding;
        final /* synthetic */ GenericListHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListHeaderViewHolder(final GenericListHeaderAdapter genericListHeaderAdapter, GenericListHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = genericListHeaderAdapter;
            this.binding = binding;
            binding.arrowCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter$ListHeaderViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenericListHeaderAdapter.ListHeaderViewHolder._init_$lambda$0(GenericListHeaderAdapter.this, view);
                }
            });
            binding.crossCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter$ListHeaderViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GenericListHeaderAdapter.ListHeaderViewHolder._init_$lambda$1(GenericListHeaderAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(GenericListHeaderAdapter genericListHeaderAdapter, View view) {
            genericListHeaderAdapter.onCloseClickListener.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(GenericListHeaderAdapter genericListHeaderAdapter, View view) {
            genericListHeaderAdapter.onCloseClickListener.invoke();
        }

        public final void bind() {
            this.binding.titleLabel.setText(this.this$0.titleText);
            this.binding.titleLabel.setPadding(0, this.this$0.titlePaddingTop, 0, 0);
            ImageButton arrowCloseButton = this.binding.arrowCloseButton;
            Intrinsics.checkNotNullExpressionValue(arrowCloseButton, "arrowCloseButton");
            arrowCloseButton.setVisibility(this.this$0.closeButtonType == CloseButtonType.ARROW ? 0 : 8);
            ImageButton crossCloseButton = this.binding.crossCloseButton;
            Intrinsics.checkNotNullExpressionValue(crossCloseButton, "crossCloseButton");
            crossCloseButton.setVisibility(this.this$0.closeButtonType == CloseButtonType.CROSS ? 0 : 8);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: GenericListHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter$CloseButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "ARROW", "CROSS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CloseButtonType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CloseButtonType[] $VALUES;
        public static final CloseButtonType ARROW = new CloseButtonType("ARROW", 0);
        public static final CloseButtonType CROSS = new CloseButtonType("CROSS", 1);

        private static final /* synthetic */ CloseButtonType[] $values() {
            return new CloseButtonType[]{ARROW, CROSS};
        }

        public static EnumEntries<CloseButtonType> getEntries() {
            return $ENTRIES;
        }

        public static CloseButtonType valueOf(String str) {
            return (CloseButtonType) Enum.valueOf(CloseButtonType.class, str);
        }

        public static CloseButtonType[] values() {
            return (CloseButtonType[]) $VALUES.clone();
        }

        private CloseButtonType(String str, int i) {
        }

        static {
            CloseButtonType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
