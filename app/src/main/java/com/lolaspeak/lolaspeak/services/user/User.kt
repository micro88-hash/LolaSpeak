package com.lolaspeak.lolaspeak.services.user

import android.net.Uri
import android.util.Log
import com.google.firebase.auth.ActionCodeSettings
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.lolaspeak.lolaspeak.BuildConfig
import com.revenuecat.purchases.Purchases
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await

class User : UserInput {

    override val id: String
        get() = FirebaseAuth.getInstance().currentUser?.uid.orEmpty()

    override val email: String
        get() = FirebaseAuth.getInstance().currentUser?.email.orEmpty()

    // offline mode never talks to Firebase: the device is the account
    override suspend fun userHasAuthorized(): Boolean =
        com.lolaspeak.lolaspeak.networking.OfflineMode.enabled || FirebaseAuth.getInstance().currentUser != null

    override suspend fun authorize(): Boolean {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) return true
        return try {
            val result = FirebaseAuth.getInstance().signInAnonymously().await()
            Log.e("APP", "Auth Result user = ${result.user}")
            Log.e("APP", "Auth Current user = ${FirebaseAuth.getInstance().currentUser}")
            result.user != null
        } catch (e: Exception) {
            Log.e("APP", "Auth Anonymous sign-in failed", e)
            false
        }
    }

    override suspend fun authorize(emailLink: Uri, email: String): UserInput.AuthorizationResult {
        val firebaseAuth = FirebaseAuth.getInstance()
        val link = emailLink.toString()
        if (!firebaseAuth.isSignInWithEmailLink(link) || firebaseAuth.currentUser == null) {
            return UserInput.AuthorizationResult(success = false, error = null)
        }

        return suspendCancellableCoroutine { continuation ->
            firebaseAuth.fetchSignInMethodsForEmail(email)
                .addOnSuccessListener { signInMethodQueryResult ->
                    val signInMethods = signInMethodQueryResult.signInMethods
                    if (signInMethods != null && signInMethods.contains("emailLink")) {
                        firebaseAuth.signInWithEmailLink(email, link)
                            .addOnCompleteListener { task ->
                                continuation.resume(
                                    UserInput.AuthorizationResult(
                                        success = task.isSuccessful,
                                        error = task.exception,
                                    ),
                                )
                            }
                    } else {
                        val credential = EmailAuthProvider.getCredentialWithLink(email, link)
                        val currentUser = firebaseAuth.currentUser!!
                        currentUser.linkWithCredential(credential)
                            .addOnCompleteListener { task ->
                                continuation.resume(
                                    UserInput.AuthorizationResult(
                                        success = task.isSuccessful,
                                        error = task.exception,
                                    ),
                                )
                            }
                    }
                }
                .addOnFailureListener { e ->
                    continuation.resume(UserInput.AuthorizationResult(success = false, error = e))
                }
        }
    }

    override suspend fun delete(): Boolean {
        return try {
            val user = FirebaseAuth.getInstance().currentUser ?: return false
            user.delete().await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override fun revenueCatLogIn() {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) return
        val currentUser = FirebaseAuth.getInstance().currentUser ?: return
        if (!Purchases.isConfigured) {
            return
        }
        Purchases.sharedInstance.logIn(currentUser.uid)
    }

    override fun sendSignInLink(
        email: String,
        packageName: String,
        callback: UserInput.AuthorizationCallback,
    ) {
        val actionCodeSettings = ActionCodeSettings.newBuilder()
            .setUrl(BuildConfig.AUTH_LINK)
            .setDynamicLinkDomain(BuildConfig.AUTH_DOMAIN)
            .setHandleCodeInApp(true)
            .setAndroidPackageName(packageName, true, "1")
            .build()

        FirebaseAuth.getInstance()
            .sendSignInLinkToEmail(email, actionCodeSettings)
            .addOnSuccessListener { callback.success() }
            .addOnFailureListener { e -> callback.failure(e) }
    }

    override fun logout(callback: UserInput.AuthorizationCallback) {
        FirebaseAuth.getInstance().signOut()
        FirebaseAuth.getInstance().signInAnonymously()
            .addOnSuccessListener { callback.success() }
            .addOnFailureListener { e -> callback.failure(e) }
    }
}
