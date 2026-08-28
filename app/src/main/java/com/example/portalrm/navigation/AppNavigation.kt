package com.example.portalrm.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.portalrm.ui.theme.character.CharacterDetailScreen
import com.example.portalrm.ui.theme.character.CharacterScreen
import com.example.portalrm.ui.theme.episode.EpisodeDetailScreen
import com.example.portalrm.ui.theme.episode.EpisodeScreen
import com.example.portalrm.ui.theme.location.LocationDetailScreen
import com.example.portalrm.ui.theme.location.LocationScreen
import com.example.portalrm.ui.theme.login.LoginScreen
import com.example.portalrm.ui.theme.portal.MyPortalScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Characters : Screen("characters")
    object Locations : Screen("locations")
    object Episodes : Screen("episodes")
    object MyPortal : Screen("my_portal")
    object CharacterDetail : Screen("character_detail/{id}") {
        fun createRoute(id: Int) = "character_detail/$id"
    }
    object LocationDetail : Screen("location_detail/{id}") {
        fun createRoute(id: Int) = "location_detail/$id"
    }
    object EpisodeDetail : Screen("episode_detail/{id}") {
        fun createRoute(id: Int) = "episode_detail/$id"
    }
}

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Characters.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Characters.route) {
            CharacterScreen(onCharacterClick = { id ->
                navController.navigate(Screen.CharacterDetail.createRoute(id))
            })
        }
        composable(Screen.Locations.route) {
            LocationScreen(onLocationClick = { id ->
                navController.navigate(Screen.LocationDetail.createRoute(id))
            })
        }
        composable(Screen.Episodes.route) {
            EpisodeScreen(onEpisodeClick = { id ->
                navController.navigate(Screen.EpisodeDetail.createRoute(id))
            })
        }
        composable(Screen.MyPortal.route) {
            MyPortalScreen(onLogout = {
                navController.navigate(Screen.Login.route) {
                    popUpTo(0)
                }
            })
        }
        composable(
            route = Screen.CharacterDetail.route,
            arguments = listOf(navArgument("id") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            CharacterDetailScreen(characterId = id)
        }
        composable(
            route = Screen.LocationDetail.route,
            arguments = listOf(navArgument("id") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            LocationDetailScreen(locationId = id)
        }
        composable(
            route = Screen.EpisodeDetail.route,
            arguments = listOf(navArgument("id") { type = androidx.navigation.NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            EpisodeDetailScreen(episodeId = id)
        }
    }
}
