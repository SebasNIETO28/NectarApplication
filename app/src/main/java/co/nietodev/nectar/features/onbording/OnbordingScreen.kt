package co.nietodev.nectar.features.onbording

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.R
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.theme.TextMuted


@Composable
fun OnbordingScreen(
    onGetStarted: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize()
    ){
Image(
    painter = painterResource(R.drawable.bg_onbording),
    contentDescription = "OnbordingBackground",
    modifier = Modifier.fillMaxSize(),
    contentScale = ContentScale.Crop
)

        Column (
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(
                    horizontal = 30.dp,
                    vertical = 60.dp,
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(R.drawable.carrot),
                contentDescription = "Nectar Logo",
                modifier = Modifier.size(60.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Título
            Text(
                text = "Welcome",
                fontSize = 48.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Text(
                text = "to our store",
                fontSize = 48.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Subtítulo
            Text(
                text = "Get your groceries in as fast as one hour",
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                color = TextMuted.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Botón Get Started
            NectarButton(
                text = "Get Started",
                onClick = onGetStarted

            )
        }
    }
}