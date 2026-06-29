package com.lolaspeak.lolaspeak.modules.languagetest.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.LexicalTestCombinePageBinding;
import com.lolaspeak.lolaspeak.databinding.LexicalTestNegativePositivePageBinding;
import com.lolaspeak.lolaspeak.databinding.LexicalTestSingleChoicePageBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOption;
import com.lolaspeak.lolaspeak.modules.languagetest.model.LanguageTestOptionType;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemOption;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItemType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LexicalTestPageAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0019\u001a\u001b\u001c\u001dB?\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0006H\u0016RA\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onResultReceived", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "itemId", "", "result", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "getOnResultReceived", "()Lkotlin/jvm/functions/Function2;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemViewType", "position", "onBindViewHolder", "holder", "SingleChoiceItemViewHolder", "CombineItemViewHolder", "NegativePositiveItemViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LexicalTestPageAdapter extends ListAdapter<LexicalTestItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_COMBINE = 1;
    private static final int ITEM_TYPE_NEGATIVE_POSITIVE = 2;
    private static final int ITEM_TYPE_SINGLE_CHOICE = 0;
    private final Function2<Integer, Boolean, Unit> onResultReceived;

    /* compiled from: LexicalTestPageAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LexicalTestItemType.values().length];
            try {
                iArr[LexicalTestItemType.LEX_WORD_BY_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LexicalTestItemType.LEX_COMBINE_WORDS_BY_IMAGES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LexicalTestItemType.LEX_WORD_BY_IMAGE_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LexicalTestItemType.LEX_COMBINE_IMAGES_BY_WORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LexicalTestItemType.LEX_POS_NEG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Function2<Integer, Boolean, Unit> getOnResultReceived() {
        return this.onResultReceived;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LexicalTestPageAdapter(Function2<? super Integer, ? super Boolean, Unit> onResultReceived) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onResultReceived, "onResultReceived");
        this.onResultReceived = onResultReceived;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            LexicalTestSingleChoicePageBinding inflate = LexicalTestSingleChoicePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new SingleChoiceItemViewHolder(this, inflate);
        }
        if (viewType == 1) {
            LexicalTestCombinePageBinding inflate2 = LexicalTestCombinePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new CombineItemViewHolder(this, inflate2);
        }
        LexicalTestNegativePositivePageBinding inflate3 = LexicalTestNegativePositivePageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        return new NegativePositiveItemViewHolder(this, inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getType().ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return 0;
        }
        if (i == 4) {
            return 1;
        }
        if (i == 5) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LexicalTestItem item = getItem(position);
        if (holder instanceof SingleChoiceItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((SingleChoiceItemViewHolder) holder).bind(item);
        } else if (holder instanceof CombineItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((CombineItemViewHolder) holder).bind(item);
        } else if (holder instanceof NegativePositiveItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((NegativePositiveItemViewHolder) holder).bind(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LexicalTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter$SingleChoiceItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LexicalTestSingleChoicePageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter;Lcom/lolaspeak/lolaspeak/databinding/LexicalTestSingleChoicePageBinding;)V", "isAnswered", "", "optionAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "onOptionSelected", "option", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "getOptions", "", "selectedOption", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SingleChoiceItemViewHolder extends RecyclerView.ViewHolder {
        private final LexicalTestSingleChoicePageBinding binding;
        private boolean isAnswered;
        private LanguageTestOptionAdapter optionAdapter;
        final /* synthetic */ LexicalTestPageAdapter this$0;

        /* compiled from: LexicalTestPageAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleChoiceItemViewHolder(LexicalTestPageAdapter lexicalTestPageAdapter, LexicalTestSingleChoicePageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = lexicalTestPageAdapter;
            this.binding = binding;
        }

        public final void bind(final LexicalTestItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.isAnswered = false;
            LexicalTestSingleChoicePageBinding lexicalTestSingleChoicePageBinding = this.binding;
            Context context = lexicalTestSingleChoicePageBinding.getRoot().getContext();
            if (context == null) {
                return;
            }
            lexicalTestSingleChoicePageBinding.taskText.setText(item.getTitle());
            int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
            if (i == 1) {
                ConstraintLayout wordByImagesContainer = lexicalTestSingleChoicePageBinding.wordByImagesContainer;
                Intrinsics.checkNotNullExpressionValue(wordByImagesContainer, "wordByImagesContainer");
                wordByImagesContainer.setVisibility(8);
                ImageView singleLargeImage = lexicalTestSingleChoicePageBinding.singleLargeImage;
                Intrinsics.checkNotNullExpressionValue(singleLargeImage, "singleLargeImage");
                singleLargeImage.setVisibility(0);
                ImageView singleLargeImage2 = lexicalTestSingleChoicePageBinding.singleLargeImage;
                Intrinsics.checkNotNullExpressionValue(singleLargeImage2, "singleLargeImage");
                DownloadImageTask.execute$default(new DownloadImageTask(singleLargeImage2), item.getImage(), null, 2, null);
                ImageView singleSmallImage = lexicalTestSingleChoicePageBinding.singleSmallImage;
                Intrinsics.checkNotNullExpressionValue(singleSmallImage, "singleSmallImage");
                singleSmallImage.setVisibility(8);
                TextView singleText = lexicalTestSingleChoicePageBinding.singleText;
                Intrinsics.checkNotNullExpressionValue(singleText, "singleText");
                singleText.setVisibility(8);
            } else if (i == 2) {
                ConstraintLayout wordByImagesContainer2 = lexicalTestSingleChoicePageBinding.wordByImagesContainer;
                Intrinsics.checkNotNullExpressionValue(wordByImagesContainer2, "wordByImagesContainer");
                wordByImagesContainer2.setVisibility(0);
                ImageView wordByImagesFirstImage = lexicalTestSingleChoicePageBinding.wordByImagesFirstImage;
                Intrinsics.checkNotNullExpressionValue(wordByImagesFirstImage, "wordByImagesFirstImage");
                DownloadImageTask downloadImageTask = new DownloadImageTask(wordByImagesFirstImage);
                List<String> images = item.getImages();
                DownloadImageTask.execute$default(downloadImageTask, images != null ? (String) CollectionsKt.getOrNull(images, 0) : null, null, 2, null);
                ImageView wordByImagesSecondImage = lexicalTestSingleChoicePageBinding.wordByImagesSecondImage;
                Intrinsics.checkNotNullExpressionValue(wordByImagesSecondImage, "wordByImagesSecondImage");
                DownloadImageTask downloadImageTask2 = new DownloadImageTask(wordByImagesSecondImage);
                List<String> images2 = item.getImages();
                DownloadImageTask.execute$default(downloadImageTask2, images2 != null ? (String) CollectionsKt.getOrNull(images2, 1) : null, null, 2, null);
                ImageView singleLargeImage3 = lexicalTestSingleChoicePageBinding.singleLargeImage;
                Intrinsics.checkNotNullExpressionValue(singleLargeImage3, "singleLargeImage");
                singleLargeImage3.setVisibility(8);
                ImageView singleSmallImage2 = lexicalTestSingleChoicePageBinding.singleSmallImage;
                Intrinsics.checkNotNullExpressionValue(singleSmallImage2, "singleSmallImage");
                singleSmallImage2.setVisibility(8);
                TextView singleText2 = lexicalTestSingleChoicePageBinding.singleText;
                Intrinsics.checkNotNullExpressionValue(singleText2, "singleText");
                singleText2.setVisibility(8);
            } else {
                if (i != 3) {
                    return;
                }
                ConstraintLayout wordByImagesContainer3 = lexicalTestSingleChoicePageBinding.wordByImagesContainer;
                Intrinsics.checkNotNullExpressionValue(wordByImagesContainer3, "wordByImagesContainer");
                wordByImagesContainer3.setVisibility(8);
                ImageView singleLargeImage4 = lexicalTestSingleChoicePageBinding.singleLargeImage;
                Intrinsics.checkNotNullExpressionValue(singleLargeImage4, "singleLargeImage");
                singleLargeImage4.setVisibility(8);
                ImageView singleSmallImage3 = lexicalTestSingleChoicePageBinding.singleSmallImage;
                Intrinsics.checkNotNullExpressionValue(singleSmallImage3, "singleSmallImage");
                singleSmallImage3.setVisibility(0);
                ImageView singleSmallImage4 = lexicalTestSingleChoicePageBinding.singleSmallImage;
                Intrinsics.checkNotNullExpressionValue(singleSmallImage4, "singleSmallImage");
                DownloadImageTask.execute$default(new DownloadImageTask(singleSmallImage4), item.getImage(), null, 2, null);
                TextView singleText3 = lexicalTestSingleChoicePageBinding.singleText;
                Intrinsics.checkNotNullExpressionValue(singleText3, "singleText");
                singleText3.setVisibility(0);
                lexicalTestSingleChoicePageBinding.singleText.setText(item.getWord());
            }
            lexicalTestSingleChoicePageBinding.optionsRecycler.setLayoutManager(new LinearLayoutManager(context));
            this.optionAdapter = new LanguageTestOptionAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter$SingleChoiceItemViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$0$0;
                    bind$lambda$0$0 = LexicalTestPageAdapter.SingleChoiceItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.SingleChoiceItemViewHolder.this, item, (LanguageTestOption) obj);
                    return bind$lambda$0$0;
                }
            });
            lexicalTestSingleChoicePageBinding.optionsRecycler.setAdapter(this.optionAdapter);
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(SingleChoiceItemViewHolder singleChoiceItemViewHolder, LexicalTestItem lexicalTestItem, LanguageTestOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            singleChoiceItemViewHolder.onOptionSelected(lexicalTestItem, it);
            return Unit.INSTANCE;
        }

        private final void onOptionSelected(LexicalTestItem item, LanguageTestOption option) {
            if (this.isAnswered) {
                return;
            }
            this.isAnswered = true;
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, option));
            }
            Function2<Integer, Boolean, Unit> onResultReceived = this.this$0.getOnResultReceived();
            Integer valueOf = Integer.valueOf(item.getId());
            Boolean isCorrect = option.isCorrect();
            onResultReceived.invoke(valueOf, Boolean.valueOf(isCorrect != null ? isCorrect.booleanValue() : false));
        }

        private final List<LanguageTestOption> getOptions(LexicalTestItem item, LanguageTestOption selectedOption) {
            LanguageTestOptionType languageTestOptionType;
            List<LexicalTestItemOption> options = item.getOptions();
            if (options == null) {
                return null;
            }
            List<LexicalTestItemOption> list = options;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (LexicalTestItemOption lexicalTestItemOption : list) {
                int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
                if (i == 1) {
                    languageTestOptionType = LanguageTestOptionType.TALL_TEXT_BUTTON;
                } else if (i == 2) {
                    languageTestOptionType = LanguageTestOptionType.NARROW_TEXT_BUTTON;
                } else if (i == 3) {
                    languageTestOptionType = LanguageTestOptionType.NARROW_TEXT_BUTTON;
                } else {
                    return CollectionsKt.emptyList();
                }
                arrayList.add(new LanguageTestOption(lexicalTestItemOption, languageTestOptionType, Intrinsics.areEqual(String.valueOf(lexicalTestItemOption.getId()), selectedOption != null ? selectedOption.getId() : null)));
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LexicalTestPageAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\tH\u0002J,\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter$CombineItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LexicalTestCombinePageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter;Lcom/lolaspeak/lolaspeak/databinding/LexicalTestCombinePageBinding;)V", "optionAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LanguageTestOptionAdapter;", "firstSelectedOption", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/LanguageTestOption;", "secondSelectedOption", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "onOptionSelected", "option", "getOptions", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class CombineItemViewHolder extends RecyclerView.ViewHolder {
        private final LexicalTestCombinePageBinding binding;
        private LanguageTestOption firstSelectedOption;
        private LanguageTestOptionAdapter optionAdapter;
        private LanguageTestOption secondSelectedOption;
        final /* synthetic */ LexicalTestPageAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CombineItemViewHolder(LexicalTestPageAdapter lexicalTestPageAdapter, LexicalTestCombinePageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = lexicalTestPageAdapter;
            this.binding = binding;
            View view = binding.firstImageBg;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(backgroundFactory.listItemNormal(context, 16.0f, 1.0f));
            View view2 = binding.secondImageBg;
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view2.setBackground(backgroundFactory2.listItemNormal(context2, 16.0f, 1.0f));
        }

        public final void bind(final LexicalTestItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.firstSelectedOption = null;
            this.secondSelectedOption = null;
            final LexicalTestCombinePageBinding lexicalTestCombinePageBinding = this.binding;
            Context context = lexicalTestCombinePageBinding.getRoot().getContext();
            if (context == null) {
                return;
            }
            lexicalTestCombinePageBinding.taskText.setText(item.getTitle());
            lexicalTestCombinePageBinding.singleText.setText(item.getWord());
            View firstImageClose = lexicalTestCombinePageBinding.firstImageClose;
            Intrinsics.checkNotNullExpressionValue(firstImageClose, "firstImageClose");
            firstImageClose.setVisibility(8);
            lexicalTestCombinePageBinding.firstImage.setImageResource(R.drawable.ic_question_64);
            lexicalTestCombinePageBinding.firstImage.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter$CombineItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LexicalTestPageAdapter.CombineItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.CombineItemViewHolder.this, lexicalTestCombinePageBinding, item, view);
                }
            });
            View secondImageClose = lexicalTestCombinePageBinding.secondImageClose;
            Intrinsics.checkNotNullExpressionValue(secondImageClose, "secondImageClose");
            secondImageClose.setVisibility(8);
            lexicalTestCombinePageBinding.secondImage.setImageResource(R.drawable.ic_question_64);
            lexicalTestCombinePageBinding.optionsRecycler.setLayoutManager(new GridLayoutManager(context, 2));
            this.optionAdapter = new LanguageTestOptionAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter$CombineItemViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$0$1;
                    bind$lambda$0$1 = LexicalTestPageAdapter.CombineItemViewHolder.bind$lambda$0$1(LexicalTestPageAdapter.CombineItemViewHolder.this, item, (LanguageTestOption) obj);
                    return bind$lambda$0$1;
                }
            });
            lexicalTestCombinePageBinding.optionsRecycler.setAdapter(this.optionAdapter);
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, null, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(CombineItemViewHolder combineItemViewHolder, LexicalTestCombinePageBinding lexicalTestCombinePageBinding, LexicalTestItem lexicalTestItem, View view) {
            if (combineItemViewHolder.firstSelectedOption == null || combineItemViewHolder.secondSelectedOption != null) {
                return;
            }
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            combineItemViewHolder.firstSelectedOption = null;
            View firstImageClose = lexicalTestCombinePageBinding.firstImageClose;
            Intrinsics.checkNotNullExpressionValue(firstImageClose, "firstImageClose");
            firstImageClose.setVisibility(8);
            lexicalTestCombinePageBinding.firstImage.setImageResource(R.drawable.ic_question_64);
            LanguageTestOptionAdapter languageTestOptionAdapter = combineItemViewHolder.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(combineItemViewHolder.getOptions(lexicalTestItem, null, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1(CombineItemViewHolder combineItemViewHolder, LexicalTestItem lexicalTestItem, LanguageTestOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            combineItemViewHolder.onOptionSelected(lexicalTestItem, it);
            return Unit.INSTANCE;
        }

        private final void onOptionSelected(LexicalTestItem item, LanguageTestOption option) {
            Integer correctPosition;
            LanguageTestOption languageTestOption;
            Integer correctPosition2;
            boolean z = false;
            if (this.firstSelectedOption == null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
                this.firstSelectedOption = option;
                View firstImageClose = this.binding.firstImageClose;
                Intrinsics.checkNotNullExpressionValue(firstImageClose, "firstImageClose");
                firstImageClose.setVisibility(0);
                ImageView firstImage = this.binding.firstImage;
                Intrinsics.checkNotNullExpressionValue(firstImage, "firstImage");
                DownloadImageTask.execute$default(new DownloadImageTask(firstImage), option.getImage(), null, 2, null);
            } else if (this.secondSelectedOption == null) {
                String id = option.getId();
                LanguageTestOption languageTestOption2 = this.firstSelectedOption;
                if (!Intrinsics.areEqual(id, languageTestOption2 != null ? languageTestOption2.getId() : null)) {
                    this.secondSelectedOption = option;
                    View secondImageClose = this.binding.secondImageClose;
                    Intrinsics.checkNotNullExpressionValue(secondImageClose, "secondImageClose");
                    secondImageClose.setVisibility(0);
                    ImageView secondImage = this.binding.secondImage;
                    Intrinsics.checkNotNullExpressionValue(secondImage, "secondImage");
                    DownloadImageTask.execute$default(new DownloadImageTask(secondImage), option.getImage(), null, 2, null);
                    Function2<Integer, Boolean, Unit> onResultReceived = this.this$0.getOnResultReceived();
                    Integer valueOf = Integer.valueOf(item.getId());
                    LanguageTestOption languageTestOption3 = this.firstSelectedOption;
                    if (languageTestOption3 != null && (correctPosition = languageTestOption3.getCorrectPosition()) != null && correctPosition.intValue() == 0 && (languageTestOption = this.secondSelectedOption) != null && (correctPosition2 = languageTestOption.getCorrectPosition()) != null && correctPosition2.intValue() == 1) {
                        z = true;
                    }
                    onResultReceived.invoke(valueOf, Boolean.valueOf(z));
                }
            }
            LanguageTestOptionAdapter languageTestOptionAdapter = this.optionAdapter;
            if (languageTestOptionAdapter != null) {
                languageTestOptionAdapter.submitList(getOptions(item, this.firstSelectedOption, this.secondSelectedOption));
            }
        }

        private final List<LanguageTestOption> getOptions(LexicalTestItem item, LanguageTestOption firstSelectedOption, LanguageTestOption secondSelectedOption) {
            boolean z;
            List<LexicalTestItemOption> options = item.getOptions();
            if (options == null) {
                return null;
            }
            List<LexicalTestItemOption> list = options;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (LexicalTestItemOption lexicalTestItemOption : list) {
                LanguageTestOptionType languageTestOptionType = LanguageTestOptionType.IMAGE_BUTTON;
                if (!Intrinsics.areEqual(String.valueOf(lexicalTestItemOption.getId()), firstSelectedOption != null ? firstSelectedOption.getId() : null)) {
                    if (!Intrinsics.areEqual(String.valueOf(lexicalTestItemOption.getId()), secondSelectedOption != null ? secondSelectedOption.getId() : null)) {
                        z = false;
                        arrayList.add(new LanguageTestOption(lexicalTestItemOption, languageTestOptionType, z));
                    }
                }
                z = true;
                arrayList.add(new LanguageTestOption(lexicalTestItemOption, languageTestOptionType, z));
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LexicalTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter$NegativePositiveItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LexicalTestNegativePositivePageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter;Lcom/lolaspeak/lolaspeak/databinding/LexicalTestNegativePositivePageBinding;)V", "isAnswered", "", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class NegativePositiveItemViewHolder extends RecyclerView.ViewHolder {
        private final LexicalTestNegativePositivePageBinding binding;
        private boolean isAnswered;
        final /* synthetic */ LexicalTestPageAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NegativePositiveItemViewHolder(LexicalTestPageAdapter lexicalTestPageAdapter, LexicalTestNegativePositivePageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = lexicalTestPageAdapter;
            this.binding = binding;
        }

        public final void bind(final LexicalTestItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.isAnswered = false;
            final LexicalTestNegativePositivePageBinding lexicalTestNegativePositivePageBinding = this.binding;
            final LexicalTestPageAdapter lexicalTestPageAdapter = this.this$0;
            Context context = lexicalTestNegativePositivePageBinding.getRoot().getContext();
            if (context == null) {
                return;
            }
            lexicalTestNegativePositivePageBinding.taskText.setText(item.getTitle());
            lexicalTestNegativePositivePageBinding.singleText.setText(item.getWord());
            Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.secondary_button_border);
            final Drawable drawable2 = AppCompatResources.getDrawable(context, R.drawable.text_input_border_normal);
            lexicalTestNegativePositivePageBinding.positiveBorderView.setBorderDrawable(drawable);
            lexicalTestNegativePositivePageBinding.positiveBackgroundImage.setAlpha(1.0f);
            lexicalTestNegativePositivePageBinding.negativeBorderView.setBorderDrawable(drawable);
            lexicalTestNegativePositivePageBinding.negativeBackgroundImage.setAlpha(1.0f);
            lexicalTestNegativePositivePageBinding.positiveButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter$NegativePositiveItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LexicalTestPageAdapter.NegativePositiveItemViewHolder.bind$lambda$0$0(LexicalTestPageAdapter.NegativePositiveItemViewHolder.this, lexicalTestNegativePositivePageBinding, drawable2, lexicalTestPageAdapter, item, view);
                }
            });
            lexicalTestNegativePositivePageBinding.negativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter$NegativePositiveItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LexicalTestPageAdapter.NegativePositiveItemViewHolder.bind$lambda$0$1(LexicalTestPageAdapter.NegativePositiveItemViewHolder.this, lexicalTestNegativePositivePageBinding, drawable2, lexicalTestPageAdapter, item, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(NegativePositiveItemViewHolder negativePositiveItemViewHolder, LexicalTestNegativePositivePageBinding lexicalTestNegativePositivePageBinding, Drawable drawable, LexicalTestPageAdapter lexicalTestPageAdapter, LexicalTestItem lexicalTestItem, View view) {
            if (negativePositiveItemViewHolder.isAnswered) {
                return;
            }
            negativePositiveItemViewHolder.isAnswered = true;
            lexicalTestNegativePositivePageBinding.positiveBorderView.setBorderDrawable(drawable);
            lexicalTestNegativePositivePageBinding.positiveBackgroundImage.setAlpha(0.5f);
            lexicalTestPageAdapter.getOnResultReceived().invoke(Integer.valueOf(lexicalTestItem.getId()), Boolean.valueOf(Intrinsics.areEqual((Object) lexicalTestItem.isPositive(), (Object) true)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(NegativePositiveItemViewHolder negativePositiveItemViewHolder, LexicalTestNegativePositivePageBinding lexicalTestNegativePositivePageBinding, Drawable drawable, LexicalTestPageAdapter lexicalTestPageAdapter, LexicalTestItem lexicalTestItem, View view) {
            if (negativePositiveItemViewHolder.isAnswered) {
                return;
            }
            negativePositiveItemViewHolder.isAnswered = true;
            lexicalTestNegativePositivePageBinding.negativeBorderView.setBorderDrawable(drawable);
            lexicalTestNegativePositivePageBinding.negativeBackgroundImage.setAlpha(0.5f);
            lexicalTestPageAdapter.getOnResultReceived().invoke(Integer.valueOf(lexicalTestItem.getId()), Boolean.valueOf(Intrinsics.areEqual((Object) lexicalTestItem.isPositive(), (Object) false)));
        }
    }

    /* compiled from: LexicalTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<LexicalTestItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(LexicalTestItem oldItem, LexicalTestItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(LexicalTestItem oldItem, LexicalTestItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[LexicalTestItemType.values().length];
        try {
            iArr[LexicalTestItemType.LEX_WORD_BY_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[LexicalTestItemType.LEX_COMBINE_WORDS_BY_IMAGES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[LexicalTestItemType.LEX_WORD_BY_IMAGE_TEXT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
