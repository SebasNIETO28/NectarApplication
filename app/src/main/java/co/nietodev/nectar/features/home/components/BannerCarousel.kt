package co.nietodev.nectar.features.home.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary

@SuppressLint("UnrememberedMutableState")
@Composable
fun BannerCarousel(
    banners: List<BannerData>,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    // Índice del banner “seleccionado” (el primero visible)
    val selectedIndex by derivedStateOf {
        listState.firstVisibleItemIndex.coerceIn(0, (banners.size - 1).coerceAtLeast(0))
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        // Carrusel con LazyRow
        LazyRow(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .height(135.dp),
        ) {
            items(banners.size) { index ->
                BannerCard(
                    banner = banners[index],
                    modifier = Modifier
                        .fillParentMaxWidth()
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Indicadores (puntitos)
        BannerIndicators(
            count = banners.size,
            selectedIndex = selectedIndex,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun BannerCard(
    banner: BannerData,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(135.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        // Usamos directamente la imagen del banner (ya tiene fondo y decoraciones)
        Image(
            painter = painterResource(banner.imageRes),
            contentDescription = banner.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Si NO quieres texto encima porque tu PNG ya lo tiene, comenta este bloque
        Column(
            modifier = Modifier
                .align(Alignment.Center)
        ) {
            Text(
                text = banner.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = textPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = banner.subtitle,
                fontSize = 14.sp,
                color = textSecondary
            )
        }
    }
}

@Composable
private fun BannerIndicators(
    count: Int,
    selectedIndex: Int,
    modifier: Modifier = Modifier
) {
    if (count <= 1) return

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(count) { index ->
            val isSelected = index == selectedIndex

            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(if (isSelected) 20.dp else 6.dp)
                    .clip(RoundedCornerShape(50))
                    .background(
                        if (isSelected) NectarGreen
                        else Color(0xFFBFBFBF)
                    )
            )

            if (index != count - 1) {
                Spacer(Modifier.width(6.dp))
            }
        }
    }
}

