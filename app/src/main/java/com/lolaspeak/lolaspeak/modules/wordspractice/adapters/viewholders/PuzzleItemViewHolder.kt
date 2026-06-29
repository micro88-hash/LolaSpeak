package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleSourceWordItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.PuzzleTargetWordItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PuzzleItemViewHolder.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0016J\b\u0010#\u001a\u00020\u0012H\u0016J\b\u0010$\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/PuzzleItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzlePracticeItemBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/WordsPuzzlePracticeItemBinding;Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;)V", "sourceAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleSourceWordItemAdapter;", "targetAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/PuzzleTargetWordItemAdapter;", "selectedIds", "", "", "touchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "onSourceItemClicked", "itemId", "onTargetItemClicked", "onTargetItemDrag", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "updateItemLists", "checked", "", "getPuzzleResult", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/PuzzleItemViewHolder$PuzzleResult;", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "releaseResources", "playAudio", "stopAudio", "PuzzleResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PuzzleItemViewHolder extends WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder {
    private final WordsPuzzlePracticeItemBinding binding;
    private final WordsPracticeItemsAdapter parentAdapter;
    private final List<Integer> selectedIds;
    private final PuzzleSourceWordItemAdapter sourceAdapter;
    private final PuzzleTargetWordItemAdapter targetAdapter;
    private final ItemTouchHelper touchHelper;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PuzzleItemViewHolder(final com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding r9, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter r10) {
        /*
            r8 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r9.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r8.<init>(r0)
            r8.binding = r9
            r8.parentAdapter = r10
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter r10 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleSourceWordItemAdapter
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda0 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda0
            r0.<init>()
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda1 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda1
            r1.<init>()
            r10.<init>(r0, r1)
            r8.sourceAdapter = r10
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.PuzzleTargetWordItemAdapter
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda2 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda2
            r1.<init>()
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda3 r2 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda3
            r2.<init>()
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda4 r3 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda4
            r3.<init>()
            r0.<init>(r1, r2, r3)
            r8.targetAdapter = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r8.selectedIds = r1
            android.view.View r1 = r8.itemView
            android.content.Context r3 = r1.getContext()
            if (r3 == 0) goto L98
            com.google.android.flexbox.FlexboxLayoutManager r1 = new com.google.android.flexbox.FlexboxLayoutManager
            r1.<init>(r3)
            r2 = 0
            r1.setFlexDirection(r2)
            androidx.recyclerview.widget.RecyclerView r4 = r9.sourceRecyclerView
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r1
            r4.setLayoutManager(r1)
            androidx.recyclerview.widget.RecyclerView r1 = r9.sourceRecyclerView
            androidx.recyclerview.widget.RecyclerView$Adapter r10 = (androidx.recyclerview.widget.RecyclerView.Adapter) r10
            r1.setAdapter(r10)
            com.google.android.flexbox.FlexboxLayoutManager r10 = new com.google.android.flexbox.FlexboxLayoutManager
            r10.<init>(r3)
            r10.setFlexDirection(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r9.targetRecyclerView
            androidx.recyclerview.widget.RecyclerView$LayoutManager r10 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r10
            r1.setLayoutManager(r10)
            androidx.recyclerview.widget.RecyclerView r10 = r9.targetRecyclerView
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = (androidx.recyclerview.widget.RecyclerView.Adapter) r0
            r10.setAdapter(r0)
            boolean r10 = com.lolaspeak.lolaspeak.extensions.ContextExtKt.isSmallScreen(r3)
            if (r10 == 0) goto L8d
            android.widget.TextView r10 = r9.taskTextView
            r10.setMinHeight(r2)
            goto L98
        L8d:
            android.widget.TextView r10 = r9.taskTextView
            r0 = 1121452032(0x42d80000, float:108.0)
            int r0 = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r3, r0)
            r10.setMinHeight(r0)
        L98:
            androidx.recyclerview.widget.ItemTouchHelper r10 = new androidx.recyclerview.widget.ItemTouchHelper
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$1$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$1$1
            r0.<init>()
            androidx.recyclerview.widget.ItemTouchHelper$Callback r0 = (androidx.recyclerview.widget.ItemTouchHelper.Callback) r0
            r10.<init>(r0)
            r8.touchHelper = r10
            androidx.recyclerview.widget.RecyclerView r0 = r9.targetRecyclerView
            r10.attachToRecyclerView(r0)
            com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding r10 = r9.resultContainer
            android.widget.ImageButton r0 = r10.translateButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda5 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda5
            r1.<init>()
            r0.setOnTouchListener(r1)
            if (r3 == 0) goto Lc8
            android.widget.Button r10 = r9.checkButton
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r2 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            android.graphics.drawable.Drawable r0 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.primaryButton$default(r2, r3, r4, r5, r6, r7)
            r10.setBackground(r0)
        Lc8:
            android.widget.Button r10 = r9.checkButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda6 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder$$ExternalSyntheticLambda6
            r0.<init>()
            r10.setOnClickListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sourceAdapter$lambda$0(PuzzleItemViewHolder puzzleItemViewHolder, int i) {
        puzzleItemViewHolder.onSourceItemClicked(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sourceAdapter$lambda$1(PuzzleItemViewHolder puzzleItemViewHolder, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        puzzleItemViewHolder.parentAdapter.getOnWordAudio().invoke(new WordAudioItem(null, it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit targetAdapter$lambda$0(PuzzleItemViewHolder puzzleItemViewHolder, RecyclerView.ViewHolder it) {
        Intrinsics.checkNotNullParameter(it, "it");
        puzzleItemViewHolder.onTargetItemDrag(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit targetAdapter$lambda$1(PuzzleItemViewHolder puzzleItemViewHolder, int i) {
        puzzleItemViewHolder.onTargetItemClicked(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit targetAdapter$lambda$2(PuzzleItemViewHolder puzzleItemViewHolder, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        puzzleItemViewHolder.parentAdapter.getOnWordAudio().invoke(new WordAudioItem(null, it));
        return Unit.INSTANCE;
    }

    static final boolean lambda$0$0$0(WordsTaskResultContainerBinding wordsTaskResultContainerBinding, PuzzleItemViewHolder puzzleItemViewHolder, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ImageButton translateButton = wordsTaskResultContainerBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton);
            wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(8);
            wordsTaskResultContainerBinding.correctSentenceText.setVisibility(8);
            wordsTaskResultContainerBinding.meaningTitle.setVisibility(0);
            wordsTaskResultContainerBinding.meaningText.setVisibility(0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ImageButton translateButton2 = wordsTaskResultContainerBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton2);
            if (!puzzleItemViewHolder.getPuzzleResult().isCorrect()) {
                wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(0);
                wordsTaskResultContainerBinding.correctSentenceText.setVisibility(0);
            }
            wordsTaskResultContainerBinding.meaningTitle.setVisibility(8);
            wordsTaskResultContainerBinding.meaningText.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    static final void lambda$0$1(WordsPuzzlePracticeItemBinding wordsPuzzlePracticeItemBinding, PuzzleItemViewHolder puzzleItemViewHolder, View view) {
        Button checkButton = wordsPuzzlePracticeItemBinding.checkButton;
        Intrinsics.checkNotNullExpressionValue(checkButton, "checkButton");
        ViewExtKt.performHapticFeedback(checkButton);
        wordsPuzzlePracticeItemBinding.checkButton.setVisibility(8);
        puzzleItemViewHolder.parentAdapter.getOnCheck().invoke();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void bind(WordsPracticeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
        this.selectedIds.clear();
        this.sourceAdapter.submitList(null);
        this.targetAdapter.submitList(null);
        this.sourceAdapter.setLocked(false);
        this.targetAdapter.setLocked(false);
        WordsPuzzlePracticeItemBinding wordsPuzzlePracticeItemBinding = this.binding;
        wordsPuzzlePracticeItemBinding.resultContainer.getRoot().setAlpha(0.0f);
        wordsPuzzlePracticeItemBinding.sourceRecyclerView.setVisibility(0);
        wordsPuzzlePracticeItemBinding.checkButton.setVisibility(0);
        String task = item.getData().getTask();
        if (task == null || task.length() == 0) {
            wordsPuzzlePracticeItemBinding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes());
        } else {
            wordsPuzzlePracticeItemBinding.taskDescriptionTextView.setText(item.getData().getTask());
        }
        if (item.getKind() == WordsPracticeItemKind.LISTEN_PUZZLE) {
            wordsPuzzlePracticeItemBinding.nativeSpeakerPlayer.setVisibility(0);
            String audio = item.getData().getAudio();
            if (audio != null) {
                wordsPuzzlePracticeItemBinding.nativeSpeakerPlayer.setAudioUrl(audio);
            }
            wordsPuzzlePracticeItemBinding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_play_yellow_circle, R.drawable.ic_stop_yellow_circle, 1.0f);
            wordsPuzzlePracticeItemBinding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(R.drawable.ic_snail_glassy, R.drawable.ic_stop_glassy, 1.0f);
            wordsPuzzlePracticeItemBinding.taskTextView.setVisibility(8);
        } else {
            wordsPuzzlePracticeItemBinding.nativeSpeakerPlayer.setVisibility(8);
            wordsPuzzlePracticeItemBinding.taskTextView.setVisibility(0);
            wordsPuzzlePracticeItemBinding.taskTextView.setText(item.getData().getTranslation());
        }
        updateItemLists(false);
    }

    private final void onSourceItemClicked(int itemId) {
        if (this.selectedIds.contains(Integer.valueOf(itemId))) {
            return;
        }
        this.selectedIds.add(Integer.valueOf(itemId));
        updateItemLists(false);
    }

    private final void onTargetItemClicked(int itemId) {
        if (this.selectedIds.contains(Integer.valueOf(itemId))) {
            this.selectedIds.remove(Integer.valueOf(itemId));
            updateItemLists(false);
        }
    }

    private final void onTargetItemDrag(RecyclerView.ViewHolder viewHolder) {
        this.touchHelper.startDrag(viewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateItemLists(boolean checked) {
        ArrayList emptyList;
        WordsPracticeItemOption wordsPracticeItemOption;
        PuzzleTargetWordItem.State state;
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        Object obj;
        WordsPracticeItemData data2;
        List<WordsPracticeItemOption> options2;
        this.binding.checkButton.setEnabled(!this.selectedIds.isEmpty());
        if (!this.selectedIds.isEmpty()) {
            this.binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_sound_glassy, R.drawable.ic_stop_glassy, 1.0f);
        }
        PuzzleSourceWordItemAdapter puzzleSourceWordItemAdapter = this.sourceAdapter;
        WordsPracticeItem item = getItem();
        if (item == null || (data2 = item.getData()) == null || (options2 = data2.getOptions()) == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            List<WordsPracticeItemOption> list = options2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (WordsPracticeItemOption wordsPracticeItemOption2 : list) {
                arrayList.add(new PuzzleSourceWordItem(wordsPracticeItemOption2.getId(), wordsPracticeItemOption2.getWord(), this.selectedIds.contains(Integer.valueOf(wordsPracticeItemOption2.getId()))));
            }
            emptyList = arrayList;
        }
        puzzleSourceWordItemAdapter.submitList(emptyList);
        List<Integer> errorIndices = getPuzzleResult().getErrorIndices();
        PuzzleTargetWordItemAdapter puzzleTargetWordItemAdapter = this.targetAdapter;
        List<Integer> list2 = this.selectedIds;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj2 : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int intValue = ((Number) obj2).intValue();
            WordsPracticeItem item2 = getItem();
            PuzzleTargetWordItem puzzleTargetWordItem = null;
            if (item2 == null || (data = item2.getData()) == null || (options = data.getOptions()) == null) {
                wordsPracticeItemOption = null;
            } else {
                Iterator<T> it = options.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((WordsPracticeItemOption) obj).getId() == intValue) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                wordsPracticeItemOption = (WordsPracticeItemOption) obj;
            }
            if (wordsPracticeItemOption != null) {
                if (checked && errorIndices.contains(Integer.valueOf(i))) {
                    state = PuzzleTargetWordItem.State.INCORRECT;
                } else {
                    state = PuzzleTargetWordItem.State.NORMAL;
                }
                puzzleTargetWordItem = new PuzzleTargetWordItem(wordsPracticeItemOption.getId(), wordsPracticeItemOption.getWord(), state);
            }
            if (puzzleTargetWordItem != null) {
                arrayList2.add(puzzleTargetWordItem);
            }
            i = i2;
        }
        puzzleTargetWordItemAdapter.submitList(arrayList2);
    }

    private final PuzzleResult getPuzzleResult() {
        String str;
        String str2;
        WordsPracticeItemData data;
        WordsPracticeItemData data2;
        List<WordsPracticeItemOption> options;
        ArrayList arrayList = new ArrayList();
        List<Integer> list = this.selectedIds;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            str = null;
            Object obj = null;
            r4 = null;
            r4 = null;
            WordsPracticeItemOption wordsPracticeItemOption = null;
            str = null;
            if (!it.hasNext()) {
                break;
            }
            int intValue = ((Number) it.next()).intValue();
            WordsPracticeItem item = getItem();
            if (item != null && (data2 = item.getData()) != null && (options = data2.getOptions()) != null) {
                Iterator<T> it2 = options.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (((WordsPracticeItemOption) next).getId() == intValue) {
                        obj = next;
                        break;
                    }
                }
                wordsPracticeItemOption = (WordsPracticeItemOption) obj;
            }
            if (wordsPracticeItemOption != null) {
                arrayList2.add(wordsPracticeItemOption);
            }
        }
        ArrayList arrayList3 = arrayList2;
        WordsPracticeItem item2 = getItem();
        if (item2 != null && (data = item2.getData()) != null) {
            str = data.getSentence();
        }
        boolean z = false;
        if (!arrayList3.isEmpty() && (str2 = str) != null && str2.length() != 0) {
            String lowerCase = StringExtKt.getNoPunctuation(str).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List split$default = StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null);
            int i = 0;
            for (Object obj2 : arrayList3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WordsPracticeItemOption wordsPracticeItemOption2 = (WordsPracticeItemOption) obj2;
                if (split$default.size() > i) {
                    String lowerCase2 = wordsPracticeItemOption2.getWord().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(lowerCase2, split$default.get(i))) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                i = i2;
            }
            if (arrayList.isEmpty() && arrayList3.size() == split$default.size()) {
                z = true;
            }
        }
        return new PuzzleResult(z, arrayList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public WordsPracticeItemResult check() {
        WordsPracticeItemData data;
        String str;
        WordsPracticeItemData data2;
        WordsPracticeItemData data3;
        WordsPracticeItemData data4;
        this.sourceAdapter.setLocked(true);
        this.targetAdapter.setLocked(true);
        updateItemLists(true);
        boolean isCorrect = getPuzzleResult().isCorrect();
        Context context = this.itemView.getContext();
        WordsTaskResultContainerBinding wordsTaskResultContainerBinding = this.binding.resultContainer;
        wordsTaskResultContainerBinding.meaningTitle.setVisibility(8);
        wordsTaskResultContainerBinding.meaningText.setVisibility(8);
        int i = 0;
        if (context != null) {
            if (isCorrect) {
                wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_green));
                wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo);
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablePadding(UIHelper.dip2px(context, 8.0f));
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_tick_in_green_circle_32, 0, 0);
                wordsTaskResultContainerBinding.translateButton.setVisibility(8);
                wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(8);
                wordsTaskResultContainerBinding.correctSentenceText.setVisibility(8);
            } else {
                WordsPracticeItem item = getItem();
                String str2 = null;
                String translation = (item == null || (data4 = item.getData()) == null) ? null : data4.getTranslation();
                if (translation != null && translation.length() != 0) {
                    wordsTaskResultContainerBinding.translateButton.setVisibility(0);
                    TextView textView = wordsTaskResultContainerBinding.meaningText;
                    WordsPracticeItem item2 = getItem();
                    if (item2 != null && (data3 = item2.getData()) != null) {
                        str2 = data3.getTranslation();
                    }
                    textView.setText(str2);
                } else {
                    wordsTaskResultContainerBinding.translateButton.setVisibility(8);
                }
                wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_red));
                wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_incorrect);
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablePadding(UIHelper.dip2px(context, 12.0f));
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_cross_in_red_circle_20, 0, 0, 0);
                wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(0);
                wordsTaskResultContainerBinding.correctSentenceText.setVisibility(0);
                TextView textView2 = wordsTaskResultContainerBinding.correctSentenceText;
                WordsPracticeItem item3 = getItem();
                if (item3 == null || (data2 = item3.getData()) == null || (str = data2.getSentence()) == null) {
                    str = "";
                }
                textView2.setText(str);
            }
        }
        this.binding.sourceRecyclerView.setVisibility(8);
        this.binding.resultContainer.getRoot().animate().alpha(1.0f).setDuration(250L).withLayer().start();
        WordsPracticeItem item4 = getItem();
        int id = item4 != null ? item4.getId() : 0;
        WordsPracticeItem item5 = getItem();
        if (item5 != null && (data = item5.getData()) != null) {
            i = data.getCorrectId();
        }
        return new WordsPracticeItemResult(id, i, isCorrect);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void releaseResources() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_PUZZLE) {
            this.binding.nativeSpeakerPlayer.releaseResources();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void playAudio() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_PUZZLE) {
            this.binding.nativeSpeakerPlayer.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void stopAudio() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_PUZZLE) {
            this.binding.nativeSpeakerPlayer.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PuzzleItemViewHolder.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/PuzzleItemViewHolder$PuzzleResult;", "", "isCorrect", "", "errorIndices", "", "", "<init>", "(ZLjava/util/List;)V", "()Z", "getErrorIndices", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PuzzleResult {
        private final List<Integer> errorIndices;
        private final boolean isCorrect;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PuzzleResult copy$default(PuzzleResult puzzleResult, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = puzzleResult.isCorrect;
            }
            if ((i & 2) != 0) {
                list = puzzleResult.errorIndices;
            }
            return puzzleResult.copy(z, list);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsCorrect() {
            return this.isCorrect;
        }

        public final List<Integer> component2() {
            return this.errorIndices;
        }

        public final PuzzleResult copy(boolean isCorrect, List<Integer> errorIndices) {
            Intrinsics.checkNotNullParameter(errorIndices, "errorIndices");
            return new PuzzleResult(isCorrect, errorIndices);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PuzzleResult)) {
                return false;
            }
            PuzzleResult puzzleResult = (PuzzleResult) other;
            return this.isCorrect == puzzleResult.isCorrect && Intrinsics.areEqual(this.errorIndices, puzzleResult.errorIndices);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isCorrect) * 31) + this.errorIndices.hashCode();
        }

        public String toString() {
            return "PuzzleResult(isCorrect=" + this.isCorrect + ", errorIndices=" + this.errorIndices + ")";
        }

        public PuzzleResult(boolean z, List<Integer> errorIndices) {
            Intrinsics.checkNotNullParameter(errorIndices, "errorIndices");
            this.isCorrect = z;
            this.errorIndices = errorIndices;
        }

        public final List<Integer> getErrorIndices() {
            return this.errorIndices;
        }

        public final boolean isCorrect() {
            return this.isCorrect;
        }
    }
}
