package com.example.apprecetas

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.apprecetas.ui.theme.AppRecetasTheme

class MainActivity : ComponentActivity() {

    private val authViewModel = AuthViewModel()
    private val recipeViewModel = RecipeViewModel()
    private val favoritesViewModel = FavoritesViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppRecetasTheme {
                Surface {
                    val navController = rememberNavController()

                    val pantallaInicial = "splash"

                    NavHost(
                        navController = navController,
                        startDestination = pantallaInicial
                    ) {
                        composable("splash") {
                            SplashScreen(
                                navController = navController,
                                authViewModel = authViewModel
                            )
                        }
                        composable("login") {
                            LoginScreen(navController, authViewModel)
                        }
                        composable("about") {
                            AboutScreen(navController)
                        }

                        composable("register") {
                            RegisterScreen(navController, authViewModel)
                        }

                        composable("home") {
                            HomeScreen(
                                navController = navController,
                                authViewModel = authViewModel,
                                recipeViewModel = recipeViewModel,
                                favoritesViewModel = favoritesViewModel,
                                onRecipeClick = { recipeId ->
                                    val encodedId = Uri.encode(recipeId)
                                    navController.navigate("recipeDetail/$encodedId")
                                }
                            )
                        }
                        composable("profile") {
                            ProfileScreen(
                                navController = navController,
                                authViewModel = authViewModel,
                                favoritesViewModel = favoritesViewModel,
                                recipeViewModel = recipeViewModel
                            )
                        }

                        composable(
                            route = "recipeDetail/{recipeId}",
                            arguments = listOf(navArgument("recipeId") { type = NavType.StringType }),
                            deepLinks = listOf(navDeepLink { uriPattern = "apprecetas://recipe/{recipeId}" })
                        ) { backStackEntry ->
                            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: ""
                            val estaAutenticado = authViewModel.usuarioActual() != null
                            
                            RecipeDetailScreen(
                                recipeId = recipeId,
                                recipeViewModel = recipeViewModel,
                                favoritesViewModel = favoritesViewModel,
                                estaAutenticado = estaAutenticado,
                                onBack = {
                                    if (navController.previousBackStackEntry != null) {
                                        navController.popBackStack()
                                    } else {
                                        navController.navigate("home") {
                                            popUpTo(0)
                                        }
                                    }
                                }
                            )
                        }

                        composable("savedRecipes") {
                            SavedRecipesScreen(
                                recipeViewModel = recipeViewModel,
                                favoritesViewModel = favoritesViewModel,
                                onRecipeClick = { recipeId ->
                                    val encodedId = Uri.encode(recipeId)
                                    navController.navigate("recipeDetail/$encodedId")
                                },
                                onBack = {
                                    navController.popBackStack()
                                }
                            )
                        }
                        composable("profile") {
                            ProfileScreen(
                                navController = navController,
                                authViewModel = authViewModel,
                                favoritesViewModel = favoritesViewModel,
                                recipeViewModel = recipeViewModel
                            )
                        }

                        composable("editProfile") {
                            EditProfileScreen(navController)
                        }
                    }
                }
            }
        }
    }
}