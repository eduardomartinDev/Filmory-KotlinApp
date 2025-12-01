package com.filmory.presentation.reviews

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.filmory.R
import com.filmory.data.remote.model.Movie
import com.filmory.presentation.discover.DiscoverViewModel
import com.filmory.presentation.discover.MediaItem
import kotlin.math.ceil

/**
 * Tela para criar uma nova análise
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateReviewScreen(
    onNavigateBack: () -> Unit,
    onReviewCreated: () -> Unit,
    discoverViewModel: DiscoverViewModel = hiltViewModel(),
    reviewsViewModel: ReviewsViewModel = hiltViewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedMovie by remember { mutableStateOf<MediaItem?>(null) }
    var rating by remember { mutableStateOf(0f) }
    var reviewText by remember { mutableStateOf("") }
    
    val searchResults by discoverViewModel.searchResults.collectAsState()
    val isSearching by discoverViewModel.isSearching.collectAsState()
    
    val canPublish = selectedMovie != null && rating > 0f && reviewText.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nova Análise", color = Color.White) },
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
            
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Campo de busca de filme
                    Text(
                        text = "Escolha o filme/série",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = {
                            searchQuery = it
                            if (it.length >= 3) {
                                discoverViewModel.searchMedia(it)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Buscar filme ou série...", color = Color.Gray) },
                        leadingIcon = {
                            Icon(Icons.Default.Search, "Buscar", tint = Color.Gray)
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = {
                                    searchQuery = ""
                                    discoverViewModel.clearSearch()
                                    selectedMovie = null
                                }) {
                                    Icon(Icons.Default.Close, "Limpar", tint = Color.Gray)
                                }
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color.Red,
                            unfocusedBorderColor = Color.Gray
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                }
                
                // Filme selecionado
                if (selectedMovie != null) {
                    item {
                        SelectedMovieCard(
                            movie = selectedMovie!!,
                            onRemove = { selectedMovie = null }
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                    }
                } else if (isSearching) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Color.Red)
                        }
                    }
                } else if (searchResults.isNotEmpty() && searchQuery.isNotEmpty()) {
                    items(searchResults.take(5)) { movie ->
                        MovieSearchItem(
                            movie = movie,
                            onClick = {
                                selectedMovie = movie
                                searchQuery = ""
                                discoverViewModel.clearSearch()
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
                
                // Avaliação com estrelas
                if (selectedMovie != null) {
                    item {
                        Text(
                            text = "Sua avaliação",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        RatingSelector(
                            rating = rating,
                            onRatingChange = { rating = it }
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Campo de texto da análise
                        Text(
                            text = "Sua análise",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        OutlinedTextField(
                            value = reviewText,
                            onValueChange = { reviewText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            placeholder = { 
                                Text(
                                    "Compartilhe sua opinião sobre o filme/série...",
                                    color = Color.Gray
                                ) 
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                focusedBorderColor = Color.Red,
                                unfocusedBorderColor = Color.Gray
                            ),
                            shape = RoundedCornerShape(12.dp),
                            maxLines = 10
                        )
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Botão publicar
                        Button(
                            onClick = {
                            selectedMovie?.let { movie ->
                                    val review = Review(
                                        id = java.util.UUID.randomUUID().toString(),
                                        mediaId = movie.id,
                                        mediaType = movie.mediaType,
                                        title = movie.title,
                                        posterUrl = movie.getPosterUrl(),
                                        rating = rating,
                                        comment = reviewText
                                    )
                                    reviewsViewModel.addReview(review)
                                    onReviewCreated()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            enabled = canPublish,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Red,
                                contentColor = Color.White,
                                disabledContainerColor = Color.Gray,
                                disabledContentColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Send, "Publicar")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Publicar Análise",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SelectedMovieCard(
    movie: MediaItem,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = movie.getPosterUrl(),
                contentDescription = movie.title,
                modifier = Modifier
                    .width(60.dp)
                    .height(90.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 2
                )
                
                movie.getReleaseYear()?.let { year ->
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = year,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD700),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = String.format("%.1f", movie.voteAverage),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White
                    )
                }
            }
            
            IconButton(onClick = onRemove) {
                Icon(
                    Icons.Default.Close,
                    "Remover",
                    tint = Color.Red
                )
            }
        }
    }
}

@Composable
private fun MovieSearchItem(
    movie: MediaItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            AsyncImage(
                model = movie.getPosterUrl(),
                contentDescription = movie.title,
                modifier = Modifier
                    .width(50.dp)
                    .height(75.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 2
                )
                
                movie.getReleaseYear()?.let { year ->
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = year,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

@Composable
private fun RatingSelector(
    rating: Float,
    onRatingChange: (Float) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mostra a nota numérica
        Text(
            text = if (rating > 0f) String.format("%.1f", rating) else "Selecione",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            color = Color.Red
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Estrelas visuais - 10 estrelas
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(10) { index ->
                val starRating = index + 1
                Icon(
                    imageVector = when {
                        rating >= starRating -> Icons.Default.Star
                        rating >= starRating - 0.5f -> Icons.Default.StarHalf
                        else -> Icons.Default.StarOutline
                    },
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Seletor de notas de 1 a 10 com .5
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(20) { index ->
                val ratingValue = (index + 1) * 0.5f
                RatingChip(
                    rating = ratingValue,
                    isSelected = rating == ratingValue,
                    onClick = { onRatingChange(ratingValue) }
                )
            }
        }
    }
}

@Composable
private fun RatingChip(
    rating: Float,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (isSelected) Color.Red else Color(0xFF2A2A2A)
            )
            .border(
                width = 2.dp,
                color = if (isSelected) Color.Red else Color.Gray.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = String.format("%.1f", rating),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else Color.Gray
        )
    }
}
