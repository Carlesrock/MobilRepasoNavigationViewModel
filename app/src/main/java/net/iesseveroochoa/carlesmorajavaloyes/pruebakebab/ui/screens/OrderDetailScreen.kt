package net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.R
import net.iesseveroochoa.carlesmorajavaloyes.pruebakebab.model.KebabOrder

@Composable
fun OrderDetailScreen(order: KebabOrder
                      , onToggleReady: (KebabOrder) -> Unit
                      , modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(order.bread.iconRes),
                    contentDescription = stringResource(R.string.bread_image_description, order.bread.displayName),
                    modifier = Modifier.size(96.dp)
                )
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(order.customer, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = stringResource(R.string.order_number, order.id),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.order_details_heading),
                    style = MaterialTheme.typography.titleMedium
                )
                DetailRow(label = stringResource(R.string.bread_label), value = order.bread.displayName)
                DetailRow(label = stringResource(R.string.meat_label), value = order.meat.displayName)
                DetailRow(
                    label = stringResource(R.string.service_label),
                    value = stringResource(if (order.takeaway) R.string.takeaway else R.string.dine_in)
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = order.ready,
                        role = Role.Checkbox,
                        onValueChange = { onToggleReady(order) }
                    )
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = stringResource(R.string.order_status),
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = stringResource(if (order.ready) R.string.status_ready else R.string.status_pending),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = stringResource(if (order.ready) R.string.order_mark_pending else R.string.order_mark_ready),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Checkbox(checked = order.ready, onCheckedChange = null)
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}