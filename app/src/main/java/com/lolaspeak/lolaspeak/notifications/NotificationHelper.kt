package com.lolaspeak.lolaspeak.notifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.ForwardToSettingsCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import com.permissionx.guolindev.request.ForwardScope;
import com.permissionx.guolindev.request.PermissionBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: NotificationHelper.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J*\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0015J\u001e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/NotificationHelper;", "", "<init>", "()V", "notify", "", "context", "Landroid/content/Context;", "pending_intent", "Landroid/app/PendingIntent;", "title", "", "text", "channelId", "buildNotification", "Landroid/app/Notification;", "requestPermission", "Landroidx/fragment/app/FragmentActivity;", "showExplanations", "", "result", "Lkotlin/Function1;", "createNotificationChannel", "channelName", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NotificationHelper {
    public static final NotificationHelper INSTANCE = new NotificationHelper();

    private NotificationHelper() {
    }

    public final void notify(Context context, PendingIntent pendingIntent, String title, String text, String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        NotificationManagerCompat from = NotificationManagerCompat.from(context);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        if (from.areNotificationsEnabled()) {
            from.notify(Random.INSTANCE.nextInt(1, Integer.MAX_VALUE), buildNotification(context, pendingIntent, title, text, channelId));
        }
    }

    private final Notification buildNotification(Context context, PendingIntent pendingIntent, String title, String text, String channelId) {
        LocalStorageInput createInstance = LocalStorage.createInstance(context);
        Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)");
        Notification build = new NotificationCompat.Builder(context, channelId).setContentIntent(pendingIntent).setContentTitle(title).setColor(context.getColor(R.color.notification_bg_color)).setLargeIcon(BitmapFactory.decodeResource(context.getResources(), AppIconSelectorHelper.INSTANCE.getIconData(createInstance.getCurrentIconId()).getIconResource())).setSmallIcon(R.drawable.ic_stat_name).setContentText(text).setAutoCancel(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final void requestPermission(final FragmentActivity context, boolean showExplanations, final Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Build.VERSION.SDK_INT >= 33) {
            PermissionBuilder permissions = PermissionX.init(context).permissions(PermissionX.permission.POST_NOTIFICATIONS);
            if (showExplanations) {
                permissions.onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.notifications.NotificationHelper$$ExternalSyntheticLambda0
                    @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                    public final void onExplainReason(ExplainScope explainScope, List list) {
                        NotificationHelper.requestPermission$lambda$0$0(FragmentActivity.this, explainScope, list);
                    }
                });
                permissions.onForwardToSettings(new ForwardToSettingsCallback() { // from class: com.lolaspeak.lolaspeak.notifications.NotificationHelper$$ExternalSyntheticLambda1
                    @Override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
                    public final void onForwardToSettings(ForwardScope forwardScope, List list) {
                        NotificationHelper.requestPermission$lambda$0$1(FragmentActivity.this, forwardScope, list);
                    }
                });
            }
            permissions.request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.notifications.NotificationHelper$$ExternalSyntheticLambda2
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    NotificationHelper.requestPermission$lambda$1(Function1.this, z, list, list2);
                }
            });
            return;
        }
        result.invoke(Boolean.valueOf(NotificationManagerCompat.from(context).areNotificationsEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$0$0(FragmentActivity fragmentActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = fragmentActivity.getString(R.string.notifications_request_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, fragmentActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$0$1(FragmentActivity fragmentActivity, ForwardScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = fragmentActivity.getString(R.string.notifications_request_permissions_in_settings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.common_settings);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showForwardToSettingsDialog(deniedList, string, string2, fragmentActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermission$lambda$1(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }

    public final void createNotificationChannel(Context context, String channelId, String channelName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        NotificationManagerCompat.from(context).createNotificationChannel(new NotificationChannel(channelId, channelName, 3));
    }
}
