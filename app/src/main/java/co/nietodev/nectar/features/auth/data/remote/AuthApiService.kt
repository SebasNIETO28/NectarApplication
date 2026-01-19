package co.nietodev.nectar.features.auth.data.remote

import co.nietodev.nectar.features.auth.data.models.LoginResponse
import co.nietodev.nectar.features.auth.data.models.UserProfile
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

/**
 * API Service para autenticación
 * Define los endpoints relacionados con login y perfil de usuario
 */
interface AuthApiService {

    /**
     * Login de usuario
     * @param username: Email o nombre de usuario
     * @param password: Contraseña del usuario
     */
    @FormUrlEncoded
    @POST("auth/login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): Response<LoginResponse>


    @FormUrlEncoded
    @POST("auth/register")
    suspend fun register(
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<LoginResponse>


    /**
     * Obtener perfil del usuario actual
     * Requiere token de autenticación
     */
    @GET("auth/perfil")
    suspend fun getUserProfile(
        @Header("Authorization") token: String
    ): Response<UserProfile>
}

