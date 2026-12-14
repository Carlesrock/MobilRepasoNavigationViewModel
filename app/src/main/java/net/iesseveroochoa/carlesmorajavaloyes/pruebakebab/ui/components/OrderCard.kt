package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.R
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.KebabOrder

@Composable
fun OrderCard(order: KebabOrder, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val status = stringResource(if (order.ready) R.string.status_ready else R.string.status_pending)
    val statusBackground = if (order.ready) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val statusForeground = if (order.ready) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.order_title, order.id, order.customer),
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium
                )
                Surface(color = statusBackground, shape = CircleShape) {
                    Text(
                        text = status,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = statusForeground
                    )
                }
            }
            Text(
                text = "${order.bread.displayName} · ${order.meat.displayName}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = stringResource(if (order.takeaway) R.string.takeaway else R.string.dine_in),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}