package co.nietodev.nectar.features.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.R
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

/**
 * Sheet de Checkout que se muestra sobre MyCart.
 *
 * @param total
 * @param onClose
 * @param onPlaceOrderSuccess
 * @param onPlaceOrderFailed
 */
@Composable
fun CheckoutSheet(
    total: Double,
    onClose: () -> Unit,
    onPlaceOrderSuccess: () -> Unit,
    onPlaceOrderFailed: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
            .border(
                width = 1.dp,
                color = Color(0xFFE2E2E2),
                shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
            )
            .background(Color.White)
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Checkout",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = textPrimary,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = "Close",
                tint = textPrimary,
                modifier = Modifier
                    .size(24.dp)
                    .clickable { onClose() }
            )
        }

        Spacer(Modifier.height(20.dp))

        // FILAS
        CheckoutRow(
            label = "Delivery",
            value = "Select Method"
        )
        HorizontalDivider(
            color = Color(0xFFE2E2E2),
            thickness = 1.dp
        )

        CheckoutRow(
            label = "Payment",
            value = "",
            trailingContent = { PaymentChip() }
        )
        HorizontalDivider(
            color = Color(0xFFE2E2E2),
            thickness = 1.dp
        )

        CheckoutRow(
            label = "Promo Code",
            value = "Pick discount"
        )
        HorizontalDivider(
            color = Color(0xFFE2E2E2),
            thickness = 1.dp
        )

        CheckoutRow(
            label = "Total Cost",
            value = "$${"%.2f".format(total)}"
        )

        Spacer(Modifier.height(24.dp))

        // TERMS
        Text(
            text = buildAnnotatedString {
                append("By placing an order you agree to our\n")
                withStyle(SpanStyle(fontSize = 13.sp, color = textPrimary)) {
                    append("Terms And Conditions")
                }
            },
            fontSize = 13.sp,
            color = textSecondary,
            textAlign = TextAlign.Start
        )

        Spacer(Modifier.height(22.dp))

        // BOTÓN PRINCIPAL
        NectarButton(
            text = "Place Order",
            onClick = {

                onPlaceOrderSuccess()
                onPlaceOrderFailed()
            }
        )
    }
}


@Composable
private fun CheckoutRow(
    label: String,
    value: String,
    trailingContent: (@Composable () -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = 16.sp,
                color = textSecondary,
                modifier = Modifier.weight(1f)
            )

            if (value.isNotEmpty()) {
                Text(
                    text = value,
                    fontSize = 16.sp,
                    color = textPrimary
                )
            }

            trailingContent?.let {
                Spacer(Modifier.width(8.dp))
                it()
            }

            Spacer(Modifier.width(4.dp))

            Icon(
                imageVector = Icons.Outlined.KeyboardArrowRight,
                contentDescription = null,
                tint = Color(0xFFB8B8B8),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// Chip gris con el icono de tarjeta
@Composable
private fun PaymentChip() {
    Row(
        modifier = Modifier
            .width(40.dp)
            .height(24.dp)
            .clip(RoundedCornerShape(8.dp)),

        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.card),
            contentDescription = "Card",
            tint = Color.Unspecified,
            modifier = Modifier.size(18.dp)
        )
    }
}



