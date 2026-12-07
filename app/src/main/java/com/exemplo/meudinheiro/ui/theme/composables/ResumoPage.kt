package com.exemplo.meudinheiro.ui.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.exemplo.meudinheiro.models.SuspendState
import com.exemplo.meudinheiro.viewmodels.ResumoPageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumoPage(viewModel: ResumoPageViewModel, onVerGastosClick: () -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isLoading = state is SuspendState.Loading

    LaunchedEffect(Unit) {
        viewModel.download()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Meu Dinheiro") },
                actions = {
                    TextButton(
                        // enquanto está carregando, o botão fica cinza e não deixa clicar
                        enabled = !isLoading,
                        onClick = {
                            viewModel.download()
                        }
                    ) {
                        Text("Atualizar")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (val state = state) {
            is SuspendState.Error -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(state.message)
            }

            is SuspendState.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is SuspendState.Success -> Column(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Text(
                    state.data.mes,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )

                ElevatedCard(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 8.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Saldo disponível")
                        Text(
                            "R$ ${state.data.saldo}",
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }

                ElevatedCard(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 8.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Entrou")
                        Text(
                            "R$ ${state.data.entrada}",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                ElevatedCard(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 8.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Saiu")
                        Text(
                            "R$ ${state.data.totalGastos}",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                TextButton(
                    onClick = onVerGastosClick,
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {
                    Text("Ver gastos")
                }
            }
        }
    }
}
