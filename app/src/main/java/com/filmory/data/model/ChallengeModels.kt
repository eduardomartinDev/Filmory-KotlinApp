package com.filmory.data.model

/**
 * Modelo de Desafio
 */
data class Challenge(
    val id: String,
    val title: String,
    val description: String,
    val category: ChallengeCategory,
    val difficulty: ChallengeDifficulty,
    val reward: Int, // Pontos ganhos
    val iconName: String = "star",
    val requirement: ChallengeRequirement,
    val isCompleted: Boolean = false,
    val progress: Int = 0, // Progresso atual
    val target: Int = 1 // Meta para completar
)

/**
 * Categorias de Desafios
 */
enum class ChallengeCategory {
    DISCOVERY, // Descoberta
    GENRES, // Gêneros
    AWARDS, // Premiações
    DIRECTORS, // Diretores
    LISTS, // Criação de Listas
    SOCIAL, // Interação com Amigos
    PROFILE, // Experiência do Usuário
    CATEGORIES, // Categorias de Filmes
    CREATIVE, // Atividades Criativas
    EXPLORATION, // Exploração
    NATIONAL, // Cinema Nacional
    COMPETITION, // Para Competição
    THEMATIC, // Temáticos
    SERIES // Séries
}

/**
 * Dificuldade do Desafio
 */
enum class ChallengeDifficulty {
    EASY,    // 10-20 pontos
    MEDIUM,  // 30-50 pontos
    HARD,    // 60-100 pontos
    EXPERT   // 150+ pontos
}

/**
 * Requisito do Desafio
 */
sealed class ChallengeRequirement {
    // Adicionar filme com critério específico
    data class AddMovieWithCriteria(
        val minRating: Double? = null,
        val maxRating: Double? = null,
        val country: String? = null,
        val yearMin: Int? = null,
        val yearMax: Int? = null,
        val minDuration: Int? = null,
        val genre: String? = null,
        val award: String? = null,
        val director: String? = null,
        val isBlackAndWhite: Boolean? = null,
        val isSilent: Boolean? = null
    ) : ChallengeRequirement()
    
    // Adicionar análise/avaliação
    data class AddReview(val count: Int = 1) : ChallengeRequirement()
    
    // Criar lista
    data class CreateList(val count: Int = 1) : ChallengeRequirement()
    
    // Adicionar filmes a uma lista
    data class AddToList(val count: Int) : ChallengeRequirement()
    
    // Favoritar filmes
    data class FavoriteMovies(val count: Int) : ChallengeRequirement()
    
    // Curtir análises de amigos
    data class LikeReviews(val count: Int) : ChallengeRequirement()
    
    // Receber curtidas
    data class ReceiveLikes(val count: Int) : ChallengeRequirement()
    
    // Comentar
    data class CommentOnMovie(val count: Int = 1) : ChallengeRequirement()
    
    // Atualizar perfil
    object UpdateProfile : ChallengeRequirement()
    
    // Compartilhar lista
    object ShareList : ChallengeRequirement()
    
    // Usar sorteador
    data class UseDraw(val count: Int = 1) : ChallengeRequirement()
    
    // Adicionar série com critério
    data class AddSeriesWithCriteria(
        val minRating: Double? = null,
        val maxRating: Double? = null,
        val country: String? = null,
        val genre: String? = null,
        val minSeasons: Int? = null,
        val maxSeasons: Int? = null,
        val award: String? = null
    ) : ChallengeRequirement()
}

/**
 * Repositório de todos os desafios do app
 */
object ChallengesRepository {
    
