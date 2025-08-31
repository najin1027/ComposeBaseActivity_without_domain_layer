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
    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    // 1. State: 화면의 상태를 관리. UI는 이 State를 구독합니다.
//    private val _uiState = MutableStateFlow(SplashContract.SplashState())
//    val uiState: StateFlow<SplashContract.SplashState> = _uiState.asStateFlow()

    // 2. Effect: 일회성 이벤트를 관리. Channel 또는 SharedFlow를 사용합니다.

    /** SharedFlow == 로그아웃 등 여러 개 액티비티 , 프래그먼트에 알려야 할때 */
    private val _effect = MutableSharedFlow<SplashContract.SplashEffect>()
    val effect = _effect.asSharedFlow()

    /** Channel == 일회성 작업 , 스낵바 띄우기 등 */
//    private val _effect: Channel<SplashContract.SplashEffect> = Channel()
//    val effect: Flow<SplashContract.SplashEffect> = _effect.receiveAsFlow()


    init {
        viewModelScope.launch {
            // TODO: 실제 초기화 작업
            delay(900) // 데모용: 0.9초 후 준비 완료
            _isReady.value = true
        }
    }

    /**
     *  Flow  onEach + launchIn 사용
     */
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


    /**
     *  Flow collect 사용
     */
//private fun loadData() {
//    // 이미 로딩 중이면 중복 호출 방지
//    if (uiState.value.isLoading) return
//
//    viewModelScope.launch { // 먼저 코루틴 스코프를 시작
//        splashRepository.getUserInfo()
//            .collect { result ->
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
//    }
//}

}



@Composable
fun SplashRoute(
    onFinished: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val isReady by viewModel.isReady.collectAsStateWithLifecycle()

    LaunchedEffect(isReady) {
        if (isReady) onFinished()
    }

    // 스플래시 UI
    SplashScreen()
}