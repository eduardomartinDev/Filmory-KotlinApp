package com.filmory.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.filmory.presentation.auth.LoginScreen
import com.filmory.presentation.auth.SignUpScreen
import com.filmory.presentation.calendar.CalendarScreen
import com.filmory.presentation.challenges.ChallengesScreen
import com.filmory.presentation.draw.DrawScreen
import com.filmory.presentation.draw.MovieDrawScreen
import com.filmory.presentation.draw.TVShowDrawScreen
import com.filmory.presentation.home.HomeScreen
import com.filmory.presentation.list.CreateListScreen
import com.filmory.presentation.list.AddWatchedEntryScreen
import com.filmory.presentation.list.MyListScreen
import com.filmory.presentation.list.MyListViewModel
import com.filmory.presentation.onboarding.OnboardingScreen
import com.filmory.presentation.profile.ProfileScreen
import com.filmory.presentation.profile.UserProfileScreen
import com.filmory.presentation.profile.EditProfileScreen
import com.filmory.presentation.rating.RatingScreen
import com.filmory.presentation.reviews.ReviewsScreen
import com.filmory.presentation.discover.DiscoverScreen
import com.filmory.data.model.MovieList
import com.filmory.data.model.Participant
import java.util.UUID

/**
 * Configuração de navegação principal do app
 */
@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String = Screen.Onboarding.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(300)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            )
        }
    ) {
        // ========== ONBOARDING & AUTH ==========
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route)
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route)
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.SignUp.route) {
            SignUpScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        // ========== MAIN APP ==========
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToMyList = {
                    navController.navigate(Screen.MyList.route)
                },
                onNavigateToDraw = {
                    navController.navigate(Screen.Draw.route)
                },
                onNavigateToChallenges = {
                    navController.navigate(Screen.Challenges.route)
                },
                onNavigateToCalendar = {
                    navController.navigate(Screen.Calendar.route)
                },
                onNavigateToReviews = {
                    navController.navigate(Screen.Reviews.route)
                },
                onNavigateToDiscover = {
                    navController.navigate(Screen.Discover.route)
                }
            )
        }

        composable(Screen.MyList.route) {
            MyListScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToRating = { mediaId, mediaType ->
                    navController.navigate(Screen.Rating.createRoute(mediaId, mediaType))
                },
                onNavigateToCreateList = {
                    navController.navigate(Screen.CreateList.route)
                }
            )
        }

        composable(Screen.Draw.route) {
            DrawScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.MovieDraw.route) {
            MovieDrawScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.TVShowDraw.route) {
            TVShowDrawScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Challenges.route) {
            ChallengesScreen()
        }

        composable(Screen.CreateList.route) { backStackEntry ->
            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Screen.MyList.route)
            }
            val myListViewModel: MyListViewModel = hiltViewModel(parentEntry)
            
            CreateListScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onListCreated = { name, description, participants ->
                    val newList = MovieList(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        description = description ?: "",
                        participants = participants
                    )
                    myListViewModel.addList(newList)
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.AddWatchedEntry.route,
            arguments = listOf(
                navArgument("listId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val listId = backStackEntry.arguments?.getString("listId") ?: ""
            AddWatchedEntryScreen(
                listId = listId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onEntryAdded = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Calendar.route) {
            CalendarScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Reviews.route) {
            ReviewsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToCreateReview = {
                    navController.navigate(Screen.CreateReview.route)
                }
            )
        }

        composable(Screen.CreateReview.route) {
            com.filmory.presentation.reviews.CreateReviewScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onReviewCreated = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Discover.route) {
            DiscoverScreen(
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }

        composable(Screen.Favorites.route) {
            com.filmory.presentation.favorites.FavoritesScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToEditProfile = {
                    navController.navigate(Screen.EditProfile.route)
                },
                onNavigateToUserProfile = { userId ->
                    navController.navigate(Screen.UserProfile.createRoute(userId))
                }
            )
        }
        
        composable(
            route = Screen.UserProfile.route,
            arguments = listOf(
                navArgument("userId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            UserProfileScreen(
                userId = userId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.EditProfile.route) {
            EditProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // ========== RATING ==========
        composable(
            route = Screen.Rating.route,
            arguments = listOf(
                navArgument("mediaId") { type = NavType.IntType },
                navArgument("mediaType") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val mediaId = backStackEntry.arguments?.getInt("mediaId") ?: 0
            val mediaType = backStackEntry.arguments?.getString("mediaType") ?: ""
            
            RatingScreen(
                mediaId = mediaId,
                mediaType = mediaType,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

/**
 * Bottom Navigation Bar
 */
@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar(
        modifier = modifier
            .padding(horizontal = 0.dp)
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .shadow(
                elevation = 16.dp,
                spotColor = Color.Black.copy(alpha = 0.3f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ),
        containerColor = Color.Black,
        tonalElevation = 0.dp
    ) {
        bottomNavScreens.forEach { screen ->
            val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = getIconForScreen(screen),
                        contentDescription = screen.title,
                        modifier = Modifier.size(24.dp),
                        tint = if (selected) Color.Red else Color(0xFF666666)
                    )
                },
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.Red,
                    selectedTextColor = Color.Transparent,
                    indicatorColor = Color.Transparent,
                    unselectedIconColor = Color(0xFF666666),
                    unselectedTextColor = Color.Transparent
                )
            )
        }
    }
}

/**
 * Retorna o ícone apropriado para cada tela
 */
private fun getIconForScreen(screen: BottomNavScreen): ImageVector {
    return when (screen) {
        is BottomNavScreen.Home -> Icons.Default.Home
        is BottomNavScreen.MyList -> Icons.Default.List
        is BottomNavScreen.Challenges -> Icons.Default.Star
        is BottomNavScreen.Profile -> Icons.Default.Person
    }
}
