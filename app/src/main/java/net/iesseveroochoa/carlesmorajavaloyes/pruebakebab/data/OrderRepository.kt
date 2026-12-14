package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.data
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.BreadType.DURUM
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.BreadType.PITA
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.KebabOrder
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.MeatType.BEEF
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.MeatType.CHICKEN
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.MeatType.MIXED

/** Pedidos de ejemplo en memoria. Se usa directamente: `OrderRepository.getOrders()`. */
object OrderRepository {
    private val orders = listOf(
        KebabOrder(1, "Lucía", DURUM, CHICKEN, takeaway = true, ready = false),
        KebabOrder(2, "Marcos", PITA, BEEF, takeaway = false, ready = true),
        KebabOrder(3, "Aitana", PITA, MIXED, takeaway = false, ready = false),
        KebabOrder(4, "Hugo", DURUM, BEEF, takeaway = true, ready = true),
        KebabOrder(5, "Carmen", PITA, CHICKEN, takeaway = true, ready = false),
        KebabOrder(6, "Iker", DURUM, MIXED, takeaway = false, ready = true),
        KebabOrder(7, "Nerea", PITA, BEEF, takeaway = false, ready = false),
        KebabOrder(8, "Pau", DURUM, CHICKEN, takeaway = true, ready = false)
    )

    fun getOrders(): List<KebabOrder> = orders
}