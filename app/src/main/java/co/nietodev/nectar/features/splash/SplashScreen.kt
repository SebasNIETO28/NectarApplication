package co.nietodev.nectar.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import co.nietodev.nectar.ui.theme.NectarGreen
import kotlinx.coroutines.delay
import co.nietodev.nectar.R



@Composable
fun splashScreen(
    onNavigatonToOnbording: () -> Unit ={}
) {
    LaunchedEffect(Unit) {
        delay(2000) // Segundos de espera son 2 segundos
        println("Navigating to Onboarding Screen")
        onNavigatonToOnbording()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NectarGreen),

        contentAlignment = Alignment.Center
    ){
        Image(
            painter = painterResource(R.drawable.logo_splash_screen),
            contentDescription = "Nectar Logo",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit

        )
    }
}