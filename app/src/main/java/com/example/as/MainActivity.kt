package com.example.`as`

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.`as`.screens.ProductListScreen
import com.example.`as`.screens.ProductScreen
import com.example.`as`.ui.Routes
import com.example.`as`.ui.theme.ASTheme
import com.example.`as`.viewmodel.CatalogViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            ASTheme {
                CatalogNavigation()
            }
        }
    }
}

@Composable
private fun CatalogNavigation() {
    val navController = rememberNavController()
    val catalogViewModel: CatalogViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.Lista
    ) {
        composable(Routes.Lista) {
            ProductListScreen(
                viewModel = catalogViewModel,
                onProductClick = { product ->
                    navController.navigate(Routes.detalhe(product.id))
                }
            )
        }
        composable(
            route = Routes.Detalhe,
            arguments = listOf(navArgument(Routes.ProdutoIdArg) {
                type = NavType.IntType
            })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt(Routes.ProdutoIdArg)
                ?: return@composable
            ProductScreen(
                productId = productId,
                onVoltar = { navController.popBackStack() },
                viewModel = catalogViewModel
            )
        }
    }
}