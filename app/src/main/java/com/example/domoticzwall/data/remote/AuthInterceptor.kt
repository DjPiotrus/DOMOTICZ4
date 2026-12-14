package com.example.domoticzwall.data.remote

import okhttp3.Credentials
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val username: String,
    private val password: String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        if (username.isBlank() && password.isBlank()) {
            return chain.proceed(originalRequest)
        }
        val credentials = Credentials.basic(username, password)
        val authenticatedRequest = originalRequest.newBuilder()
            .header("Authorization", credentials)
            .build()
        return chain.proceed(authenticatedRequest)
    }
}
