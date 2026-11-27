package com.example.`as`

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.`as`.screens.ProductListScreen
import com.example.`as`.ui.theme.ASTheme
import com.example.`as`.viewmodel.CatalogViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ASTheme(darkTheme = true) {
                //Arthur: Instancia o ViewModel compartilhado e exibe a tela inicial de listagem
                val catalogViewModel: CatalogViewModel = viewModel()
                ProductListScreen(
                    viewModel = catalogViewModel,
                    onProductClick = { product ->
                    }
                )
            }
        }
    }
}