package com.filmory.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.filmory.data.remote.model.Movie
import com.filmory.R
import kotlin.math.absoluteValue

/**
 * Tela Home - Dashboard principal do app
 */
@OptIn(ExperimentalPagerApi::class)
@Composable
fun HomeScreen(
    onNavigateToMyList: () -> Unit,
    onNavigateToDraw: () -> Unit,
    onNavigateToChallenges: () -> Unit,
    onNavigateToCalendar: () -> Unit,
    onNavigateToReviews: () -> Unit = {},
    onNavigateToDiscover: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val recentMovies by viewModel.recentMovies.collectAsState()
    val recommendedMovies by viewModel.recommendedMovies.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var selectedMovie by remember { mutableStateOf<Movie?>(null) }

    val pagerState = rememberPagerState()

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
                .verticalScroll(rememberScrollState())
                .padding(bottom = 70.dp)
        ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Carrossel de filmes mais bem avaliados
        if (recentMovies.isNotEmpty()) {
            HorizontalPager(
                count = recentMovies.size.coerceAtMost(5),
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                contentPadding = PaddingValues(horizontal = 48.dp)
            ) { page ->
                val movie = recentMovies[page]
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffset).absoluteValue
                            alpha = 1f - (pageOffset * 0.5f).coerceIn(0f, 0.5f)
                            scaleX = 1f - (pageOffset * 0.1f).coerceIn(0f, 0.1f)
                            scaleY = 1f - (pageOffset * 0.1f).coerceIn(0f, 0.1f)
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2A2A2A)
                    )
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = movie.getPosterUrl(),
                            contentDescription = movie.title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        
                        // Play button overlay
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.3f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = "Play",
                                modifier = Modifier.size(72.dp),
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }

        // Indicador de página
        if (recentMovies.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(recentMovies.size.coerceAtMost(5)) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (pagerState.currentPage == index) 24.dp else 8.dp, 8.dp)
                            .padding(horizontal = 4.dp)
                            .background(
                                if (pagerState.currentPage == index) Color.Red else Color.Gray,
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botões de categoria (Grid 3x2)
        Column(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CategoryButton(
                    icon = Icons.Default.Search,
                    text = "Sobre",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToDiscover
                )
                Spacer(modifier = Modifier.width(12.dp))
                CategoryButton(
                    icon = Icons.Default.DateRange,
                    text = "Agenda",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToCalendar
                )
                Spacer(modifier = Modifier.width(12.dp))
                CategoryButton(
                    icon = Icons.Default.List,
                    text = "Listas",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToMyList
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CategoryButton(
                    icon = Icons.Default.Casino,
                    text = "Sorteio",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToDraw
                )
                Spacer(modifier = Modifier.width(12.dp))
                CategoryButton(
                    icon = Icons.Default.RateReview,
                    text = "Análises",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToReviews
                )
                Spacer(modifier = Modifier.width(12.dp))
                CategoryButton(
                    icon = Icons.Default.Star,
                    text = "Desafios",
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToChallenges
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Seção Recomendados
        Text(
            text = "Recomendado para você",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (recommendedMovies.isNotEmpty()) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recommendedMovies) { movie ->
                    MoviePosterCard(
                        movie = movie,
                        onClick = { selectedMovie = movie }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        }
    }

    // Modal de detalhes do filme
    if (selectedMovie != null) {
        MovieDetailsModal(
            movie = selectedMovie!!,
            onDismiss = { selectedMovie = null }
        )
    }
}

@Composable
private fun CategoryButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(80.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = Color.Red,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun MoviePosterCard(
    movie: Movie,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .width(120.dp)
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2A2A2A)
        )
    ) {
        AsyncImage(
            model = movie.getPosterUrl(),
            contentDescription = movie.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun MovieDetailsModal(
    movie: Movie,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Fechar", color = Color.White)
            }
        },
        title = {
            Text(
                text = movie.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = movie.getPosterUrl(),
                    contentDescription = movie.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        },
        containerColor = Color(0xFF2A2A2A),
        textContentColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}
