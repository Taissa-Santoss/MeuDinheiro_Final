package com.exemplo.meudinheiro.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.exemplo.meudinheiro.jsonplaceholder.JSONPlaceholder
import com.exemplo.meudinheiro.models.Resumo
import com.exemplo.meudinheiro.models.SuspendState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.net.URL

class ResumoPageViewModel : ViewModel() {
    private val _state = MutableStateFlow<SuspendState<Resumo>>(SuspendState.Loading)
    val state: StateFlow<SuspendState<Resumo>> = _state.asStateFlow()

    fun download() {
        viewModelScope.launch {
            _state.value = SuspendState.Loading
            _state.value = try {
                SuspendState.Success(
                    data = downloadResumo()
                )
            } catch (_: Exception) {
                SuspendState.Error(
                    message = "Não foi possível carregar o resumo"
                )
            }
        }
    }

    private suspend fun downloadResumo(): Resumo = withContext(Dispatchers.IO) {
        val jsonText = URL(JSONPlaceholder.URL_DADOS).readText()
        Json { ignoreUnknownKeys = true }
            .decodeFromString<JSONPlaceholder.Dados>(jsonText)
            .toResumo()
    }
}
