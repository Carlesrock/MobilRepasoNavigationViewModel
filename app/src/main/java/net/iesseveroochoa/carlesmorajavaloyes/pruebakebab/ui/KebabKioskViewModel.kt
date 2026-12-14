package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.collections.map

class KebabKioskViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(KebabKioskUiState())

    val uiState: StateFlow<KebabKioskUiState> = _uiState.asStateFlow()

    fun toggleListo(pedidoId: Int) {
        _uiState.update { estado ->
            estado.copy(
                orders = estado.orders.map { pedido ->
                    if (pedido.id == pedidoId) {
                        pedido.copy(ready = !pedido.ready)
                    } else {
                        pedido
                    }
                }
            )
        }
    }

    fun filtrarPending() {
        _uiState.update { estado -> estado.copy(filterPending = !estado.filterPending) }
    }

    fun filtrarTakeaway() {
        _uiState.update { estado -> estado.copy(filterTakeaway = !estado.filterTakeaway) }
    }
}