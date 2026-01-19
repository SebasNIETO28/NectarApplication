package co.nietodev.nectar.features.explore


import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import co.nietodev.nectar.R

data class ExploreCategory(
    val id: String,
    val title: String,
    @DrawableRes val imageRes: Int,
    val accent: Color
)

val exploreCategories = listOf(
    ExploreCategory("cat_fruits", "Fresh Fruits\n& Vegetable", R.drawable.fuel, Color(0xFF53B175)),
    ExploreCategory("cat_oil", "Cooking Oil\n& Ghee", R.drawable.oil, Color(0xFFF8A44C)),
    ExploreCategory("cat_meat", "Meat & Fish", R.drawable.meat_fish, Color(0xFFF7A593)),
    ExploreCategory("cat_bakery", "Bakery & Snacks", R.drawable.bakery, Color(0xFFD3B0E0)),
    ExploreCategory("cat_dairy", "Dairy & Eggs", R.drawable.eggs, Color(0xFFFDE598)),
    ExploreCategory("cat_bev", "Beverages", R.drawable.beverages, Color(0xFFB7DFF5))
)

