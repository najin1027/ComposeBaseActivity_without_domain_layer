package com.example.base.feature.splash.presentation


// Contract 클래스로 상태, 이벤트, 효과를 그룹화하여 관리합니다.
class SplashContract
{
    /**
     * UI State: 화면을 그리는 데 필요한 모든 데이터를 포함합니다.
     * data class로 선언하여 불변성을 유지하는 것이 중요합니다.
     */
//    data class SplashState(
//        val isLoading: Boolean = false,
//        val homeData: YourDataModel? = null,
//        val error: String? = null
//    )

    /**
     * UI Event: 사용자의 상호작용이나 화면의 생명주기 이벤트를 나타냅니다.
     * ViewModel은 이벤트를 받아 비즈니스 로직을 처리합니다.
     */
    sealed interface SplashEvent {
        // 화면에 처음 진입했을 때 데이터를 로드하는 이벤트
        object OnScreenLoad : SplashEvent
        // 새로고침 버튼을 클릭했을 때의 이벤트
        object OnRefreshClicked : SplashEvent
        // 특정 아이템을 클릭했을 때의 이벤트 (데이터 전달)
        data class OnItemClicked(val itemId: String) : SplashEvent
    }

    /**
     * Side Effect: UI 상태와는 별개로, 단 한 번만 처리되어야 하는 이벤트를 나타냅니다.
     * (예: 화면 회전 시 토스트 메시지가 다시 뜨는 것을 방지)
     */
    sealed interface SplashEffect {
        // 특정 아이템 상세 화면으로 이동
        data class NavigateToDetail(val itemId: String) : SplashEffect
        // 스낵바 메시지 표시
        data class ShowSnackbar(val message: String) : SplashEffect
    }
}