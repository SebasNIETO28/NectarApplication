package co.nietodev.nectar.features.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.R
import co.nietodev.nectar.features.home.components.BannerCarousel
import co.nietodev.nectar.features.home.components.BannerData
import co.nietodev.nectar.features.home.components.NectarBottomBar
import co.nietodev.nectar.features.home.components.ProductCard
import co.nietodev.nectar.features.home.components.SectionHeader
import co.nietodev.nectar.ui.theme.BackgroundGray
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.TextPlaceholder
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary
import kotlinx.coroutines.launch

/** Modelo interno para las tarjetas Pulses / Rice */
private data class GroceryCategoryCardData(
    val title: String,
    @DrawableRes val imageRes: Int,
    val backgroundColor: Color
)

@Composable
fun HomeScreen(
    onTapSeeAll: (String) -> Unit = {},
    onTapProduct: (Product) -> Unit = {},
    onTapAdd: (Product) -> Unit = {},
    onBottomItemSelected: (Int) -> Unit = {},
) {
    var search by remember { mutableStateOf("") }


    val banners = remember {
        listOf(
            BannerData(
                imageRes = R.drawable.banner,
                title = "",
                subtitle = ""
            ),
            BannerData(
                imageRes = R.drawable.banner,
                title = "",
                subtitle = ""
            ),
            BannerData(
                imageRes = R.drawable.banner,
                title = "",
                subtitle = ""
            )
        )
    }

    // Tarjetas de categorías de groceries (Pulses / Rice)
    val groceryCategoryCards = remember {
        listOf(
            GroceryCategoryCardData(
                title = "Pulses",
                imageRes = R.drawable.pulses,
                backgroundColor = Color(0xFFFFF6E4) // similar al Figma
            ),
            GroceryCategoryCardData(
                title = "Rice",
                imageRes = R.drawable.rice,
                backgroundColor = Color(0xFFEAF8E8)
            )
        )
    }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            NectarBottomBar(
                selectedIndex = 0,                 // pestaña Shop
                onItemSelected = onBottomItemSelected
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            // Encabezado: logo + ubicación
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(8.dp))
                    Image(
                        painter = painterResource(R.drawable.carrotcolor),
                        contentDescription = "Logo",
                        modifier = Modifier.size(34.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    LocationChip(location = "Dhaka, Banassre")
                }
            }

            // Buscador
            item {
                TextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(15.dp)),
                    placeholder = { Text("Search Store", color = TextPlaceholder) },
                    leadingIcon = {
                        Icon(
                            Icons.Outlined.Search,
                            contentDescription = "Search",
                            tint = textSecondary
                        )
                    },
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = BackgroundGray,
                        unfocusedContainerColor = BackgroundGray,
                        disabledContainerColor = BackgroundGray,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = NectarGreen
                    )
                )
            }

            // Banner carrusel
            item {
                BannerCarousel(banners = banners)
            }

            // Sección: Exclusive Offer
            item {
                SectionHeader(
                    title = "Exclusive Offer",
                    onSeeAll = { onTapSeeAll("Exclusive Offer") }
                )
                Spacer(Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(exclusiveOffers) { product ->
                        ProductCard(
                            product = product,
                            onClick = { onTapProduct(product) },
                            onAdd = { onTapAdd(product) }
                        )
                    }
                }
            }

            // Sección: Best Selling
            item {
                SectionHeader(
                    title = "Best Selling",
                    onSeeAll = { onTapSeeAll("Best Selling") }
                )
                Spacer(Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(bestSelling) { product ->
                        ProductCard(
                            product = product,
                            onClick = { onTapProduct(product) },
                            onAdd = { onTapAdd(product) }
                        )
                    }
                }
            }

            // Sección: Groceries (Pulses / Rice + productos)
            item {
                SectionHeader(
                    title = "Groceries",
                    onSeeAll = { onTapSeeAll("Groceries") }
                )
                Spacer(Modifier.height(10.dp))

                // Tarjetas de categorías (Pulses, Rice)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(groceryCategoryCards) { category ->
                        GroceryCategoryCard(category)
                    }
                }

                Spacer(Modifier.height(14.dp))

                // Productos de groceries
                LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    items(groceries) { product ->
                        ProductCard(
                            product = product,
                            onClick = { onTapProduct(product) },
                            onAdd = { onTapAdd(product) }
                        )
                    }
                }
            }
        }
    }
}


@Composable
private fun LocationChip(location: String) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(BackgroundGray)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = "Location",
            tint = textPrimary
        )
        Spacer(Modifier.width(6.dp))
        Text(
            location,
            color = textPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
        Spacer(Modifier.width(4.dp))
        Icon(
            imageVector = Icons.Outlined.KeyboardArrowDown,
            contentDescription = "Change",
            tint = textSecondary
        )
    }
}


@Composable
private fun GroceryCategoryCard(
    category: GroceryCategoryCardData
) {
    Box(
        modifier = Modifier
            .width(180.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(category.backgroundColor)
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(category.imageRes),
                contentDescription = category.title,
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(28.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(12.dp))

            Text(
                text = category.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = textPrimary
            )
        }
    }
}

