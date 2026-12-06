package com.vp.ucpark.data.remote

import com.vp.ucpark.data.repository.ParkingRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceLocator {
    private const val BASE_URL = "http://10.0.2.2:3000/"
    private const val USE_DUMMY_DATA = true

    private val okHttpClient: OkHttpClient by lazy {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        OkHttpClient.Builder()
            .addInterceptor(APIKeyInterceptor("ISI_API_KEY"))
            .addInterceptor(loggingInterceptor)
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val parkingApi: ParkingAPI by lazy {
        retrofit.create(ParkingAPI::class.java)
    }

    val parkingRepository: ParkingRepository by lazy {
        ParkingRepository(parkingApi, USE_DUMMY_DATA)
    }
}