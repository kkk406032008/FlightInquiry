package com.example.flightinquiry.model.network.api

import com.example.flightinquiry.utils.Constants
import java.io.BufferedReader
import java.io.IOException
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URL
import java.util.concurrent.Callable

class ExchangeAPI: Callable<String> {
    override fun call(): String {
        var result: String
        var connection: HttpURLConnection? = null

        try {
            val url = URL("https://api.freecurrencyapi.com/v1/latest?apikey=fca_live_wCCCwOPG1TdCRO9uSjYZ0lPoMaAbTehpm19rVgq3")
            connection = url.openConnection() as HttpURLConnection
            connection.doInput = true

            val httpResult: Int = connection.responseCode
            if(httpResult == HttpURLConnection.HTTP_OK){
                val inputStream = connection.inputStream
                val reader = BufferedReader(InputStreamReader(inputStream))
                val stringBuilder = StringBuilder()
                var line: String?
                try{
                    while (reader.readLine().also { line = it } != null){
                        stringBuilder.append(line + "\n")
                    }
                }catch (e: IOException){
                    e.printStackTrace()
                }finally {
                    try {
                        inputStream.close()
                    }catch (e: IOException){
                        e.printStackTrace()
                    }
                }
                result = stringBuilder.toString()
            }else{
                result = connection.responseMessage
            }
        }catch (e: SocketTimeoutException){
            result = Constants.CONNECTION_TIMEOUT
        }catch (e: Exception){
            result = Constants.ERROR
        }finally {
            connection?.disconnect()
        }

        return result
    }
}