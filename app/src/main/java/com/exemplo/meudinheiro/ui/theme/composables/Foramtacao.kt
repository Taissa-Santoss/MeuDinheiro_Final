package com.exemplo.meudinheiro.ui.composables

import com.exemplo.meudinheiro.models.Gasto
import java.util.Locale

fun textoPagamento(gasto: Gasto): String {
    val parcelas = gasto.parcelas
    return if (parcelas == null || parcelas <= 1) {
        "À vista"
    } else {
        "${parcelas}x"
    }
}