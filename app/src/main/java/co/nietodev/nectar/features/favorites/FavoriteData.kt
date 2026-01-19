package co.nietodev.nectar.features.favorites

import co.nietodev.nectar.R

object FavoriteData {
    val items = listOf(
        FavoriteItem(
            id = "sprite_can",
            name = "Sprite Can",
            unit = "325ml, Price",
            price = 1.50,
            imageRes = R.drawable.sprite
        ),
        FavoriteItem(
            id = "diet_coke",
            name = "Diet Coke",
            unit = "355ml, Price",
            price = 1.99,
            imageRes = R.drawable.diet
        ),
        FavoriteItem(
            id = "apple_grape_juice",
            name = "Apple & Grape Juice",
            unit = "2L, Price",
            price = 15.50,
            imageRes = R.drawable.applejuice
        ),
        FavoriteItem(
            id = "coca_cola_can",
            name = "Coca Cola Can",
            unit = "325ml, Price",
            price = 4.99,
            imageRes = R.drawable.cocacola
        ),
        FavoriteItem(
            id = "pepsi_can",
            name = "Pepsi Can",
            unit = "330ml, Price",
            price = 4.99,
            imageRes = R.drawable.pepsi
        )
    )
}
