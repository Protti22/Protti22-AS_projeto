package com.example.`as`.ui

object Routes {
    const val Lista = "lista"
    const val ProdutoIdArg = "produtoId"
    const val Detalhe = "detalhe/{$ProdutoIdArg}"

    fun detalhe(produtoId: Int): String = "detalhe/$produtoId"
}
