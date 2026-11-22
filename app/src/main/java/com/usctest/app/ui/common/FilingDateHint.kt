package com.usctest.app.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp

/**
 * Short line for the filing-date field — the test version is picked automatically from this date
 * ([com.usctest.app.domain.TestVersionResolver]), so most users never need the 2008/2025 cutover
 * detail. It's one tap away instead of inline, to avoid dumping legal explainer text on day one.
 */
@Composable
fun FilingDateHint() {
    var expanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = "We'll pick the right question set for you based on this date.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (expanded) {
            Text(
                text = "USCIS switched question sets for applicants filing Form N-400 on or after " +
                    "Oct 20, 2025. Filed before that date: 2008 test. On or after: 2025 test.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        TextButton(onClick = { expanded = !expanded }, contentPadding = PaddingValues(0.dp)) {
            Text(if (expanded) "Hide details" else "Why?", style = MaterialTheme.typography.labelMedium)
        }
    }
}
