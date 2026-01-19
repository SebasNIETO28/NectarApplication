package co.nietodev.nectar.features.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.features.checkout.CheckoutSheet

import co.nietodev.nectar.features.home.components.NectarBottomBar
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.theme.BackgroundGray
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary
import kotlin.math.max

@Composable
fun MyCartScreen(
    onBottomItemSelected: (Int) -> Unit,
    onPlaceOrder: () -> Unit
) {
    val cartItems = remember {
        mutableStateListOf<CartItem>().apply { addAll(CartData.initialItems) }
    }
    val total by remember(cartItems) {
        derivedStateOf { cartItems.sumOf { it.price * it.quantity } }
    }

    var showCheckout by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            NectarBottomBar(
                selectedIndex = 2,
                onItemSelected = onBottomItemSelected
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            // ===== CONTENIDO DE MY CART =====
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Header "My Cart"
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                ) {
                    Text(
                        text = "My Cart",
                        modifier = Modifier.align(Alignment.Center),
                        textAlign = TextAlign.Center,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = textPrimary
                    )
                }

                HorizontalDivider(color = Color(0xFFECECEC))

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(cartItems, key = { it.id }) { item ->
                        CartItemRow(
                            item = item,
                            onIncrease = {
                                val index = cartItems.indexOfFirst { it.id == item.id }
                                if (index != -1) {
                                    val current = cartItems[index]
                                    cartItems[index] =
                                        current.copy(quantity = current.quantity + 1)
                                }
                            },
                            onDecrease = {
                                val index = cartItems.indexOfFirst { it.id == item.id }
                                if (index != -1) {
                                    val current = cartItems[index]
                                    val newQty = max(1, current.quantity - 1)
                                    cartItems[index] = current.copy(quantity = newQty)
                                }
                            },
                            onRemove = {
                                cartItems.removeAll { it.id == item.id }
                            }
                        )
                        HorizontalDivider(color = Color(0xFFF0F0F0))
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Barra inferior con botón "Go to Checkout" + total
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    NectarButton(
                        text = "Go to Checkout",
                        onClick = { showCheckout = true },
                        modifier = Modifier.weight(1f)
                    )

                    Spacer(Modifier.width(10.dp))

                    Box(
                        modifier = Modifier
                            .height(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color(0xFF2E7C4A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$${"%.2f".format(total)}",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }

                Spacer(Modifier.height(10.dp))
            }

            // ===== SHEET DE CHECKOUT SOBRE MYCART =====
            if (showCheckout) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0x66000000))
                ) {
                    CheckoutSheet(
                        total = total,
                        onClose = { showCheckout = false },
                        onPlaceOrderSuccess = {
                        showCheckout = false
                            onPlaceOrder()          // navegar a ORDER_ACCEPTED
                        },
                        onPlaceOrderFailed = {
                            //showCheckout = false
                            //showError = true        // mostrar popup de error
                        },
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }
            }

            // ===== DIALOGO DE ERROR =====
            if (showError) {
                ErrorDialog(
                    onTryAgain = {
                        showError = false
                        showCheckout = true         // reabrir checkout
                    },
                    onBackHome = {
                        showError = false
                        onBottomItemSelected(0)      // ir a Home
                    }
                )
            }
        }
    }
}

@Composable
fun ErrorDialog(onTryAgain: () -> Unit, onBackHome: () -> Unit) {
    TODO("Not yet implemented")
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = item.name,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White),
            contentScale = ContentScale.Fit
        )

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.name,
                color = textPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = item.unit,
                color = textSecondary,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(8.dp))

            QuantityStepper(
                quantity = item.quantity,
                onIncrease = onIncrease,
                onDecrease = onDecrease
            )
        }

        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.padding(start = 8.dp)
        ) {
            IconButton(onClick = onRemove) {
                Icon(
                    imageVector = Icons.Outlined.Close,
                    contentDescription = "Remove",
                    tint = textSecondary
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "$${"%.2f".format(item.price * item.quantity)}",
                color = textPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun QuantityStepper(
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        StepperButton(text = "−", onClick = onDecrease)
        Spacer(Modifier.width(10.dp))
        Text(
            text = quantity.toString(),
            fontSize = 16.sp,
            color = textPrimary
        )
        Spacer(Modifier.width(10.dp))
        StepperButton(text = "+", onClick = onIncrease, filled = true)
    }
}

@Composable
private fun StepperButton(
    text: String,
    onClick: () -> Unit,
    filled: Boolean = false
) {
    val bg = if (filled) NectarGreen else BackgroundGray
    val contentColor = if (filled) Color.White else textPrimary

    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(bg)
            .border(
                width = if (filled) 0.dp else 1.dp,
                color = if (filled) Color.Transparent else Color(0xFFE2E2E2),
                shape = CircleShape
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = contentColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
