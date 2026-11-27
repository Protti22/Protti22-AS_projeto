package com.example.`as`.network

import com.example.`as`.model.ProductResponse
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

//Arthur: Interface do Retrofit declarando o endpoint com função suspend e wrapper Response
interface DummyApiService {
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int = 15): Response<ProductResponse>
}

//Arthur: Singleton responsável por instanciar o cliente Retrofit com a URL base e o Gson
object RetrofitClient {
    private const val BASE_URL = "https://dummyjson.com/"

    val api: DummyApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DummyApiService::class.java)
    }
}