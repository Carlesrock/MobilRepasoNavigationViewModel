package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model

/** Un pedido: un kebab para un cliente. `ready = false` → pendiente; `true` → listo. */
data class KebabOrder(
    val id: Int,
    val customer: String,
    val bread: BreadType,
    val meat: MeatType,
    val takeaway: Boolean,
    val ready: Boolean
)