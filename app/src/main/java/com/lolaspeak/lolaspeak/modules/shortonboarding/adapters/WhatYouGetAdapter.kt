package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.asksira.loopingviewpager.LoopingPagerAdapter;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageOneBinding;
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageTwoBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WhatYouGetAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0014J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/adapters/WhatYouGetAdapter;", "Lcom/asksira/loopingviewpager/LoopingPagerAdapter;", "", "itemList", "", "<init>", "(Ljava/util/List;)V", "inflateView", "Landroid/view/View;", "viewType", "container", "Landroid/view/ViewGroup;", "listPosition", "bindView", "", "convertView", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WhatYouGetAdapter extends LoopingPagerAdapter<Integer> {
    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected void bindView(View convertView, int listPosition, int viewType) {
        Intrinsics.checkNotNullParameter(convertView, "convertView");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhatYouGetAdapter(List<Integer> itemList) {
        super(itemList, true);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
    }

    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected View inflateView(int viewType, ViewGroup container, int listPosition) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (listPosition % 2 == 0) {
            ShortOnboardingWhatYouGetPageOneBinding inflate = ShortOnboardingWhatYouGetPageOneBinding.inflate(LayoutInflater.from(container.getContext()), container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNull(root);
            return root;
        }
        ShortOnboardingWhatYouGetPageTwoBinding inflate2 = ShortOnboardingWhatYouGetPageTwoBinding.inflate(LayoutInflater.from(container.getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        LinearLayout root2 = inflate2.getRoot();
        Intrinsics.checkNotNull(root2);
        return root2;
    }
}
