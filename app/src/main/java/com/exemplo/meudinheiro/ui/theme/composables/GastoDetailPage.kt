package com.exemplo.meudinheiro.ui.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Badge
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.exemplo.meudinheiro.models.SuspendState
import com.exemplo.meudinheiro.viewmodels.GastoDetailPageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GastoDetailPage(viewModel: GastoDetailPageViewModel, gastoId: String) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(gastoId) {
        viewModel.downloadGastoDetail(gastoId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Detalhe do gasto") }
            )
        }
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when (val state = state) {
                is SuspendState.Error -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(state.message)
                }

                is SuspendState.Loading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

                is SuspendState.Success -> ElevatedCard(Modifier.padding(16.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Badge {
                            Text("Gasto #${state.data.id}")
                        }
                        Text(
                            "${state.data.emoji} ${state.data.categoria}",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("Valor: R$ ${state.data.valor}")

                        // Int? -> se vier nulo, o gasto foi à vista
                        Text(
                            if (state.data.parcelas != null) {
                                "Parcelas: ${state.data.parcelas}x"
                            } else {
                                "À vista"
                            }
                        )

                        // String? -> se vier nulo, mostra um texto padrão
                        Text(state.data.observacao ?: "Sem observação")
                    }
                }
            }
        }
    }
}
