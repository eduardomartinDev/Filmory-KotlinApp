package com.filmory.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.filmory.data.supabase.SupabaseRepository
import com.filmory.ui.components.*
import kotlinx.coroutines.launch

/**
 * Tela de Login
 * Design clean com opções de login social
 */
@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var testResult by remember { mutableStateOf("") }
    
    val supabaseRepository = remember { SupabaseRepository() }
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Logo/Título
            Text(
                text = "Filmory",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Bem-vindo de volta!",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Campo de Email
            CustomTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = ""
                },
                label = "E-mail",
                placeholder = "seu@email.com",
                leadingIcon = Icons.Default.Email,
                isError = emailError.isNotEmpty(),
                errorMessage = emailError,
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Email,
                imeAction = ImeAction.Next
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campo de Senha
            PasswordTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordError = ""
                },
                label = "Senha",
                placeholder = "••••••••",
                leadingIcon = Icons.Default.Lock,
                isError = passwordError.isNotEmpty(),
                errorMessage = passwordError,
                imeAction = ImeAction.Done,
                onImeAction = {
                    // Validar e fazer login
                    scope.launch {
                        if (validateLogin(email, password)) {
                            isLoading = true
                            loginError = ""
                            val result = supabaseRepository.signIn(email, password)
                            if (result.isSuccess) {
                                onNavigateToHome()
                            } else {
                                loginError = result.exceptionOrNull()?.message ?: "Erro ao fazer login"
                            }
                            isLoading = false
                        } else {
                            emailError = if (email.isEmpty()) "E-mail obrigatório" else ""
                            passwordError = if (password.isEmpty()) "Senha obrigatória" else ""
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Esqueceu senha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                com.filmory.ui.components.TextButton(
                    text = "Esqueceu a senha?",
                    onClick = { /* TODO: Implementar recuperação de senha */ }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Erro de login
            if (loginError.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = loginError,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Botão de Login
            PrimaryButton(
                text = "Entrar",
                onClick = {
                    scope.launch {
                        if (validateLogin(email, password)) {
                            isLoading = true
                            loginError = ""
                            val result = supabaseRepository.signIn(email, password)
                            if (result.isSuccess) {
                                onNavigateToHome()
                            } else {
                                val errorMessage = result.exceptionOrNull()?.message ?: "Erro ao fazer login"
                                loginError = when {
                                    errorMessage.contains("Invalid login credentials", ignoreCase = true) -> 
                                        "E-mail ou senha incorretos. Verifique suas credenciais e tente novamente."
                                    errorMessage.contains("Email not confirmed", ignoreCase = true) -> 
                                        "Confirme seu e-mail antes de fazer login"
                                    errorMessage.contains("User not found", ignoreCase = true) -> 
                                        "Conta não encontrada. Crie uma conta primeiro."
                                    else -> "Erro ao fazer login: $errorMessage"
                                }
                            }
                            isLoading = false
                        } else {
                            emailError = if (email.isEmpty()) "E-mail obrigatório" else ""
                            passwordError = if (password.isEmpty()) "Senha obrigatória" else ""
                        }
                    }
                },
                isLoading = isLoading
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Divisor "OU"
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    text = "OU",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Divider(modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Botões de login social
            SocialButton(
                text = "Continuar com Google",
                icon = Icons.Default.Email, // Substituir por ícone do Google
                onClick = { /* TODO: Implementar login com Google */ }
            )

            Spacer(modifier = Modifier.height(12.dp))

            SocialButton(
                text = "Continuar com Facebook",
                icon = Icons.Default.Share, // Substituir por ícone do Facebook
                onClick = { /* TODO: Implementar login com Facebook */ }
            )

            Spacer(modifier = Modifier.height(12.dp))

            SocialButton(
                text = "Continuar com Apple",
                icon = Icons.Default.Star, // Substituir por ícone da Apple
                onClick = { /* TODO: Implementar login com Apple */ }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // TESTE SUPABASE - Botão de teste
            OutlinedButton(
                onClick = {
                    scope.launch {
                        isLoading = true
                        testResult = "Testando Supabase..."
                        val result = supabaseRepository.testConnection()
                        testResult = if (result.isSuccess) {
                            result.getOrNull() ?: "✅ Conectado!"
                        } else {
                            "❌ Erro: ${result.exceptionOrNull()?.message}"
                        }
                        isLoading = false
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Testar Conexão Supabase")
            }
            
            if (testResult.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (testResult.startsWith("✅")) 
                            MaterialTheme.colorScheme.primaryContainer 
                        else 
                            MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = testResult,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (testResult.startsWith("✅")) 
                            MaterialTheme.colorScheme.onPrimaryContainer 
                        else 
                            MaterialTheme.colorScheme.onErrorContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Link para cadastro
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Não tem uma conta? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                com.filmory.ui.components.TextButton(
                    text = "Cadastre-se",
                    onClick = onNavigateToSignUp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

/**
 * Valida os campos de login
 */
private fun validateLogin(email: String, password: String): Boolean {
    return email.isNotEmpty() && password.isNotEmpty()
}
