package io.github.yarkoody.scalesync.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import io.github.yarkoody.scalesync.core.WeightRange
import java.util.Locale

fun WeightRange.label(): String = String.format(Locale.US, "%.1f–%.1f kg", minKg, maxKg)

/** Sets which weights are saved, so other people can use the same scale. [onSave] null = save everything. */
@Composable
fun WeightRangeCard(range: WeightRange?, onSave: (WeightRange?) -> Unit) {
    var min by remember(range) { mutableStateOf(range?.minKg?.toString() ?: "") }
    var max by remember(range) { mutableStateOf(range?.maxKg?.toString() ?: "") }
    var error by remember(range) { mutableStateOf<String?>(null) }
    val keyboard = KeyboardOptions(keyboardType = KeyboardType.Decimal)

    ElevatedCard(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Only save my weight", style = MaterialTheme.typography.titleMedium)
            Text(
                if (range != null) "On: only ${range.label()} is saved. Everything else is ignored."
                else "Off: every weigh-in is saved. Set a range if other people use this scale.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = min, onValueChange = { min = it.take(6) }, label = { Text("From") },
                    suffix = { Text("kg") }, keyboardOptions = keyboard, singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = max, onValueChange = { max = it.take(6) }, label = { Text("To") },
                    suffix = { Text("kg") }, keyboardOptions = keyboard, singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }
            error?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val r = WeightRange.parse(min, max)
                    if (r == null) error = "Enter two weights in kg, the lower one first." else { error = null; onSave(r) }
                }) { Text("Save range") }
                if (range != null) TextButton(onClick = { onSave(null) }) { Text("Turn off") }
            }
        }
    }
}
