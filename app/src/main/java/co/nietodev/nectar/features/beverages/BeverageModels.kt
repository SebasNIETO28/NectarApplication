package co.nietodev.nectar.features.beverages

import androidx.annotation.DrawableRes

data class BeverageProduct(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int
)
