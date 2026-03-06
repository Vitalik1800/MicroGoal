package com.vs18.microgoal.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vs18.microgoal.data.local.entity.GoalEntity

@Composable
fun GoalCard(
    goal: GoalEntity,
    onClick: () -> Unit,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
){

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column(Modifier.padding(16.dp)) {

            Text(text = goal.name)

            Spacer(Modifier.height(8.dp))

            Text("Target: ${goal.targetAmount}")

            Row {

                Text(
                    "Open",
                    modifier = Modifier.clickable{ onClick() }
                )

                Spacer(Modifier.width(16.dp))

                Text(
                    "Edit",
                    modifier = Modifier.clickable{ onEdit() }
                )

                Spacer(Modifier.width(16.dp))

                Text(
                    "Delete",
                    modifier = Modifier.clickable{ onDelete() }
                )
            }
        }
    }
}