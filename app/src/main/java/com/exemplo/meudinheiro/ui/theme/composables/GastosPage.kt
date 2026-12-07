package com.exemplo.meudinheiro.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.exemplo.meudinheiro.models.Gasto
import com.exemplo.meudinheiro.models.SuspendState
import com.exemplo.meudinheiro.viewmodels.GastosPageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GastosPage(viewModel: GastosPageViewModel, onGastoClick: (Gasto) -> Unit) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isLoading = state is SuspendState.Loading

    LaunchedEffect(Unit) {
        viewModel.download()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Gastos") },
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

            is SuspendState.Success -> if (state.data.isEmpty()) {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Nenhum gasto cadastrado")
                }
            } else {
                LazyColumn(
                    Modifier
                        .fillMaxWidth()
                        .padding(paddingValues = innerPadding)
                ) {
                    items(state.data, key = { it.id }) { gasto ->
                        GastoListTile(gasto) {
                            onGastoClick(gasto)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GastoListTile(gasto: Gasto, onClick: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp)
    ) {
        Text(
            "Gasto #${gasto.id}",
            style = MaterialTheme.typography.labelSmall
        )
        Text(
            "${gasto.emoji} ${gasto.categoria}",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
        Text("R$ ${gasto.valor}")

        HorizontalDivider(Modifier.padding(top = 16.dp))
    }
}
