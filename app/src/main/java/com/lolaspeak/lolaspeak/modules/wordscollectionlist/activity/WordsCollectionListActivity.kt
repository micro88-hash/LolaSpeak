package com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionListBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.WordsCollectionListConfigurator;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters.WordsCollectionListAdapter;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem;
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionListActivity.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0014J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J@\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020!H\u0016J\u0018\u0010(\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/activity/WordsCollectionListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/activity/WordsCollectionListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/interactor/WordsCollectionListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/router/WordsCollectionListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsCollectionListBinding;", "wordsCollectionListAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/adapters/WordsCollectionListAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayLoaderState", "visible", "", "displayWordsCollectionsList", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordscollectionlist/model/WordsCollectionListItem;", "displayWordsCollectionAdd", "displayWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "displayActivityResult", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionListActivity extends LocalizedActivity implements WordsCollectionListActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA";
    public static final String WORDS_USER_PACK_ID_EXTRA = "WORDS_USER_PACK_ID_EXTRA";
    private ActivityWordsCollectionListBinding binding;
    private WordsCollectionListInteractorInput interactor;
    private WordsCollectionListRouterInput router;
    private WordsCollectionListAdapter wordsCollectionListAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsCollectionListBinding inflate = ActivityWordsCollectionListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsCollectionListConfigurator.INSTANCE.configure(this);
        configureView();
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput2 = this.interactor;
        if (wordsCollectionListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsCollectionListInteractorInput = wordsCollectionListInteractorInput2;
        }
        wordsCollectionListInteractorInput.onCreate();
    }

    public final void configure(WordsCollectionListInteractorInput interactor, WordsCollectionListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding = this.binding;
        WordsCollectionListAdapter wordsCollectionListAdapter = null;
        if (activityWordsCollectionListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityWordsCollectionListBinding.collectionsRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = WordsCollectionListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        GenericListHeaderAdapter genericListHeaderAdapter = new GenericListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1;
                configureView$lambda$1 = WordsCollectionListActivity.configureView$lambda$1(WordsCollectionListActivity.this);
                return configureView$lambda$1;
            }
        });
        String string = getString(R.string.words_collections_selector_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        genericListHeaderAdapter.setTitleText(string);
        genericListHeaderAdapter.setCloseButtonType(GenericListHeaderAdapter.CloseButtonType.CROSS);
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding2 = this.binding;
        if (activityWordsCollectionListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding2 = null;
        }
        activityWordsCollectionListBinding2.collectionsRecyclerView.setItemAnimator(null);
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, 2, 1, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity$configureView$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return position == 0 ? 2 : 1;
            }
        });
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding3 = this.binding;
        if (activityWordsCollectionListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding3 = null;
        }
        activityWordsCollectionListBinding3.collectionsRecyclerView.setLayoutManager(gridLayoutManager);
        this.wordsCollectionListAdapter = new WordsCollectionListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = WordsCollectionListActivity.configureView$lambda$2(WordsCollectionListActivity.this, (WordsCollectionListItem) obj);
                return configureView$lambda$2;
            }
        });
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding4 = this.binding;
        if (activityWordsCollectionListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding4 = null;
        }
        RecyclerView recyclerView = activityWordsCollectionListBinding4.collectionsRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        adapterArr[0] = genericListHeaderAdapter;
        WordsCollectionListAdapter wordsCollectionListAdapter2 = this.wordsCollectionListAdapter;
        if (wordsCollectionListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsCollectionListAdapter");
        } else {
            wordsCollectionListAdapter = wordsCollectionListAdapter2;
        }
        adapterArr[1] = wordsCollectionListAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(WordsCollectionListActivity wordsCollectionListActivity) {
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput = wordsCollectionListActivity.interactor;
        if (wordsCollectionListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsCollectionListInteractorInput = null;
        }
        wordsCollectionListInteractorInput.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(WordsCollectionListActivity wordsCollectionListActivity, WordsCollectionListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding = wordsCollectionListActivity.binding;
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput = null;
        if (activityWordsCollectionListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding = null;
        }
        RecyclerView collectionsRecyclerView = activityWordsCollectionListBinding.collectionsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(collectionsRecyclerView, "collectionsRecyclerView");
        ViewExtKt.performHapticFeedback(collectionsRecyclerView);
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput2 = wordsCollectionListActivity.interactor;
        if (wordsCollectionListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsCollectionListInteractorInput = wordsCollectionListInteractorInput2;
        }
        wordsCollectionListInteractorInput.requestWordsCollectionItem(it);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        WordsCollectionListInteractorInput wordsCollectionListInteractorInput = this.interactor;
        if (wordsCollectionListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsCollectionListInteractorInput = null;
        }
        wordsCollectionListInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void close() {
        WordsCollectionListRouterInput wordsCollectionListRouterInput = this.router;
        if (wordsCollectionListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsCollectionListRouterInput = null;
        }
        wordsCollectionListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityWordsCollectionListBinding activityWordsCollectionListBinding = this.binding;
        if (activityWordsCollectionListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionListBinding = null;
        }
        FrameLayout loader = activityWordsCollectionListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void displayWordsCollectionsList(List<WordsCollectionListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        WordsCollectionListAdapter wordsCollectionListAdapter = this.wordsCollectionListAdapter;
        if (wordsCollectionListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsCollectionListAdapter");
            wordsCollectionListAdapter = null;
        }
        wordsCollectionListAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void displayWordsCollectionAdd() {
        WordsCollectionListRouterInput wordsCollectionListRouterInput = this.router;
        if (wordsCollectionListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsCollectionListRouterInput = null;
        }
        wordsCollectionListRouterInput.openWordsCollectionAdd();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void displayWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsCollectionListRouterInput wordsCollectionListRouterInput = this.router;
        if (wordsCollectionListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsCollectionListRouterInput = null;
        }
        wordsCollectionListRouterInput.openWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivityInput
    public void displayActivityResult(WordsCollectionKind wordsCollectionKind, int packId) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intent intent = new Intent();
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind);
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", packId);
        setResult(-1, intent);
    }
}
