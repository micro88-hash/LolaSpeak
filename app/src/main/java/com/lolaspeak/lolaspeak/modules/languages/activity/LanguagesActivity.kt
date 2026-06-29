package com.lolaspeak.lolaspeak.modules.languages.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;
import com.lolaspeak.lolaspeak.databinding.ActivityLanguagesBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languages.LanguagesConfigurator;
import com.lolaspeak.lolaspeak.modules.languages.adapters.LanguagesDescriptionAdapter;
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguagesActivity.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0015H\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\b\u0010\"\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/activity/LanguagesActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/languages/activity/LanguagesActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/languages/interactor/LanguagesInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/languages/router/LanguagesRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityLanguagesBinding;", "viewAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "configure", "displaySkipButtonState", "visible", "", "displayHeadersAndList", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "displayLanguages", "languageList", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "displayMainActivity", "isFirstStart", "displayContinueButtonEnabledState", "enabled", "displayActivityResult", "close", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesActivity extends LocalizedActivity implements LanguagesActivityInput {
    public static final String SCREEN_TYPE_EXTRA = "SCREEN_TYPE_EXTRA";
    public static final String SHOW_SKIP_EXTRA = "SHOW_SKIP_EXTRA";
    private ActivityLanguagesBinding binding;
    private LanguagesInteractorInput interactor;
    private LanguagesRouterInput router;
    private FirstLaunchListItemAdapter viewAdapter;

    /* compiled from: LanguagesActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LanguagesScreenType.values().length];
            try {
                iArr[LanguagesScreenType.FIRST_LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LanguagesScreenType.COMMON_LANGUAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LanguagesScreenType.INTERFACE_LANGUAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LanguagesScreenType.NATIVE_LANGUAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String str;
        super.onCreate(savedInstanceState);
        ActivityLanguagesBinding inflate = ActivityLanguagesBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LanguagesInteractorInput languagesInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        LanguagesConfigurator.INSTANCE.configure(this);
        configureView();
        try {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            if (Intrinsics.areEqual(locale, new Locale("pt", "BR"))) {
                str = "pt-BR";
            } else {
                String language = locale.getLanguage();
                Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                String substring = language.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str = substring.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
            }
        } catch (Exception unused) {
            str = "";
        }
        ArrayList arrayList = new ArrayList();
        if (str.length() > 0) {
            arrayList.add(str);
        }
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        List<InputMethodSubtype> enabledInputMethodSubtypeList = ((InputMethodManager) systemService).getEnabledInputMethodSubtypeList(null, true);
        Intrinsics.checkNotNullExpressionValue(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)");
        Iterator<InputMethodSubtype> it = enabledInputMethodSubtypeList.iterator();
        while (it.hasNext()) {
            String languageTag = it.next().getLanguageTag();
            Intrinsics.checkNotNullExpressionValue(languageTag, "getLanguageTag(...)");
            if (languageTag.length() >= 2) {
                String substring2 = languageTag.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                String lowerCase = substring2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, str)) {
                    arrayList.add(lowerCase);
                }
            }
        }
        LanguagesInteractorInput languagesInteractorInput2 = this.interactor;
        if (languagesInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            languagesInteractorInput = languagesInteractorInput2;
        }
        languagesInteractorInput.initialize(arrayList);
    }

    private final void configureView() {
        ActivityLanguagesBinding activityLanguagesBinding = this.binding;
        ActivityLanguagesBinding activityLanguagesBinding2 = null;
        if (activityLanguagesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding = null;
        }
        activityLanguagesBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguagesActivity.configureView$lambda$0(LanguagesActivity.this, view);
            }
        });
        ActivityLanguagesBinding activityLanguagesBinding3 = this.binding;
        if (activityLanguagesBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding3 = null;
        }
        activityLanguagesBinding3.skipTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguagesActivity.configureView$lambda$1(LanguagesActivity.this, view);
            }
        });
        ActivityLanguagesBinding activityLanguagesBinding4 = this.binding;
        if (activityLanguagesBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding4 = null;
        }
        LanguagesActivity languagesActivity = this;
        activityLanguagesBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, languagesActivity, 0.0f, 0.0f, 6, null));
        ActivityLanguagesBinding activityLanguagesBinding5 = this.binding;
        if (activityLanguagesBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding5 = null;
        }
        activityLanguagesBinding5.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguagesActivity.configureView$lambda$2(LanguagesActivity.this, view);
            }
        });
        ActivityLanguagesBinding activityLanguagesBinding6 = this.binding;
        if (activityLanguagesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguagesBinding2 = activityLanguagesBinding6;
        }
        activityLanguagesBinding2.languageRecyclerView.setLayoutManager(new LinearLayoutManager(languagesActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(LanguagesActivity languagesActivity, View view) {
        LanguagesInteractorInput languagesInteractorInput = languagesActivity.interactor;
        if (languagesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languagesInteractorInput = null;
        }
        languagesInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(LanguagesActivity languagesActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LanguagesInteractorInput languagesInteractorInput = languagesActivity.interactor;
        if (languagesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languagesInteractorInput = null;
        }
        languagesInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(LanguagesActivity languagesActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LanguagesInteractorInput languagesInteractorInput = languagesActivity.interactor;
        if (languagesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languagesInteractorInput = null;
        }
        languagesInteractorInput.requestApply();
    }

    public final void configure(LanguagesInteractorInput interactor, LanguagesRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displaySkipButtonState(boolean visible) {
        ActivityLanguagesBinding activityLanguagesBinding = this.binding;
        if (activityLanguagesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding = null;
        }
        TextView skipTextView = activityLanguagesBinding.skipTextView;
        Intrinsics.checkNotNullExpressionValue(skipTextView, "skipTextView");
        skipTextView.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displayHeadersAndList(LanguagesScreenType screenType) {
        final ScalingHeaderAdapter scalingHeaderAdapter;
        int i;
        ConcatAdapter concatAdapter;
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        ActivityLanguagesBinding activityLanguagesBinding = null;
        if (screenType == LanguagesScreenType.FIRST_LAUNCH) {
            ActivityLanguagesBinding activityLanguagesBinding2 = this.binding;
            if (activityLanguagesBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLanguagesBinding2 = null;
            }
            activityLanguagesBinding2.closeButton.setVisibility(8);
            ActivityLanguagesBinding activityLanguagesBinding3 = this.binding;
            if (activityLanguagesBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLanguagesBinding3 = null;
            }
            AlphaGradientConstraintLayout languagesAlphaGradientContainer = activityLanguagesBinding3.languagesAlphaGradientContainer;
            Intrinsics.checkNotNullExpressionValue(languagesAlphaGradientContainer, "languagesAlphaGradientContainer");
            AlphaGradientConstraintLayout alphaGradientConstraintLayout = languagesAlphaGradientContainer;
            ViewGroup.LayoutParams layoutParams = alphaGradientConstraintLayout.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = 0;
                alphaGradientConstraintLayout.setLayoutParams(marginLayoutParams);
                getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$displayHeadersAndList$2
                    @Override // androidx.activity.OnBackPressedCallback
                    public void handleOnBackPressed() {
                    }
                });
                scalingHeaderAdapter = new ScalingHeaderAdapter(ScalingHeaderView.TextStyle.BIG);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        } else {
            ActivityLanguagesBinding activityLanguagesBinding4 = this.binding;
            if (activityLanguagesBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLanguagesBinding4 = null;
            }
            activityLanguagesBinding4.closeButton.setVisibility(0);
            ActivityLanguagesBinding activityLanguagesBinding5 = this.binding;
            if (activityLanguagesBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityLanguagesBinding5 = null;
            }
            AlphaGradientConstraintLayout languagesAlphaGradientContainer2 = activityLanguagesBinding5.languagesAlphaGradientContainer;
            Intrinsics.checkNotNullExpressionValue(languagesAlphaGradientContainer2, "languagesAlphaGradientContainer");
            AlphaGradientConstraintLayout alphaGradientConstraintLayout2 = languagesAlphaGradientContainer2;
            ViewGroup.LayoutParams layoutParams2 = alphaGradientConstraintLayout2.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.topMargin = UIHelper.dip2px(this, 60.0f);
                alphaGradientConstraintLayout2.setLayoutParams(marginLayoutParams2);
                scalingHeaderAdapter = new ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[screenType.ordinal()];
        if (i2 == 1) {
            i = R.string.screen_language_select_title;
        } else if (i2 == 2) {
            i = R.string.screen_language_select_title;
        } else if (i2 == 3) {
            i = R.string.screen_language_select_interface_language_title;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.screen_language_select_native_language_title;
        }
        String string = getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        scalingHeaderAdapter.setTitleText(string);
        LanguagesDescriptionAdapter languagesDescriptionAdapter = new LanguagesDescriptionAdapter();
        String string2 = getString(R.string.screen_language_native_language_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        languagesDescriptionAdapter.setDescription(string2);
        this.viewAdapter = new FirstLaunchListItemAdapter(true, false, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayHeadersAndList$lambda$2;
                displayHeadersAndList$lambda$2 = LanguagesActivity.displayHeadersAndList$lambda$2(LanguagesActivity.this, (FirstLaunchListItem) obj);
                return displayHeadersAndList$lambda$2;
            }
        });
        ActivityLanguagesBinding activityLanguagesBinding6 = this.binding;
        if (activityLanguagesBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding6 = null;
        }
        RecyclerView recyclerView = activityLanguagesBinding6.languageRecyclerView;
        if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
            RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[3];
            adapterArr[0] = scalingHeaderAdapter;
            adapterArr[1] = languagesDescriptionAdapter;
            FirstLaunchListItemAdapter firstLaunchListItemAdapter = this.viewAdapter;
            if (firstLaunchListItemAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewAdapter");
                firstLaunchListItemAdapter = null;
            }
            adapterArr[2] = firstLaunchListItemAdapter;
            concatAdapter = new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr);
        } else {
            RecyclerView.Adapter[] adapterArr2 = new RecyclerView.Adapter[2];
            adapterArr2[0] = scalingHeaderAdapter;
            FirstLaunchListItemAdapter firstLaunchListItemAdapter2 = this.viewAdapter;
            if (firstLaunchListItemAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewAdapter");
                firstLaunchListItemAdapter2 = null;
            }
            adapterArr2[1] = firstLaunchListItemAdapter2;
            concatAdapter = new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr2);
        }
        recyclerView.setAdapter(concatAdapter);
        ActivityLanguagesBinding activityLanguagesBinding7 = this.binding;
        if (activityLanguagesBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguagesBinding = activityLanguagesBinding7;
        }
        activityLanguagesBinding.languageRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity$displayHeadersAndList$5
            private int currentOffset;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                int i3 = this.currentOffset + dy;
                this.currentOffset = i3;
                ScalingHeaderAdapter.this.onScrolled(i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayHeadersAndList$lambda$2(LanguagesActivity languagesActivity, FirstLaunchListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LanguagesInteractorInput languagesInteractorInput = languagesActivity.interactor;
        if (languagesInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languagesInteractorInput = null;
        }
        languagesInteractorInput.chooseLanguage(item);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displayLanguages(List<FirstLaunchListItem> languageList) {
        Intrinsics.checkNotNullParameter(languageList, "languageList");
        ActivityLanguagesBinding activityLanguagesBinding = this.binding;
        FirstLaunchListItemAdapter firstLaunchListItemAdapter = null;
        if (activityLanguagesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding = null;
        }
        activityLanguagesBinding.loader.setVisibility(8);
        FirstLaunchListItemAdapter firstLaunchListItemAdapter2 = this.viewAdapter;
        if (firstLaunchListItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewAdapter");
        } else {
            firstLaunchListItemAdapter = firstLaunchListItemAdapter2;
        }
        firstLaunchListItemAdapter.submitList(languageList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displayMainActivity(boolean isFirstStart) {
        LanguagesRouterInput languagesRouterInput = this.router;
        if (languagesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            languagesRouterInput = null;
        }
        languagesRouterInput.openMainActivity(isFirstStart);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displayContinueButtonEnabledState(boolean enabled) {
        ActivityLanguagesBinding activityLanguagesBinding = this.binding;
        if (activityLanguagesBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguagesBinding = null;
        }
        activityLanguagesBinding.continueButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void displayActivityResult() {
        setResult(-1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput
    public void close() {
        LanguagesRouterInput languagesRouterInput = this.router;
        if (languagesRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            languagesRouterInput = null;
        }
        languagesRouterInput.close();
    }
}
