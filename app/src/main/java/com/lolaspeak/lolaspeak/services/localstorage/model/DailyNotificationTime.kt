package com.lolaspeak.lolaspeak.services.localstorage.model;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.revenuecat.purchases.common.Constants;
import kotlin.Metadata;

/* compiled from: DailyNotificationTime.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "", "hours", "", "minutes", "<init>", "(II)V", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DailyNotificationTime {
    public int hours;
    public int minutes;

    public DailyNotificationTime(int i, int i2) {
        this.hours = i;
        this.minutes = i2;
    }

    public String toString() {
        String sb = new StringBuilder().append(this.hours).toString();
        int i = this.hours;
        if (i < 10) {
            sb = AppEventsConstants.EVENT_PARAM_VALUE_NO + i;
        }
        String sb2 = new StringBuilder().append(this.minutes).toString();
        int i2 = this.minutes;
        if (i2 < 10) {
            sb2 = AppEventsConstants.EVENT_PARAM_VALUE_NO + i2;
        }
        return sb + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + sb2;
    }
}
