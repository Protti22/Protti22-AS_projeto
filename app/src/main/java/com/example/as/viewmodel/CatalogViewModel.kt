package com.example.`as`.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.`as`.model.Product
import com.example.`as`.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

//Arthur: Data class imutável representando os estados da tela (carregamento, lista, erro)
data class CatalogUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val errorMessage: String? = null
)

//Arthur: ViewModel que gerencia o StateFlow e executa a busca de produtos via viewModelScope
class CatalogViewModel : ViewModel() {
    private val repository = ProductRepository()

    //Arthur: MutableStateFlow privado para alteração interna e StateFlow público para leitura na UI
    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        //Arthur: Dispara a consulta inicial uma única vez na criação do ViewModel
        loadProducts()
    }

    //Arthur: Busca os produtos no Repository tratando falhas de rede com try/catch
    fun loadProducts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val list = repository.fetchProducts()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        products = list,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Falha ao carregar produtos. Verifique sua conexão."
                    )
                }
            }
        }
    }

    //Arthur: Busca um produto específico na lista já carregada para exibir na tela de detalhes
    fun getProductById(id: Int): Product? {
        return _uiState.value.products.find { it.id == id }
    }
}