package com.lolaspeak.lolaspeak.modules.wordspractice.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleSourceWordItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PuzzleSourceWordItemAdapter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001dB/\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J&\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleSourceWordItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "", "onTextToSpeech", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "isLocked", "", "()Z", "setLocked", "(Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", "PuzzleSourceWordItemViewHolder", "PuzzleSourceWordItemDiffCallBack", "IsSelectedPayload", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PuzzleSourceWordItemAdapter extends ListAdapter<PuzzleSourceWordItem, RecyclerView.ViewHolder> {
    private boolean isLocked;
    private final Function1<Integer, Unit> onItemClicked;
    private final Function1<String, Unit> onTextToSpeech;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PuzzleSourceWordItemAdapter(Function1<? super Integer, Unit> onItemClicked, Function1<? super String, Unit> onTextToSpeech) {
        super(new PuzzleSourceWordItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onTextToSpeech, "onTextToSpeech");
        this.onItemClicked = onItemClicked;
        this.onTextToSpeech = onTextToSpeech;
    }

    /* renamed from: isLocked, reason: from getter */
    public final boolean getIsLocked() {
        return this.isLocked;
    }

    public final void setLocked(boolean z) {
        this.isLocked = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsPuzzleSourceWordItemBinding inflate = WordsPuzzleSourceWordItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new PuzzleSourceWordItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) payloads);
        if (lastOrNull instanceof IsSelectedPayload) {
            ((PuzzleSourceWordItemViewHolder) holder).bindIsSelected(((IsSelectedPayload) lastOrNull).isSelected());
        } else {
            onBindViewHolder(holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PuzzleSourceWordItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((PuzzleSourceWordItemViewHolder) holder).bind(item);
    }

    /* compiled from: PuzzleSourceWordItemAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter$PuzzleSourceWordItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzleSourceWordItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzleSourceWordItemBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "itemId", "", "isSelected", "", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleSourceWordItem;", "bindIsSelected", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PuzzleSourceWordItemViewHolder extends RecyclerView.ViewHolder {
        private final WordsPuzzleSourceWordItemBinding binding;
        private boolean isSelected;
        private int itemId;
        private final Drawable normalBackground;
        private final Drawable selectedBackground;
        final /* synthetic */ PuzzleSourceWordItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PuzzleSourceWordItemViewHolder(PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter, WordsPuzzleSourceWordItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = puzzleSourceWordItemAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = backgroundFactory.listItemNormal(context, 16.0f, 1.0f);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = backgroundFactory2.listItemSelected(context2, 16.0f, 1.0f);
            this.itemId = -1;
        }

        public final void bind(final PuzzleSourceWordItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter$PuzzleSourceWordItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PuzzleSourceWordItemAdapter.PuzzleSourceWordItemViewHolder.bind$lambda$0(PuzzleSourceWordItemAdapter.this, this, view2);
                }
            });
            View view2 = this.itemView;
            final PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter2 = this.this$0;
            view2.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter$PuzzleSourceWordItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                    boolean bind$lambda$1;
                    bind$lambda$1 = PuzzleSourceWordItemAdapter.PuzzleSourceWordItemViewHolder.bind$lambda$1(PuzzleSourceWordItemAdapter.this, this, item, view3, motionEvent);
                    return bind$lambda$1;
                }
            });
            this.itemId = item.getId();
            this.binding.wordTextView.setText(item.getText());
            bindIsSelected(item.isSelected());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter, PuzzleSourceWordItemViewHolder puzzleSourceWordItemViewHolder, View view) {
            if (puzzleSourceWordItemAdapter.getIsLocked() || puzzleSourceWordItemViewHolder.isSelected) {
                return;
            }
            puzzleSourceWordItemAdapter.onItemClicked.invoke(Integer.valueOf(puzzleSourceWordItemViewHolder.itemId));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$1(PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter, PuzzleSourceWordItemViewHolder puzzleSourceWordItemViewHolder, PuzzleSourceWordItem puzzleSourceWordItem, View view, MotionEvent motionEvent) {
            if (puzzleSourceWordItemAdapter.getIsLocked() || puzzleSourceWordItemViewHolder.isSelected || motionEvent.getAction() != 0) {
                return false;
            }
            View itemView = puzzleSourceWordItemViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtKt.performHapticFeedback(itemView);
            puzzleSourceWordItemAdapter.onTextToSpeech.invoke(puzzleSourceWordItem.getText());
            return false;
        }

        public final void bindIsSelected(boolean isSelected) {
            this.isSelected = isSelected;
            if (isSelected) {
                this.binding.wordTextView.setVisibility(4);
                this.binding.wordBackground.setBackground(this.selectedBackground);
            } else {
                this.binding.wordTextView.setVisibility(0);
                this.binding.wordBackground.setBackground(this.normalBackground);
            }
        }
    }

    /* compiled from: PuzzleSourceWordItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter$PuzzleSourceWordItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleSourceWordItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "getChangePayload", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class PuzzleSourceWordItemDiffCallBack extends DiffUtil.ItemCallback<PuzzleSourceWordItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(PuzzleSourceWordItem oldItem, PuzzleSourceWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(PuzzleSourceWordItem oldItem, PuzzleSourceWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(PuzzleSourceWordItem oldItem, PuzzleSourceWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.isSelected() != newItem.isSelected()) {
                return new IsSelectedPayload(newItem.isSelected());
            }
            return super.getChangePayload(oldItem, newItem);
        }
    }

    /* compiled from: PuzzleSourceWordItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter$IsSelectedPayload;", "", "isSelected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class IsSelectedPayload {
        private final boolean isSelected;

        public static /* synthetic */ IsSelectedPayload copy$default(IsSelectedPayload isSelectedPayload, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = isSelectedPayload.isSelected;
            }
            return isSelectedPayload.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public final IsSelectedPayload copy(boolean isSelected) {
            return new IsSelectedPayload(isSelected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsSelectedPayload) && this.isSelected == ((IsSelectedPayload) other).isSelected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSelected);
        }

        public String toString() {
            return "IsSelectedPayload(isSelected=" + this.isSelected + ")";
        }

        public IsSelectedPayload(boolean z) {
            this.isSelected = z;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }
    }
}
