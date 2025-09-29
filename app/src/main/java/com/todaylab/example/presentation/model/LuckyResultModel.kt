package com.todaylab.example.presentation.model

import com.todaylab.example.domain.model.Color
import java.time.LocalDate

data class LuckyResultModel(
    val id: String,
    val date: LocalDate,
    val animal: String,
    val numbers: Int,
    val initials: List<Char>,
    val color: Color,
)