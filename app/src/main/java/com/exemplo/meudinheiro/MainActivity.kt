package com.exemplo.meudinheiro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.exemplo.meudinheiro.ui.composables.GastoDetailPage
import com.exemplo.meudinheiro.ui.composables.GastosPage
import com.exemplo.meudinheiro.ui.composables.ResumoPage
import com.exemplo.meudinheiro.ui.theme.theme.MeuDinheiroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            MeuDinheiroTheme {
                val backStack = remember { mutableStateListOf<Any>(AppRoute.Resumo) }
                NavDisplay(
                    backStack = backStack,
                    onBack = { backStack.removeLastOrNull() },
                    entryProvider = { key ->
                        when (key) {
                            is AppRoute.Resumo -> NavEntry(key) {
                                ResumoPage(viewModel()) {
                                    backStack.add(AppRoute.Gastos)
                                }
                            }

                            is AppRoute.Gastos -> NavEntry(key) {
                                GastosPage(viewModel()) { gasto ->
                                    backStack.add(AppRoute.GastoDetail(gasto.id))
                                }
                            }

                            is AppRoute.GastoDetail -> NavEntry(key) {
                                GastoDetailPage(viewModel(), key.id)
                            }

                            else -> NavEntry(key) {
                                Text("404: Rota não encontrada")
                            }
                        }
                    }
                )
            }
        }
    }
}

sealed class AppRoute {
    data object Resumo : AppRoute()
    data object Gastos : AppRoute()
    data class GastoDetail(val id: String) : AppRoute()
}
