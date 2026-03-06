package com.vs18.microgoal.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.data.local.entity.StageEntity

@Composable
fun StageItem(
    stage: StageEntity,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Checkbox(
            checked = stage.completed,
            onCheckedChange = onCheckedChange
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(stage.name)

            Text("Amount: ${stage.amount}")
        }

        Text(
            "Edit",
            modifier = Modifier
                .padding(end = 8.dp)
                .clickable { onEdit() }
        )

        Text(
            "Delete",
            modifier = Modifier.clickable { onDelete() }
        )
    }
}