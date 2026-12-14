package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui

import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.data.OrderRepository
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.KebabOrder

data class KebabKioskUiState(
    val orders: List<KebabOrder> = OrderRepository.getOrders(),
    val filterPending: Boolean = false,
    val filterTakeaway: Boolean = false
) {
    val visibleOrders: List<KebabOrder>
        get() = orders.filter { order ->
            (!filterPending || !order.ready) && (!filterTakeaway || order.takeaway)
        }
}