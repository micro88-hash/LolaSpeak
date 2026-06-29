package com.lolaspeak.lolaspeak.modules.appiconselector.model;

import com.lolaspeak.lolaspeak.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: AppIconSelectorHelper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000f\u001a\u00020\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIconSelectorHelper;", "", "<init>", "()V", "appIcons", "", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIcon;", "getAppIcons", "()Ljava/util/List;", "hasIcon", "", "iconId", "", "getIconData", "getAvailableIcons", "lastAvailableIconNumber", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppIconSelectorHelper {
    public static final AppIconSelectorHelper INSTANCE = new AppIconSelectorHelper();
    private static final List<AppIcon> appIcons = CollectionsKt.listOf((Object[]) new AppIcon[]{new AppIcon(-1, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityDefaultIcon", R.drawable.icon_lola_default), new AppIcon(0, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon0", R.drawable.icon_lola_0), new AppIcon(1, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon1", R.drawable.icon_lola_1), new AppIcon(2, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon2", R.drawable.icon_lola_2), new AppIcon(3, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon3", R.drawable.icon_lola_3), new AppIcon(4, "com.lolaspeak.lolaspeak.modules.main.activity.MainActivityIcon4", R.drawable.icon_lola_4)});

    private AppIconSelectorHelper() {
    }

    public final List<AppIcon> getAppIcons() {
        return appIcons;
    }

    public final boolean hasIcon(int iconId) {
        Iterator<AppIcon> it = appIcons.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getId() == iconId) {
                break;
            }
            i++;
        }
        return i != -1;
    }

    public final AppIcon getIconData(int iconId) {
        Object obj;
        Iterator<T> it = appIcons.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AppIcon) obj).getId() == iconId) {
                break;
            }
        }
        AppIcon appIcon = (AppIcon) obj;
        return appIcon == null ? (AppIcon) CollectionsKt.first((List) appIcons) : appIcon;
    }

    public final List<AppIcon> getAvailableIcons(int lastAvailableIconNumber) {
        if (lastAvailableIconNumber >= 0) {
            List<AppIcon> list = appIcons;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AppIcon) obj).getId() > lastAvailableIconNumber) {
                    break;
                }
                arrayList.add(obj);
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }
}
