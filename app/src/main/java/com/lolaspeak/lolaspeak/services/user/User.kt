package com.lolaspeak.lolaspeak.services.user

import android.net.Uri
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.OnFailureListener
import com.google.android.gms.tasks.OnSuccessListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.ActionCodeSettings
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.SignInMethodQueryResult
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.services.user.UserInput
import com.revenuecat.purchases.Purchases
import com.sun.jna.Callback
import java.util.List
import kotlin.Result
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.coroutines.SafeContinuation
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.functions.Function1
class User : UserInput {
    private var xi: ,
    override suspend fun authorize(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.services.user.User$authorize$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: User$authorize$1 = (com.lolaspeak.lolaspeak.services.user.User$authorize$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r4: Int = r0.label
        val r4: Int = r4 - r2
        r0.label = r4
        goto L19
        L14:
        val r0: User$authorize$1 = com.lolaspeak.lolaspeak.services.user.User$authorize$1
        r0.<init>(r4, r5)
        L19:
        val r4: Any = r0.result
        val r5: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r1: Int = r0.label
        r2 = 0
        r3 = 1
        if (r1 == 0) goto L33
        if (r1 != r3) goto L2b
        kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L4f
        goto L4c
        L2b:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L33:
        kotlin.ResultKt.throwOnFailure(r4)
        val r4: FirebaseAuth = com.google.firebase.auth.FirebaseAuth.getInstance()     // Catch: java.lang.Exception -> L4f
        val r4: Task = r4.signInAnonymously()     // Catch: java.lang.Exception -> L4f
        val r1: String = "signInAnonymously(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = kotlinx.coroutines.tasks.TasksKt.await(r4, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r5) goto L4c
        return r5
        L4c:
        val r4: AuthResult = (com.google.firebase.auth.AuthResult) r4     // Catch: java.lang.Exception -> L4f
        goto L50
        L4f:
        r4 = r2
        L50:
        if (r4 == 0) goto L56
        val r2: FirebaseUser = r4.getUser()
        L56:
        if (r2 == 0) goto L59
        goto L5a
        L59:
        r3 = 0
        L5a:
        val r4: Boolean = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.user.User.authorize(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun revenueCatLogIn(): Unit {
        val currentUser: FirebaseUser = FirebaseAuth.getInstance().getCurrentUser()
        if (currentUser == null || !Purchases.INSTANCE.isConfigured()) {
        return
        val sharedInstance: Purchases = Purchases.INSTANCE.getSharedInstance()
        val uid: String = currentUser.getUid()
        Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)")
        Purchases.logIn$default(sharedInstance, uid, null, 2, null)
    }
    fun getId(): String {
        String uid
        val currentUser: FirebaseUser = FirebaseAuth.getInstance().getCurrentUser()
        return (currentUser == null || (uid = currentUser.getUid()) == null) ? "" : uid
    }
    fun sendSignInLink(email: String, packageName: String, callback: AuthorizationCallback): Unit {
        val build: ActionCodeSettings = ActionCodeSettings.newBuilder().setUrl(BuildConfig.AUTH_LINK).setDynamicLinkDomain(BuildConfig.AUTH_DOMAIN).setHandleCodeInApp(true).setAndroidPackageName(packageName, true, "1").build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        val firebaseAuth: FirebaseAuth = FirebaseAuth.getInstance()
        Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)")
        val sendSignInLinkToEmail: Task<Void> = firebaseAuth.sendSignInLinkToEmail(email, build)
        val function1: Function1 = Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit sendSignInLink$lambda$0
        sendSignInLink$lambda$0 = User.sendSignInLink$lambda$0(UserInput.AuthorizationCallback.this, (Void) obj)
        return sendSignInLink$lambda$0
        }
        sendSignInLinkToEmail.addOnSuccessListener(OnSuccessListener() {             override // com.google.android.gms.tasks.OnSuccessListener
        void onSuccess(Object obj) {
        Function1.invoke(obj)
        }).addOnFailureListener(OnFailureListener() {             override // com.google.android.gms.tasks.OnFailureListener
        void onFailure(Exception exc) {
        User.sendSignInLink$lambda$2(UserInput.AuthorizationCallback.this, exc)
        })
    }
    fun invoke(signInMethodQueryResult: SignInMethodQueryResult): Unit {
        invoke2(signInMethodQueryResult)
        return Unit
    }
    fun invoke2(signInMethodQueryResult: SignInMethodQueryResult): Unit {
        val signInMethods: List<String> = signInMethodQueryResult.getSignInMethods()
        if (signInMethods != null && signInMethods.contains("emailLink")) {
        val signInWithEmailLink: Task<AuthResult> = FirebaseAuth.signInWithEmailLink(str, uri2)
        val continuation2: Continuation<AuthorizationResult> = safeContinuation2
        signInWithEmailLink.addOnCompleteListener(OnCompleteListener() {                             override // com.google.android.gms.tasks.OnCompleteListener
        void onComplete(Task<AuthResult> task) {
        val continuation3: Continuation<AuthorizationResult> = continuation2
        val companion: Companion = Result.INSTANCE
        continuation3.resumeWith(Result.m1795constructorimpl(UserInput.AuthorizationResult(task.isSuccessful(), task.getException())))
        })
        return
        val credentialWithLink: AuthCredential = EmailAuthProvider.getCredentialWithLink(str, uri2)
        Intrinsics.checkNotNullExpressionValue(credentialWithLink, "getCredentialWithLink(...)")
        val currentUser: FirebaseUser = FirebaseAuth.getCurrentUser()
        Intrinsics.checkNotNull(currentUser)
        val linkWithCredential: Task<AuthResult> = currentUser.linkWithCredential(credentialWithLink)
        val continuation3: Continuation<AuthorizationResult> = safeContinuation2
        linkWithCredential.addOnCompleteListener(OnCompleteListener() {                         override // com.google.android.gms.tasks.OnCompleteListener
        void onComplete(Task<AuthResult> task) {
        val continuation4: Continuation<AuthorizationResult> = continuation3
        val companion: Companion = Result.INSTANCE
        continuation4.resumeWith(Result.m1795constructorimpl(UserInput.AuthorizationResult(task.isSuccessful(), task.getException())))
        })
    }
    fun OnSuccessListener(): new {
        private /* synthetic */ Function1 function
        function = function1
        override // com.google.android.gms.tasks.OnSuccessListener
        /* synthetic */ void onSuccess(Object obj) {
        function.invoke(obj)
    }
    fun OnFailureListener(): new {
        override // com.google.android.gms.tasks.OnFailureListener
        void onFailure(Exception e) {
        val continuation2: Continuation<AuthorizationResult> = safeContinuation2
        val companion: Companion = Result.INSTANCE
        continuation2.resumeWith(Result.m1795constructorimpl(UserInput.AuthorizationResult(false, e)))
    }
    private var companion: Companion
    private var orThrow: Any
    private var orThrow: return
    fun getEmail(): String {
        String email
        val currentUser: FirebaseUser = FirebaseAuth.getInstance().getCurrentUser()
        return (currentUser == null || (email = currentUser.getEmail()) == null) ? "" : email
    }
    fun logout(callback: AuthorizationCallback): Unit {
        FirebaseAuth.getInstance().signOut()
        val signInAnonymously: Task<AuthResult> = FirebaseAuth.getInstance().signInAnonymously()
        val function1: Function1 = Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit logout$lambda$0
        logout$lambda$0 = User.logout$lambda$0(UserInput.AuthorizationCallback.this, (AuthResult) obj)
        return logout$lambda$0
        }
        signInAnonymously.addOnSuccessListener(OnSuccessListener() {             override // com.google.android.gms.tasks.OnSuccessListener
        void onSuccess(Object obj) {
        Function1.invoke(obj)
        }).addOnFailureListener(OnFailureListener() {             override // com.google.android.gms.tasks.OnFailureListener
        void onFailure(Exception exc) {
        User.logout$lambda$2(UserInput.AuthorizationCallback.this, exc)
        })
    }
    override suspend fun delete(): Any {
        /*
        r3 = this
        val r0: Boolean = r4 instanceof com.lolaspeak.lolaspeak.services.user.User$delete$1
        if (r0 == 0) goto L14
        r0 = r4
        val r0: User$delete$1 = (com.lolaspeak.lolaspeak.services.user.User$delete$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r3: Int = r0.label
        val r3: Int = r3 - r2
        r0.label = r3
        goto L19
        L14:
        val r0: User$delete$1 = com.lolaspeak.lolaspeak.services.user.User$delete$1
        r0.<init>(r3, r4)
        L19:
        val r3: Any = r0.result
        val r4: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r1: Int = r0.label
        r2 = 1
        if (r1 == 0) goto L32
        if (r1 != r2) goto L2a
        kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L51
        goto L4e
        L2a:
        val r3: IllegalStateException = java.lang.IllegalStateException
        val r4: String = "call to 'resume' before 'invoke' with coroutine"
        r3.<init>(r4)
        throw r3
        L32:
        kotlin.ResultKt.throwOnFailure(r3)
        val r3: FirebaseAuth = com.google.firebase.auth.FirebaseAuth.getInstance()     // Catch: java.lang.Exception -> L51
        val r3: FirebaseUser = r3.getCurrentUser()     // Catch: java.lang.Exception -> L51
        if (r3 == 0) goto L56
        val r3: Task = r3.delete()     // Catch: java.lang.Exception -> L51
        if (r3 == 0) goto L56
        r0.label = r2     // Catch: java.lang.Exception -> L51
        val r3: Any = kotlinx.coroutines.tasks.TasksKt.await(r3, r0)     // Catch: java.lang.Exception -> L51
        if (r3 != r4) goto L4e
        return r4
        L4e:
        val r3: Void = (java.lang.Void) r3     // Catch: java.lang.Exception -> L51
        goto L56
        L51:
        r3 = move-exception
        r3.printStackTrace()
        r2 = 0
        L56:
        val r3: Boolean = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
        return r3
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.user.User.delete(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
