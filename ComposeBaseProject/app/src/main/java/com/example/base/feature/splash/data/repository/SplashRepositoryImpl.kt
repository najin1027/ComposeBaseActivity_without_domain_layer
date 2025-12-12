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

//        try {
//            val response = splashApi.fetchUserInfo()
//            if (response.isSuccessful) {
//                response.body()?.let { result ->
//                    emit(Resource.Success(result))
//                } ?: emit(Resource.Error(message = "데이터가 비어있습니다."))
//            } else {
//                val errorCode = response.code()
//                val errorMessage = response.message()
//                emit(Resource.Error(message = "Error $errorCode: $errorMessage"))
//            }
//
//        } catch (e: IOException) {
//            emit(Resource.Error(message = "인터넷 연결을 확인해주세요."))
//        } catch (e: Exception) {
//            emit(Resource.Error(message = "알 수 없는 오류가 발생했습니다."))
//        }
//    }
}