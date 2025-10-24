package com.pearl.myapplication.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pearl.myapplication.model.UserItem
import com.pearl.myapplication.network.ApiState
import com.pearl.myapplication.network.RetrofitClient
import com.pearl.myapplication.network.Status
import com.pearl.myapplication.repository.UserFlowRespository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class UserViewModel: ViewModel() {
    private val repository= UserFlowRespository(RetrofitClient.create(false,""))

    val getState = MutableStateFlow(ApiState(Status.NONE, UserItem(), ""))



    fun getUserState(){
        getState.value = ApiState.loading()
        viewModelScope.launch {
            repository.getUserState()
                .catch {
                    getState.value = ApiState.error(it.message.toString())
                }
                .collect{
                    getState.value = ApiState.success(it.data)
                }

        }
    }









}