package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders;

import android.content.Context;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleChoiceItemViewHolder.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/SingleChoiceItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsSingleChoicePracticeItemBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/WordsSingleChoicePracticeItemBinding;Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;)V", "selectedOptionId", "", "selectedOption", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "getSelectedOption", "()Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "optionsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "onOptionSelected", "id", "getChoiceOptions", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "checked", "", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "releaseResources", "playAudio", "stopAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SingleChoiceItemViewHolder extends WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder {
    private final WordsSingleChoicePracticeItemBinding binding;
    private final SingleChoiceOptionAdapter optionsAdapter;
    private final WordsPracticeItemsAdapter parentAdapter;
    private int selectedOptionId;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SingleChoiceItemViewHolder(com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding r9, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter r10) {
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
            r10 = -1
            r8.selectedOptionId = r10
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter r10 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder$$ExternalSyntheticLambda0 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder$$ExternalSyntheticLambda0
            r0.<init>()
            r1 = 0
            r10.<init>(r1, r1, r0)
            r8.optionsAdapter = r10
            android.view.View r8 = r8.itemView
            android.content.Context r8 = r8.getContext()
            if (r8 == 0) goto Lb5
            boolean r0 = com.lolaspeak.lolaspeak.extensions.ContextExtKt.isSmallScreen(r8)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            java.lang.String r2 = "optionsRecyclerView"
            if (r0 == 0) goto L66
            androidx.recyclerview.widget.RecyclerView r0 = r9.optionsRecyclerView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L60
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r1 = r2
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r3 = 1119879168(0x42c00000, float:96.0)
            int r3 = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r3)
            r1.bottomMargin = r3
            r0.setLayoutParams(r2)
            r0 = 1094713344(0x41400000, float:12.0)
            goto L87
        L60:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r1)
            throw r8
        L66:
            androidx.recyclerview.widget.RecyclerView r0 = r9.optionsRecyclerView
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto Laf
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r1 = r2
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r3 = 1121452032(0x42d80000, float:108.0)
            int r3 = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r3)
            r1.bottomMargin = r3
            r0.setLayoutParams(r2)
            r0 = 1098907648(0x41800000, float:16.0)
        L87:
            androidx.recyclerview.widget.RecyclerView r1 = r9.optionsRecyclerView
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r2.<init>(r8)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r2
            r1.setLayoutManager(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r9.optionsRecyclerView
            com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration r2 = new com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
            int r3 = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r8, r0)
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r2 = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r2
            r1.addItemDecoration(r2)
            androidx.recyclerview.widget.RecyclerView r8 = r9.optionsRecyclerView
            androidx.recyclerview.widget.RecyclerView$Adapter r10 = (androidx.recyclerview.widget.RecyclerView.Adapter) r10
            r8.setAdapter(r10)
            return
        Laf:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r1)
            throw r8
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void");
    }

    private final WordsPracticeItemOption getSelectedOption() {
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        WordsPracticeItem item = getItem();
        Object obj = null;
        if (item == null || (data = item.getData()) == null || (options = data.getOptions()) == null) {
            return null;
        }
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((WordsPracticeItemOption) next).getId() == this.selectedOptionId) {
                obj = next;
                break;
            }
        }
        return (WordsPracticeItemOption) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit optionsAdapter$lambda$0(SingleChoiceItemViewHolder singleChoiceItemViewHolder, int i) {
        singleChoiceItemViewHolder.onOptionSelected(i);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void bind(WordsPracticeItem item) {
        Object obj;
        String audio;
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
        this.selectedOptionId = -1;
        this.optionsAdapter.submitList(null);
        WordsSingleChoicePracticeItemBinding wordsSingleChoicePracticeItemBinding = this.binding;
        wordsSingleChoicePracticeItemBinding.resultTextView.setAlpha(0.0f);
        String task = item.getData().getTask();
        if (task == null || task.length() == 0) {
            wordsSingleChoicePracticeItemBinding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes());
        } else {
            wordsSingleChoicePracticeItemBinding.taskDescriptionTextView.setText(item.getData().getTask());
        }
        Iterator<T> it = item.getData().getOptions().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((WordsPracticeItemOption) obj).getId() == item.getData().getCorrectId()) {
                    break;
                }
            }
        }
        WordsPracticeItemOption wordsPracticeItemOption = (WordsPracticeItemOption) obj;
        if (item.getKind() == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setVisibility(0);
            wordsSingleChoicePracticeItemBinding.wordTextView.setVisibility(8);
            wordsSingleChoicePracticeItemBinding.wordBottomLine.setVisibility(8);
            if (wordsPracticeItemOption != null && (audio = wordsPracticeItemOption.getAudio()) != null) {
                wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setAudioUrl(audio);
            }
            wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_play_yellow_circle, R.drawable.ic_stop_yellow_circle, 1.0f);
            wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(R.drawable.ic_snail_glassy, R.drawable.ic_stop_glassy, 1.0f);
        } else {
            wordsSingleChoicePracticeItemBinding.nativeSpeakerPlayer.setVisibility(8);
            wordsSingleChoicePracticeItemBinding.wordTextView.setVisibility(0);
            wordsSingleChoicePracticeItemBinding.wordBottomLine.setVisibility(0);
            wordsSingleChoicePracticeItemBinding.wordTextView.setText(wordsPracticeItemOption != null ? wordsPracticeItemOption.getTranslation() : null);
        }
        this.optionsAdapter.submitList(getChoiceOptions(false));
    }

    private final void onOptionSelected(int id) {
        this.selectedOptionId = id;
        this.parentAdapter.getOnCheck().invoke();
        WordsPracticeItemOption selectedOption = getSelectedOption();
        if (selectedOption != null) {
            this.parentAdapter.getOnWordAudio().invoke(new WordAudioItem(selectedOption));
        }
        this.binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_sound_glassy, R.drawable.ic_stop_glassy, 1.0f);
    }

    private final List<SingleChoiceOption> getChoiceOptions(boolean checked) {
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        SingleChoiceOption.State state;
        WordsPracticeItemData data2;
        WordsPracticeItemData data3;
        WordsPracticeItem item = getItem();
        if (item == null || (data = item.getData()) == null || (options = data.getOptions()) == null) {
            return CollectionsKt.emptyList();
        }
        List<WordsPracticeItemOption> list = options;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WordsPracticeItemOption wordsPracticeItemOption : list) {
            if (checked) {
                if (wordsPracticeItemOption.getId() == this.selectedOptionId) {
                    WordsPracticeItem item2 = getItem();
                    if (item2 != null && (data3 = item2.getData()) != null && wordsPracticeItemOption.getId() == data3.getCorrectId()) {
                        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
                    } else {
                        state = SingleChoiceOption.State.SELECTED_INCORRECT;
                    }
                } else {
                    WordsPracticeItem item3 = getItem();
                    if (item3 != null && (data2 = item3.getData()) != null && wordsPracticeItemOption.getId() == data2.getCorrectId()) {
                        state = SingleChoiceOption.State.CORRECT;
                    } else {
                        state = SingleChoiceOption.State.DISABLED_TEXT;
                    }
                }
            } else if (wordsPracticeItemOption.getId() == this.selectedOptionId) {
                state = SingleChoiceOption.State.SELECTED;
            } else {
                state = SingleChoiceOption.State.NORMAL;
            }
            arrayList.add(new SingleChoiceOption(wordsPracticeItemOption.getId(), wordsPracticeItemOption.getWord(), state, 0, 8, null));
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public WordsPracticeItemResult check() {
        WordsPracticeItemData data;
        WordsPracticeItemData data2;
        this.optionsAdapter.submitList(getChoiceOptions(true));
        WordsPracticeItem item = getItem();
        int i = 0;
        boolean z = (item == null || (data2 = item.getData()) == null || this.selectedOptionId != data2.getCorrectId()) ? false : true;
        Context context = this.itemView.getContext();
        if (context != null && z) {
            this.binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green));
            this.binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo);
            this.binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0);
            this.binding.resultTextView.animate().alpha(1.0f).setDuration(250L).withLayer().start();
        }
        WordsPracticeItem item2 = getItem();
        int id = item2 != null ? item2.getId() : 0;
        WordsPracticeItem item3 = getItem();
        if (item3 != null && (data = item3.getData()) != null) {
            i = data.getCorrectId();
        }
        return new WordsPracticeItemResult(id, i, z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void releaseResources() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            this.binding.nativeSpeakerPlayer.releaseResources();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void playAudio() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            this.binding.nativeSpeakerPlayer.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void stopAudio() {
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.LISTEN_SINGLE_CHOICE) {
            this.binding.nativeSpeakerPlayer.stop();
        }
    }
}
