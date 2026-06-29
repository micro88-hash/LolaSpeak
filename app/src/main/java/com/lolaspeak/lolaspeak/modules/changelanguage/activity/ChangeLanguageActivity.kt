package com.lolaspeak.lolaspeak.modules.changelanguage.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityChangeLanguageBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.changelanguage.ChangeLanguageConfigurator;
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput;
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouterInput;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.r0adkll.slidr.Slidr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChangeLanguageActivity.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0014J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/activity/ChangeLanguageActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/activity/ChangeLanguageActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/interactor/ChangeLanguageInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/changelanguage/router/ChangeLanguageRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityChangeLanguageBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "displayInterfaceLanguage", "languageCode", "", "languageName", "displayNativeLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangeLanguageActivity extends LocalizedActivity implements ChangeLanguageActivityInput {
    private ActivityChangeLanguageBinding binding;
    private ChangeLanguageInteractorInput interactor;
    private ChangeLanguageRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityChangeLanguageBinding inflate = ActivityChangeLanguageBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!ResourcesExtKt.isRtl(resources)) {
            Slidr.attach(this);
        }
        ChangeLanguageConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(ChangeLanguageInteractorInput interactor, ChangeLanguageRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityChangeLanguageBinding activityChangeLanguageBinding = this.binding;
        ActivityChangeLanguageBinding activityChangeLanguageBinding2 = null;
        if (activityChangeLanguageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding = null;
        }
        activityChangeLanguageBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeLanguageActivity.configureView$lambda$0(ChangeLanguageActivity.this, view);
            }
        });
        ActivityChangeLanguageBinding activityChangeLanguageBinding3 = this.binding;
        if (activityChangeLanguageBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding3 = null;
        }
        activityChangeLanguageBinding3.changeInterfaceButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeLanguageActivity.configureView$lambda$1(ChangeLanguageActivity.this, view);
            }
        });
        ActivityChangeLanguageBinding activityChangeLanguageBinding4 = this.binding;
        if (activityChangeLanguageBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding4 = null;
        }
        activityChangeLanguageBinding4.changeNativeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeLanguageActivity.configureView$lambda$2(ChangeLanguageActivity.this, view);
            }
        });
        ActivityChangeLanguageBinding activityChangeLanguageBinding5 = this.binding;
        if (activityChangeLanguageBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChangeLanguageBinding2 = activityChangeLanguageBinding5;
        }
        activityChangeLanguageBinding2.nativeLanguageDelete.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChangeLanguageActivity.configureView$lambda$3(ChangeLanguageActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(ChangeLanguageActivity changeLanguageActivity, View view) {
        ChangeLanguageInteractorInput changeLanguageInteractorInput = changeLanguageActivity.interactor;
        if (changeLanguageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            changeLanguageInteractorInput = null;
        }
        changeLanguageInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(ChangeLanguageActivity changeLanguageActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChangeLanguageInteractorInput changeLanguageInteractorInput = changeLanguageActivity.interactor;
        if (changeLanguageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            changeLanguageInteractorInput = null;
        }
        changeLanguageInteractorInput.requestLanguagesScreen(LanguagesScreenType.INTERFACE_LANGUAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(ChangeLanguageActivity changeLanguageActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChangeLanguageInteractorInput changeLanguageInteractorInput = changeLanguageActivity.interactor;
        if (changeLanguageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            changeLanguageInteractorInput = null;
        }
        changeLanguageInteractorInput.requestLanguagesScreen(LanguagesScreenType.NATIVE_LANGUAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(ChangeLanguageActivity changeLanguageActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChangeLanguageInteractorInput changeLanguageInteractorInput = changeLanguageActivity.interactor;
        if (changeLanguageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            changeLanguageInteractorInput = null;
        }
        changeLanguageInteractorInput.deleteNativeLanguage();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ChangeLanguageInteractorInput changeLanguageInteractorInput = this.interactor;
        if (changeLanguageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            changeLanguageInteractorInput = null;
        }
        changeLanguageInteractorInput.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
    public void close() {
        ChangeLanguageRouterInput changeLanguageRouterInput = this.router;
        if (changeLanguageRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            changeLanguageRouterInput = null;
        }
        changeLanguageRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
    public void displayLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        ChangeLanguageRouterInput changeLanguageRouterInput = this.router;
        if (changeLanguageRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            changeLanguageRouterInput = null;
        }
        changeLanguageRouterInput.openLanguagesScreen(screenType);
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
    public void displayInterfaceLanguage(String languageCode, String languageName) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(languageName, "languageName");
        ActivityChangeLanguageBinding activityChangeLanguageBinding = this.binding;
        ActivityChangeLanguageBinding activityChangeLanguageBinding2 = null;
        if (activityChangeLanguageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding = null;
        }
        activityChangeLanguageBinding.interfaceLanguageIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(languageCode));
        ActivityChangeLanguageBinding activityChangeLanguageBinding3 = this.binding;
        if (activityChangeLanguageBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChangeLanguageBinding2 = activityChangeLanguageBinding3;
        }
        activityChangeLanguageBinding2.interfaceLanguageName.setText(languageName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivityInput
    public void displayNativeLanguage(String languageCode, String languageName) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(languageName, "languageName");
        ActivityChangeLanguageBinding activityChangeLanguageBinding = null;
        if (languageCode.length() > 0) {
            String str = languageName;
            if (str.length() > 0) {
                ActivityChangeLanguageBinding activityChangeLanguageBinding2 = this.binding;
                if (activityChangeLanguageBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityChangeLanguageBinding2 = null;
                }
                activityChangeLanguageBinding2.nativeLanguageIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(languageCode));
                ActivityChangeLanguageBinding activityChangeLanguageBinding3 = this.binding;
                if (activityChangeLanguageBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityChangeLanguageBinding3 = null;
                }
                activityChangeLanguageBinding3.nativeLanguageName.setText(str);
                ActivityChangeLanguageBinding activityChangeLanguageBinding4 = this.binding;
                if (activityChangeLanguageBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityChangeLanguageBinding = activityChangeLanguageBinding4;
                }
                ImageButton nativeLanguageDelete = activityChangeLanguageBinding.nativeLanguageDelete;
                Intrinsics.checkNotNullExpressionValue(nativeLanguageDelete, "nativeLanguageDelete");
                nativeLanguageDelete.setVisibility(0);
                return;
            }
        }
        ActivityChangeLanguageBinding activityChangeLanguageBinding5 = this.binding;
        if (activityChangeLanguageBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding5 = null;
        }
        activityChangeLanguageBinding5.nativeLanguageIcon.setImageResource(R.drawable.flag_other);
        ActivityChangeLanguageBinding activityChangeLanguageBinding6 = this.binding;
        if (activityChangeLanguageBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChangeLanguageBinding6 = null;
        }
        activityChangeLanguageBinding6.nativeLanguageName.setText(R.string.screen_language_other_or_not_selected);
        ActivityChangeLanguageBinding activityChangeLanguageBinding7 = this.binding;
        if (activityChangeLanguageBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChangeLanguageBinding = activityChangeLanguageBinding7;
        }
        ImageButton nativeLanguageDelete2 = activityChangeLanguageBinding.nativeLanguageDelete;
        Intrinsics.checkNotNullExpressionValue(nativeLanguageDelete2, "nativeLanguageDelete");
        nativeLanguageDelete2.setVisibility(8);
    }
}
