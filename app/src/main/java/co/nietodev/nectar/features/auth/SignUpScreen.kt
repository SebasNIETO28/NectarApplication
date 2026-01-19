package co.nietodev.nectar.features.auth

import androidx.compose.runtime.Composable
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
import co.nietodev.nectar.ui.components.NectarButton
import co.nietodev.nectar.ui.components.NectarTextField
import co.nietodev.nectar.ui.theme.NectarGreen
import co.nietodev.nectar.ui.theme.textPrimary
import co.nietodev.nectar.ui.theme.textSecondary
import co.nietodev.nectar.R
import co.nietodev.nectar.data.local.TokenManager
import co.nietodev.nectar.features.auth.data.repository.AuthRepository
import co.nietodev.nectar.features.auth.data.remote.AuthApiService
import co.nietodev.nectar.data.remote.RetrofitClient
import kotlinx.coroutines.launch

@Composable
fun SignUpScreen(
    onNavigateToLogin: () -> Unit,
    onSignUpSuccess: () -> Unit
) {
    // ---------------------------
    // ---------------------------
    val context = LocalContext.current
    val tokenManager = remember { TokenManager(context) }
    val authApiService = RetrofitClient.createService(AuthApiService::class.java)
    val authRepository = remember { AuthRepository(authApiService, tokenManager) }
    val viewModel = remember { AuthViewModel(authRepository) }

    // ---------------------------
    // Estados del formulario
    // ---------------------------
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Estado UI
    val uiState by viewModel.uiState.collectAsState()

    // Snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // ---------------------------

    // ---------------------------
    LaunchedEffect(uiState) {
        when (uiState) {
            is AuthUiState.Success -> {
                onSignUpSuccess()
                viewModel.resetState()
            }
            is AuthUiState.Error -> {
                scope.launch {
                    snackbarHostState.showSnackbar((uiState as AuthUiState.Error).message)
                }
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 25.dp)
        ) {
            Spacer(modifier = Modifier.height(80.dp))

            Image(
                painter = painterResource(R.drawable.carrotcolor),
                contentDescription = "Nectar Logo",
                modifier = Modifier
                    .size(60.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                text = "Sign Up",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = textPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter your credentials to continue",
                fontSize = 16.sp,
                color = textSecondary
            )

            Spacer(modifier = Modifier.height(40.dp))

            NectarTextField(
                label = "Username",
                value = username,
                onValueChange = { username = it },
                placeholder = "Afsar Hossen Shuvo",
                keyboardType = KeyboardType.Text,
                modifier = Modifier
            )


            Spacer(modifier = Modifier.height(30.dp))

            NectarTextField(
                label = "Email",
                value = email,
                onValueChange = { email = it },
                placeholder = "imshuvo97@gmail.com",
                keyboardType = KeyboardType.Email,
                modifier = Modifier
            )


            Spacer(modifier = Modifier.height(30.dp))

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

            val termsText = buildAnnotatedString {
                withStyle(style = SpanStyle(color = textSecondary)) {
                    append("By continuing you agree to our ")
                }
                withStyle(style = SpanStyle(color = NectarGreen)) {
                    append("Terms of Service")
                }
                withStyle(style = SpanStyle(color = textSecondary)) {
                    append("\nand ")
                }
                withStyle(style = SpanStyle(color = NectarGreen)) {
                    append("Privacy Policy")
                }
            }

            Text(
                text = termsText,
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(30.dp))


            NectarButton(
                text = if (uiState is AuthUiState.Loading) "Cargando..." else "Sign Up",
                onClick = {
                    viewModel.register(
                        username = username,
                        email = email,
                        password = password
                    )
                },
                enabled = uiState !is AuthUiState.Loading
            )

            Spacer(modifier = Modifier.height(25.dp))

            val loginText = buildAnnotatedString {
                withStyle(style = SpanStyle(color = textPrimary)) {
                    append("Already have an account? ")
                }
                withStyle(style = SpanStyle(color = NectarGreen, fontWeight = FontWeight.SemiBold)) {
                    append("Login")
                }
            }

            Text(
                text = loginText,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToLogin() }
            )

            Spacer(modifier = Modifier.height(40.dp))
        }


        if (uiState is AuthUiState.Loading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = NectarGreen)
            }
        }


        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}
