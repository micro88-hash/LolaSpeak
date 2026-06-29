package com.lolaspeak.lolaspeak.services.user;

import android.net.Uri;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.login.LoginLogger;
import com.google.firebase.auth.EmailAuthProvider;
import com.sun.jna.Callback;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0002\u0018\u0019J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0007H&J \u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u001e\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\r\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000b¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "", "userHasAuthorized", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorize", "revenueCatLogIn", "", "id", "", "getId", "()Ljava/lang/String;", "sendSignInLink", "email", "packageName", Callback.METHOD_NAME, "Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationCallback;", "Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationResult;", "emailLink", "Landroid/net/Uri;", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEmail", "logout", "delete", "AuthorizationCallback", "AuthorizationResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UserInput {

    /* compiled from: UserInput.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationCallback;", "", "success", "", "failure", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AuthorizationCallback {
        void failure(Exception e);

        void success();
    }

    Object authorize(Uri uri, String str, Continuation<? super AuthorizationResult> continuation);

    Object authorize(Continuation<? super Boolean> continuation);

    Object delete(Continuation<? super Boolean> continuation);

    String getEmail();

    String getId();

    void logout(AuthorizationCallback callback);

    void revenueCatLogIn();

    void sendSignInLink(String email, String packageName, AuthorizationCallback callback);

    Object userHasAuthorized(Continuation<? super Boolean> continuation);

    /* compiled from: UserInput.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationResult;", "", "success", "", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(ZLjava/lang/Exception;)V", "getSuccess", "()Z", "getError", "()Ljava/lang/Exception;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AuthorizationResult {
        private final Exception error;
        private final boolean success;

        public static /* synthetic */ AuthorizationResult copy$default(AuthorizationResult authorizationResult, boolean z, Exception exc, int i, Object obj) {
            if ((i & 1) != 0) {
                z = authorizationResult.success;
            }
            if ((i & 2) != 0) {
                exc = authorizationResult.error;
            }
            return authorizationResult.copy(z, exc);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* renamed from: component2, reason: from getter */
        public final Exception getError() {
            return this.error;
        }

        public final AuthorizationResult copy(boolean success, Exception error) {
            return new AuthorizationResult(success, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AuthorizationResult)) {
                return false;
            }
            AuthorizationResult authorizationResult = (AuthorizationResult) other;
            return this.success == authorizationResult.success && Intrinsics.areEqual(this.error, authorizationResult.error);
        }

        public int hashCode() {
            int hashCode = Boolean.hashCode(this.success) * 31;
            Exception exc = this.error;
            return hashCode + (exc == null ? 0 : exc.hashCode());
        }

        public String toString() {
            return "AuthorizationResult(success=" + this.success + ", error=" + this.error + ")";
        }

        public AuthorizationResult(boolean z, Exception exc) {
            this.success = z;
            this.error = exc;
        }


    }
}
