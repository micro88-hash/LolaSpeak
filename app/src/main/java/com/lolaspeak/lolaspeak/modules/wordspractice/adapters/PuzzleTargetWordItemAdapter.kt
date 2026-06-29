package com.lolaspeak.lolaspeak.modules.wordspractice.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPuzzleTargetWordItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PuzzleTargetWordItemAdapter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001c\u001d\u001eBC\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0016J&\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemDrag", "Lkotlin/Function1;", "", "onItemClicked", "", "onTextToSpeech", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "isLocked", "", "()Z", "setLocked", "(Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", "PuzzleTargetWordItemViewHolder", "PuzzleTargetWordItemDiffCallBack", "StatePayload", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PuzzleTargetWordItemAdapter extends ListAdapter<PuzzleTargetWordItem, RecyclerView.ViewHolder> {
    private boolean isLocked;
    private final Function1<Integer, Unit> onItemClicked;
    private final Function1<RecyclerView.ViewHolder, Unit> onItemDrag;
    private final Function1<String, Unit> onTextToSpeech;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PuzzleTargetWordItemAdapter(Function1<? super RecyclerView.ViewHolder, Unit> onItemDrag, Function1<? super Integer, Unit> onItemClicked, Function1<? super String, Unit> onTextToSpeech) {
        super(new PuzzleTargetWordItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemDrag, "onItemDrag");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onTextToSpeech, "onTextToSpeech");
        this.onItemDrag = onItemDrag;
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
        WordsPuzzleTargetWordItemBinding inflate = WordsPuzzleTargetWordItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new PuzzleTargetWordItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) payloads);
        if (lastOrNull instanceof StatePayload) {
            ((PuzzleTargetWordItemViewHolder) holder).bindItemState(((StatePayload) lastOrNull).getState());
        } else {
            onBindViewHolder(holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PuzzleTargetWordItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((PuzzleTargetWordItemViewHolder) holder).bind(item);
    }

    /* compiled from: PuzzleTargetWordItemAdapter.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter$PuzzleTargetWordItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzleTargetWordItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzleTargetWordItemBinding;)V", "dragThreshold", "", "startX", "", "startY", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem;", "bindItemState", "state", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "isAClick", "", "event", "Landroid/view/MotionEvent;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PuzzleTargetWordItemViewHolder extends RecyclerView.ViewHolder {
        private final WordsPuzzleTargetWordItemBinding binding;
        private final int dragThreshold;
        private float startX;
        private float startY;
        final /* synthetic */ PuzzleTargetWordItemAdapter this$0;

        /* compiled from: PuzzleTargetWordItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PuzzleTargetWordItem.State.values().length];
                try {
                    iArr[PuzzleTargetWordItem.State.NORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PuzzleTargetWordItem.State.INCORRECT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PuzzleTargetWordItemViewHolder(PuzzleTargetWordItemAdapter puzzleTargetWordItemAdapter, WordsPuzzleTargetWordItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = puzzleTargetWordItemAdapter;
            this.binding = binding;
            this.dragThreshold = (int) (2 * Resources.getSystem().getDisplayMetrics().density);
            View view = binding.wordBackground;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(backgroundFactory.listItemNormal(context, 12.0f, 1.0f));
        }

        public final void bind(final PuzzleTargetWordItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final PuzzleTargetWordItemAdapter puzzleTargetWordItemAdapter = this.this$0;
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter$PuzzleTargetWordItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    boolean bind$lambda$0;
                    bind$lambda$0 = PuzzleTargetWordItemAdapter.PuzzleTargetWordItemViewHolder.bind$lambda$0(PuzzleTargetWordItemAdapter.this, this, item, view2, motionEvent);
                    return bind$lambda$0;
                }
            });
            this.binding.wordTextView.setText(item.getText());
            bindItemState(item.getState());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$0(PuzzleTargetWordItemAdapter puzzleTargetWordItemAdapter, PuzzleTargetWordItemViewHolder puzzleTargetWordItemViewHolder, PuzzleTargetWordItem puzzleTargetWordItem, View view, MotionEvent motionEvent) {
            if (puzzleTargetWordItemAdapter.getIsLocked()) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                View itemView = puzzleTargetWordItemViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
                puzzleTargetWordItemAdapter.onTextToSpeech.invoke(puzzleTargetWordItem.getText());
                puzzleTargetWordItemViewHolder.startX = motionEvent.getX();
                puzzleTargetWordItemViewHolder.startY = motionEvent.getY();
                return false;
            }
            if (action == 1) {
                Intrinsics.checkNotNull(motionEvent);
                if (puzzleTargetWordItemViewHolder.isAClick(motionEvent)) {
                    puzzleTargetWordItemAdapter.onItemClicked.invoke(Integer.valueOf(puzzleTargetWordItem.getId()));
                }
                puzzleTargetWordItemViewHolder.startX = 0.0f;
                puzzleTargetWordItemViewHolder.startY = 0.0f;
                return false;
            }
            if (action != 2) {
                return false;
            }
            Intrinsics.checkNotNull(motionEvent);
            if (puzzleTargetWordItemViewHolder.isAClick(motionEvent)) {
                return false;
            }
            puzzleTargetWordItemAdapter.onItemDrag.invoke(puzzleTargetWordItemViewHolder);
            return false;
        }

        public final void bindItemState(PuzzleTargetWordItem.State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i == 1) {
                this.binding.wordTextView.setTextColor(context.getColor(R.color.text_label01));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.binding.wordTextView.setTextColor(context.getColor(R.color.warnings_red));
            }
        }

        private final boolean isAClick(MotionEvent event) {
            float abs = Math.abs(event.getX() - this.startX);
            float abs2 = Math.abs(event.getY() - this.startY);
            int i = this.dragThreshold;
            return abs <= ((float) i) && abs2 <= ((float) i);
        }
    }

    /* compiled from: PuzzleTargetWordItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter$PuzzleTargetWordItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "getChangePayload", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class PuzzleTargetWordItemDiffCallBack extends DiffUtil.ItemCallback<PuzzleTargetWordItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(PuzzleTargetWordItem oldItem, PuzzleTargetWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(PuzzleTargetWordItem oldItem, PuzzleTargetWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(PuzzleTargetWordItem oldItem, PuzzleTargetWordItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.getState() != newItem.getState()) {
                return new StatePayload(newItem.getState());
            }
            return super.getChangePayload(oldItem, newItem);
        }
    }

    /* compiled from: PuzzleTargetWordItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter$StatePayload;", "", "state", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;)V", "getState", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/PuzzleTargetWordItem$State;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class StatePayload {
        private final PuzzleTargetWordItem.State state;

        public static /* synthetic */ StatePayload copy$default(StatePayload statePayload, PuzzleTargetWordItem.State state, int i, Object obj) {
            if ((i & 1) != 0) {
                state = statePayload.state;
            }
            return statePayload.copy(state);
        }

        /* renamed from: component1, reason: from getter */
        public final PuzzleTargetWordItem.State getState() {
            return this.state;
        }

        public final StatePayload copy(PuzzleTargetWordItem.State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new StatePayload(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StatePayload) && this.state == ((StatePayload) other).state;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "StatePayload(state=" + this.state + ")";
        }

        public StatePayload(PuzzleTargetWordItem.State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
        }

        public final PuzzleTargetWordItem.State getState() {
            return this.state;
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[PuzzleTargetWordItem.State.values().length];
        try {
            iArr[PuzzleTargetWordItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PuzzleTargetWordItem.State.INCORRECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[PuzzleTargetWordItem.State.values().length];
        try {
            iArr[PuzzleTargetWordItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PuzzleTargetWordItem.State.INCORRECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[PuzzleTargetWordItem.State.values().length];
        try {
            iArr[PuzzleTargetWordItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PuzzleTargetWordItem.State.INCORRECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[PuzzleTargetWordItem.State.values().length];
        try {
            iArr[PuzzleTargetWordItem.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PuzzleTargetWordItem.State.INCORRECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
