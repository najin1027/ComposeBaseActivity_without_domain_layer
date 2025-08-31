package com.example.base.feature.splash.data.repository

import com.example.base.core.util.Resource
import com.example.base.feature.splash.data.source.remote.api.SplashApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOException
import javax.inject.Inject

class SplashRepositoryImpl @Inject constructor(
 private val splashApi: SplashApiService,
) : SplashRepository {

//    override fun getUserInfo(): Flow<Resource<YourDataModel>> = flow {
//        emit(Resource.Loading())
//
//        try {
//            // 1. API를 호출하고 Response 객체를 받습니다.
//            val response = splashApi.fetchUserInfo()
//
//            // 2. HTTP 응답이 성공적인지 (2xx 범위인지) 확인합니다.
//            if (response.isSuccessful) {
//                // 3. 성공했다면, body()를 통해 실제 데이터(DTO)를 꺼냅니다.
//                // body는 nullable일 수 있으므로 null 체크를 해주는 것이 안전합니다.
//                response.body()?.let { result ->
//                    emit(Resource.Success(result))
//                } ?: emit(Resource.Error(message = "데이터가 비어있습니다.")) // body가 null인 경우
//            } else {
//                // 4. HTTP 응답이 실패한 경우 (4xx, 5xx 에러)
//                val errorCode = response.code()
//                val errorMessage = response.message()
//                emit(Resource.Error(message = "Error $errorCode: $errorMessage"))
//            }
//
//        } catch (e: IOException) {
//            // 5. 네트워크 연결 자체에 문제가 있는 경우 (이전과 동일)
//            emit(Resource.Error(message = "인터넷 연결을 확인해주세요."))
//        } catch (e: Exception) {
//            // 6. 그 외 알 수 없는 에러 (이전과 동일)
//            emit(Resource.Error(message = "알 수 없는 오류가 발생했습니다."))
//        }
//    }
}