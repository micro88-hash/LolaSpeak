package com.lolaspeak.lolaspeak.helpers;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecyclerViewCollapsingHeaderHelper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/RecyclerViewCollapsingHeaderHelper;", "", "<init>", "()V", "setup", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "expandedHeader", "Landroid/view/View;", "collapsedHeader", "collapsedTriggerHeight", "", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;Ljava/lang/Integer;)V", "MovementDirection", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RecyclerViewCollapsingHeaderHelper {
    public static final RecyclerViewCollapsingHeaderHelper INSTANCE = new RecyclerViewCollapsingHeaderHelper();

    private RecyclerViewCollapsingHeaderHelper() {
    }

    public static /* synthetic */ void setup$default(RecyclerViewCollapsingHeaderHelper recyclerViewCollapsingHeaderHelper, RecyclerView recyclerView, View view, View view2, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        recyclerViewCollapsingHeaderHelper.setup(recyclerView, view, view2, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: RecyclerViewCollapsingHeaderHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/RecyclerViewCollapsingHeaderHelper$MovementDirection;", "", "<init>", "(Ljava/lang/String;I)V", "DOWN", "UP", "NONE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class MovementDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MovementDirection[] $VALUES;
        public static final MovementDirection DOWN = new MovementDirection("DOWN", 0);
        public static final MovementDirection UP = new MovementDirection("UP", 1);
        public static final MovementDirection NONE = new MovementDirection("NONE", 2);

        private static final /* synthetic */ MovementDirection[] $values() {
            return new MovementDirection[]{DOWN, UP, NONE};
        }

        public static EnumEntries<MovementDirection> getEntries() {
            return $ENTRIES;
        }

        public static MovementDirection valueOf(String str) {
            return (MovementDirection) Enum.valueOf(MovementDirection.class, str);
        }

        public static MovementDirection[] values() {
            return (MovementDirection[]) $VALUES.clone();
        }

        private MovementDirection(String str, int i) {
        }

        static {
            MovementDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final void setup(RecyclerView recyclerView, View expandedHeader, final View collapsedHeader, Integer collapsedTriggerHeight) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(expandedHeader, "expandedHeader");
        Intrinsics.checkNotNullParameter(collapsedHeader, "collapsedHeader");
        if (collapsedHeader.isLaidOut() && !collapsedHeader.isLayoutRequested()) {
            collapsedHeader.setTranslationY(-collapsedHeader.getHeight());
        } else {
            collapsedHeader.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper$setup$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    collapsedHeader.setTranslationY(-r0.getHeight());
                }
            });
        }
        recyclerView.addOnScrollListener(new RecyclerViewCollapsingHeaderHelper$setup$2(expandedHeader, collapsedHeader, collapsedTriggerHeight));
    }
}
