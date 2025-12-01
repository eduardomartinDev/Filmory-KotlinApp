package com.filmory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.filmory.navigation.AppNavigation
import com.filmory.navigation.BottomNavigationBar
import com.filmory.navigation.Screen
import com.filmory.navigation.bottomNavScreens
import com.filmory.ui.theme.FilmoryTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * MainActivity - Ponto de entrada do aplicativo
 * Gerencia a navegação e o tema do app
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            FilmoryTheme {
                FilmoryApp()
            }
        }
    }
}

/**
 * Composable principal do app
 * Gerencia a navegação e a bottom bar
 */
@Composable
fun FilmoryApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Define em quais telas a bottom bar deve aparecer
    val showBottomBar = currentRoute in bottomNavScreens.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(
                    navController = navController,
                    modifier = Modifier
                        .padding(horizontal = 0.dp, vertical = 0.dp)
                        .height(125.dp)
                )
            }
        }
    ) { paddingValues ->
        AppNavigation(
            navController = navController,
            startDestination = Screen.Onboarding.route
        )
    }
}
