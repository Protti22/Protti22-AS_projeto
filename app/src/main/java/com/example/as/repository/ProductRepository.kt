package com.example.`as`.repository

import com.example.`as`.model.Product
import com.example.`as`.model.toDomain
import com.example.`as`.network.RetrofitClient

//Arthur: Repository que isola a camada de rede, valida o Response HTTP e aplica o Mapper
class ProductRepository {
    private val api = RetrofitClient.api

    suspend fun fetchProducts(): List<Product> {
        val response = api.getProducts(limit = 15)
        if (response.isSuccessful) {
            val body = response.body()
            return body?.products?.map { it.toDomain() } ?: emptyList()
        } else {
            throw Exception("Erro na requisição: ${response.code()}")
        }
    }
}