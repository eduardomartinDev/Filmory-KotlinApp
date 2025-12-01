package com.filmory.presentation.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.filmory.data.supabase.SupabaseRepository
import com.filmory.data.supabase.SupabaseUser
import com.filmory.data.supabase.SupabaseUserUpdate
import com.filmory.ui.components.CustomTextField
import com.filmory.ui.components.PrimaryButton
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val supabaseRepository = remember { SupabaseRepository() }
    var userProfile by remember { mutableStateOf<SupabaseUser?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var isSaving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var successMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    
    // Campos editáveis
    var displayName by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var selectedBannerUri by remember { mutableStateOf<Uri?>(null) }
    var currentPhotoUrl by remember { mutableStateOf<String?>(null) }
    var currentBannerUrl by remember { mutableStateOf<String?>(null) }
    var selectedGenres by remember { mutableStateOf<Set<Int>>(emptySet()) }
    
    // Gêneros de filmes da TMDB API
    val movieGenres = remember {
        listOf(
            28 to "Ação",
            12 to "Aventura",
            16 to "Animação",
            35 to "Comédia",
            80 to "Crime",
            99 to "Documentário",
            18 to "Drama",
            10751 to "Família",
            14 to "Fantasia",
            36 to "História",
            27 to "Terror",
            10402 to "Música",
            9648 to "Mistério",
            10749 to "Romance",
            878 to "Ficção Científica",
            10770 to "Cinema TV",
            53 to "Thriller",
            10752 to "Guerra",
            37 to "Faroeste"
        )
    }
    
    // Launcher para selecionar imagem de perfil da galeria
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
        }
    }
    
    // Launcher para selecionar banner da galeria
    val bannerPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            selectedBannerUri = it
        }
    }
    
    // Carregar perfil do usuário
    LaunchedEffect(Unit) {
        scope.launch {
            val userId = supabaseRepository.getCurrentUserId()
            if (userId != null) {
                val result = supabaseRepository.getUserProfile(userId)
                if (result.isSuccess) {
                    val profile = result.getOrNull()!!
                    userProfile = profile
                    displayName = profile.name
                    bio = profile.bio
                    location = profile.location
                    currentPhotoUrl = profile.photoUrl
                    currentBannerUrl = profile.bannerUrl
                    selectedGenres = profile.favoriteGenres.toSet()
                } else {
                    error = "Erro ao carregar perfil"
                }
            }
            isLoading = false
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Perfil") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Voltar")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Foto de perfil
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .clickable {
                            imagePickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedImageUri != null) {
                        Image(
                            painter = rememberAsyncImagePainter(selectedImageUri),
                            contentDescription = "Foto de perfil",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else if (currentPhotoUrl != null) {
                        Image(
                            painter = rememberAsyncImagePainter(currentPhotoUrl),
                            contentDescription = "Foto de perfil",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(32.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    
                    // Ícone de câmera
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(36.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Alterar foto",
                            modifier = Modifier.padding(8.dp),
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Toque para alterar a foto",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Banner
                Text(
                    text = "Banner do Perfil",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clickable {
                            bannerPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (selectedBannerUri != null) {
                            Image(
                                painter = rememberAsyncImagePainter(selectedBannerUri),
                                contentDescription = "Banner",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else if (currentBannerUrl != null) {
                            Image(
                                painter = rememberAsyncImagePainter(currentBannerUrl),
                                contentDescription = "Banner",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Image,
                                    contentDescription = "Adicionar banner",
                                    modifier = Modifier.size(48.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "Toque para adicionar um banner",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Campo Nome de Exibição
                CustomTextField(
                    value = displayName,
                    onValueChange = { displayName = it },
                    label = "Nome de Exibição",
                    placeholder = "Como você quer ser chamado",
                    leadingIcon = Icons.Default.Person
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Campo Bio
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    label = { Text("Bio") },
                    placeholder = { Text("Conte um pouco sobre você...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    maxLines = 4
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Campo Localização
                CustomTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = "Localização",
                    placeholder = "Onde você mora",
                    leadingIcon = Icons.Default.LocationOn
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Seção de Gêneros Favoritos
                Text(
                    text = "Gêneros Favoritos",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Text(
                    text = "Selecione seus gêneros favoritos para receber recomendações personalizadas",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Grid de gêneros
                movieGenres.chunked(3).forEach { rowGenres ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowGenres.forEach { (id, name) ->
                            FilterChip(
                                selected = selectedGenres.contains(id),
                                onClick = {
                                    selectedGenres = if (selectedGenres.contains(id)) {
                                        selectedGenres - id
                                    } else {
                                        selectedGenres + id
                                    }
                                },
                                label = { Text(name) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        // Preencher espaços vazios
                        repeat(3 - rowGenres.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Mensagens de feedback
                if (error != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = error!!,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                if (successMessage != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Text(
                            text = successMessage!!,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                // Botão Salvar
                PrimaryButton(
                    text = "Salvar Alterações",
                    onClick = {
                        scope.launch {
                            isSaving = true
                            error = null
                            successMessage = null
                            
                            val userId = supabaseRepository.getCurrentUserId()
                            if (userId != null) {
                                // Upload da foto de perfil se houver uma nova
                                var photoUrl = currentPhotoUrl
                                if (selectedImageUri != null) {
                                    val uploadResult = supabaseRepository.uploadProfilePhoto(userId, selectedImageUri!!, context.contentResolver)
                                    if (uploadResult.isSuccess) {
                                        photoUrl = uploadResult.getOrNull()
                                    } else {
                                        error = "Erro ao fazer upload da foto: ${uploadResult.exceptionOrNull()?.message}"
                                        isSaving = false
                                        return@launch
                                    }
                                }
                                
                                // Upload do banner se houver um novo
                                var bannerUrl = currentBannerUrl
                                if (selectedBannerUri != null) {
                                    val uploadResult = supabaseRepository.uploadBannerPhoto(userId, selectedBannerUri!!, context.contentResolver)
                                    if (uploadResult.isSuccess) {
                                        bannerUrl = uploadResult.getOrNull()
                                    } else {
                                        error = "Erro ao fazer upload do banner: ${uploadResult.exceptionOrNull()?.message}"
                                        isSaving = false
                                        return@launch
                                    }
                                }
                                
                                // Atualizar perfil com Supabase
                                val updates = SupabaseUserUpdate(
                                    name = displayName,
                                    bio = bio,
                                    location = location,
                                    photoUrl = photoUrl,
                                    bannerUrl = bannerUrl,
                                    favoriteGenres = selectedGenres.toList()
                                )
                                val result = supabaseRepository.updateUserProfile(userId, updates)
                                
                                if (result.isSuccess) {
                                    successMessage = "Perfil atualizado com sucesso!"
                                    currentPhotoUrl = photoUrl
                                    currentBannerUrl = bannerUrl
                                    selectedImageUri = null
                                    selectedBannerUri = null
                                } else {
                                    error = "Erro ao atualizar perfil: ${result.exceptionOrNull()?.message}"
                                }
                            }
                            
                            isSaving = false
                        }
                    },
                    isLoading = isSaving
                )
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
