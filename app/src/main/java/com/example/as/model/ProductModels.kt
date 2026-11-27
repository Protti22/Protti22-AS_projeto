package com.example.`as`.model

//Arthur: Modelo que vem direto do JSON da API
data class ProductResponse(
    val products: List<ProductDto>
)

data class ProductDto(
    val id: Int,
    val title: String?,
    val description: String?,
    val price: Double?,
    val rating: Double?,
    val brand: String?,
    val category: String?,
    val thumbnail: String?
)

//Arthur: Modelo limpo que o app vai usar nas telas
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val priceFormatted: String,
    val rating: String,
    val brand: String,
    val category: String,
    val imageUrl: String
)