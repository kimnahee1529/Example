package com.todaylab.example.ui.mapper

import com.todaylab.example.core.BaseModelMapper
import com.todaylab.example.presentation.model.BirthDateModel
import com.todaylab.example.ui.model.BirthDateState

/**
 * Birth date mapper
 * - high level model: BirthDateModel (presentation layer)
 * - low level model: BirthDateState (ui layer)
 */
internal object BirthDateMapper : BaseModelMapper<BirthDateModel, BirthDateState> {
    override fun mapToHigh(low: BirthDateState): BirthDateModel {
        return BirthDateModel(
            year = low.year,
            month = low.month,
            day = low.day,
        )
    }

    override fun mapToLow(high: BirthDateModel): BirthDateState {
        return BirthDateState(
            year = high.year,
            month = high.month,
            day = high.day,
        )
    }
}