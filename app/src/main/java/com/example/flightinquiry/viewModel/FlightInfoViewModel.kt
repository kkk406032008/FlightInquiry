package com.example.flightinquiry.viewModel

import android.content.Context
import android.util.JsonReader
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.flightinquiry.base.BaseViewModel
import com.example.flightinquiry.model.FlightInfo
import com.example.flightinquiry.model.ResponseData
import com.example.flightinquiry.model.network.APIService
import com.example.flightinquiry.model.network.api.FlightInfoAPI
import com.example.flightinquiry.utils.Constants
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.StringReader

class FlightInfoViewModel: BaseViewModel() {
    val flightInfoList = MutableLiveData<ArrayList<FlightInfo>>()
    val mockData = true
    private var pollingJob: Job? = null

    private fun getFlightInfoFromAPI (context: Context) {
        loading.value = true
        if(mockData) {
            val mockList = getMockFlightData(context)
            flightInfoList.value = mockList
            loadError.value = false
            loading.value = false
        } else {
            APIService.executeAsync(
                FlightInfoAPI(),
                object : APIService.Callback<String> {
                    override fun onComplete(result: String) {
                        if(result == Constants.CONNECTION_TIMEOUT || result == Constants.ERROR){
                            loading.value = false
                            loadError.value = true
                        }else{
                            flightInfoList.value = Gson().fromJson(result, ResponseData::class.java).flightInfoList
                            loading.value = false
                            loadError.value = false
                        }
                    }
                })
        }
    }
    fun startPolling(context: Context) {
        pollingJob?.cancel() // 避免重複
        pollingJob = viewModelScope.launch {
            while (isActive) {
                getFlightInfoFromAPI(context)
                delay(10_000) // 每 10 秒執行一次
            }
        }
    }

    fun stopPolling() {
        pollingJob?.cancel()
    }
    private fun getMockFlightData(context: Context): ArrayList<FlightInfo> {
        val json = context.assets.open("mock_flight.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<ArrayList<FlightInfo>>() {}.type
        return Gson().fromJson(json, type)
    }
}