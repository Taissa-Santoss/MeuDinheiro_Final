package com.exemplo.meudinheiro.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.exemplo.meudinheiro.models.Resumo
import com.exemplo.meudinheiro.models.SuspendState
import com.exemplo.meudinheiro.viewmodels.ResumoPageViewModel
import kotlin.math.roundToInt

private val Verde = Color(0xFF1B7F5C)
private val Vermelho = Color(0xFFC62828)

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
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor  = MaterialTheme.colorScheme.onPrimary,
                ),
                actions = {
                    TextButton(
                        enabled = !isLoading,
                        onClick = { viewModel.download() }
                    ) {
                        Text("Atualizar")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (val state = state) {
            is SuspendState.Error -> Box(
                Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(state.message)
            }

            is SuspendState.Loading -> Box(
                Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

            is SuspendState.Success -> ResumoContent(
                resumo = state.data,
                onVerGastosClick = onVerGastosClick,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun ResumoContent(
    resumo: Resumo,
    onVerGastosClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val percentual = if (resumo.entrada > 0) {
        (resumo.totalGastos.toFloat() / resumo.entrada).coerceIn(0f, 1f)
    } else 0f
    val corProgresso = if (percentual > 0.8f) Vermelho else MaterialTheme.colorScheme.primary

    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            resumo.mes,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Saldo em destaque
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Column(Modifier.padding(24.dp)) {
                Text("Saldo disponível", style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(4.dp))
                Text(
                    "R$ ${resumo.saldo}",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Entrou e Saiu lado a lado
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ValorCard("Entrou", "R$ ${resumo.entrada}", Verde, Modifier.weight(1f))
            ValorCard("Saiu", "R$ ${resumo.totalGastos}", Vermelho, Modifier.weight(1f))
        }

        // Progresso da renda
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "${(percentual * 100).roundToInt()}% da renda gasta",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = { percentual },
                    modifier = Modifier.fillMaxWidth().height(10.dp),
                    color = corProgresso,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            }
        }

        Button(
            onClick = onVerGastosClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver gastos")
        }
    }
}

@Composable
private fun ValorCard(titulo: String, valor: String, cor: Color, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(
                titulo,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(4.dp))
            Text(
                valor,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = cor
            )
        }
    }
}