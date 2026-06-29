package com.lolaspeak.lolaspeak.networking

import com.google.android.gms.tasks.Tasks
import com.google.common.net.HttpHeaders
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GetTokenResult
import kotlin.Unit
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
class TokenInterceptor : Interceptor {
    private var xi: ,
    private var newBuilder: Builder
    private var currentUser: FirebaseUser
    private var token: String
    private var unit: Unit
}
