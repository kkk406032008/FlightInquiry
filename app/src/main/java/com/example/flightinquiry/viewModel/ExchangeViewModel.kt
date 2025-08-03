package com.example.flightinquiry.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.flightinquiry.base.BaseViewModel
import com.example.flightinquiry.model.CurrencyRate
import com.example.flightinquiry.model.ExchangeResponse
import com.example.flightinquiry.model.FlightInfo
import com.example.flightinquiry.model.ResponseData
import com.example.flightinquiry.model.network.APIService
import com.example.flightinquiry.model.network.api.ExchangeAPI
import com.example.flightinquiry.model.network.api.FlightInfoAPI
import com.example.flightinquiry.utils.Constants
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class ExchangeViewModel: BaseViewModel() {
    val currencyRateList= MutableLiveData<ArrayList<CurrencyRate>>()

    private var pollingJob: Job? = null

    private fun getExchangeInfoFromAPI (context: Context) {
        loading.value = true
        APIService.executeAsync(
            ExchangeAPI(),
            object : APIService.Callback<String> {
                override fun onComplete(result: String) {
                    if(result == Constants.CONNECTION_TIMEOUT || result == Constants.ERROR){
                        loading.value = false
                        loadError.value = true
                    }else{
                        Log.i("result", result)
                        val response = Gson().fromJson(result, ExchangeResponse::class.java)
                        currencyRateList.value = response.data.map { (key, value) ->
                            CurrencyRate(key, value)
                        }.toCollection(ArrayList())

                        loading.value = false
                        loadError.value = false
                    }
                }
            })
    }
    fun startPolling(context: Context) {
        pollingJob?.cancel() // 避免重複
        pollingJob = viewModelScope.launch {
            while (isActive) {
                getExchangeInfoFromAPI(context)
                delay(10_000) // 每 10 秒執行一次
            }
        }
    }

    fun stopPolling() {
        pollingJob?.cancel()
    }
}