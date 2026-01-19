package co.nietodev.nectar.features.home.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.ui.theme.BackgroundGray
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary


@Composable
fun CategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    @DrawableRes leadingImageRes: Int? = null,
    backgroundColor: Color? = null,
    borderColor: Color? = null,
) {
    val shape = RoundedCornerShape(14.dp)

    val bg = backgroundColor ?: if (selected) NectarGreen.copy(alpha = 0.12f) else BackgroundGray
    val border = borderColor

    Row(
        modifier = Modifier
            .width(165.dp)
            .height(74.dp)
            .clip(shape)
            .let { base ->
                if (border != null) base.border(1.dp, border, shape) else base
            }
            .background(bg)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingImageRes != null) {
            Image(
                painter = painterResource(leadingImageRes),
                contentDescription = label,
                modifier = Modifier.size(44.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(Modifier.width(12.dp))
        }

        Text(
            text = label,
            color = textPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )
    }
}

