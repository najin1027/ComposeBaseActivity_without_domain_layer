package com.example.base.feature.splash.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.base.core.util.Resource
import com.example.base.feature.splash.data.repository.SplashRepository
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val splashRepository: SplashRepository
) : ViewModel()
{
// State: 화면의 상태를 관리
    private val _uiState = MutableStateFlow(SplashContract.SplashState())
    val uiState: StateFlow<SplashContract.SplashState> = _uiState.asStateFlow()

    // Effect: 일회성 이벤트를 관리. Channel 또는 SharedFlow를 사용합니다.
    private val _effect = MutableSharedFlow<SplashContract.SplashEffect>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST)
    val effect = _effect.asSharedFlow()

    private val _effectChannel = Channel<SplashContract.SplashEffect>(Channel.BUFFERED)
    val effectChannel = _effectChannel.receiveAsFlow()

    private val _event  = MutableSharedFlow<SplashContract.SplashEvent>()
    val event = _event.asSharedFlow()



    init {
        viewModelScope.launch {
            delay(900)
            _effectChannel.send(SplashContract.SplashEffect.NavigateToMain)
        }
    }

//    private fun loadData() {
//        // 이미 로딩 중이면 중복 호출 방지
//        if (uiState.value.isLoading) return
//
//        splashRepository.getUserInfo()
//            .onEach { result ->
//                when (result) {
//                    is Resource.Loading -> {
//                        _uiState.update { it.copy(isLoading = true) }
//                    }
//                    is Resource.Success -> {
//                        _uiState.update {
//                            it.copy(
//                                isLoading = false,
//                                homeData = result.data,
//                                error = null
//                            )
//                        }
//                    }
//                    is Resource.Error -> {
//                        _uiState.update {
//                            it.copy(
//                                isLoading = false,
//                                error = result.message
//                            )
//                        }
//                    }
//                }
//            }
//            .launchIn(viewModelScope) // Flow 실행을 viewModelScope에 위임
//    }
}