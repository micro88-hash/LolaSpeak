package com.lolaspeak.lolaspeak.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.lolaspeak.lolaspeak.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseMessagingHelper.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J$\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0004¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/BaseMessagingHelper;", "", "<init>", "()V", "processRemoteMessage", "", "context", "Landroid/content/Context;", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "sendGenericMessage", "activityToOpen", "Ljava/lang/Class;", "GenericMessageData", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseMessagingHelper {
    public static final String MESSAGE_PARAM = "message";
    public static final String TITLE_PARAM = "title";
    public static final String TYPE_PARAM = "type";

    public abstract void processRemoteMessage(Context context, RemoteMessage remoteMessage);

    protected final void sendGenericMessage(Context context, RemoteMessage remoteMessage, Class<?> activityToOpen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        Intrinsics.checkNotNullParameter(activityToOpen, "activityToOpen");
        GenericMessageData genericMessageData = new GenericMessageData(remoteMessage);
        Intent intent = new Intent(context, activityToOpen);
        intent.setFlags(67108864);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 201326592);
        NotificationHelper notificationHelper = NotificationHelper.INSTANCE;
        Intrinsics.checkNotNull(activity);
        notificationHelper.notify(context, activity, genericMessageData.getTitle(), genericMessageData.getMessage(), BuildConfig.NOTIFICATION_CHANNEL_ID);
    }

    /* compiled from: BaseMessagingHelper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/BaseMessagingHelper$GenericMessageData;", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "<init>", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    protected static class GenericMessageData {
        private final String message;
        private final String title;

        public GenericMessageData(RemoteMessage remoteMessage) {
            Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
            String str = remoteMessage.getData().get("title");
            this.title = str == null ? "" : str;
            String str2 = remoteMessage.getData().get("message");
            this.message = str2 != null ? str2 : "";
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
