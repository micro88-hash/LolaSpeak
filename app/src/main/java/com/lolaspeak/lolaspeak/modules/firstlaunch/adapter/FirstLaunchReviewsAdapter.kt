package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.asksira.loopingviewpager.LoopingPagerAdapter;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchReviewItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchReviewsAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0014J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0014¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchReviewsAdapter;", "Lcom/asksira/loopingviewpager/LoopingPagerAdapter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "itemList", "", "<init>", "(Ljava/util/List;)V", "inflateView", "Landroid/view/View;", "viewType", "", "container", "Landroid/view/ViewGroup;", "listPosition", "bindView", "", "convertView", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchReviewsAdapter extends LoopingPagerAdapter<FirstLaunchListItem> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirstLaunchReviewsAdapter(List<FirstLaunchListItem> itemList) {
        super(itemList, true);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
    }

    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected View inflateView(int viewType, ViewGroup container, int listPosition) {
        Intrinsics.checkNotNullParameter(container, "container");
        FirstLaunchReviewItemBinding inflate = FirstLaunchReviewItemBinding.inflate(LayoutInflater.from(container.getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root = inflate.getRoot();
        BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        LinearLayout root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        return root2;
    }

    @Override // com.asksira.loopingviewpager.LoopingPagerAdapter
    protected void bindView(View convertView, int listPosition, int viewType) {
        FirstLaunchListItem firstLaunchListItem;
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        List<FirstLaunchListItem> itemList = getItemList();
        if (itemList == null || (firstLaunchListItem = itemList.get(listPosition)) == null) {
            return;
        }
        FirstLaunchReviewItemBinding bind = FirstLaunchReviewItemBinding.bind(convertView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        bind.avatar.setImageResource(0);
        ImageView avatar = bind.avatar;
        Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
        DownloadImageTask.execute$default(new DownloadImageTask(avatar), firstLaunchListItem.getIconUrl(), null, 2, null);
        bind.name.setText(firstLaunchListItem.getLabel());
        bind.text.setText(firstLaunchListItem.getValue());
    }
}
