package com.lolaspeak.lolaspeak.services.linking;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse;
import io.sentry.SentryEvent;
import io.sentry.protocol.Response;
import kotlin.Metadata;

/* compiled from: LinkingServiceType.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0002\t\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType;", "", "setListener", "", "listener", "Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType$LinkingListener;", "recognize", "filepath", "", "LinkingListener", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LinkingServiceType {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p$$swd";
    public static final String SERVICE_PATH = "http://157.245.24.198:81/linking";
    public static final String SERVICE_USER_NAME = "ipa-recognizer-user";

    /* compiled from: LinkingServiceType.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType$LinkingListener;", "", "onError", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onRecognized", "type", "Lcom/lolaspeak/lolaspeak/services/linking/model/LinkingResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LinkingListener {
        void onError(Exception exception);

        void onRecognized(LinkingResponse response);
    }

    void recognize(String filepath);

    void setListener(LinkingListener listener);

    /* compiled from: LinkingServiceType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType$Companion;", "", "<init>", "()V", "SERVICE_PATH", "", "SERVICE_USER_NAME", "SERVICE_PASSWORD", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p$$swd";
        public static final String SERVICE_PATH = "http://157.245.24.198:81/linking";
        public static final String SERVICE_USER_NAME = "ipa-recognizer-user";

        private Companion() {
        }
    }
}
