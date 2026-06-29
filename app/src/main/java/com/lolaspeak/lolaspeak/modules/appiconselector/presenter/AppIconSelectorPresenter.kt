package com.lolaspeak.lolaspeak.modules.appiconselector.presenter;

import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIconSelectorPresenter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/presenter/AppIconSelectorPresenter;", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/presenter/AppIconSelectorPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentIconChange", "selectedIconId", "", "presentIcons", "models", "", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIconItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppIconSelectorPresenter implements AppIconSelectorPresenterInput {
    private final WeakReference<AppIconSelectorFragmentInput> fragment;

    public AppIconSelectorPresenter(WeakReference<AppIconSelectorFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
    public void close() {
        AppIconSelectorFragmentInput appIconSelectorFragmentInput = this.fragment.get();
        if (appIconSelectorFragmentInput != null) {
            appIconSelectorFragmentInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
    public void presentIconChange(int selectedIconId) {
        AppIconSelectorFragmentInput appIconSelectorFragmentInput = this.fragment.get();
        if (appIconSelectorFragmentInput != null) {
            appIconSelectorFragmentInput.displayIconChange(selectedIconId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.presenter.AppIconSelectorPresenterInput
    public void presentIcons(List<AppIconItem> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        AppIconSelectorFragmentInput appIconSelectorFragmentInput = this.fragment.get();
        if (appIconSelectorFragmentInput != null) {
            appIconSelectorFragmentInput.displayIcons(models);
        }
    }
}
