package co.nietodev.nectar.features.auth.data.models

import com.google.gson.annotations.SerializedName

/**
 * Perfil del usuario
 */
data class UserProfile(
    val id: Int,
    val email: String,
    val username: String,
    @SerializedName("nombre_completo")
    val nombreCompleto: String,
    @SerializedName("es_admin")
    val esAdmin: Boolean,
    @SerializedName("fecha_registro")
    val fechaRegistro: String
)

