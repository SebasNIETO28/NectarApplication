package co.nietodev.nectar.features.favorites

import androidx.annotation.DrawableRes

data class FavoriteItem(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int
)

