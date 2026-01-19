package co.nietodev.nectar.features.explore.components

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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.features.explore.ExploreCategory
import co.nietodev.nectar.ui.theme.textPrimary

@Composable
fun ExploreCategoryCard(
    category: ExploreCategory,
    onClick: (ExploreCategory) -> Unit
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.15f)
            .clip(shape)
            .background(category.accent.copy(alpha = 0.08f))
            .border(1.dp, category.accent.copy(alpha = 0.35f), shape)
            .clickable { onClick(category) }
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(Modifier.height(4.dp))
        Image(
            painter = painterResource(category.imageRes),
            contentDescription = category.title,
            modifier = Modifier
                .height(74.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Fit
        )
        Text(
            text = category.title,
            color = textPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            lineHeight = 18.sp
        )
    }
}

