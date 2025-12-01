package com.filmory.presentation.auth

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.filmory.R
import com.filmory.data.supabase.*
import com.filmory.ui.components.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

/**
 * Tela de Cadastro
 * Com validações completas e integração Firebase
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit
) {
    var displayName by remember { mutableStateOf("") }
    var userId by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var verificationCode by remember { mutableStateOf("") }
    
    var displayNameError by remember { mutableStateOf("") }
    var userIdError by remember { mutableStateOf("") }
    var birthDateError by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var phoneError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var confirmPasswordError by remember { mutableStateOf("") }
    var verificationCodeError by remember { mutableStateOf("") }
    var generalError by remember { mutableStateOf("") }
    
    var isLoading by remember { mutableStateOf(false)}
    var showDatePicker by remember { mutableStateOf(false) }
    var selectedAuthMethod by remember { mutableStateOf("email") } // apenas email agora
    
    val context = LocalContext.current
    val activity = context as? Activity
    val supabaseRepository = remember { SupabaseRepository() }
    val scope = rememberCoroutineScope()
    
    val datePickerState = rememberDatePickerState()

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
            Spacer(modifier = Modifier.height(40.dp))

            // Botão voltar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Voltar")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Título
            Text(
                text = "Criar Conta",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Preencha os dados para começar",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Seleção do método de autenticação (apenas email agora)
            Text(
                text = "Método de criação de conta:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedAuthMethod == "email",
                    onClick = { selectedAuthMethod = "email" },
                    label = { Text("E-mail") },
                    leadingIcon = { Icon(Icons.Default.Email, null, Modifier.size(18.dp)) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Campo Nome de Exibição
            CustomTextField(
                value = displayName,
                onValueChange = {
                    displayName = it
                    displayNameError = ""
                },
                label = "Nome de Exibição",
                placeholder = "Como você quer ser chamado",
                leadingIcon = Icons.Default.Person,
                isError = displayNameError.isNotEmpty(),
                errorMessage = displayNameError,
                imeAction = ImeAction.Next
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campo ID de Usuário
            CustomTextField(
                value = userId,
                onValueChange = {
                    // Permitir apenas letras, números e underscore
                    userId = it.filter { char -> char.isLetterOrDigit() || char == '_' }.lowercase()
                    userIdError = ""
                },
                label = "ID de Usuário",
                placeholder = "minimo_5_caracteres",
                leadingIcon = Icons.Default.Person,
                isError = userIdError.isNotEmpty(),
                errorMessage = userIdError,
                imeAction = ImeAction.Next
            )
            
            // Texto de ajuda para ID
            Text(
                text = "Mínimo 5 caracteres. Apenas letras, números e _",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 4.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campo Data de Nascimento
            OutlinedTextField(
                value = birthDate,
                onValueChange = {},
                label = { Text("Data de Nascimento") },
                placeholder = { Text("DD/MM/AAAA") },
                leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                trailingIcon = {
                    IconButton(onClick = { showDatePicker = true }) {
                        Icon(Icons.Default.DateRange, "Selecionar data")
                    }
                },
                isError = birthDateError.isNotEmpty(),
                supportingText = if (birthDateError.isNotEmpty()) {
                    { Text(birthDateError, color = MaterialTheme.colorScheme.error) }
                } else null,
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker = true }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campos específicos por método de autenticação
            when (selectedAuthMethod) {
                "email" -> {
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
                        imeAction = ImeAction.Next
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    PasswordTextField(
                        value = confirmPassword,
                        onValueChange = {
                            confirmPassword = it
                            confirmPasswordError = ""
                        },
                        label = "Confirmar Senha",
                        placeholder = "••••••••",
                        leadingIcon = Icons.Default.Lock,
                        isError = confirmPasswordError.isNotEmpty(),
                        errorMessage = confirmPasswordError,
                        imeAction = ImeAction.Done
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Erro geral
            if (generalError.isNotEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = generalError,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Botão Cadastrar
            PrimaryButton(
                text = "Criar Conta",
                onClick = {
                    scope.launch {
                        // Validar campos básicos primeiro
                        val errors = validateSignUp(
                            displayName, userId, birthDate, email, phone, 
                            password, confirmPassword, selectedAuthMethod
                        )
                        
                        if (errors.all { it.value.isEmpty() }) {
                            isLoading = true
                            generalError = ""
                            
                            when (selectedAuthMethod) {
                                "email" -> {
                                    // Criar conta no Supabase
                                    val result = supabaseRepository.signUp(email, password, displayName)
                                    if (result.isSuccess) {
                                        val supabaseUserId = result.getOrNull()!!
                                        
                                        // Criar perfil do usuário
                                        val userInsert = SupabaseUserInsert(
                                            userId = userId,
                                            name = displayName,
                                            email = email,
                                            birthDate = birthDate,
                                            bio = "Olá! Sou $displayName no Filmory",
                                            location = "",
                                            favoriteGenres = emptyList()
                                        )
                                        
                                        val profileResult = supabaseRepository.createUserProfile(supabaseUserId, userInsert)
                                        if (profileResult.isSuccess) {
                                            // Sucesso - avisar sobre confirmação de e-mail se necessário
                                            generalError = ""
                                            onNavigateToHome()
                                        } else {
                                            val errorMsg = profileResult.exceptionOrNull()?.message ?: ""
                                            generalError = when {
                                                errorMsg.contains("duplicate", ignoreCase = true) || 
                                                errorMsg.contains("unique", ignoreCase = true) -> 
                                                    "Este ID de usuário já está em uso"
                                                errorMsg.contains("null", ignoreCase = true) -> 
                                                    "Erro ao processar dados. Tente novamente"
                                                else -> "Erro ao criar perfil: $errorMsg"
                                            }
                                        }
                                    } else {
                                        val errorMsg = result.exceptionOrNull()?.message ?: ""
                                        generalError = when {
                                            errorMsg.contains("already registered", ignoreCase = true) ||
                                            errorMsg.contains("already exists", ignoreCase = true) -> 
                                                "Este e-mail já está cadastrado"
                                            errorMsg.contains("password", ignoreCase = true) -> 
                                                "Senha muito fraca. Use pelo menos 6 caracteres"
                                            else -> "Erro ao criar conta: $errorMsg"
                                        }
                                    }
                                    isLoading = false
                                }
                            }
                        } else {
                            displayNameError = errors["displayName"] ?: ""
                            userIdError = errors["userId"] ?: ""
                            birthDateError = errors["birthDate"] ?: ""
                            emailError = errors["email"] ?: ""
                            phoneError = errors["phone"] ?: ""
                            passwordError = errors["password"] ?: ""
                            confirmPasswordError = errors["confirmPassword"] ?: ""
                        }
                    }
                },
                isLoading = isLoading
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Link para login
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Já tem uma conta? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                com.filmory.ui.components.TextButton(
                    text = "Faça login",
                    onClick = onNavigateBack
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Date Picker Dialog
        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val date = Date(millis)
                            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            birthDate = formatter.format(date)
                        }
                        showDatePicker = false
                    }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) {
                        Text("Cancelar")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }
    }
}

/**
 * Valida os campos de cadastro
 */
