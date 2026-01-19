package co.nietodev.nectar.features.cart

import co.nietodev.nectar.R

object CartData {
    val initialItems = listOf(
        CartItem(
            id = "pepper_red",
            name = "Bell Pepper Red",
            unit = "1kg, Price",
            price = 4.99,
            imageRes = R.drawable.redbell,
            quantity = 1
        ),
        CartItem(
            id = "egg_chicken_red",
            name = "Egg Chicken Red",
            unit = "4pcs, Price",
            price = 1.99,
            imageRes = R.drawable.eggs,
            quantity = 1
        ),
        CartItem(
            id = "banana_organic",
            name = "Organic Bananas",
            unit = "12kg, Price",
            price = 3.00,
            imageRes = R.drawable.banana,
            quantity = 1
        ),
        CartItem(
            id = "ginger",
            name = "Ginger",
            unit = "250gm, Price",
            price = 2.99,
            imageRes = R.drawable.ginger,
            quantity = 1
        )
    )
}
