package co.nietodev.nectar.features.product

import androidx.annotation.DrawableRes

data class ProductDetail(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    val description: String,
    val nutritionSize: String = "100gr",
    val rating: Int = 5
)
