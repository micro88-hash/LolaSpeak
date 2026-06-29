package com.lolaspeak.lolaspeak.services.analytics.flashfund;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.sentry.protocol.App;
import io.sentry.protocol.Device;
import io.sentry.protocol.OperatingSystem;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FlashFundAnalytics.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/flashfund/FlashFundAnalytics;", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "deviceId", "", "sessionId", "track", "", "event", "props", "Lorg/json/JSONObject;", "sendEvent", "payload", "currentUserId", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FlashFundAnalytics implements CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final String deviceId;
    private final String sessionId;
    private static final Companion Companion = new Companion(null);
    private static final MediaType JSON_MEDIA_TYPE = MediaType.INSTANCE.get("application/json; charset=utf-8");
    private static final Lazy<SimpleDateFormat> isoFormatter$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.flashfund.FlashFundAnalytics$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SimpleDateFormat isoFormatter_delegate$lambda$0;
            isoFormatter_delegate$lambda$0 = FlashFundAnalytics.isoFormatter_delegate$lambda$0();
            return isoFormatter_delegate$lambda$0;
        }
    });
    private static final Lazy<OkHttpClient> httpClient$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.flashfund.FlashFundAnalytics$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OkHttpClient httpClient_delegate$lambda$0;
            httpClient_delegate$lambda$0 = FlashFundAnalytics.httpClient_delegate$lambda$0();
            return httpClient_delegate$lambda$0;
        }
    });

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public FlashFundAnalytics(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        Companion companion = Companion;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.deviceId = companion.resolveAndroidId(applicationContext);
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.sessionId = uuid;
    }

    public final void track(String event, JSONObject props) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject();
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = event.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            jSONObject.put("event_name", StringsKt.replace$default(lowerCase, ' ', '_', false, 4, (Object) null));
            jSONObject.put("user_id", currentUserId());
            jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, this.sessionId);
            jSONObject.put("device_id", this.deviceId);
            jSONObject.put("client_time", Companion.iso8601(new Date()));
            jSONObject.put("platform", "android");
            jSONObject.put(App.JsonKeys.APP_VERSION, BuildConfig.VERSION_NAME);
            String str = Build.VERSION.RELEASE;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("os_version", str);
            jSONObject.put(OperatingSystem.TYPE, "Android");
            jSONObject.put("app_build_number", "607");
            String str3 = Build.MANUFACTURER;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put(Device.JsonKeys.MANUFACTURER, str3);
            String str4 = Build.MODEL;
            if (str4 != null) {
                str2 = str4;
            }
            jSONObject.put("model", str2);
            if (props != null) {
                jSONObject.put(DiagnosticsEntry.PROPERTIES_KEY, props);
            }
            BuildersKt.launch(this, Dispatchers.getIO(), null, new FlashFundAnalytics$track$1(this, jSONObject, null), 2, null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(JSONObject payload) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("events", new JSONArray().put(payload));
            String jSONObject2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
            Companion.getHttpClient().newCall(new Request.Builder().url("https://flashfundme.com/analytics/events").addHeader("X-API-Key", BuildConfig.FLASHFUND_API_KEY).post(RequestBody.INSTANCE.create(jSONObject2, JSON_MEDIA_TYPE)).build()).execute().close();
        } catch (Exception unused) {
        }
    }

    private final String currentUserId() {
        String str = null;
        try {
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser != null) {
                str = currentUser.getUid();
            }
        } catch (Exception unused) {
        }
        return str == null ? this.deviceId : str;
    }

    /* compiled from: FlashFundAnalytics.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/flashfund/FlashFundAnalytics$Companion;", "", "<init>", "()V", "JSON_MEDIA_TYPE", "Lokhttp3/MediaType;", "resolveAndroidId", "", "context", "Landroid/content/Context;", "isoFormatter", "Ljava/text/SimpleDateFormat;", "getIsoFormatter", "()Ljava/text/SimpleDateFormat;", "isoFormatter$delegate", "Lkotlin/Lazy;", "iso8601", "date", "Ljava/util/Date;", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String resolveAndroidId(Context context) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                return string == null ? "" : string;
            } catch (Exception unused) {
                return "";
            }
        }

        private final SimpleDateFormat getIsoFormatter() {
            return (SimpleDateFormat) FlashFundAnalytics.isoFormatter$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String iso8601(Date date) {
            String format = getIsoFormatter().format(date);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getHttpClient() {
            return (OkHttpClient) FlashFundAnalytics.httpClient$delegate.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat isoFormatter_delegate$lambda$0() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).writeTimeout(30L, TimeUnit.SECONDS).build();
    }
}
