package com.filmory.presentation.draw

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.filmory.R
import com.filmory.data.model.MediaType
import kotlinx.coroutines.delay

/**
 * Tela unificada de sorteio de filmes e séries
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawScreen(
    onNavigateBack: () -> Unit,
    viewModel: DrawViewModel = hiltViewModel()
) {
    var mediaType by remember { mutableStateOf(MediaType.MOVIE) }
    var selectedGenre by remember { mutableStateOf<Int?>(null) }
    var selectedYear by remember { mutableStateOf<Int?>(null) }
    var selectedCountry by remember { mutableStateOf<String?>(null) }
    var selectedRating by remember { mutableStateOf<Double?>(null) }
    var showFilters by remember { mutableStateOf(false) }
    var isAnimating by remember { mutableStateOf(false) }
    
    val genres by viewModel.genres.collectAsState()
    val drawnMedia by viewModel.drawnMedia.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    // Carregar gêneros ao iniciar
    LaunchedEffect(mediaType) {
        viewModel.loadGenres(mediaType)
    }

    // Animação de sorteio
    LaunchedEffect(isLoading) {
        if (isLoading) {
            isAnimating = true
        } else if (!isLoading && drawnMedia != null) {
            delay(1500) // Espera a animação terminar
            isAnimating = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sorteio", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Voltar", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A1A)
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.fundo_bg),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            
            // Área de animação / resultado
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isAnimating -> {
                        ShufflingAnimation()
                    }
                    drawnMedia != null -> {
                        DrawnMediaCard(media = drawnMedia!!)
                    }
                    else -> {
                        EmptyState()
                    }
                }
            }

            // Erro
            error?.let { errorMsg ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF5A1A1A)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Error,
                            contentDescription = null,
                            tint = Color.Red
                        )
                        Text(
                            text = errorMsg,
                            color = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Botões de ação
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botão Filtros
                OutlinedButton(
                    onClick = { showFilters = true },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 1.dp,
                        brush = Brush.linearGradient(listOf(Color.Gray, Color.Gray))
                    )
                ) {
                    Icon(Icons.Default.FilterList, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Filtros")
                }

                // Botão Sortear
                Button(
                    onClick = {
                        viewModel.drawMedia(
                            mediaType = mediaType,
                            genreIds = if (selectedGenre != null) listOf(selectedGenre!!) else emptyList(),
                            year = selectedYear,
                            durationRange = null,
                            originCountry = selectedCountry,
                            voteAverageMin = selectedRating
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White
                    ),
                    enabled = !isLoading
                ) {
                    Icon(Icons.Default.Casino, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Sortear")
                }
            }
        }

        // Dialog de Filtros
        if (showFilters) {
            AlertDialog(
                onDismissRequest = { showFilters = false },
                containerColor = Color(0xFF1A1A1A),
                title = {
                    Text("Filtros de Sorteio", color = Color.White, fontWeight = FontWeight.Bold)
                },
                text = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Tipo
                        SpinnerFilter(
                            label = "Tipo",
                            selectedValue = if (mediaType == MediaType.MOVIE) "Filme" else "Série",
                            options = listOf(
                                MediaType.MOVIE to "Filme",
                                MediaType.TV_SHOW to "Série"
                            ),
                            onSelect = { mediaType = it ?: MediaType.MOVIE }
                        )

                        // Gênero
                        SpinnerFilter(
                            label = "Gênero",
                            selectedValue = selectedGenre?.let { id ->
                                genres.find { it.id == id }?.name
                            } ?: "Todos os gêneros",
                            options = listOf(null to "Todos os gêneros") + genres.map { it.id to it.name },
                            onSelect = { selectedGenre = it }
                        )

                        // Ano
                        SpinnerFilter(
                            label = "Ano",
                            selectedValue = selectedYear?.toString() ?: "Todos os anos",
                            options = listOf(null to "Todos os anos") + (2024 downTo 1970).map { it to it.toString() },
                            onSelect = { selectedYear = it }
                        )

                        // País
                        SpinnerFilter(
                            label = "País",
                            selectedValue = selectedCountry ?: "Todos os países",
                            options = listOf(
                                null to "Todos os países",
                                "US" to "Estados Unidos",
                                "BR" to "Brasil",
                                "GB" to "Reino Unido",
                                "FR" to "França",
                                "JP" to "Japão",
                                "KR" to "Coreia do Sul",
                                "IT" to "Itália",
                                "ES" to "Espanha",
                                "DE" to "Alemanha",
                                "CA" to "Canadá"
                            ),
                            onSelect = { selectedCountry = it }
                        )

                        // Avaliação
                        SpinnerFilter(
                            label = "Avaliação Mínima",
                            selectedValue = when (selectedRating) {
                                null -> "Qualquer nota"
                                9.0 -> "9.0+ (Obra-prima)"
                                8.0 -> "8.0+ (Muito bom)"
                                7.0 -> "7.0+ (Bom)"
                                6.0 -> "6.0+ (OK)"
                                else -> selectedRating.toString()
                            },
                            options = listOf(
                                null to "Qualquer nota",
                                9.0 to "9.0+ (Obra-prima)",
                                8.0 to "8.0+ (Muito bom)",
                                7.0 to "7.0+ (Bom)",
                                6.0 to "6.0+ (OK)"
                            ),
                            onSelect = { selectedRating = it }
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = { showFilters = false },
                        colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)
                    ) {
                        Text("Aplicar")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            selectedGenre = null
                            selectedYear = null
                            selectedCountry = null
                            selectedRating = null
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = Color.Gray)
                    ) {
                        Text("Limpar")
                    }
                }
            )
            }
        }
    }
}

@Composable
private fun EmptyState() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Casino,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Clique em Sortear\npara começar!",
            style = MaterialTheme.typography.titleLarge,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ShufflingAnimation() {
    val infiniteTransition = rememberInfiniteTransition(label = "shuffle")
    
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )
    
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .rotate(rotation)
                .scale(scale),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Casino,
                contentDescription = null,
                modifier = Modifier.size(100.dp),
                tint = Color.Red
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Sorteando...",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun DrawnMediaCard(media: com.filmory.data.model.MediaSuggestion) {
    var visible by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(800)) + scaleIn(
            animationSpec = tween(800, easing = FastOutSlowInEasing),
            initialScale = 0.3f
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A1A)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                media.posterUrl?.let { url ->
                    AsyncImage(
                        model = url,
                        contentDescription = media.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(350.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = media.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    media.year?.let {
                        AssistChip(
                            onClick = { },
                            label = { Text(it) },
                            leadingIcon = {
                                Icon(Icons.Default.CalendarToday, null, modifier = Modifier.size(16.dp))
                            }
                        )
                    }
                    media.genre?.let {
                        AssistChip(
                            onClick = { },
                            label = { Text(it) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun <T> SpinnerFilter(
    label: String,
    selectedValue: String,
    options: List<Pair<T?, String>>,
    onSelect: (T?) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            OutlinedTextField(
                value = selectedValue,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    focusedTrailingIconColor = Color.Red,
                    unfocusedTrailingIconColor = Color.Gray
                )
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color(0xFF2A2A2A))
            ) {
                options.forEach { (value, text) ->
                    DropdownMenuItem(
                        text = { Text(text, color = Color.White) },
                        onClick = {
                            onSelect(value)
                            expanded = false
                        },
                        colors = MenuDefaults.itemColors(
                            textColor = Color.White
                        )
                    )
                }
            }
        }
    }
}
