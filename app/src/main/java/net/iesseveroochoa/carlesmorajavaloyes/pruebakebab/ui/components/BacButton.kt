package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.R

@Composable
fun BackButton(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            painter = painterResource(R.drawable.baseline_arrow_back_24),
            contentDescription = stringResource(R.string.back)
        )
    }
}