package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model

import androidx.annotation.DrawableRes
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.R

enum class BreadType(val displayName: String, @param:DrawableRes val iconRes: Int) {
    PITA("Pita", R.drawable.pita),
    DURUM("Dürüm", R.drawable.durum)
}
