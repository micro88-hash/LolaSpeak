package com.lolaspeak.lolaspeak.modules.words.components;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.WordsCountModalBinding;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCountModal.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/components/WordsCountModal;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsCountModalBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/WordsCountModalBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configureView", "selectWordsCount", "wordsCountItem", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCountModal extends EdgeToEdgeBottomSheetDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SELECTED_WORDS_COUNT_ITEM_PARAM = "SELECTED_WORDS_COUNT_ITEM_PARAM";
    public static final String TAG = "WordsCountModal";
    public static final String WORDS_COUNT_ITEMS_PARAM = "WORDS_COUNT_ITEMS_PARAM";
    public static final String WORDS_COUNT_RESULT_KEY = "WORDS_COUNT_RESULT_KEY";
    private WordsCountModalBinding _binding;

    private final WordsCountModalBinding getBinding() {
        WordsCountModalBinding wordsCountModalBinding = this._binding;
        Intrinsics.checkNotNull(wordsCountModalBinding);
        return wordsCountModalBinding;
    }

    @Override // com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme);
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = WordsCountModalBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        configureView();
    }

    private final void configureView() {
        ArrayList parcelableArrayList;
        Bundle arguments = getArguments();
        ArrayList emptyList = (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(WORDS_COUNT_ITEMS_PARAM)) == null) ? CollectionsKt.emptyList() : parcelableArrayList;
        getBinding().wordsCountItemRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getBinding().wordsCountItemRecyclerView.setItemAnimator(null);
        WordsCountItemAdapter wordsCountItemAdapter = new WordsCountItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.components.WordsCountModal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0;
                configureView$lambda$0 = WordsCountModal.configureView$lambda$0(WordsCountModal.this, (WordsCountItem) obj);
                return configureView$lambda$0;
            }
        });
        getBinding().wordsCountItemRecyclerView.setAdapter(wordsCountItemAdapter);
        wordsCountItemAdapter.submitList(emptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0(WordsCountModal wordsCountModal, WordsCountItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wordsCountModal.selectWordsCount(it);
        return Unit.INSTANCE;
    }

    private final void selectWordsCount(WordsCountItem wordsCountItem) {
        FragmentKt.setFragmentResult(this, WORDS_COUNT_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(SELECTED_WORDS_COUNT_ITEM_PARAM, wordsCountItem)));
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: WordsCountModal.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/components/WordsCountModal$Companion;", "", "<init>", "()V", "TAG", "", "WORDS_COUNT_ITEMS_PARAM", "SELECTED_WORDS_COUNT_ITEM_PARAM", "WORDS_COUNT_RESULT_KEY", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/words/components/WordsCountModal;", "wordCountItems", "", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WordsCountModal newInstance(List<WordsCountItem> wordCountItems) {
            Intrinsics.checkNotNullParameter(wordCountItems, "wordCountItems");
            WordsCountModal wordsCountModal = new WordsCountModal();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(WordsCountModal.WORDS_COUNT_ITEMS_PARAM, new ArrayList<>(wordCountItems));
            wordsCountModal.setArguments(bundle);
            return wordsCountModal;
        }
    }
}