    fun getAllChallenges(): List<Challenge> = listOf(
        // ========== 1 - DESCOBERTA (10 desafios) ==========
        Challenge(
            id = "disc_01",
            title = "Crítico Tolerante",
            description = "Adicione um filme com menos de 6.0 de nota no TMDB",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(maxRating = 6.0)
        ),
        Challenge(
            id = "disc_02",
            title = "Hollywood",
            description = "Adicione um filme Americano",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "US")
        ),
        Challenge(
            id = "disc_03",
            title = "Analista",
            description = "Adicione uma análise sobre qualquer filme",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddReview(1)
        ),
        Challenge(
            id = "disc_04",
            title = "Cannes",
            description = "Adicione um filme vencedor de Cannes",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Cannes")
        ),
        Challenge(
            id = "disc_05",
            title = "Viagem no Tempo",
            description = "Adicione um filme do seu ano de nascimento",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria()
        ),
        Challenge(
            id = "disc_06",
            title = "Cinéfilo Europeu",
            description = "Adicione um filme Europeu",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "EU")
        ),
        Challenge(
            id = "disc_07",
            title = "Cinema Verde e Amarelo",
            description = "Adicione um filme Brasileiro",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR")
        ),
        Challenge(
            id = "disc_08",
            title = "Maratonista Extremo",
            description = "Adicione um filme com mais de 180 minutos",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(minDuration = 180)
        ),
        Challenge(
            id = "disc_09",
            title = "Era do Silêncio",
            description = "Adicione um filme mudo",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.HARD,
            reward = 40,
            requirement = ChallengeRequirement.AddMovieWithCriteria(isSilent = true)
        ),
        Challenge(
            id = "disc_10",
            title = "Clássico P&B",
            description = "Adicione um filme em preto e branco",
            category = ChallengeCategory.DISCOVERY,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(isBlackAndWhite = true)
        ),
        
        // ========== 2 - GÊNEROS (10 desafios) ==========
        Challenge(
            id = "genre_01",
            title = "Noites de Terror",
            description = "Adicione um terror clássico",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Horror")
        ),
        Challenge(
            id = "genre_02",
            title = "Amor e Risadas",
            description = "Adicione uma comédia romântica",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Romance")
        ),
        Challenge(
            id = "genre_03",
            title = "Mente Perturbada",
            description = "Adicione um suspense psicológico",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Thriller")
        ),
        Challenge(
            id = "genre_04",
            title = "Magia Animada",
            description = "Adicione uma animação vencedora do Oscar",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Animation", award = "Oscar")
        ),
        Challenge(
            id = "genre_05",
            title = "Cante Comigo",
            description = "Adicione um musical",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Musical")
        ),
        Challenge(
            id = "genre_06",
            title = "História Real",
            description = "Adicione um drama baseado em fatos reais",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Drama")
        ),
        Challenge(
            id = "genre_07",
            title = "Retro Futurista",
            description = "Adicione um sci-fi dos anos 80",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Science Fiction", yearMin = 1980, yearMax = 1989)
        ),
        Challenge(
            id = "genre_08",
            title = "Velho Oeste",
            description = "Adicione um filme de faroeste",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Western")
        ),
        Challenge(
            id = "genre_09",
            title = "Sombras da Cidade",
            description = "Adicione um filme noir",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.HARD,
            reward = 35,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Noir")
        ),
        Challenge(
            id = "genre_10",
            title = "Realidade Crua",
            description = "Adicione um documentário",
            category = ChallengeCategory.GENRES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Documentary")
        ),
        
        // ========== 3 - PREMIAÇÕES (10 desafios) ==========
        Challenge(
            id = "awards_01",
            title = "Oscar de Ouro",
            description = "Adicione um filme vencedor do Oscar de Melhor Filme",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Oscar")
        ),
        Challenge(
            id = "awards_02",
            title = "Palma de Ouro",
            description = "Adicione um vencedor da Palma de Ouro em Cannes",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Cannes")
        ),
        Challenge(
            id = "awards_03",
            title = "Leão de Ouro",
            description = "Adicione um vencedor do Festival de Veneza",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Venice")
        ),
        Challenge(
            id = "awards_04",
            title = "Urso de Ouro",
            description = "Adicione um vencedor do Festival de Berlim",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Berlin")
        ),
        Challenge(
            id = "awards_05",
            title = "Globo de Ouro",
            description = "Adicione um vencedor do Globo de Ouro",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Golden Globe")
        ),
        Challenge(
            id = "awards_06",
            title = "BAFTA",
            description = "Adicione um vencedor do BAFTA",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "BAFTA")
        ),
        Challenge(
            id = "awards_07",
            title = "Sundance",
            description = "Adicione um filme premiado em Sundance",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Sundance")
        ),
        Challenge(
            id = "awards_08",
            title = "Colecionador de Prêmios",
            description = "Adicione 5 filmes premiados",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Any"),
            target = 5
        ),
        Challenge(
            id = "awards_09",
            title = "Caçador de Troféus",
            description = "Adicione 10 filmes premiados",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.HARD,
            reward = 60,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Any"),
            target = 10
        ),
        Challenge(
            id = "awards_10",
            title = "Mestre dos Premiados",
            description = "Adicione 20 filmes premiados",
            category = ChallengeCategory.AWARDS,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 100,
            requirement = ChallengeRequirement.AddMovieWithCriteria(award = "Any"),
            target = 20
        ),
        
        // ========== 4 - DIRETORES (10 desafios) ==========
        Challenge(
            id = "directors_01",
            title = "Fã de Spielberg",
            description = "Adicione um filme de Steven Spielberg",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Steven Spielberg")
        ),
        Challenge(
            id = "directors_02",
            title = "Hitchcock Forever",
            description = "Adicione um filme de Alfred Hitchcock",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Alfred Hitchcock")
        ),
        Challenge(
            id = "directors_03",
            title = "Nolan Fan",
            description = "Adicione um filme de Christopher Nolan",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Christopher Nolan")
        ),
        Challenge(
            id = "directors_04",
            title = "Tarantino Style",
            description = "Adicione um filme de Quentin Tarantino",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Quentin Tarantino")
        ),
        Challenge(
            id = "directors_05",
            title = "Kubrick Vision",
            description = "Adicione um filme de Stanley Kubrick",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Stanley Kubrick")
        ),
        Challenge(
            id = "directors_06",
            title = "Scorsese Master",
            description = "Adicione um filme de Martin Scorsese",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Martin Scorsese")
        ),
        Challenge(
            id = "directors_07",
            title = "Coppola Classic",
            description = "Adicione um filme de Francis Ford Coppola",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "Francis Ford Coppola")
        ),
        Challenge(
            id = "directors_08",
            title = "Fincher Dark",
            description = "Adicione um filme de David Fincher",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(director = "David Fincher")
        ),
        Challenge(
            id = "directors_09",
            title = "Diversidade de Autores",
            description = "Adicione filmes de 5 diretores diferentes",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 35,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 5
        ),
        Challenge(
            id = "directors_10",
            title = "Cinéfilo de Autores",
            description = "Adicione filmes de 10 diretores diferentes",
            category = ChallengeCategory.DIRECTORS,
            difficulty = ChallengeDifficulty.HARD,
            reward = 60,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 10
        ),
        
        // ========== 5 - CRIAÇÃO DE LISTAS (10 desafios) ==========
        Challenge(
            id = "list_01",
            title = "Primeiros Passos",
            description = "Adicione 3 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddToList(3),
            target = 3
        ),
        Challenge(
            id = "list_02",
            title = "Organizador",
            description = "Crie uma lista para compartilhar com amigos",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.CreateList(1)
        ),
        Challenge(
            id = "list_03",
            title = "Colecionador Iniciante",
            description = "Adicione 5 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddToList(5),
            target = 5
        ),
        Challenge(
            id = "list_04",
            title = "Curador Amador",
            description = "Adicione 10 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddToList(10),
            target = 10
        ),
        Challenge(
            id = "list_05",
            title = "Colecionador Dedicado",
            description = "Adicione 20 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.AddToList(20),
            target = 20
        ),
        Challenge(
            id = "list_06",
            title = "Curador Profissional",
            description = "Adicione 50 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.HARD,
            reward = 80,
            requirement = ChallengeRequirement.AddToList(50),
            target = 50
        ),
        Challenge(
            id = "list_07",
            title = "Mestre da Curadoria",
            description = "Adicione 100 filmes em uma lista",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 150,
            requirement = ChallengeRequirement.AddToList(100),
            target = 100
        ),
        Challenge(
            id = "list_08",
            title = "Multi-Listas",
            description = "Crie 3 listas diferentes",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.CreateList(3),
            target = 3
        ),
        Challenge(
            id = "list_09",
            title = "Organizador Expert",
            description = "Crie 5 listas diferentes",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.HARD,
            reward = 50,
            requirement = ChallengeRequirement.CreateList(5),
            target = 5
        ),
        Challenge(
            id = "list_10",
            title = "Compartilhador",
            description = "Compartilhe uma lista com amigos",
            category = ChallengeCategory.LISTS,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.ShareList
        ),
        
        // ========== 6 - INTERAÇÃO SOCIAL (10 desafios) ==========
        Challenge(
            id = "social_01",
            title = "Apoiador",
            description = "Curta uma análise de um amigo",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.LikeReviews(1)
        ),
        Challenge(
            id = "social_02",
            title = "Conversador",
            description = "Comente em um filme que um amigo adicionou",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.CommentOnMovie(1)
        ),
        Challenge(
            id = "social_03",
            title = "Influenciador Iniciante",
            description = "Tenha 5 curtidas em análises",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.ReceiveLikes(5),
            target = 5
        ),
        Challenge(
            id = "social_04",
            title = "Crítico Popular",
            description = "Tenha 20 curtidas em análises",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.ReceiveLikes(20),
            target = 20
        ),
        Challenge(
            id = "social_05",
            title = "Influenciador",
            description = "Tenha 50 curtidas em análises",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.HARD,
            reward = 70,
            requirement = ChallengeRequirement.ReceiveLikes(50),
            target = 50
        ),
        Challenge(
            id = "social_06",
            title = "Celebridade do Cinema",
            description = "Tenha 100 curtidas em análises",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 120,
            requirement = ChallengeRequirement.ReceiveLikes(100),
            target = 100
        ),
        Challenge(
            id = "social_07",
            title = "Engajador Ativo",
            description = "Curta 10 análises de amigos",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.LikeReviews(10),
            target = 10
        ),
        Challenge(
            id = "social_08",
            title = "Super Engajador",
            description = "Curta 25 análises de amigos",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.HARD,
            reward = 40,
            requirement = ChallengeRequirement.LikeReviews(25),
            target = 25
        ),
        Challenge(
            id = "social_09",
            title = "Comentarista Ativo",
            description = "Faça 5 comentários em filmes",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.CommentOnMovie(5),
            target = 5
        ),
        Challenge(
            id = "social_10",
            title = "Discussão Saudável",
            description = "Faça 10 comentários em filmes",
            category = ChallengeCategory.SOCIAL,
            difficulty = ChallengeDifficulty.HARD,
            reward = 50,
            requirement = ChallengeRequirement.CommentOnMovie(10),
            target = 10
        ),
        
        // ========== 7 - PERFIL (10 desafios) ==========
        Challenge(
            id = "profile_01",
            title = "Identidade Visual",
            description = "Atualize sua foto de perfil",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.UpdateProfile
        ),
        Challenge(
            id = "profile_02",
            title = "Favoritos Definidos",
            description = "Marque 5 filmes como favoritos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.FavoriteMovies(5),
            target = 5
        ),
        Challenge(
            id = "profile_03",
            title = "Coleção de Favoritos",
            description = "Marque 10 filmes como favoritos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.FavoriteMovies(10),
            target = 10
        ),
        Challenge(
            id = "profile_04",
            title = "Hall da Fama",
            description = "Marque 20 filmes como favoritos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.HARD,
            reward = 40,
            requirement = ChallengeRequirement.FavoriteMovies(20),
            target = 20
        ),
        Challenge(
            id = "profile_05",
            title = "Primeiros Passos",
            description = "Complete seu perfil com bio",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.UpdateProfile
        ),
        Challenge(
            id = "profile_06",
            title = "Explorador Diário",
            description = "Use o app por 7 dias seguidos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.UseDraw(7),
            target = 7
        ),
        Challenge(
            id = "profile_07",
            title = "Usuário Dedicado",
            description = "Use o app por 30 dias seguidos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.HARD,
            reward = 60,
            requirement = ChallengeRequirement.UseDraw(30),
            target = 30
        ),
        Challenge(
            id = "profile_08",
            title = "Veterano",
            description = "Use o app por 100 dias seguidos",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 150,
            requirement = ChallengeRequirement.UseDraw(100),
            target = 100
        ),
        Challenge(
            id = "profile_09",
            title = "Primeira Avaliação",
            description = "Faça sua primeira avaliação",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddReview(1)
        ),
        Challenge(
            id = "profile_10",
            title = "Personalização Completa",
            description = "Customize completamente seu perfil",
            category = ChallengeCategory.PROFILE,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.UpdateProfile
        ),
        
        // ========== 8 - CATEGORIAS (10 desafios) ==========
        Challenge(
            id = "categories_01",
            title = "Diversidade de Gêneros",
            description = "Adicione filmes de 5 gêneros diferentes",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 5
        ),
        Challenge(
            id = "categories_02",
            title = "Explorador de Gêneros",
            description = "Adicione filmes de 10 gêneros diferentes",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.HARD,
            reward = 50,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 10
        ),
        Challenge(
            id = "categories_03",
            title = "Ação Explosiva",
            description = "Adicione 5 filmes de ação",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Action"),
            target = 5
        ),
        Challenge(
            id = "categories_04",
            title = "Risos Garantidos",
            description = "Adicione 5 comédias",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Comedy"),
            target = 5
        ),
        Challenge(
            id = "categories_05",
            title = "Drama Intenso",
            description = "Adicione 5 dramas",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Drama"),
            target = 5
        ),
        Challenge(
            id = "categories_06",
            title = "Aventura Épica",
            description = "Adicione 5 filmes de aventura",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Adventure"),
            target = 5
        ),
        Challenge(
            id = "categories_07",
            title = "Mistérios Resolvidos",
            description = "Adicione 5 filmes de mistério",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Mystery"),
            target = 5
        ),
        Challenge(
            id = "categories_08",
            title = "Universos Fantásticos",
            description = "Adicione 5 filmes de fantasia",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Fantasy"),
            target = 5
        ),
        Challenge(
            id = "categories_09",
            title = "Guerra e Conflito",
            description = "Adicione 3 filmes de guerra",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "War"),
            target = 3
        ),
        Challenge(
            id = "categories_10",
            title = "Família Reunida",
            description = "Adicione 5 filmes familiares",
            category = ChallengeCategory.CATEGORIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Family"),
            target = 5
        ),
        
        // ========== 9 - ATIVIDADES CRIATIVAS (10 desafios) ==========
        Challenge(
            id = "creative_01",
            title = "Crítico Iniciante",
            description = "Faça 10 análises",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddReview(10),
            target = 10
        ),
        Challenge(
            id = "creative_02",
            title = "Crítico Experiente",
            description = "Faça 20 análises",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.HARD,
            reward = 50,
            requirement = ChallengeRequirement.AddReview(20),
            target = 20
        ),
        Challenge(
            id = "creative_03",
            title = "Crítico Profissional",
            description = "Faça 30 análises",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 80,
            requirement = ChallengeRequirement.AddReview(30),
            target = 30
        ),
        Challenge(
            id = "creative_04",
            title = "Primeira Análise",
            description = "Escreva sua primeira análise",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddReview(1)
        ),
        Challenge(
            id = "creative_05",
            title = "Analista Dedicado",
            description = "Faça 5 análises detalhadas",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddReview(5),
            target = 5
        ),
        Challenge(
            id = "creative_06",
            title = "Curador Criativo",
            description = "Crie uma lista temática criativa",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.CreateList(1)
        ),
        Challenge(
            id = "creative_07",
            title = "Crítico Detalhista",
            description = "Escreva análises para diferentes gêneros",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.HARD,
            reward = 40,
            requirement = ChallengeRequirement.AddReview(15),
            target = 15
        ),
        Challenge(
            id = "creative_08",
            title = "Compartilhador de Opinião",
            description = "Compartilhe 3 análises",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.ShareList
        ),
        Challenge(
            id = "creative_09",
            title = "Mestre dos Comentários",
            description = "Faça 50 análises completas",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 120,
            requirement = ChallengeRequirement.AddReview(50),
            target = 50
        ),
        Challenge(
            id = "creative_10",
            title = "Lendário",
            description = "Faça 100 análises",
            category = ChallengeCategory.CREATIVE,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 200,
            requirement = ChallengeRequirement.AddReview(100),
            target = 100
        ),
        
        // ========== 10 - EXPLORAÇÃO (10 desafios) ==========
        Challenge(
            id = "exploration_01",
            title = "Cinema Asiático",
            description = "Adicione um filme asiático",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "Asia")
        ),
        Challenge(
            id = "exploration_02",
            title = "África no Cinema",
            description = "Adicione um filme africano",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "Africa")
        ),
        Challenge(
            id = "exploration_03",
            title = "América Latina",
            description = "Adicione um filme latino-americano",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "Latin America")
        ),
        Challenge(
            id = "exploration_04",
            title = "Cinema Francês",
            description = "Adicione um filme francês",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "FR")
        ),
        Challenge(
            id = "exploration_05",
            title = "Cinema Britânico",
            description = "Adicione um filme britânico",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "GB")
        ),
        Challenge(
            id = "exploration_06",
            title = "Cinema Japonês",
            description = "Adicione um filme japonês",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "JP")
        ),
        Challenge(
            id = "exploration_07",
            title = "Cinema Coreano",
            description = "Adicione um filme coreano",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 20,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "KR")
        ),
        Challenge(
            id = "exploration_08",
            title = "Globetrotter",
            description = "Adicione filmes de 10 países diferentes",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.HARD,
            reward = 60,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 10
        ),
        Challenge(
            id = "exploration_09",
            title = "Cinema Mundial",
            description = "Adicione filmes de 20 países diferentes",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 100,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 20
        ),
        Challenge(
            id = "exploration_10",
            title = "Cinema Indie",
            description = "Adicione 5 filmes independentes",
            category = ChallengeCategory.EXPLORATION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 5
        ),
        
        // ========== 11 - CINEMA NACIONAL (10 desafios) ==========
        Challenge(
            id = "national_01",
            title = "Orgulho Nacional",
            description = "Adicione seu primeiro filme brasileiro",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR")
        ),
        Challenge(
            id = "national_02",
            title = "Cinéfilo Brasileiro",
            description = "Adicione 5 filmes brasileiros",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR"),
            target = 5
        ),
        Challenge(
            id = "national_03",
            title = "Apoiador do Cinema Nacional",
            description = "Adicione 10 filmes brasileiros",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR"),
            target = 10
        ),
        Challenge(
            id = "national_04",
            title = "Expert em Cinema Brasileiro",
            description = "Adicione 20 filmes brasileiros",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.HARD,
            reward = 70,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR"),
            target = 20
        ),
        Challenge(
            id = "national_05",
            title = "Cinema Novo",
            description = "Adicione um filme do Cinema Novo brasileiro",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR", yearMin = 1960, yearMax = 1970)
        ),
        Challenge(
            id = "national_06",
            title = "Clássico Brasileiro",
            description = "Adicione um filme brasileiro clássico (antes de 1990)",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR", yearMax = 1990)
        ),
        Challenge(
            id = "national_07",
            title = "Cinema Contemporâneo",
            description = "Adicione um filme brasileiro recente (últimos 5 anos)",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR", yearMin = 2020)
        ),
        Challenge(
            id = "national_08",
            title = "Premiado Nacional",
            description = "Adicione um filme brasileiro premiado",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR", award = "Any")
        ),
        Challenge(
            id = "national_09",
            title = "Grande Sertão",
            description = "Adicione 3 filmes brasileiros de diferentes décadas",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.HARD,
            reward = 50,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR"),
            target = 3
        ),
        Challenge(
            id = "national_10",
            title = "Embaixador do Cinema BR",
            description = "Adicione 50 filmes brasileiros",
            category = ChallengeCategory.NATIONAL,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 150,
            requirement = ChallengeRequirement.AddMovieWithCriteria(country = "BR"),
            target = 50
        ),
        
        // ========== 12 - COMPETIÇÃO (10 desafios) ==========
        Challenge(
            id = "competition_01",
            title = "Desafio Sorteio",
            description = "Use o sorteador 5 vezes",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.UseDraw(5),
            target = 5
        ),
        Challenge(
            id = "competition_02",
            title = "Viciado em Sorteio",
            description = "Use o sorteador 20 vezes",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.UseDraw(20),
            target = 20
        ),
        Challenge(
            id = "competition_03",
            title = "Maratona de Filmes",
            description = "Adicione 50 filmes",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.HARD,
            reward = 70,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 50
        ),
        Challenge(
            id = "competition_04",
            title = "Colecionador Épico",
            description = "Adicione 100 filmes",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 120,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 100
        ),
        Challenge(
            id = "competition_05",
            title = "Lendário",
            description = "Adicione 200 filmes",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 200,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 200
        ),
        Challenge(
            id = "competition_06",
            title = "Speed Runner",
            description = "Complete 10 desafios em um dia",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.HARD,
            reward = 80,
            requirement = ChallengeRequirement.AddReview(10),
            target = 10
        ),
        Challenge(
            id = "competition_07",
            title = "Perfeccionista",
            description = "Complete todos desafios de uma categoria",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 150,
            requirement = ChallengeRequirement.AddMovieWithCriteria()
        ),
        Challenge(
            id = "competition_08",
            title = "Top 1",
            description = "Seja o usuário com mais pontos do dia",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 100,
            requirement = ChallengeRequirement.AddReview(1)
        ),
        Challenge(
            id = "competition_09",
            title = "Sequência Perfeita",
            description = "Complete 5 desafios seguidos sem falhar",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.AddReview(5),
            target = 5
        ),
        Challenge(
            id = "competition_10",
            title = "Mestre Absoluto",
            description = "Complete 100 desafios no total",
            category = ChallengeCategory.COMPETITION,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 250,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 100
        ),
        
        // ========== 13 - TEMÁTICOS (10 desafios) ==========
        Challenge(
            id = "thematic_01",
            title = "Natal no Cinema",
            description = "Adicione um filme de Natal",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria()
        ),
        Challenge(
            id = "thematic_02",
            title = "Halloween Assustador",
            description = "Adicione um filme de Halloween/terror",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Horror")
        ),
        Challenge(
            id = "thematic_03",
            title = "Amor no Ar",
            description = "Adicione um filme romântico no Dia dos Namorados",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Romance")
        ),
        Challenge(
            id = "thematic_04",
            title = "Super-Heróis",
            description = "Adicione 5 filmes de super-heróis",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.EASY,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 5
        ),
        Challenge(
            id = "thematic_05",
            title = "Viagem no Tempo",
            description = "Adicione 3 filmes sobre viagem no tempo",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Science Fiction"),
            target = 3
        ),
        Challenge(
            id = "thematic_06",
            title = "Apocalipse",
            description = "Adicione 3 filmes apocalípticos/pós-apocalípticos",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 3
        ),
        Challenge(
            id = "thematic_07",
            title = "Esportes em Foco",
            description = "Adicione 3 filmes sobre esportes",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 3
        ),
        Challenge(
            id = "thematic_08",
            title = "Baseado em Livros",
            description = "Adicione 5 adaptações literárias",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 35,
            requirement = ChallengeRequirement.AddMovieWithCriteria(),
            target = 5
        ),
        Challenge(
            id = "thematic_09",
            title = "Crime e Investigação",
            description = "Adicione 5 filmes de crime/detetive",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.EASY,
            reward = 25,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "Crime"),
            target = 5
        ),
        Challenge(
            id = "thematic_10",
            title = "Histórias de Guerra",
            description = "Adicione 5 filmes de guerra",
            category = ChallengeCategory.THEMATIC,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddMovieWithCriteria(genre = "War"),
            target = 5
        ),
        
        // ========== 14 - SÉRIES (10 desafios) ==========
        Challenge(
            id = "series_01",
            title = "Explorador de Séries",
            description = "Adicione uma série premiada com Emmy",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 25,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(award = "Emmy")
        ),
        Challenge(
            id = "series_02",
            title = "Nostálgico",
            description = "Adicione uma série lançada há mais de 20 anos",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 30,
            requirement = ChallengeRequirement.AddSeriesWithCriteria()
        ),
        Challenge(
            id = "series_03",
            title = "Patriota das Séries",
            description = "Adicione uma série brasileira",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 15,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(country = "BR")
        ),
        Challenge(
            id = "series_04",
            title = "Favorito Serial",
            description = "Marque uma série como favorita",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.FavoriteMovies(1)
        ),
        Challenge(
            id = "series_05",
            title = "Maratonista de Séries",
            description = "Adicione uma série com mais de 5 temporadas",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 35,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(minSeasons = 5)
        ),
        Challenge(
            id = "series_06",
            title = "Primeira Série",
            description = "Adicione sua primeira série",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 10,
            requirement = ChallengeRequirement.AddSeriesWithCriteria()
        ),
        Challenge(
            id = "series_07",
            title = "Colecionador de Séries",
            description = "Adicione 10 séries",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.MEDIUM,
            reward = 40,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(),
            target = 10
        ),
        Challenge(
            id = "series_08",
            title = "Viciado em Séries",
            description = "Adicione 25 séries",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.HARD,
            reward = 70,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(),
            target = 25
        ),
        Challenge(
            id = "series_09",
            title = "Série de Sucesso",
            description = "Adicione uma série com nota acima de 8.0",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.EASY,
            reward = 20,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(minRating = 8.0)
        ),
        Challenge(
            id = "series_10",
            title = "Expert em Séries",
            description = "Adicione 50 séries",
            category = ChallengeCategory.SERIES,
            difficulty = ChallengeDifficulty.EXPERT,
            reward = 120,
            requirement = ChallengeRequirement.AddSeriesWithCriteria(),
            target = 50
        )
    )
}
