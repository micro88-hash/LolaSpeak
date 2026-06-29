package com.lolaspeak.lolaspeak.services.paywall;

import android.app.Activity;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.lolaspeak.lolaspeak.services.paywall.model.ConsumablePurchaseResult;
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo;
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionData;
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult;
import com.revenuecat.purchases.Package;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: PaywallServiceInput.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\fJ.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/PaywallServiceInput;", "", "currentPaywallInfo", "Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "getCurrentPaywallInfo", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/PaywallInfo;", "countryCode", "", "getCountryCode", "()Ljava/lang/String;", "fetchCurrentPaywallInfo", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPersonalOffer", "startWinbackTimer", "getSubscriptionData", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionData;", "notifyWasSubscribed", "", "purchaseSubscription", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionPurchaseResult;", "activity", "Landroid/app/Activity;", "aPackage", "Lcom/revenuecat/purchases/Package;", "notificationRequired", "paywallSessionId", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchaseConsumable", "Lcom/lolaspeak/lolaspeak/services/paywall/model/ConsumablePurchaseResult;", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPriceFormatter", "Ljava/text/NumberFormat;", "currentLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PaywallServiceInput {
    Object cancelPersonalOffer(Continuation<? super Unit> continuation);

    Object fetchCurrentPaywallInfo(Continuation<? super Unit> continuation);

    String getCountryCode();

    PaywallInfo getCurrentPaywallInfo();

    NumberFormat getPriceFormatter(String currentLanguage);

    Object getSubscriptionData(Continuation<? super SubscriptionData> continuation);

    Object notifyWasSubscribed(Continuation<? super Boolean> continuation);

    Object purchaseConsumable(Activity activity, Package r2, Continuation<? super ConsumablePurchaseResult> continuation);

    Object purchaseSubscription(Activity activity, Package r2, boolean z, String str, Continuation<? super SubscriptionPurchaseResult> continuation);

    Object startWinbackTimer(Continuation<? super Unit> continuation);
}
