package co.nietodev.nectar.features.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.theme.BackgroundGray
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

@Composable
fun ProductDetailScreen(
    productId: String,
    onBack: () -> Unit = {},
    onAddToBasket: () -> Unit
) {
    val product = remember(productId) { ProductData.detailOf(productId) }
    var qty by remember { mutableStateOf(1) }
    var detailExpanded by remember { mutableStateOf(true) }

    Scaffold(
        containerColor = Color.White,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                }
                IconButton(onClick = onAddToBasket) {
                    Icon(Icons.Outlined.IosShare, contentDescription = "Share")
                }
            }
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(16.dp)
            ) {
                NectarButton(
                    text = "Add To Basket",
                    onClick = onAddToBasket
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            // Tarjeta/imagen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(BackgroundGray),
            ) {
                Image(
                    painter = painterResource(product.imageRes),
                    contentDescription = product.name,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(220.dp),
                    contentScale = ContentScale.Fit
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp)
                        .width(34.dp)
                        .height(4.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFB7B7B7))
                )
            }

            Spacer(Modifier.height(16.dp))

            // Nombre
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = product.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = textPrimary
                    )
                    Text(
                        text = product.unit,
                        fontSize = 14.sp,
                        color = textSecondary
                    )
                }
                IconButton(onClick = onAddToBasket) {
                    Icon(imageVector = Icons.Outlined.FavoriteBorder, contentDescription = "Fav")
                }
            }

            Spacer(Modifier.height(12.dp))

            // Stepper + precio
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                QuantityStepper(
                    qty = qty,
                    onMinus = { if (qty > 1) qty-- },
                    onPlus = { qty++ }
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = "$${"%.2f".format(product.price)}",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = textPrimary
                )
            }

            Spacer(Modifier.height(18.dp))
            HorizontalDivider(color = Color(0xFFE2E2E2))
            Spacer(Modifier.height(12.dp))

            // Product Detail (expandible)
            ExpandableRow(
                title = "Product Detail",
                expanded = detailExpanded,
                onToggle = { detailExpanded = !detailExpanded }
            )
            if (detailExpanded) {
                Text(
                    text = product.description,
                    color = textSecondary,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(top = 6.dp, end = 6.dp)
                )
            }

            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFE2E2E2))
            Spacer(Modifier.height(12.dp))

            // Nutritions
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onAddToBasket),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Nutritions",
                    color = textPrimary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                Chip(label = product.nutritionSize)
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                    contentDescription = null,
                    tint = textSecondary
                )
            }

            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFE2E2E2))
            Spacer(Modifier.height(12.dp))

            // Review
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onAddToBasket),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Review",
                    color = textPrimary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                RatingStars(stars = product.rating)
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                    contentDescription = null,
                    tint = textSecondary
                )
            }

            Spacer(Modifier.height(120.dp))
        }
    }
}

@Composable
private fun QuantityStepper(qty: Int, onMinus: () -> Unit, onPlus: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .border(1.dp, Color(0xFFE2E2E2), RoundedCornerShape(10.dp))
                .clickable { onMinus() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Outlined.Remove, contentDescription = "Minus", tint = textPrimary)
        }
        Spacer(Modifier.width(14.dp))
        Text(
            text = qty.toString(),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = textPrimary
        )
        Spacer(Modifier.width(14.dp))
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(NectarGreen)
                .clickable { onPlus() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Outlined.Add, contentDescription = "Plus", tint = Color.White)
        }
    }
}

@Composable
private fun ExpandableRow(title: String, expanded: Boolean, onToggle: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = textPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = if (expanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
            contentDescription = null,
            tint = textSecondary
        )
    }
}

@Composable
private fun Chip(label: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(BackgroundGray)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            color = textPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun RatingStars(stars: Int) {
    Row {
        repeat(5) { i ->
            Icon(
                imageVector = if (i < stars) Icons.Outlined.Star else Icons.Outlined.StarBorder,
                contentDescription = null,
                tint = Color(0xFFFFA200)
            )
        }
    }
}



