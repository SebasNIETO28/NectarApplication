package co.nietodev.nectar.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import co.nietodev.nectar.R

@Composable
fun CardMethodIcon(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.size(22.dp),
        contentAlignment = Alignment.Center
    ) {
        // Capa azul
        Image(
            painter = painterResource(R.drawable.card),
            contentDescription = null,
            modifier = Modifier.size(22.dp)
        )




    }
}

