package com.filmory.navigation

/**
 * Define todas as rotas de navegação do app
 * Usando sealed class para type-safety
 */
sealed class Screen(val route: String) {
    
    // ========== ONBOARDING & AUTH ==========
    data object Onboarding : Screen("onboarding")
    data object Login : Screen("login")
    data object SignUp : Screen("signup")
    
    // ========== MAIN APP ==========
    data object Home : Screen("home")
    data object MyList : Screen("my_list")
    data object Draw : Screen("draw") // Tela unificada de sorteio
    data object MovieDraw : Screen("movie_draw") // Deprecated
    data object TVShowDraw : Screen("tv_show_draw") // Deprecated
    data object Challenges : Screen("challenges")
    data object Calendar : Screen("calendar")
    data object Profile : Screen("profile")
    data object UserProfile : Screen("user_profile/{userId}") {
        fun createRoute(userId: String) = "user_profile/$userId"
    }
    data object Reviews : Screen("reviews") // Análises
    data object CreateReview : Screen("create_review") // Criar Análise
    data object Discover : Screen("discover") // Sobre/Descobrir
    data object Favorites : Screen("favorites") // Favoritos
    data object EditProfile : Screen("edit_profile") // Editar Perfil
    data object CreateList : Screen("create_list")
    data object AddWatchedEntry : Screen("add_watched_entry/{listId}") {
        fun createRoute(listId: String) = "add_watched_entry/$listId"
    }
    
    // ========== DETAILS ==========
    data object MovieDetails : Screen("movie_details/{movieId}") {
        fun createRoute(movieId: Int) = "movie_details/$movieId"
    }
    
    data object TVShowDetails : Screen("tv_show_details/{tvShowId}") {
        fun createRoute(tvShowId: Int) = "tv_show_details/$tvShowId"
    }
    
    data object Rating : Screen("rating/{mediaId}/{mediaType}") {
        fun createRoute(mediaId: Int, mediaType: String) = "rating/$mediaId/$mediaType"
    }
    
    // ========== SETTINGS ==========
    data object Settings : Screen("settings")
}

/**
 * Rotas para bottom navigation
 */
sealed class BottomNavScreen(
    val route: String,
    val title: String,
    val iconName: String // Nome do ícone para referência
) {
    data object Home : BottomNavScreen("home", "Início", "home")
    data object MyList : BottomNavScreen("my_list", "Minha Lista", "list")
    data object Challenges : BottomNavScreen("challenges", "Desafios", "trophy")
    data object Profile : BottomNavScreen("profile", "Perfil", "person")
}

/**
 * Lista de telas do bottom navigation
 */
val bottomNavScreens = listOf(
    BottomNavScreen.Home,
    BottomNavScreen.MyList,
    BottomNavScreen.Challenges,
    BottomNavScreen.Profile
)
