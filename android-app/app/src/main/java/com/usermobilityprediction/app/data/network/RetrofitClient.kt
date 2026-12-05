package com.usermobilityprediction.app.data.network

import android.content.Context
import com.usermobilityprediction.app.data.storage.TokenManager
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {




    const val BASE_URL = "https://user-mobility-prediction.onrender.com/"


    private lateinit var tokenManager: TokenManager



    fun initialize(context: Context) {

        tokenManager =
            TokenManager(
                context.applicationContext
            )

    }





    private val logging =
        HttpLoggingInterceptor().apply {

            level =
                HttpLoggingInterceptor.Level.BODY

        }



    private val authInterceptor =
        Interceptor { chain ->


            val originalRequest =
                chain.request()


            val token =
                if (::tokenManager.isInitialized) {

                    tokenManager.getToken()

                } else {

                    null

                }


            android.util.Log.d(
                "AUTH_TEST",
                "TOKEN = $token"
            )


            val requestBuilder =
                originalRequest
                    .newBuilder()



            if (!token.isNullOrBlank()) {

                requestBuilder
                    .addHeader(
                        "Authorization",
                        "Bearer $token"
                    )

            }


            chain.proceed(
                requestBuilder.build()
            )

        }



    private val client =
        OkHttpClient.Builder()

            .addInterceptor(
                authInterceptor
            )

            .addInterceptor(
                logging
            )

            .build()



    private val client =
    OkHttpClient.Builder()

        .connectTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .readTimeout(90, java.util.concurrent.TimeUnit.SECONDS)
        .writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
        .callTimeout(120, java.util.concurrent.TimeUnit.SECONDS)

        .addInterceptor(authInterceptor)
        .addInterceptor(logging)

        .build()

    }



    val api: ApiService by lazy {

        retrofit.create(
            ApiService::class.java
        )

    }



    val predictionApi: PredictionApi by lazy {

        retrofit.create(
            PredictionApi::class.java
        )

    }


    val emergencyContactApi: EmergencyContactApi by lazy {

        retrofit.create(EmergencyContactApi::class.java)

    }

    val safeLocationApi: SafeLocationApi by lazy {

        retrofit.create(SafeLocationApi::class.java)

    }



}