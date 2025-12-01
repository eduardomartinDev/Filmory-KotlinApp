package com.filmory.presentation.challenges

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.filmory.R
import com.filmory.data.model.Challenge
import com.filmory.data.model.ChallengeCategory
import com.filmory.data.model.ChallengesRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengesScreen(
    onNavigateBack: () -> Unit = {}
) {
    val allChallenges = remember { ChallengesRepository.getAllChallenges() }
    val groupedChallenges = remember {
        allChallenges.groupBy { it.category }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Desafios", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = Color.White)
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
            item { Spacer(modifier = Modifier.height(16.dp)) }
            
            // Header com pontuação total
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(20.dp)),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFE50914),
                                        Color(0xFFFF6B6B)
                                    )
                                )
                            )
                            .padding(24.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.EmojiEvents,
                                        contentDescription = null,
                                        tint = Color(0xFFFFD700),
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Sua Pontuação",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White.copy(alpha = 0.9f),
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "0 pontos",
                                    style = MaterialTheme.typography.headlineLarge,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = Color(0xFFFFD700),
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Para cada categoria de desafios
            groupedChallenges.forEach { (category, challenges) ->
                item {
                    ChallengeCategorySection(
                        category = category,
                        challenges = challenges
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
            
            item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
private fun ChallengeCategorySection(
    category: ChallengeCategory,
    challenges: List<Challenge>
) {
    val completedCount = challenges.count { it.isCompleted }
    val totalCount = challenges.size
    val progressPercentage = if (totalCount > 0) completedCount.toFloat() / totalCount else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1A1A1A)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Header da categoria
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .shadow(4.dp, CircleShape)
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        getCategoryColor(category),
                                        getCategoryColor(category).copy(alpha = 0.6f)
                                    )
                                ),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = getCategoryIcon(category),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    
                    Column {
                        Text(
                            text = getCategoryName(category),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "$totalCount desafios",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }
                
                Box(
                    modifier = Modifier
                        .shadow(2.dp, CircleShape)
                        .background(
                            color = getCategoryColor(category).copy(alpha = 0.2f),
                            shape = CircleShape
                        )
                        .padding(12.dp)
                ) {
                    Text(
                        text = "$completedCount/$totalCount",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = getCategoryColor(category)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Barra de progresso da categoria
            Column {
                LinearProgressIndicator(
                    progress = progressPercentage,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .shadow(2.dp, RoundedCornerShape(5.dp)),
                    color = getCategoryColor(category),
                    trackColor = Color.Gray.copy(alpha = 0.2f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${(progressPercentage * 100).toInt()}% completo",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = getCategoryColor(category)
                    )
                    if (completedCount == totalCount && totalCount > 0) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color.Green,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Concluído!",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Green
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Lista de desafios da categoria
            challenges.forEach { challenge ->
                ChallengeItem(challenge = challenge)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ChallengeItem(challenge: Challenge) {
    val progressPercentage = if (challenge.target > 0) 
        challenge.progress.toFloat() / challenge.target 
    else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = if (challenge.isCompleted) 
                Color(0xFF1B4332) 
            else 
                Color(0xFF2A2A2A)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = challenge.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = challenge.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                // Badge de recompensa
                Box(
                    modifier = Modifier
                        .shadow(2.dp, RoundedCornerShape(20.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFFFD700),
                                    Color(0xFFFFA500)
                                )
                            ),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${challenge.reward}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                    }
                }
            }

            if (challenge.target > 1) {
                Spacer(modifier = Modifier.height(12.dp))
                
                // Barra de progresso individual
                Column {
                    LinearProgressIndicator(
                        progress = progressPercentage,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = if (challenge.isCompleted) Color.Green else Color.Red,
                        trackColor = Color.Gray.copy(alpha = 0.3f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${challenge.progress}/${challenge.target}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }

            if (challenge.isCompleted) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color.Green,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Completado!",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Green
                    )
                }
            }
        }
    }
}

private fun getCategoryName(category: ChallengeCategory): String {
    return when (category) {
        ChallengeCategory.DISCOVERY -> "Descoberta"
        ChallengeCategory.GENRES -> "Gêneros"
        ChallengeCategory.AWARDS -> "Premiações"
        ChallengeCategory.DIRECTORS -> "Diretores"
        ChallengeCategory.LISTS -> "Listas"
        ChallengeCategory.SOCIAL -> "Interação"
        ChallengeCategory.PROFILE -> "Experiência"
        ChallengeCategory.CATEGORIES -> "Categorias"
        ChallengeCategory.CREATIVE -> "Atividades"
        ChallengeCategory.EXPLORATION -> "Exploração"
        ChallengeCategory.NATIONAL -> "Nacional"
        ChallengeCategory.COMPETITION -> "Competição"
        ChallengeCategory.THEMATIC -> "Temáticos"
        ChallengeCategory.SERIES -> "Séries"
    }
}

private fun getCategoryIcon(category: ChallengeCategory): androidx.compose.ui.graphics.vector.ImageVector {
    return when (category) {
        ChallengeCategory.DISCOVERY -> Icons.Default.Search
        ChallengeCategory.GENRES -> Icons.Default.Category
        ChallengeCategory.AWARDS -> Icons.Default.EmojiEvents
        ChallengeCategory.DIRECTORS -> Icons.Default.Person
        ChallengeCategory.LISTS -> Icons.Default.List
        ChallengeCategory.SOCIAL -> Icons.Default.Group
        ChallengeCategory.PROFILE -> Icons.Default.AccountCircle
        ChallengeCategory.CATEGORIES -> Icons.Default.FilterList
        ChallengeCategory.CREATIVE -> Icons.Default.Create
        ChallengeCategory.EXPLORATION -> Icons.Default.Explore
        ChallengeCategory.NATIONAL -> Icons.Default.Flag
        ChallengeCategory.COMPETITION -> Icons.Default.EmojiEvents
        ChallengeCategory.THEMATIC -> Icons.Default.TheaterComedy
        ChallengeCategory.SERIES -> Icons.Default.Tv
    }
}

private fun getCategoryColor(category: ChallengeCategory): Color {
    return when (category) {
        ChallengeCategory.DISCOVERY -> Color(0xFF4CAF50)
        ChallengeCategory.GENRES -> Color(0xFF2196F3)
        ChallengeCategory.AWARDS -> Color(0xFFFFD700)
        ChallengeCategory.DIRECTORS -> Color(0xFF9C27B0)
        ChallengeCategory.LISTS -> Color(0xFFFF5722)
        ChallengeCategory.SOCIAL -> Color(0xFFE91E63)
        ChallengeCategory.PROFILE -> Color(0xFF00BCD4)
        ChallengeCategory.CATEGORIES -> Color(0xFF795548)
        ChallengeCategory.CREATIVE -> Color(0xFFFF9800)
        ChallengeCategory.EXPLORATION -> Color(0xFF009688)
        ChallengeCategory.NATIONAL -> Color(0xFF4CAF50)
        ChallengeCategory.COMPETITION -> Color(0xFFF44336)
        ChallengeCategory.THEMATIC -> Color(0xFF673AB7)
        ChallengeCategory.SERIES -> Color(0xFF3F51B5)
    }
}

