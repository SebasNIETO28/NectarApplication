package co.nietodev.nectar.features.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.nietodev.nectar.R
import co.nietodev.nectar.data.local.TokenManager
import co.nietodev.nectar.data.remote.RetrofitClient
import co.nietodev.nectar.features.auth.data.remote.AuthApiService
import co.nietodev.nectar.features.auth.data.repository.AuthRepository
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.components.NectarTextField
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit,
    onLoginSuccess: () -> Unit
) {

    val context = LocalContext.current
    val tokenManager = remember { TokenManager(context) }
    val authApiService = RetrofitClient.createService(AuthApiService::class.java)
    val authRepository = remember { AuthRepository(authApiService, tokenManager) }
    val viewModel = remember { AuthViewModel(authRepository) }

    // ---- UI STATE ----
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val uiState by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()


    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> {
                onLoginSuccess()
                viewModel.resetState()
            }
            is AuthUiState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar(
                        (uiState as AuthUiState.Error).message
                    )
                }
                viewModel.resetState()
            }
            else -> Unit
        }
    }

    // ---- UI ----
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.fondo),
            contentDescription = "Login Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 25.dp)
        ) {

            Spacer(modifier = Modifier.height(80.dp))

            Image(
                painter = painterResource(R.drawable.carrotcolor),
                contentDescription = "Logo",
                modifier = Modifier.size(60.dp).align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                text = "Loging",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = textPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter your emails and password",
                fontSize = 16.sp,
                color = textSecondary
            )

            Spacer(modifier = Modifier.height(40.dp))

            // USERNAME / EMAIL
            NectarTextField(
                label = "Username",
                value = username,
                onValueChange = { username = it },
                placeholder = "admin",
                keyboardType = KeyboardType.Text,
                modifier = Modifier
            )

            Spacer(modifier = Modifier.height(30.dp))

            // PASSWORD
            NectarTextField(
                label = "Password",
                value = password,
                onValueChange = { password = it },
                placeholder = "••••••••",
                keyboardType = KeyboardType.Password,
                isPassword = true,
                modifier = Modifier
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Forgot Password?",
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.End),
                color = textPrimary
            )

            Spacer(modifier = Modifier.height(30.dp))

            // LOGIN BUTTON
            NectarButton(
                text = if (uiState is AuthUiState.Loading) "Loading..." else "Log In",
                onClick = {
                    viewModel.login(username, password)
                },
                enabled = uiState !is AuthUiState.Loading
            )

            Spacer(modifier = Modifier.height(25.dp))

            val signUpText = buildAnnotatedString {
                withStyle(style = SpanStyle(color = textPrimary)) {
                    append("Don't have an account? ")
                }
                withStyle(style = SpanStyle(color = NectarGreen, fontWeight = FontWeight.Bold)) {
                    append("Signup")
                }
            }

            Text(
                text = signUpText,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().clickable {
                    onNavigateToSignUp()
                }
            )

            Spacer(modifier = Modifier.height(40.dp))
        }

        // LOADING OVERLAY
        if (uiState is AuthUiState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = NectarGreen)
            }
        }

        // SNACKBAR
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}
