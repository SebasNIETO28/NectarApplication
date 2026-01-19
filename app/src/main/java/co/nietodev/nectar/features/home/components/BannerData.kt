package co.nietodev.nectar.features.home.components

import androidx.annotation.DrawableRes

data class BannerData(
    @DrawableRes val imageRes: Int,
    val title: String,
    val subtitle: String
)

