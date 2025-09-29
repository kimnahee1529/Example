package com.todaylab.example.ui.model

import com.todaylab.example.domain.model.Color
import java.time.LocalDate

data class LuckyResultState(
    val id: String,
    val date: LocalDate,
    val animal: String,
    val numbers: Int,
    val initials: List<Char>,
    val color: Color,
)

