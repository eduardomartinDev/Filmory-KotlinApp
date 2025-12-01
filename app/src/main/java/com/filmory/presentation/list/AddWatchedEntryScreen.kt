package com.filmory.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.filmory.data.model.MediaSuggestion
import com.filmory.data.model.MediaType
import com.filmory.ui.components.PrimaryButton
import com.filmory.ui.components.SecondaryButton
import kotlinx.coroutines.delay

/**
 * Tela para adicionar filme/série assistida
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWatchedEntryScreen(
    listId: String,
    onNavigateBack: () -> Unit,
    onEntryAdded: () -> Unit,
    viewModel: AddWatchedEntryViewModel = hiltViewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSuggestion by remember { mutableStateOf<MediaSuggestion?>(null) }
    var mediaType by remember { mutableStateOf(MediaType.MOVIE) }
    var customGenre by remember { mutableStateOf("") }
    var customDuration by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    
    val suggestions by viewModel.suggestions.collectAsState()
    val focusManager = LocalFocusManager.current

    // Busca com debounce
    LaunchedEffect(searchQuery) {
        if (searchQuery.length >= 3) {
            isSearching = true
            delay(500) // Debounce
            viewModel.searchMedia(searchQuery, mediaType)
            isSearching = false
        } else {
            viewModel.clearSuggestions()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Adicionar à Lista") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Seleção de tipo
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Tipo de Conteúdo",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        FilterChip(
                            selected = mediaType == MediaType.MOVIE,
                            onClick = { 
                                mediaType = MediaType.MOVIE
                                selectedSuggestion = null
                            },
                            label = { Text("Filme") },
                            leadingIcon = {
                                Icon(Icons.Default.Movie, null, modifier = Modifier.size(18.dp))
                            },
                            modifier = Modifier.weight(1f)
                        )
                        
                        FilterChip(
                            selected = mediaType == MediaType.TV_SHOW,
                            onClick = { 
                                mediaType = MediaType.TV_SHOW
                                selectedSuggestion = null
                            },
                            label = { Text("Série") },
                            leadingIcon = {
                                Icon(Icons.Default.Tv, null, modifier = Modifier.size(18.dp))
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Campo de busca
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { 
                        searchQuery = it
                        selectedSuggestion = null
                    },
                    label = { Text("Nome do ${if (mediaType == MediaType.MOVIE) "Filme" else "Série"}") },
                    placeholder = { Text("Digite para buscar...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, null)
                    },
                    trailingIcon = {
                        if (isSearching) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { 
                                searchQuery = ""
                                selectedSuggestion = null
                            }) {
                                Icon(Icons.Default.Clear, "Limpar")
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Search
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            // Sugestões da API
            if (suggestions.isNotEmpty() && selectedSuggestion == null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column {
                            suggestions.take(5).forEachIndexed { index, suggestion ->
                                SuggestionItem(
                                    suggestion = suggestion,
                                    onClick = {
                                        selectedSuggestion = suggestion
                                        searchQuery = suggestion.title
                                        viewModel.clearSuggestions()
                                        focusManager.clearFocus()
                                    }
                                )
                                if (index < suggestions.lastIndex && index < 4) {
                                    Divider()
                                }
                            }
                        }
                    }
                }
            }

            // Conteúdo selecionado
            selectedSuggestion?.let { suggestion ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Poster
                            suggestion.posterUrl?.let { url ->
                                AsyncImage(
                                    model = url,
                                    contentDescription = suggestion.title,
                                    modifier = Modifier
                                        .width(80.dp)
                                        .height(120.dp)
                                        .clip(RoundedCornerShape(8.dp)),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = suggestion.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                suggestion.year?.let {
                                    Text(
                                        text = it,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                suggestion.genre?.let {
                                    Text(
                                        text = it,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                suggestion.duration?.let {
                                    Text(
                                        text = "${it} min",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Campos manuais (se não selecionou da API)
            if (selectedSuggestion == null && searchQuery.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        OutlinedTextField(
                            value = customGenre,
                            onValueChange = { customGenre = it },
                            label = { Text("Gênero (opcional)") },
                            placeholder = { Text("Ex: Ação, Drama, Comédia") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words,
                                imeAction = ImeAction.Next
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        )

                        OutlinedTextField(
                            value = customDuration,
                            onValueChange = { customDuration = it.filter { c -> c.isDigit() } },
                            label = { Text("Duração (minutos)") },
                            placeholder = { Text("120") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = ImeAction.Next
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        )
                    }
                }
            }

            // Observações
            item {
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Observações (opcional)") },
                    placeholder = { Text("Adicione suas impressões...") },
                    minLines = 3,
                    maxLines = 5,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { focusManager.clearFocus() }
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            // Informação de pontos
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Stars,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "Você ganhará 1 ponto no placar ao adicionar este conteúdo!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Botões
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    PrimaryButton(
                        text = "Adicionar à Lista",
                        onClick = {
                            viewModel.addEntry(
                                listId = listId,
                                title = searchQuery,
                                mediaType = mediaType,
                                genre = selectedSuggestion?.genre ?: customGenre.ifBlank { null },
                                duration = selectedSuggestion?.duration ?: customDuration.toIntOrNull(),
                                posterUrl = selectedSuggestion?.posterUrl,
                                mediaId = selectedSuggestion?.id,
                                notes = notes.ifBlank { null }
                            )
                            onEntryAdded()
                        },
                        enabled = searchQuery.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    )

                    SecondaryButton(
                        text = "Cancelar",
                        onClick = onNavigateBack,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

/**
 * Item de sugestão
 */
@Composable
private fun SuggestionItem(
    suggestion: MediaSuggestion,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Poster pequeno
            suggestion.posterUrl?.let { url ->
                AsyncImage(
                    model = url,
                    contentDescription = suggestion.title,
                    modifier = Modifier
                        .width(40.dp)
                        .height(60.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = suggestion.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    suggestion.year?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    suggestion.genre?.let {
                        Text(
                            text = "• $it",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
