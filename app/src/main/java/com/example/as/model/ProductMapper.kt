package com.example.`as`.model

//Arthur: Mapper que converte o DTO bruto da API DummyJSON para o modelo limpo usado na interface
fun ProductDto.toDomain(): Product {
    return Product(
        //Arthur: Garante um ID válido caso venha nulo da resposta
        id = this.id ?: 0,
        //Arthur: Substitui campos nulos ou em branco por "Não informado", conforme exigido na AS
        name = this.title.takeUnless { it.isNullOrBlank() } ?: "Não informado",
        description = this.description.takeUnless { it.isNullOrBlank() } ?: "Não informado",
        priceFormatted = if (this.price != null) "US$ ${this.price}" else "Não informado",
        rating = this.rating?.toString() ?: "Não informado",
        brand = this.brand.takeUnless { it.isNullOrBlank() } ?: "Não informado",
        category = this.category.takeUnless { it.isNullOrBlank() } ?: "Não informado",
        //Arthur: Mantém vazio se não houver URL para que a UI exiba o ícone substituto no Coil
        imageUrl = this.thumbnail.orEmpty()
    )
}