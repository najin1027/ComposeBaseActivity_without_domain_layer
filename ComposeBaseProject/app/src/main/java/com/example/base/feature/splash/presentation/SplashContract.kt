package com.example.base.feature.splash.presentation


class SplashContract
{
    /**
     * UI State: 화면을 그리는 데 필요한 모든 데이터를 포함합니다.
     * data class로 선언하여 불변성을 유지
     */
//    data class SplashState(
//        val isLoading: Boolean = false,
//        val homeData: YourDataModel? = null,
//        val error: String? = null
//    )

    data class SplashState(
        val isLoading: Boolean = false,
    )

    /**
     * UI Event: 사용자의 상호작용이나 화면의 생명주기 이벤트를 나타냅니다.
     * ViewModel은 이벤트를 받아 비즈니스 로직을 처리합니다.
     */
    sealed interface SplashEvent {
        object OnScreenLoad : SplashEvent
        object OnRefreshClicked : SplashEvent
        data class OnItemClicked(val itemId: String) : SplashEvent
    }

    /**
     * Side Effect: UI 상태와는 별개로, 단 한 번만 처리되어야 하는 이벤트를 나타냅니다.
     * (예: 화면 회전 시 토스트 메시지가 다시 뜨는 것을 방지)
     */
    sealed interface SplashEffect {
        data object NavigateToMain : SplashEffect
    }
}