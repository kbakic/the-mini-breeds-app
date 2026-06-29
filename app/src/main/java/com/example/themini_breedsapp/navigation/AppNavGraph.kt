package com.example.themini_breedsapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.themini_breedsapp.ui.detail.BreedDetailScreen
import com.example.themini_breedsapp.ui.list.BreedListScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            BreedListScreen(
                onBreedClick = { breedName ->
                    navController.navigate("detail/$breedName")
                }
            )
        }

        composable(
            route = "detail/{breedName}",
            arguments = listOf(navArgument("breedName") { type = NavType.StringType })
        ) { backStackEntry ->
            val breedName = backStackEntry.arguments?.getString("breedName") ?: ""

            BreedDetailScreen(
                breedName = breedName,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}