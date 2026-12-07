package com.exemplo.meudinheiro.models

data class Gasto(
    val id: String,
    val categoria: String,
    val emoji: String,
    val valor: Int,
    val observacao: String?,
    val parcelas: Int?,
)
