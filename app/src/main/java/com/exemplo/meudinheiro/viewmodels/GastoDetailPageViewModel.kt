package com.exemplo.meudinheiro.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.exemplo.meudinheiro.jsonplaceholder.JSONPlaceholder
import com.exemplo.meudinheiro.models.Gasto
import com.exemplo.meudinheiro.models.SuspendState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.net.URL

class GastoDetailPageViewModel : ViewModel() {
    private val _state = MutableStateFlow<SuspendState<Gasto>>(SuspendState.Loading)
    val state: StateFlow<SuspendState<Gasto>> = _state.asStateFlow()

    fun downloadGastoDetail(gastoId: String) {
        viewModelScope.launch {
            _state.value = SuspendState.Loading
            _state.value = try {
                SuspendState.Success(
                    data = fetchData(gastoId)
                )
            } catch (_: Exception) {
                SuspendState.Error(
                    message = "Não foi possível carregar o gasto com o id $gastoId"
                )
            }
        }
    }

    private suspend fun fetchData(gastoId: String): Gasto = withContext(Dispatchers.IO) {
        require(gastoId.toIntOrNull() != null) { "Invalid gastoId" }
        val jsonText = URL(JSONPlaceholder.URL_DADOS).readText()
        Json { ignoreUnknownKeys = true }
            .decodeFromString<JSONPlaceholder.Dados>(jsonText)
            .gastos
            .first { it.id == gastoId.toInt() }
            .toGasto()
    }
}
