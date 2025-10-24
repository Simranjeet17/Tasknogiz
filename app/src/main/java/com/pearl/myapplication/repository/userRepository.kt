package com.pearl.myapplication.repository



import ApiInterface
import com.pearl.myapplication.model.UserItem
import com.pearl.myapplication.network.ApiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn


class UserFlowRespository(private val apiService:ApiInterface) {



    suspend fun getUserState(): Flow<ApiState<UserItem>> {
        return flow {
            val data = apiService.getUser()
            emit(ApiState.success(data))
        }.flowOn(Dispatchers.IO)

    }

}