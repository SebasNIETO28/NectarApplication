package co.nietodev.nectar.features.cart

import androidx.annotation.DrawableRes

data class CartItem(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    val quantity: Int
)
