package co.nietodev.nectar.features.search

import androidx.annotation.DrawableRes

data class SearchProduct(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int
)



