package com.lolaspeak.lolaspeak.modules.languagetest.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.GrammarTestFillInBlankItemBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GrammarTestFillInBlanksItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestFillInBlanksItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "payloads", "", "", "GrammarTestFillInBlanksItemViewHolder", "ItemDiffCallBack", "ItemStateAndTextPayload", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTestFillInBlanksItemAdapter extends ListAdapter<GrammarTestFillInBlanksItem, RecyclerView.ViewHolder> {
    public GrammarTestFillInBlanksItemAdapter() {
        super(new ItemDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarTestFillInBlankItemBinding inflate = GrammarTestFillInBlankItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarTestFillInBlanksItemViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) payloads);
        if (lastOrNull instanceof ItemStateAndTextPayload) {
            ItemStateAndTextPayload itemStateAndTextPayload = (ItemStateAndTextPayload) lastOrNull;
            ((GrammarTestFillInBlanksItemViewHolder) holder).bindItemStateAndText(itemStateAndTextPayload.getState(), itemStateAndTextPayload.getText());
        } else {
            onBindViewHolder(holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarTestFillInBlanksItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((GrammarTestFillInBlanksItemViewHolder) holder).bind(item);
    }

    /* compiled from: GrammarTestFillInBlanksItemAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestFillInBlanksItemAdapter$GrammarTestFillInBlanksItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarTestFillInBlankItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/GrammarTestFillInBlankItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem;", "bindItemStateAndText", "state", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "text", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GrammarTestFillInBlanksItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarTestFillInBlankItemBinding binding;

        /* compiled from: GrammarTestFillInBlanksItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GrammarTestFillInBlanksItem.State.values().length];
                try {
                    iArr[GrammarTestFillInBlanksItem.State.NORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GrammarTestFillInBlanksItem.State.ANSWERED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarTestFillInBlanksItemViewHolder(GrammarTestFillInBlankItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
            View view = binding.blankBackground;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(backgroundFactory.listItemNormal(context, 8.0f, 1.0f));
        }

        public final void bind(GrammarTestFillInBlanksItem item) {
            Float valueOf;
            Intrinsics.checkNotNullParameter(item, "item");
            GrammarTestFillInBlankItemBinding grammarTestFillInBlankItemBinding = this.binding;
            if (item.isBlank()) {
                Iterator<T> it = item.getOptions().iterator();
                if (it.hasNext()) {
                    float measureText = grammarTestFillInBlankItemBinding.itemTextView.getPaint().measureText((String) it.next());
                    while (it.hasNext()) {
                        measureText = Math.max(measureText, grammarTestFillInBlankItemBinding.itemTextView.getPaint().measureText((String) it.next()));
                    }
                    valueOf = Float.valueOf(measureText);
                } else {
                    valueOf = null;
                }
                Context context = this.itemView.getContext();
                if (valueOf != null && !Float.isNaN(valueOf.floatValue()) && context != null) {
                    int dip2px = UIHelper.dip2px(context, ContextExtKt.isSmallScreen(context) ? 12.0f : 20.0f);
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = MathKt.roundToInt(valueOf.floatValue() + dip2px);
                        itemView.setLayoutParams(layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                grammarTestFillInBlankItemBinding.blankBackground.setVisibility(0);
            } else {
                grammarTestFillInBlankItemBinding.blankBackground.setVisibility(8);
            }
            bindItemStateAndText(item.getState(), item.getText());
        }

        public final void bindItemStateAndText(GrammarTestFillInBlanksItem.State state, String text) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(text, "text");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            GrammarTestFillInBlankItemBinding grammarTestFillInBlankItemBinding = this.binding;
            int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i == 1) {
                grammarTestFillInBlankItemBinding.itemTextView.setTextColor(context.getColor(R.color.text_label01));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                grammarTestFillInBlankItemBinding.itemTextView.setTextColor(Color.parseColor("#2ED9FF"));
            }
            grammarTestFillInBlankItemBinding.itemTextView.setText(text);
        }
    }

    /* compiled from: GrammarTestFillInBlanksItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestFillInBlanksItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "getChangePayload", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarTestFillInBlanksItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarTestFillInBlanksItem oldItem, GrammarTestFillInBlanksItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarTestFillInBlanksItem oldItem, GrammarTestFillInBlanksItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(GrammarTestFillInBlanksItem oldItem, GrammarTestFillInBlanksItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getState() != newItem.getState() || !Intrinsics.areEqual(oldItem.getText(), newItem.getText())) {
                return new ItemStateAndTextPayload(newItem.getState(), newItem.getText());
            }
            return super.getChangePayload(oldItem, newItem);
        }
    }

    /* compiled from: GrammarTestFillInBlanksItemAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestFillInBlanksItemAdapter$ItemStateAndTextPayload;", "", "state", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "text", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;Ljava/lang/String;)V", "getState", "()Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem$State;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ItemStateAndTextPayload {
        private final GrammarTestFillInBlanksItem.State state;
        private final String text;

        public static /* synthetic */ ItemStateAndTextPayload copy$default(ItemStateAndTextPayload itemStateAndTextPayload, GrammarTestFillInBlanksItem.State state, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                state = itemStateAndTextPayload.state;
            }
            if ((i & 2) != 0) {
                str = itemStateAndTextPayload.text;
            }
            return itemStateAndTextPayload.copy(state, str);
        }

        /* renamed from: component1, reason: from getter */
        public final GrammarTestFillInBlanksItem.State getState() {
            return this.state;
        }

        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final ItemStateAndTextPayload copy(GrammarTestFillInBlanksItem.State state, String text) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(text, "text");
            return new ItemStateAndTextPayload(state, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemStateAndTextPayload)) {
                return false;
            }
            ItemStateAndTextPayload itemStateAndTextPayload = (ItemStateAndTextPayload) other;
            return this.state == itemStateAndTextPayload.state && Intrinsics.areEqual(this.text, itemStateAndTextPayload.text);
        }

        public int hashCode() {
            return (this.state.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "ItemStateAndTextPayload(state=" + this.state + ", text=" + this.text + ")";
        }

        public ItemStateAndTextPayload(GrammarTestFillInBlanksItem.State state, String text) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(text, "text");
            this.state = state;
            this.text = text;
        }

        public final GrammarTestFillInBlanksItem.State getState() {
            return this.state;
        }

    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarTestFillInBlanksItem.State.values().length];
        try {
            iArr[GrammarTestFillInBlanksItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarTestFillInBlanksItem.State.ANSWERED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarTestFillInBlanksItem.State.values().length];
        try {
            iArr[GrammarTestFillInBlanksItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarTestFillInBlanksItem.State.ANSWERED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
