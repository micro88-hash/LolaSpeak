package com.lolaspeak.lolaspeak.services.user;

import android.net.Uri;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.SignInMethodQueryResult;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import com.revenuecat.purchases.Purchases;
import com.sun.jna.Callback;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: User.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\b\u0010\b\u001a\u00020\tH\u0016J \u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0019\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/user/User;", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "<init>", "()V", "userHasAuthorized", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorize", "revenueCatLogIn", "", "id", "", "getId", "()Ljava/lang/String;", "sendSignInLink", "email", "packageName", Callback.METHOD_NAME, "Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationCallback;", "Lcom/lolaspeak/lolaspeak/services/user/UserInput$AuthorizationResult;", "emailLink", "Landroid/net/Uri;", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEmail", "logout", "delete", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class User implements UserInput {
    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public Object userHasAuthorized(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(FirebaseAuth.getInstance().getCurrentUser() != null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|(1:(1:10)(2:20|21))(3:22|23|(1:25))|11|(1:13)|(1:15)|16|17))|27|6|7|(0)(0)|11|(0)|(0)|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object authorize(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.user.User$authorize$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.user.User$authorize$1 r0 = (com.lolaspeak.lolaspeak.services.user.User$authorize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.user.User$authorize$1 r0 = new com.lolaspeak.lolaspeak.services.user.User$authorize$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L4f
            goto L4c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            com.google.firebase.auth.FirebaseAuth r4 = com.google.firebase.auth.FirebaseAuth.getInstance()     // Catch: java.lang.Exception -> L4f
            com.google.android.gms.tasks.Task r4 = r4.signInAnonymously()     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = "signInAnonymously(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)     // Catch: java.lang.Exception -> L4f
            r0.label = r3     // Catch: java.lang.Exception -> L4f
            java.lang.Object r4 = kotlinx.coroutines.tasks.TasksKt.await(r4, r0)     // Catch: java.lang.Exception -> L4f
            if (r4 != r5) goto L4c
            return r5
        L4c:
            com.google.firebase.auth.AuthResult r4 = (com.google.firebase.auth.AuthResult) r4     // Catch: java.lang.Exception -> L4f
            goto L50
        L4f:
            r4 = r2
        L50:
            if (r4 == 0) goto L56
            com.google.firebase.auth.FirebaseUser r2 = r4.getUser()
        L56:
            if (r2 == 0) goto L59
            goto L5a
        L59:
            r3 = 0
        L5a:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.user.User.authorize(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public void revenueCatLogIn() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null || !Purchases.INSTANCE.isConfigured()) {
            return;
        }
        Purchases sharedInstance = Purchases.INSTANCE.getSharedInstance();
        String uid = currentUser.getUid();
        Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
        Purchases.logIn$default(sharedInstance, uid, null, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public String getId() {
        String uid;
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        return (currentUser == null || (uid = currentUser.getUid()) == null) ? "" : uid;
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public void sendSignInLink(String email, String packageName, final UserInput.AuthorizationCallback callback) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ActionCodeSettings build = ActionCodeSettings.newBuilder().setUrl(BuildConfig.AUTH_LINK).setDynamicLinkDomain(BuildConfig.AUTH_DOMAIN).setHandleCodeInApp(true).setAndroidPackageName(packageName, true, "1").build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        Task<Void> sendSignInLinkToEmail = firebaseAuth.sendSignInLinkToEmail(email, build);
        final Function1 function1 = new Function1() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit sendSignInLink$lambda$0;
                sendSignInLink$lambda$0 = User.sendSignInLink$lambda$0(UserInput.AuthorizationCallback.this, (Void) obj);
                return sendSignInLink$lambda$0;
            }
        };
        sendSignInLinkToEmail.addOnSuccessListener(new OnSuccessListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                Function1.this.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                User.sendSignInLink$lambda$2(UserInput.AuthorizationCallback.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendSignInLink$lambda$0(UserInput.AuthorizationCallback authorizationCallback, Void r1) {
        authorizationCallback.success();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendSignInLink$lambda$2(UserInput.AuthorizationCallback authorizationCallback, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        authorizationCallback.failure(e);
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public Object authorize(Uri uri, final String str, Continuation<? super UserInput.AuthorizationResult> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        final FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
        final String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        if (firebaseAuth.isSignInWithEmailLink(uri2) && firebaseAuth.getCurrentUser() != null) {
            Task<SignInMethodQueryResult> fetchSignInMethodsForEmail = firebaseAuth.fetchSignInMethodsForEmail(str);
            final Function1<SignInMethodQueryResult, Unit> function1 = new Function1<SignInMethodQueryResult, Unit>() { // from class: com.lolaspeak.lolaspeak.services.user.User$authorize$3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SignInMethodQueryResult signInMethodQueryResult) {
                    invoke2(signInMethodQueryResult);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SignInMethodQueryResult signInMethodQueryResult) {
                    List<String> signInMethods = signInMethodQueryResult.getSignInMethods();
                    if (signInMethods != null && signInMethods.contains("emailLink")) {
                        Task<AuthResult> signInWithEmailLink = FirebaseAuth.this.signInWithEmailLink(str, uri2);
                        final Continuation<UserInput.AuthorizationResult> continuation2 = safeContinuation2;
                        signInWithEmailLink.addOnCompleteListener(new OnCompleteListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$authorize$3$1.1
                            @Override // com.google.android.gms.tasks.OnCompleteListener
                            public final void onComplete(Task<AuthResult> task) {
                                Intrinsics.checkNotNullParameter(task, "task");
                                Continuation<UserInput.AuthorizationResult> continuation3 = continuation2;
                                Result.Companion companion = Result.INSTANCE;
                                continuation3.resumeWith(Result.m1795constructorimpl(new UserInput.AuthorizationResult(task.isSuccessful(), task.getException())));
                            }
                        });
                        return;
                    }
                    AuthCredential credentialWithLink = EmailAuthProvider.getCredentialWithLink(str, uri2);
                    Intrinsics.checkNotNullExpressionValue(credentialWithLink, "getCredentialWithLink(...)");
                    FirebaseUser currentUser = FirebaseAuth.this.getCurrentUser();
                    Intrinsics.checkNotNull(currentUser);
                    Task<AuthResult> linkWithCredential = currentUser.linkWithCredential(credentialWithLink);
                    final Continuation<UserInput.AuthorizationResult> continuation3 = safeContinuation2;
                    linkWithCredential.addOnCompleteListener(new OnCompleteListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$authorize$3$1.2
                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public final void onComplete(Task<AuthResult> task) {
                            Intrinsics.checkNotNullParameter(task, "task");
                            Continuation<UserInput.AuthorizationResult> continuation4 = continuation3;
                            Result.Companion companion = Result.INSTANCE;
                            continuation4.resumeWith(Result.m1795constructorimpl(new UserInput.AuthorizationResult(task.isSuccessful(), task.getException())));
                        }
                    });
                }
            };
            fetchSignInMethodsForEmail.addOnSuccessListener(new OnSuccessListener(function1) { // from class: com.lolaspeak.lolaspeak.services.user.User$sam$com_google_android_gms_tasks_OnSuccessListener$0
                private final /* synthetic */ Function1 function;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.function = function1;
                }

                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final /* synthetic */ void onSuccess(Object obj) {
                    this.function.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$authorize$3$2
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Continuation<UserInput.AuthorizationResult> continuation2 = safeContinuation2;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m1795constructorimpl(new UserInput.AuthorizationResult(false, e)));
                }
            });
        } else {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m1795constructorimpl(new UserInput.AuthorizationResult(false, null)));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public String getEmail() {
        String email;
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        return (currentUser == null || (email = currentUser.getEmail()) == null) ? "" : email;
    }

    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    public void logout(final UserInput.AuthorizationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FirebaseAuth.getInstance().signOut();
        Task<AuthResult> signInAnonymously = FirebaseAuth.getInstance().signInAnonymously();
        final Function1 function1 = new Function1() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit logout$lambda$0;
                logout$lambda$0 = User.logout$lambda$0(UserInput.AuthorizationCallback.this, (AuthResult) obj);
                return logout$lambda$0;
            }
        };
        signInAnonymously.addOnSuccessListener(new OnSuccessListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                Function1.this.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.lolaspeak.lolaspeak.services.user.User$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                User.logout$lambda$2(UserInput.AuthorizationCallback.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit logout$lambda$0(UserInput.AuthorizationCallback authorizationCallback, AuthResult authResult) {
        authorizationCallback.success();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logout$lambda$2(UserInput.AuthorizationCallback authorizationCallback, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        authorizationCallback.failure(e);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(5:18|19|(2:23|(1:25))|12|13)|11|12|13))|28|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        r3.printStackTrace();
        r2 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.user.UserInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object delete(kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.lolaspeak.lolaspeak.services.user.User$delete$1
            if (r0 == 0) goto L14
            r0 = r4
            com.lolaspeak.lolaspeak.services.user.User$delete$1 r0 = (com.lolaspeak.lolaspeak.services.user.User$delete$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.label
            int r3 = r3 - r2
            r0.label = r3
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.user.User$delete$1 r0 = new com.lolaspeak.lolaspeak.services.user.User$delete$1
            r0.<init>(r3, r4)
        L19:
            java.lang.Object r3 = r0.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L51
            goto L4e
        L2a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            com.google.firebase.auth.FirebaseAuth r3 = com.google.firebase.auth.FirebaseAuth.getInstance()     // Catch: java.lang.Exception -> L51
            com.google.firebase.auth.FirebaseUser r3 = r3.getCurrentUser()     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L56
            com.google.android.gms.tasks.Task r3 = r3.delete()     // Catch: java.lang.Exception -> L51
            if (r3 == 0) goto L56
            r0.label = r2     // Catch: java.lang.Exception -> L51
            java.lang.Object r3 = kotlinx.coroutines.tasks.TasksKt.await(r3, r0)     // Catch: java.lang.Exception -> L51
            if (r3 != r4) goto L4e
            return r4
        L4e:
            java.lang.Void r3 = (java.lang.Void) r3     // Catch: java.lang.Exception -> L51
            goto L56
        L51:
            r3 = move-exception
            r3.printStackTrace()
            r2 = 0
        L56:
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.user.User.delete(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
