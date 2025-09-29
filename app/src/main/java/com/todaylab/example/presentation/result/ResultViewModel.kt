package com.todaylab.example.presentation.result

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.todaylab.example.domain.usecase.GetBirthDateUseCase
import com.todaylab.example.domain.usecase.GetLuckyResultByIdUseCase
import com.todaylab.example.presentation.BaseViewModel
import com.todaylab.example.presentation.result.ResultViewModel.ResultUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ResultViewModel
@Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getLuckyResultById: GetLuckyResultByIdUseCase,
    private val getBirthDate: GetBirthDateUseCase,
) : BaseViewModel<ResultUiState>(savedStateHandle) {

    private val _roomId = MutableStateFlow<Int?>(-1)
    private val _successCreateRoom = MutableStateFlow<Boolean>(false)

    override val uiState: StateFlow<ResultUiState> = combine(
        _roomId, _successCreateRoom
    ) { roomId, successCreateRoom ->
        ResultUiState(
            roomId = roomId,
            successCreateRoom = successCreateRoom
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ResultUiState()
    )
    data class ResultUiState(
//        val roomList: List<RoomDto> = emptyList(),
        val roomId: Int? = null,
        val successCreateRoom: Boolean = false
    )
}