package com.todaylab.example.presentation.home

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.todaylab.example.domain.usecase.GetBirthDateUseCase
import com.todaylab.example.domain.usecase.GetWeatherByLocationUseCase
import com.todaylab.example.domain.usecase.SaveBirthDateUseCase
import com.todaylab.example.presentation.BaseViewModel
import com.todaylab.example.presentation.home.HomeViewModel.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject


@HiltViewModel
class HomeViewModel
@Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getWeatherByLocation: GetWeatherByLocationUseCase,
    private val getBirthDate: GetBirthDateUseCase,
    private val saveBirthDate: SaveBirthDateUseCase,
) : BaseViewModel<HomeUiState>(savedStateHandle) {

    private val _roomId = MutableStateFlow<Int?>(-1)
    private val _successCreateRoom = MutableStateFlow<Boolean>(false)

    override val uiState: StateFlow<HomeUiState> = combine(
        _roomId, _successCreateRoom
    ) { roomId, successCreateRoom ->
        HomeUiState(
            roomId = roomId,
            successCreateRoom = successCreateRoom
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
    )


    data class HomeUiState(
//        val roomList: List<RoomDto> = emptyList(),
        val roomId: Int? = null,
        val successCreateRoom: Boolean = false
    )
}