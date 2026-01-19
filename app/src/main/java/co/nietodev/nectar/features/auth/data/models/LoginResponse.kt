package co.nietodev.nectar.features.auth.data.models


import com.google.gson.annotations.SerializedName

/**
 * Respuesta del servidor al hacer login
 */
data class LoginResponse(
    @SerializedName("access_token")
    val accessToken: String,
    @SerializedName("token_type")
    val tokenType: String = "bearer"
)


