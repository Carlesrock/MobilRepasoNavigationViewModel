package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.KebabKioskViewModel
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.components.BackButton
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.navigation.OrderDetail
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.navigation.OrderList
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.screens.OrderDetailScreen
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.screens.OrderListScreen
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.theme.PruebaKebabTheme

@StringRes
private fun titleFor(key: NavKey): Int = when (key) {
    is OrderList -> R.string.title_orders
    is OrderDetail -> R.string.title_order_detail
    else -> R.string.app_name
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KebabKioskApp(
    viewModel: KebabKioskViewModel = viewModel()
) {
    PruebaKebabTheme {
        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        val backStack = rememberNavBackStack(OrderList)

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(stringResource(titleFor(backStack.last())))
                    },
                    navigationIcon = {
                        if (backStack.size > 1) {
                            BackButton(
                                onClick = { backStack.removeLastOrNull() }
                            )
                        }
                    },
                )
            }
        ) { innerPadding ->
            NavDisplay(
                backStack = backStack,
                onBack = {
                    backStack.removeLastOrNull()
                },
                modifier = Modifier.padding(innerPadding),
                entryProvider = entryProvider {
                    entry<OrderList> {
                        OrderListScreen(
                            orders = uiState.visibleOrders,
                            showOnlyPending = uiState.filterPending,
                            onShowOnlyPendingChange = { viewModel.filtrarPending() },
                            onlyTakeaway = uiState.filterTakeaway,           // M4
                            onOnlyTakeawayChange = { viewModel.filtrarTakeaway() },     // M4
                            onOrderClick = { pedido -> backStack.add(OrderDetail(pedido.id)) },
                        )
                    }

                    entry<OrderDetail> { key ->
                        OrderDetailScreen(


                            order = uiState.orders.first { it.id == key.pedidoId },
                            onToggleReady = { pedido -> viewModel.toggleListo(pedido.id) }
                        )
                    }
                }
            )
        }
    }
}