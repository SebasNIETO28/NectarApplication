package co.nietodev.nectar.data.remote

import co.nietodev.nectar.features.auth.data.remote.AuthApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Desde aquí se crean todos los servicios de red de la app.
 */
object RetrofitClient {


    private const val BASE_URL = "http://10.0.2.2:8000/" // Para emulador Android
    // private const val BASE_URL = "http://localhost:8000/" // Para dispositivo físico usa tu IP local


    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }


    private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()


    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()



     val authApiService: AuthApiService = retrofit.create(AuthApiService::class.java)

     fun <T> createService(serviceClass: Class<T>): T {
        return retrofit.create(serviceClass)
    }

}



