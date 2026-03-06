package com.vs18.microgoal.ui.screens.goals

import java.time.LocalDate

data class EditGoalState(
    val title: String = "",
    val amount: String = "",
    val currency: String = "",
    val deadLine: LocalDate? = null,
    val error: String? = null
)