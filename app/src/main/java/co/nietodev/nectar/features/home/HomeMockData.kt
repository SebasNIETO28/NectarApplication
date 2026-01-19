package co.nietodev.nectar.features.home

import androidx.annotation.DrawableRes
import co.nietodev.nectar.R

data class Product(
    val id: String,
    val name: String,
    val unit: String,
    val price: Double,
    @DrawableRes val imageRes: Int
)

data class GroceryChip(val label: String, val selected: Boolean = false)

val exclusiveOffers = listOf(
    Product("1", "Organic Bananas", "7pcs, Priceg", 4.99, R.drawable.banana),
    Product("2", "Red Apple", "1kg, Priceg", 4.99, R.drawable.apples)
)

val bestSelling = listOf(
    Product("3", "Bell Pepper Red", "1kg, Priceg", 4.99, R.drawable.redbell),
    Product("4", "Ginger", "250gm, Priceg", 4.99, R.drawable.ginger)
)

val groceryCategories = listOf(
    GroceryChip("Pulses", selected = true),
    GroceryChip("Rice"),
    GroceryChip("Oil"),
    GroceryChip("Flour")
)

val groceries = listOf(
    Product("5", "Beef Bone", "1kg, Priceg", 4.99, R.drawable.beefbone),
    Product("6", "Broiler Chicken", "1kg, Priceg", 4.99, R.drawable.chicken)
)

