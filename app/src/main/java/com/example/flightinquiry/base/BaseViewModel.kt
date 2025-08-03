package com.example.flightinquiry.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.flightinquiry.model.network.APIService


open class BaseViewModel: ViewModel() {
    val APIService = APIService()
    val loadError = MutableLiveData<Boolean>()
    val loading = MutableLiveData<Boolean>()

}