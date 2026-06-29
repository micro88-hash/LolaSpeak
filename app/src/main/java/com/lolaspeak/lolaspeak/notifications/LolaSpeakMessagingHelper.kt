package com.lolaspeak.lolaspeak.notifications;

import android.content.Context;
import com.google.firebase.messaging.RemoteMessage;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LolaSpeakMessagingHelper.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/LolaSpeakMessagingHelper;", "Lcom/lolaspeak/lolaspeak/notifications/BaseMessagingHelper;", "<init>", "()V", "processRemoteMessage", "", "context", "Landroid/content/Context;", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LolaSpeakMessagingHelper extends BaseMessagingHelper {
    @Override // com.lolaspeak.lolaspeak.notifications.BaseMessagingHelper
    public void processRemoteMessage(Context context, RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        sendGenericMessage(context, remoteMessage, MainActivity.class);
    }
}
