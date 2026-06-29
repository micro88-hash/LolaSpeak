package com.lolaspeak.lolaspeak.modules.languagetest.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.lolaspeak.lolaspeak.databinding.GrammarTestPageBinding;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.model.GrammarTestFillInBlanksItem;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemOption;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItemType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: GrammarTestPageAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0018\u0019B?\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0018\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0006H\u0016RA\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestPageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onResultReceived", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "itemId", "", "result", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "getOnResultReceived", "()Lkotlin/jvm/functions/Function2;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "ItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTestPageAdapter extends ListAdapter<GrammarTestItem, RecyclerView.ViewHolder> {
    private final Function2<Integer, Boolean, Unit> onResultReceived;

    public final Function2<Integer, Boolean, Unit> getOnResultReceived() {
        return this.onResultReceived;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrammarTestPageAdapter(Function2<? super Integer, ? super Boolean, Unit> onResultReceived) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onResultReceived, "onResultReceived");
        this.onResultReceived = onResultReceived;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarTestPageBinding inflate = GrammarTestPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarTestItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestPageAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarTestPageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestPageAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarTestPageBinding;)V", "isAnswered", "", "optionAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;", "sentenceAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestFillInBlanksItemAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "onOptionSelected", "option", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "getOptions", "", "selectedOption", "getFillInBlankItems", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/GrammarTestFillInBlanksItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarTestPageBinding binding;
        private boolean isAnswered;
        private LanguageTestOptionAdapter optionAdapter;
        private GrammarTestFillInBlanksItemAdapter sentenceAdapter;
        final /* synthetic */ GrammarTestPageAdapter this$0;

        /* compiled from: GrammarTestPageAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GrammarTestItemType.values().length];
                try {
                    iArr[GrammarTestItemType.MULTIPLE_CHOICE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GrammarTestItemType.FILL_IN_BLANK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(GrammarTestPageAdapter grammarTestPageAdapter, GrammarTestPageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarTestPageAdapter;
            this.binding = binding;
        }

        public final void bind(final GrammarTestItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.isAnswered = false;
            GrammarTestPageBinding grammarTestPageBinding = this.binding;
            Context context = grammarTestPageBinding.getRoot().getContext();
            if (context == null) {
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
            if (i == 1) {
                TextView taskText = grammarTestPageBinding.taskText;
                Intrinsics.checkNotNullExpressionValue(taskText, "taskText");
                taskText.setVisibility(0);
                grammarTestPageBinding.taskText.setText(item.getQuestion());
                RecyclerView sentenceRecycler = grammarTestPageBinding.sentenceRecycler;
                Intrinsics.checkNotNullExpressionValue(sentenceRecycler, "sentenceRecycler");
                sentenceRecycler.setVisibility(8);
                grammarTestPageBinding.optionsRecycler.setLayoutManager(new GridLayoutManager(context, 2));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                TextView taskText2 = grammarTestPageBinding.taskText;
                Intrinsics.checkNotNullExpressionValue(taskText2, "taskText");
                taskText2.setVisibility(8);
                RecyclerView sentenceRecycler2 = grammarTestPageBinding.sentenceRecycler;
                Intrinsics.checkNotNullExpressionValue(sentenceRecycler2, "sentenceRecycler");
                sentenceRecycler2.setVisibility(0);
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context);
                flexboxLayoutManager.setFlexDirection(0);
                grammarTestPageBinding.sentenceRecycler.setLayoutManager(flexboxLayoutManager);
                this.sentenceAdapter = new GrammarTestFillInBlanksItemAdapter();
                grammarTestPageBinding.sentenceRecycler.setAdapter(this.sentenceAdapter);
                GrammarTestFillInBlanksItemAdapter grammarTestFillInBlanksItemAdapter = this.sentenceAdapter;
                if (grammarTestFillInBlanksItemAdapter != null) {
                    grammarTestFillInBlanksItemAdapter.submitList(getFillInBlankItems(item, null));
                }
                grammarTestPageBinding.optionsRecycler.setLayoutManager(new LinearLayoutManager(context));
            }
            this.optionAdapter = new LanguageTestOptionAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter$ItemViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$0$0;
                    bind$lambda$0$0 = GrammarTestPageAdapter.ItemViewHolder.bind$lambda$0$0(GrammarTestPageAdapter.ItemViewHolder.this, item, (LanguageTestOption) obj);
                    return bind$lambda$0$0;
                }
            });
            grammarTestPageBinding.optionsRecycler.setAdapter(this.optionAdapter);
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(ItemViewHolder itemViewHolder, GrammarTestItem grammarTestItem, LanguageTestOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            itemViewHolder.onOptionSelected(grammarTestItem, it);
            return Unit.INSTANCE;
        }

        private final void onOptionSelected(GrammarTestItem item, LanguageTestOption option) {
            GrammarTestFillInBlanksItemAdapter grammarTestFillInBlanksItemAdapter;
            if (this.isAnswered) {
                return;
            }
            this.isAnswered = true;
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, option));
            }
            if (item.getType() == GrammarTestItemType.FILL_IN_BLANK && (grammarTestFillInBlanksItemAdapter = this.sentenceAdapter) != null) {
                grammarTestFillInBlanksItemAdapter.submitList(getFillInBlankItems(item, option));
            }
            this.this$0.getOnResultReceived().invoke(Integer.valueOf(item.getId()), Boolean.valueOf(Intrinsics.areEqual(option.getId(), item.getCorrectAnswer())));
        }

        private final List<LanguageTestOption> getOptions(GrammarTestItem item, LanguageTestOption selectedOption) {
            LanguageTestOptionType languageTestOptionType;
            List<GrammarTestItemOption> options = item.getOptions();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
            for (GrammarTestItemOption grammarTestItemOption : options) {
                int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
                if (i == 1) {
                    languageTestOptionType = LanguageTestOptionType.IMAGE_BUTTON;
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    languageTestOptionType = LanguageTestOptionType.NARROW_TEXT_BUTTON;
                }
                arrayList.add(new LanguageTestOption(grammarTestItemOption, languageTestOptionType, Intrinsics.areEqual(grammarTestItemOption.getId(), selectedOption != null ? selectedOption.getId() : null)));
            }
            return arrayList;
        }

        private final List<GrammarTestFillInBlanksItem> getFillInBlankItems(GrammarTestItem item, LanguageTestOption selectedOption) {
            GrammarTestFillInBlanksItem.State state;
            List split$default = StringsKt.split$default((CharSequence) item.getQuestion(), new String[]{" "}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(split$default, 10));
            int i = 0;
            for (Object obj : split$default) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                Object obj2 = null;
                boolean contains$default = StringsKt.contains$default((CharSequence) str, (CharSequence) "____", false, 2, (Object) null);
                if (contains$default) {
                    Iterator<T> it = item.getOptions().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((GrammarTestItemOption) next).getId(), selectedOption != null ? selectedOption.getId() : null)) {
                            obj2 = next;
                            break;
                        }
                    }
                    GrammarTestItemOption grammarTestItemOption = (GrammarTestItemOption) obj2;
                    if (grammarTestItemOption == null || (str = grammarTestItemOption.getText()) == null) {
                        str = "";
                    }
                }
                String str2 = str;
                if (!contains$default) {
                    state = GrammarTestFillInBlanksItem.State.NORMAL;
                } else if (selectedOption != null) {
                    state = GrammarTestFillInBlanksItem.State.ANSWERED;
                } else {
                    state = GrammarTestFillInBlanksItem.State.NORMAL;
                }
                GrammarTestFillInBlanksItem.State state2 = state;
                List<GrammarTestItemOption> options = item.getOptions();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
                Iterator<T> it2 = options.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((GrammarTestItemOption) it2.next()).getText());
                }
                arrayList.add(new GrammarTestFillInBlanksItem(i, str2, contains$default, arrayList2, state2));
                i = i2;
            }
            return arrayList;
        }
    }

    /* compiled from: GrammarTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestPageAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarTestItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarTestItem oldItem, GrammarTestItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarTestItem oldItem, GrammarTestItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarTestItemType.values().length];
        try {
            iArr[GrammarTestItemType.MULTIPLE_CHOICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarTestItemType.FILL_IN_BLANK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarTestItemType.values().length];
        try {
            iArr[GrammarTestItemType.MULTIPLE_CHOICE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarTestItemType.FILL_IN_BLANK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
