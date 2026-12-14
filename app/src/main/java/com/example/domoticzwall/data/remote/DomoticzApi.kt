package com.example.domoticzwall.data.remote

import com.example.domoticzwall.data.remote.dto.DomoticzResponseDto
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface DomoticzApi {

    @GET("json.htm")
    suspend fun getDevices(
        @Query("type") type: String = "command",
        @Query("param") param: String = "getdevices",
        @Query("filter") filter: String = "all",
        @Query("used") used: Boolean = true
    ): DomoticzResponseDto

    @GET("json.htm")
    suspend fun switchLight(
        @Query("type") type: String = "command",
        @Query("param") param: String = "switchlight",
        @Query("idx") idx: String,
        @Query("switchcmd") switchCmd: String
    ): DomoticzResponseDto

    companion object {
        fun create(baseUrl: String, username: String, password: String): DomoticzApi {
            val client = OkHttpClient.Builder()
                .addInterceptor(AuthInterceptor(username, password))
                .connectTimeout(5, TimeUnit.SECONDS)
                .readTimeout(5, TimeUnit.SECONDS)
                .build()

            return Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(DomoticzApi::class.java)
        }
    }
}
