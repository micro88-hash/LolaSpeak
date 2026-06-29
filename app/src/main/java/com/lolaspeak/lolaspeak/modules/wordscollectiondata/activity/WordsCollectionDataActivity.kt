package com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentResultListener;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EmojiPickerModal;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionDataBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.WordsCollectionDataConfigurator;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouterInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WordsCollectionDataActivity.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J \u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001aH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/activity/WordsCollectionDataActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/activity/WordsCollectionDataActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/interactor/WordsCollectionDataInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/router/WordsCollectionDataRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsCollectionDataBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "processUserPackData", "close", "displaySaveButtonLoadingState", "loading", "", "displaySaveButtonEnabledState", "enabled", "displayCollectionEmoji", "emoji", "", "displayCollectionTitle", "title", "displayEmojiPicker", "displayEditMode", "editMode", "displayActivityResult", "packId", "", "packTitle", "packEmoji", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataActivity extends LocalizedActivity implements WordsCollectionDataActivityInput {
    public static final String PACK_EMOJI_EXTRA = "PACK_EMOJI_EXTRA";
    public static final String PACK_ID_EXTRA = "PACK_ID_EXTRA";
    public static final String PACK_TITLE_EXTRA = "PACK_TITLE_EXTRA";
    private ActivityWordsCollectionDataBinding binding;
    private WordsCollectionDataInteractorInput interactor;
    private WordsCollectionDataRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsCollectionDataBinding inflate = ActivityWordsCollectionDataBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsCollectionDataConfigurator.INSTANCE.configure(this);
        configureView();
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput2 = this.interactor;
        if (wordsCollectionDataInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsCollectionDataInteractorInput = wordsCollectionDataInteractorInput2;
        }
        wordsCollectionDataInteractorInput.initialize();
    }

    public final void configure(WordsCollectionDataInteractorInput interactor, WordsCollectionDataRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = WordsCollectionDataActivity.configureView$lambda$0$0(ActivityWordsCollectionDataBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityWordsCollectionDataBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsCollectionDataActivity.configureView$lambda$0$1(WordsCollectionDataActivity.this, view);
            }
        });
        WordsCollectionDataActivity wordsCollectionDataActivity = this;
        activityWordsCollectionDataBinding.collectionTitleInput.setBackground(BackgroundFactory.INSTANCE.textInput(wordsCollectionDataActivity, 16.0f, 1.0f));
        activityWordsCollectionDataBinding.collectionTitleInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean configureView$lambda$0$2;
                configureView$lambda$0$2 = WordsCollectionDataActivity.configureView$lambda$0$2(WordsCollectionDataActivity.this, textView, i, keyEvent);
                return configureView$lambda$0$2;
            }
        });
        EditText collectionTitleInput = activityWordsCollectionDataBinding.collectionTitleInput;
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput");
        collectionTitleInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$configureView$lambda$0$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput;
                wordsCollectionDataInteractorInput = WordsCollectionDataActivity.this.interactor;
                if (wordsCollectionDataInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsCollectionDataInteractorInput = null;
                }
                if (text == null) {
                }
                wordsCollectionDataInteractorInput.collectionTitleChanged(text.toString());
            }
        });
        activityWordsCollectionDataBinding.saveButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsCollectionDataActivity, 0.0f, 0.0f, 6, null));
        activityWordsCollectionDataBinding.saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsCollectionDataActivity.this.processUserPackData();
            }
        });
        activityWordsCollectionDataBinding.collectionEmojiView.setBackground(BackgroundFactory.INSTANCE.secondaryButton(wordsCollectionDataActivity, 16.0f, 1.0f));
        activityWordsCollectionDataBinding.collectionEmojiView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsCollectionDataActivity.configureView$lambda$0$5(WordsCollectionDataActivity.this, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(EmojiPickerModal.EMOJI_PICKER_MODAL_RESULT_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity$$ExternalSyntheticLambda5
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsCollectionDataActivity.configureView$lambda$0$6(ActivityWordsCollectionDataBinding.this, this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (isVisible) {
            ConstraintLayout root = activityWordsCollectionDataBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), i);
            return insets;
        }
        ConstraintLayout root2 = activityWordsCollectionDataBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root2;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), insets2.top, constraintLayout2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(WordsCollectionDataActivity wordsCollectionDataActivity, View view) {
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput = wordsCollectionDataActivity.interactor;
        if (wordsCollectionDataInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsCollectionDataInteractorInput = null;
        }
        wordsCollectionDataInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$2(WordsCollectionDataActivity wordsCollectionDataActivity, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return true;
        }
        wordsCollectionDataActivity.processUserPackData();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(WordsCollectionDataActivity wordsCollectionDataActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput = wordsCollectionDataActivity.interactor;
        if (wordsCollectionDataInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsCollectionDataInteractorInput = null;
        }
        wordsCollectionDataInteractorInput.requestEmojiPicker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding, WordsCollectionDataActivity wordsCollectionDataActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TextView collectionEmojiView = activityWordsCollectionDataBinding.collectionEmojiView;
        Intrinsics.checkNotNullExpressionValue(collectionEmojiView, "collectionEmojiView");
        ViewExtKt.performHapticFeedback(collectionEmojiView);
        String string = bundle.getString(EmojiPickerModal.EMOJI_PICKER_MODAL_RESULT_PARAM, "");
        WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput = wordsCollectionDataActivity.interactor;
        if (wordsCollectionDataInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsCollectionDataInteractorInput = null;
        }
        Intrinsics.checkNotNull(string);
        wordsCollectionDataInteractorInput.emojiSelected(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processUserPackData() {
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding2 = null;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        EditText collectionTitleInput = activityWordsCollectionDataBinding.collectionTitleInput;
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput");
        ViewExtKt.performHapticFeedback(collectionTitleInput);
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding3 = this.binding;
        if (activityWordsCollectionDataBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding3 = null;
        }
        EditText collectionTitleInput2 = activityWordsCollectionDataBinding3.collectionTitleInput;
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput2, "collectionTitleInput");
        ViewExtKt.hideKeyboard(collectionTitleInput2);
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding4 = this.binding;
        if (activityWordsCollectionDataBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding4 = null;
        }
        CharSequence text = activityWordsCollectionDataBinding4.collectionTitleInput.getText();
        if (text == null) {
            text = "";
        }
        String obj = StringsKt.trim(text).toString();
        if (obj.length() > 0) {
            WordsCollectionDataInteractorInput wordsCollectionDataInteractorInput = this.interactor;
            if (wordsCollectionDataInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                wordsCollectionDataInteractorInput = null;
            }
            ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding5 = this.binding;
            if (activityWordsCollectionDataBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsCollectionDataBinding2 = activityWordsCollectionDataBinding5;
            }
            wordsCollectionDataInteractorInput.requestWordsUserPackCreateOrUpdate(obj, activityWordsCollectionDataBinding2.collectionEmojiView.getText().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void close() {
        WordsCollectionDataRouterInput wordsCollectionDataRouterInput = this.router;
        if (wordsCollectionDataRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsCollectionDataRouterInput = null;
        }
        wordsCollectionDataRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displaySaveButtonLoadingState(boolean loading) {
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        if (loading) {
            activityWordsCollectionDataBinding.collectionTitleInput.setEnabled(false);
            activityWordsCollectionDataBinding.saveButtonProgress.setVisibility(0);
            activityWordsCollectionDataBinding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.transparent));
        } else {
            activityWordsCollectionDataBinding.collectionTitleInput.setEnabled(true);
            activityWordsCollectionDataBinding.saveButtonProgress.setVisibility(8);
            activityWordsCollectionDataBinding.saveButton.setTextColor(ContextCompat.getColor(this, R.color.m_black));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displaySaveButtonEnabledState(boolean enabled) {
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        activityWordsCollectionDataBinding.saveButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displayCollectionEmoji(String emoji) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        activityWordsCollectionDataBinding.collectionEmojiView.setText(emoji);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displayCollectionTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        activityWordsCollectionDataBinding.collectionTitleInput.setText(title);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displayEmojiPicker() {
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = this.binding;
        WordsCollectionDataRouterInput wordsCollectionDataRouterInput = null;
        if (activityWordsCollectionDataBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding = null;
        }
        EditText collectionTitleInput = activityWordsCollectionDataBinding.collectionTitleInput;
        Intrinsics.checkNotNullExpressionValue(collectionTitleInput, "collectionTitleInput");
        ViewExtKt.hideKeyboard(collectionTitleInput);
        WordsCollectionDataRouterInput wordsCollectionDataRouterInput2 = this.router;
        if (wordsCollectionDataRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            wordsCollectionDataRouterInput = wordsCollectionDataRouterInput2;
        }
        wordsCollectionDataRouterInput.openEmojiPicker();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displayEditMode(boolean editMode) {
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding = null;
        if (editMode) {
            ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding2 = this.binding;
            if (activityWordsCollectionDataBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsCollectionDataBinding2 = null;
            }
            activityWordsCollectionDataBinding2.saveButton.setText(R.string.common_save);
            ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding3 = this.binding;
            if (activityWordsCollectionDataBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsCollectionDataBinding = activityWordsCollectionDataBinding3;
            }
            activityWordsCollectionDataBinding.titleTextView.setText(R.string.words_collections_adding_collection_edit_header);
            return;
        }
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding4 = this.binding;
        if (activityWordsCollectionDataBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsCollectionDataBinding4 = null;
        }
        activityWordsCollectionDataBinding4.saveButton.setText(R.string.common_create);
        ActivityWordsCollectionDataBinding activityWordsCollectionDataBinding5 = this.binding;
        if (activityWordsCollectionDataBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsCollectionDataBinding = activityWordsCollectionDataBinding5;
        }
        activityWordsCollectionDataBinding.titleTextView.setText(R.string.words_collections_adding_collection_new_header);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivityInput
    public void displayActivityResult(int packId, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intent intent = new Intent();
        intent.putExtra("PACK_ID_EXTRA", packId);
        intent.putExtra("PACK_TITLE_EXTRA", packTitle);
        intent.putExtra("PACK_EMOJI_EXTRA", packEmoji);
        setResult(-1, intent);
    }
}
