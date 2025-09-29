package com.todaylab.example.ui.result

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.todaylab.example.presentation.result.ResultViewModel
import com.todaylab.example.ui.theme.ExampleTheme
import com.todaylab.example.ui.theme.colors
import com.todaylab.example.ui.theme.typo

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ResultRoute(
    viewModel: ResultViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    ResultScreen(
        uiState = uiState,
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    uiState: ResultViewModel.ResultUiState = ResultViewModel.ResultUiState(),
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        modifier = Modifier.padding(top = 10.dp),
                        text = "제목 예시",
                        style = MaterialTheme.typo.labelMedium,
                        color = MaterialTheme.colors.text1
                    )
                },
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

        }
    }
}

@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    ExampleTheme {
        Text(
            text = "오늘 행운의 운세는? ☘",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}