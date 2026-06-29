package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders;

import android.content.Context;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter;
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
import java.util.Queue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PairsItemViewHolder.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\tH\u0002J\u0010\u0010&\u001a\u00020 2\u0006\u0010%\u001a\u00020\tH\u0002J\b\u0010'\u001a\u00020 H\u0002J\b\u0010(\u001a\u00020 H\u0002J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0002J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0002J\b\u0010+\u001a\u00020,H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/PairsItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPairsPracticeItemBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/WordsPairsPracticeItemBinding;Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;)V", "selectedTranslationId", "", "translationsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;", "selectedWordId", "selectedWord", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "getSelectedWord", "()Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "wordsAdapter", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "matchedIds", "", "translationsQueue", "Ljava/util/Queue;", "wordsQueue", "translationsSource", "", "wordsSource", "wordAudioPlaying", "", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "onWordAudioDone", "onTranslationSelected", "id", "onWordSelected", "onSecondOptionSelected", "updateLists", "getTranslationsOptions", "getWordsOptions", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PairsItemViewHolder extends WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder {
    private final WordsPairsPracticeItemBinding binding;
    private final Set<Integer> matchedIds;
    private final WordsPracticeItemsAdapter parentAdapter;
    private int selectedTranslationId;
    private int selectedWordId;
    private final SingleChoiceOptionAdapter translationsAdapter;
    private Queue<Integer> translationsQueue;
    private List<WordsPracticeItemOption> translationsSource;
    private boolean wordAudioPlaying;
    private ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> wordsAdapter;
    private Queue<Integer> wordsQueue;
    private List<WordsPracticeItemOption> wordsSource;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PairsItemViewHolder(com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding r9, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter r10) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit translationsAdapter$lambda$0(PairsItemViewHolder pairsItemViewHolder, int i) {
        pairsItemViewHolder.onTranslationSelected(i);
        return Unit.INSTANCE;
    }

    private final WordsPracticeItemOption getSelectedWord() {
        Object obj;
        Iterator<T> it = this.wordsSource.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((WordsPracticeItemOption) obj).getId() == this.selectedWordId) {
                break;
            }
        }
        return (WordsPracticeItemOption) obj;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void bind(WordsPracticeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
        this.wordsAdapter = item.getKind() == WordsPracticeItemKind.LISTEN_PAIRS ? new SingleChoiceAudioAdapter(true, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit bind$lambda$0;
                bind$lambda$0 = PairsItemViewHolder.bind$lambda$0(PairsItemViewHolder.this, ((Integer) obj).intValue());
                return bind$lambda$0;
            }
        }) : new SingleChoiceOptionAdapter(true, true, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit bind$lambda$1;
                bind$lambda$1 = PairsItemViewHolder.bind$lambda$1(PairsItemViewHolder.this, ((Integer) obj).intValue());
                return bind$lambda$1;
            }
        });
        this.binding.wordsRecyclerView.setAdapter(this.wordsAdapter);
        this.translationsSource = CollectionsKt.shuffled(item.getData().getOptions());
        this.wordsSource = CollectionsKt.shuffled(item.getData().getOptions());
        this.selectedTranslationId = -1;
        this.selectedWordId = -1;
        this.wordAudioPlaying = false;
        this.matchedIds.clear();
        this.translationsQueue.clear();
        this.wordsQueue.clear();
        ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> listAdapter = this.wordsAdapter;
        if (listAdapter != null) {
            listAdapter.submitList(null);
        }
        this.translationsAdapter.submitList(null);
        this.binding.resultTextView.setAlpha(0.0f);
        String task = item.getData().getTask();
        if (task == null || task.length() == 0) {
            this.binding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes());
        } else {
            this.binding.taskDescriptionTextView.setText(item.getData().getTask());
        }
        updateLists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0(PairsItemViewHolder pairsItemViewHolder, int i) {
        pairsItemViewHolder.onWordSelected(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$1(PairsItemViewHolder pairsItemViewHolder, int i) {
        pairsItemViewHolder.onWordSelected(i);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void onWordAudioDone() {
        if (this.wordAudioPlaying) {
            this.wordAudioPlaying = false;
            updateLists();
        }
    }

    private final void onTranslationSelected(int id) {
        this.selectedTranslationId = id;
        if (this.selectedWordId != -1) {
            onSecondOptionSelected();
        } else {
            updateLists();
        }
    }

    private final void onWordSelected(int id) {
        this.selectedWordId = id;
        this.wordAudioPlaying = true;
        WordsPracticeItemOption selectedWord = getSelectedWord();
        if (selectedWord != null) {
            this.parentAdapter.getOnWordAudio().invoke(new WordAudioItem(selectedWord));
        }
        if (this.selectedTranslationId != -1) {
            onSecondOptionSelected();
        } else {
            updateLists();
        }
    }

    private final void onSecondOptionSelected() {
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        int i = this.selectedTranslationId;
        int i2 = this.selectedWordId;
        if (i == i2) {
            this.matchedIds.add(Integer.valueOf(i2));
        }
        this.translationsQueue.add(Integer.valueOf(this.selectedTranslationId));
        this.wordsQueue.add(Integer.valueOf(this.selectedWordId));
        updateLists();
        this.selectedTranslationId = -1;
        this.selectedWordId = -1;
        WordsPracticeItem item = getItem();
        if (item != null && (data = item.getData()) != null && (options = data.getOptions()) != null && this.matchedIds.size() == options.size()) {
            this.translationsQueue.clear();
            this.wordsQueue.clear();
            this.parentAdapter.getOnCheck().invoke();
            return;
        }
        this.itemView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PairsItemViewHolder.onSecondOptionSelected$lambda$0(PairsItemViewHolder.this);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSecondOptionSelected$lambda$0(PairsItemViewHolder pairsItemViewHolder) {
        pairsItemViewHolder.translationsQueue.poll();
        pairsItemViewHolder.wordsQueue.poll();
        pairsItemViewHolder.updateLists();
    }

    private final void updateLists() {
        this.translationsAdapter.submitList(getTranslationsOptions());
        ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> listAdapter = this.wordsAdapter;
        if (listAdapter != null) {
            listAdapter.submitList(getWordsOptions());
        }
    }

    private final List<SingleChoiceOption> getTranslationsOptions() {
        SingleChoiceOption.State state;
        String word;
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        List<WordsPracticeItemOption> list = this.translationsSource;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WordsPracticeItemOption wordsPracticeItemOption : list) {
            WordsPracticeItem item = getItem();
            if (item != null && (data = item.getData()) != null && (options = data.getOptions()) != null && this.matchedIds.size() == options.size()) {
                state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
            } else if (this.translationsQueue.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                if (this.matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                    state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
                } else {
                    state = SingleChoiceOption.State.SELECTED_INCORRECT;
                }
            } else if (this.matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
            } else if (wordsPracticeItemOption.getId() == this.selectedTranslationId) {
                state = SingleChoiceOption.State.SELECTED;
            } else {
                state = SingleChoiceOption.State.NORMAL;
            }
            SingleChoiceOption.State state2 = state;
            WordsPracticeItem item2 = getItem();
            if (item2 == null || !item2.getTranslationsEnabled()) {
                word = wordsPracticeItemOption.getWord();
            } else {
                word = wordsPracticeItemOption.getTranslation();
                if (word == null) {
                    word = "";
                }
            }
            arrayList.add(new SingleChoiceOption(wordsPracticeItemOption.getId(), word, state2, 0, 8, null));
        }
        return arrayList;
    }

    private final List<SingleChoiceOption> getWordsOptions() {
        SingleChoiceOption.State state;
        WordsPracticeItem item;
        WordsPracticeItem item2;
        WordsPracticeItem item3;
        WordsPracticeItemData data;
        List<WordsPracticeItemOption> options;
        List<WordsPracticeItemOption> list = this.wordsSource;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            WordsPracticeItemOption wordsPracticeItemOption = (WordsPracticeItemOption) obj;
            WordsPracticeItem item4 = getItem();
            if (item4 != null && (data = item4.getData()) != null && (options = data.getOptions()) != null && this.matchedIds.size() == options.size()) {
                WordsPracticeItem item5 = getItem();
                if (item5 != null && item5.getTranslationsEnabled()) {
                    state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
                } else {
                    state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE;
                }
            } else if (this.wordsQueue.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                if (this.matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                    WordsPracticeItem item6 = getItem();
                    if ((item6 != null ? item6.getKind() : null) == WordsPracticeItemKind.LISTEN_PAIRS && ((item2 = getItem()) == null || !item2.getTranslationsEnabled())) {
                        state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE;
                    } else {
                        state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
                    }
                } else {
                    state = SingleChoiceOption.State.SELECTED_INCORRECT;
                }
            } else if (this.matchedIds.contains(Integer.valueOf(wordsPracticeItemOption.getId()))) {
                WordsPracticeItem item7 = getItem();
                if ((item7 != null ? item7.getKind() : null) == WordsPracticeItemKind.LISTEN_PAIRS && ((item = getItem()) == null || !item.getTranslationsEnabled())) {
                    state = SingleChoiceOption.State.SELECTED_CORRECT_WAVE;
                } else {
                    state = SingleChoiceOption.State.SELECTED_CORRECT_TEXT;
                }
            } else if (wordsPracticeItemOption.getId() == this.selectedWordId) {
                if (this.wordAudioPlaying) {
                    state = SingleChoiceOption.State.SELECTED_PLAYING;
                } else {
                    state = SingleChoiceOption.State.SELECTED;
                }
            } else {
                state = SingleChoiceOption.State.NORMAL;
            }
            WordsPracticeItem item8 = getItem();
            arrayList.add(new SingleChoiceOption(wordsPracticeItemOption.getId(), ((item8 != null ? item8.getKind() : null) != WordsPracticeItemKind.LISTEN_PAIRS || ((item3 = getItem()) != null && item3.getTranslationsEnabled())) ? wordsPracticeItemOption.getWord() : "", state, i));
            i = i2;
        }
        return arrayList;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public WordsPracticeItemResult check() {
        WordsPracticeItemData data;
        Context context = this.itemView.getContext();
        int i = 0;
        if (context != null) {
            this.binding.resultTextView.setTextColor(context.getColor(R.color.warnings_green));
            this.binding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo);
            this.binding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0);
        }
        this.binding.resultTextView.animate().alpha(1.0f).setDuration(250L).withLayer().start();
        WordsPracticeItem item = getItem();
        int id = item != null ? item.getId() : 0;
        WordsPracticeItem item2 = getItem();
        if (item2 != null && (data = item2.getData()) != null) {
            i = data.getCorrectId();
        }
        return new WordsPracticeItemResult(id, i, true);
    }
}
