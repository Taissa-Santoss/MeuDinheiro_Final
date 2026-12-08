package com.exemplo.meudinheiro.jsonplaceholder

import kotlinx.serialization.Serializable
import com.exemplo.meudinheiro.models.Gasto as AppGasto
import com.exemplo.meudinheiro.models.Resumo as AppResumo

object JSONPlaceholder {
    const val URL_DADOS =
        "https://raw.githubusercontent.com/Taissa-Santoss/MeuDinheiro_Final/refs/heads/main/gastos.json"

    @Serializable
    data class Dados(
        val mes: String,
        val entrada: Int,
        val gastos: List<Gasto>,
    ) {
        fun toResumo(): AppResumo {
            var totalGastos = 0
            gastos.forEach { totalGastos += it.valor }
            return AppResumo(
                mes = mes,
                entrada = entrada,
                totalGastos = totalGastos,
                saldo = entrada - totalGastos
            )
        }
    }

    @Serializable
    data class Gasto(
        val id: Int,
        val categoria: String,
        val emoji: String,
        val valor: Int,
        val observacao: String? = null,
        val parcelas: Int? = null,
    ) {
        fun toGasto(): AppGasto {
            return AppGasto(
                id = id.toString(),
                categoria = categoria,
                emoji = emoji,
                valor = valor,
                observacao = observacao,
                parcelas = parcelas
            )
        }
    }
}
