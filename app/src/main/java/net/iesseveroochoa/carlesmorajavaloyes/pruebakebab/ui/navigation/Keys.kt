package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object OrderList : NavKey

@Serializable
data class OrderDetail(val pedidoId: Int) : NavKey