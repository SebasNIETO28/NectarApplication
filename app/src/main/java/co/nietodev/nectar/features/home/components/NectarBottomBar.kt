package co.nietodev.nectar.features.home.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

private data class BottomItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

private val bottomItems = listOf(
    BottomItem("Shop", Icons.Outlined.Home),
    BottomItem("Explore", Icons.Outlined.Search),
    BottomItem("Cart", Icons.Outlined.ShoppingCart),
    BottomItem("Favourite", Icons.Outlined.FavoriteBorder),
    BottomItem("Account", Icons.Outlined.AccountCircle),
)

@Composable
fun NectarBottomBar(
    selectedIndex: Int = 0,
    onItemSelected: (Int) -> Unit = {}
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {
        bottomItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onItemSelected(index) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },
                label = {
                    Text(
                        text = item.label,
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NectarGreen,
                    selectedTextColor = NectarGreen,
                    unselectedIconColor = textSecondary,
                    unselectedTextColor = textSecondary,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}
