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

class GastosPageViewModel : ViewModel() {
    private val _state = MutableStateFlow<SuspendState<List<Gasto>>>(SuspendState.Loading)
    val state: StateFlow<SuspendState<List<Gasto>>> = _state.asStateFlow()

    fun download() {
        viewModelScope.launch {
            _state.value = SuspendState.Loading
            _state.value = try {
                SuspendState.Success(
                    data = downloadGastos()
                )
            } catch (_: Exception) {
                SuspendState.Error(
                    message = "Não foi possível carregar a lista de gastos"
                )
            }
        }
    }

    private suspend fun downloadGastos(): List<Gasto> = withContext(Dispatchers.IO) {
        val jsonText = URL(JSONPlaceholder.URL_DADOS).readText()
        Json { ignoreUnknownKeys = true }
            .decodeFromString<JSONPlaceholder.Dados>(jsonText)
            .gastos
            .map { it.toGasto() }
    }
}