private fun validateSignUp(
    displayName: String,
    userId: String,
    birthDate: String,
    email: String,
    phone: String,
    password: String,
    confirmPassword: String,
    authMethod: String
): Map<String, String> {
    val errors = mutableMapOf<String, String>()

    // Validar nome de exibição
    if (displayName.isEmpty()) {
        errors["displayName"] = "Nome de exibição obrigatório"
    } else if (displayName.length < 3) {
        errors["displayName"] = "Nome muito curto (mínimo 3 caracteres)"
    }

    // Validar ID de usuário
    if (userId.isEmpty()) {
        errors["userId"] = "ID de usuário obrigatório"
    } else if (userId.length < 5) {
        errors["userId"] = "ID deve ter no mínimo 5 caracteres"
    } else if (!userId.matches(Regex("^[a-z0-9_]+$"))) {
        errors["userId"] = "Use apenas letras minúsculas, números e _"
    }

    // Validar data de nascimento
    if (birthDate.isEmpty()) {
        errors["birthDate"] = "Data de nascimento obrigatória"
    } else {
        try {
            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val date = formatter.parse(birthDate)
            val age = ((Date().time - date!!.time) / (365.25 * 24 * 60 * 60 * 1000)).toInt()
            if (age < 13) {
                errors["birthDate"] = "Você deve ter pelo menos 13 anos"
            }
        } catch (e: Exception) {
            errors["birthDate"] = "Data inválida"
        }
    }

    when (authMethod) {
        "email" -> {
            if (email.isEmpty()) {
                errors["email"] = "E-mail obrigatório"
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                errors["email"] = "E-mail inválido"
            }

            if (password.isEmpty()) {
                errors["password"] = "Senha obrigatória"
            } else if (password.length < 6) {
                errors["password"] = "Senha deve ter no mínimo 6 caracteres"
            }

            if (confirmPassword.isEmpty()) {
                errors["confirmPassword"] = "Confirme sua senha"
            } else if (password != confirmPassword) {
                errors["confirmPassword"] = "As senhas não coincidem"
            }
        }
    }

    return errors
}

