package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsTaskResultContainerBinding;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.FillInBlanksWordItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.FillInBlanksWordItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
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
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: BlanksItemViewHolder.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/BlanksItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsBlanksPracticeItemBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/WordsBlanksPracticeItemBinding;Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;)V", "selectedOptionId", "", "selectedOption", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "getSelectedOption", "()Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItemOption;", "optionsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;", "wordsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/FillInBlanksWordItemAdapter;", "isCorrect", "", "()Z", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "onOptionSelected", "id", "updateItemLists", "checked", "getWordItems", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/FillInBlanksWordItem;", "getChoiceOptions", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BlanksItemViewHolder extends WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder {
    private final WordsBlanksPracticeItemBinding binding;
    private final SingleChoiceOptionAdapter optionsAdapter;
    private final WordsPracticeItemsAdapter parentAdapter;
    private int selectedOptionId;
    private final FillInBlanksWordItemAdapter wordsAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BlanksItemViewHolder(com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding r12, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter r13) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.BlanksItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void");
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
    public static final Unit optionsAdapter$lambda$0(BlanksItemViewHolder blanksItemViewHolder, int i) {
        blanksItemViewHolder.onOptionSelected(i);
        return Unit.INSTANCE;
    }

    private final boolean isCorrect() {
        WordsPracticeItemData data;
        WordsPracticeItem item = getItem();
        return (item == null || (data = item.getData()) == null || this.selectedOptionId != data.getCorrectId()) ? false : true;
    }

    static final boolean lambda$0$2$0(WordsTaskResultContainerBinding wordsTaskResultContainerBinding, BlanksItemViewHolder blanksItemViewHolder, View view, MotionEvent motionEvent) {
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
            if (!blanksItemViewHolder.isCorrect()) {
                wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(0);
                wordsTaskResultContainerBinding.correctSentenceText.setVisibility(0);
            }
            wordsTaskResultContainerBinding.meaningTitle.setVisibility(8);
            wordsTaskResultContainerBinding.meaningText.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void bind(WordsPracticeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
        this.selectedOptionId = -1;
        this.optionsAdapter.submitList(null);
        this.wordsAdapter.submitList(null);
        this.binding.resultContainer.getRoot().setAlpha(0.0f);
        this.binding.optionsRecyclerView.setVisibility(0);
        String task = item.getData().getTask();
        if (task == null || task.length() == 0) {
            this.binding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes());
        } else {
            this.binding.taskDescriptionTextView.setText(item.getData().getTask());
        }
        updateItemLists(false);
    }

    private final void onOptionSelected(int id) {
        this.selectedOptionId = id;
        this.parentAdapter.getOnCheck().invoke();
        WordsPracticeItemOption selectedOption = getSelectedOption();
        if (selectedOption != null) {
            this.parentAdapter.getOnWordAudio().invoke(new WordAudioItem(selectedOption));
        }
    }

    private final void updateItemLists(boolean checked) {
        this.optionsAdapter.submitList(getChoiceOptions(checked));
        this.wordsAdapter.submitList(getWordItems(checked));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<FillInBlanksWordItem> getWordItems(boolean checked) {
        WordsPracticeItemData data;
        String sentence;
        List split$default;
        FillInBlanksWordItem.State state;
        ArrayList emptyList;
        WordsPracticeItemData data2;
        List<WordsPracticeItemOption> options;
        WordsPracticeItemData data3;
        WordsPracticeItemData data4;
        WordsPracticeItemData data5;
        List<WordsPracticeItemOption> options2;
        WordsPracticeItem item = getItem();
        if (item == null || (data = item.getData()) == null || (sentence = data.getSentence()) == null || (split$default = StringsKt.split$default((CharSequence) sentence, new String[]{" "}, false, 0, 6, (Object) null)) == null) {
            return CollectionsKt.emptyList();
        }
        List list = split$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            WordsPracticeItemOption wordsPracticeItemOption = null;
            boolean contains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) "***", false, 2, (Object) null);
            if (contains$default) {
                WordsPracticeItem item2 = getItem();
                if (item2 != null && (data5 = item2.getData()) != null && (options2 = data5.getOptions()) != null) {
                    Iterator<T> it = options2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((WordsPracticeItemOption) next).getId() == this.selectedOptionId) {
                            wordsPracticeItemOption = next;
                            break;
                        }
                    }
                    wordsPracticeItemOption = wordsPracticeItemOption;
                }
                if (wordsPracticeItemOption == null || (str = wordsPracticeItemOption.getWord()) == null) {
                    str = "";
                }
            }
            String str2 = str;
            if (!contains$default) {
                state = FillInBlanksWordItem.State.NORMAL;
            } else if (checked) {
                WordsPracticeItem item3 = getItem();
                if (item3 != null && (data4 = item3.getData()) != null && this.selectedOptionId == data4.getCorrectId()) {
                    state = FillInBlanksWordItem.State.CORRECT;
                } else {
                    state = FillInBlanksWordItem.State.INCORRECT;
                }
            } else {
                state = FillInBlanksWordItem.State.NORMAL;
            }
            FillInBlanksWordItem.State state2 = state;
            WordsPracticeItem item4 = getItem();
            int correctId = ((item4 == null || (data3 = item4.getData()) == null) ? 0 : data3.getCorrectId()) + i;
            WordsPracticeItem item5 = getItem();
            if (item5 == null || (data2 = item5.getData()) == null || (options = data2.getOptions()) == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                List<WordsPracticeItemOption> list2 = options;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((WordsPracticeItemOption) it2.next()).getWord());
                }
                emptyList = arrayList2;
            }
            arrayList.add(new FillInBlanksWordItem(correctId, str2, contains$default, emptyList, state2));
            i = i2;
        }
        return arrayList;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public WordsPracticeItemResult check() {
        WordsPracticeItemData data;
        String valueOf;
        WordsPracticeItemData data2;
        String sentence;
        WordsPracticeItemData data3;
        List<WordsPracticeItemOption> options;
        WordsPracticeItemData data4;
        WordsPracticeItemData data5;
        WordsPracticeItemData data6;
        updateItemLists(true);
        Context context = this.itemView.getContext();
        WordsTaskResultContainerBinding wordsTaskResultContainerBinding = this.binding.resultContainer;
        wordsTaskResultContainerBinding.meaningTitle.setVisibility(8);
        wordsTaskResultContainerBinding.meaningText.setVisibility(8);
        int i = 0;
        if (context != null) {
            if (isCorrect()) {
                ConstraintLayout root = wordsTaskResultContainerBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                ConstraintLayout constraintLayout = root;
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = UIHelper.dip2px(context, 20.0f);
                constraintLayout.setLayoutParams(marginLayoutParams);
                wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_green));
                wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_bravo);
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_tick_in_green_circle_20, 0, 0, 0);
                wordsTaskResultContainerBinding.translateButton.setVisibility(8);
                wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(8);
                wordsTaskResultContainerBinding.correctSentenceText.setVisibility(8);
            } else {
                WordsPracticeItem item = getItem();
                WordsPracticeItemOption wordsPracticeItemOption = null;
                String translation = (item == null || (data6 = item.getData()) == null) ? null : data6.getTranslation();
                if (translation != null && translation.length() != 0) {
                    wordsTaskResultContainerBinding.translateButton.setVisibility(0);
                    TextView textView = wordsTaskResultContainerBinding.meaningText;
                    WordsPracticeItem item2 = getItem();
                    textView.setText((item2 == null || (data5 = item2.getData()) == null) ? null : data5.getTranslation());
                } else {
                    wordsTaskResultContainerBinding.translateButton.setVisibility(8);
                }
                ConstraintLayout root2 = this.binding.resultContainer.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                ConstraintLayout constraintLayout2 = root2;
                ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = UIHelper.dip2px(context, 88.0f);
                constraintLayout2.setLayoutParams(marginLayoutParams2);
                wordsTaskResultContainerBinding.resultTextView.setTextColor(context.getColor(R.color.warnings_red));
                wordsTaskResultContainerBinding.resultTextView.setText(R.string.screen_unspeakable_modes_answer_incorrect);
                wordsTaskResultContainerBinding.resultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_cross_in_red_circle_20, 0, 0, 0);
                WordsPracticeItem item3 = getItem();
                if (item3 != null && (data3 = item3.getData()) != null && (options = data3.getOptions()) != null) {
                    Iterator<T> it = options.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        WordsPracticeItemOption wordsPracticeItemOption2 = (WordsPracticeItemOption) next;
                        WordsPracticeItem item4 = getItem();
                        if (item4 != null && (data4 = item4.getData()) != null && wordsPracticeItemOption2.getId() == data4.getCorrectId()) {
                            wordsPracticeItemOption = next;
                            break;
                        }
                    }
                    wordsPracticeItemOption = wordsPracticeItemOption;
                }
                if (wordsPracticeItemOption != null) {
                    wordsTaskResultContainerBinding.correctSentenceTitle.setVisibility(0);
                    wordsTaskResultContainerBinding.correctSentenceText.setVisibility(0);
                    WordsPracticeItem item5 = getItem();
                    String str = (item5 == null || (data2 = item5.getData()) == null || (sentence = data2.getSentence()) == null) ? "" : sentence;
                    int indexOf$default = StringsKt.indexOf$default((CharSequence) str, "***", 0, false, 6, (Object) null);
                    if (indexOf$default != -1) {
                        String replace$default = StringsKt.replace$default(str, "***", wordsPracticeItemOption.getWord(), false, 4, (Object) null);
                        if (replace$default.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            char charAt = replace$default.charAt(0);
                            if (Character.isLowerCase(charAt)) {
                                valueOf = CharsKt.titlecase(charAt, new Locale(UserLanguageHelper.ENG_LANG_CODE));
                            } else {
                                valueOf = String.valueOf(charAt);
                            }
                            StringBuilder append = sb.append((Object) valueOf);
                            String substring = replace$default.substring(1);
                            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                            replace$default = append.append(substring).toString();
                        }
                        List listOf = CollectionsKt.listOf(new WordIndex(indexOf$default, wordsPracticeItemOption.getWord().length() + indexOf$default));
                        TextView correctSentenceText = wordsTaskResultContainerBinding.correctSentenceText;
                        Intrinsics.checkNotNullExpressionValue(correctSentenceText, "correctSentenceText");
                        TextViewExtKt.setText(correctSentenceText, replace$default, listOf, R.color.warnings_green);
                    } else {
                        wordsTaskResultContainerBinding.correctSentenceText.setText("");
                    }
                }
                this.binding.optionsRecyclerView.setVisibility(8);
            }
        }
        this.binding.resultContainer.getRoot().animate().alpha(1.0f).setDuration(250L).withLayer().start();
        WordsPracticeItem item6 = getItem();
        int id = item6 != null ? item6.getId() : 0;
        WordsPracticeItem item7 = getItem();
        if (item7 != null && (data = item7.getData()) != null) {
            i = data.getCorrectId();
        }
        return new WordsPracticeItemResult(id, i, isCorrect());
    }
}
