package com.exemplo.meudinheiro.ui.composables

import com.exemplo.meudinheiro.models.Gasto
import java.util.Locale

fun textoPagamento(gasto: Gasto): String {
    val parcelas = gasto.parcelas
    if (parcelas == null || parcelas <= 1) return "À vista"
    val valorParcela = String.format(
        Locale.forLanguageTag("pt-BR"), "%.2f", gasto.valor.toDouble() / parcelas
    )
    return "${parcelas}x de R$ $valorParcela"
}