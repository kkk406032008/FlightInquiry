package com.example.flightinquiry.model.network

import android.os.Handler
import android.os.Looper
import java.util.concurrent.Callable
import java.util.concurrent.Executor
import java.util.concurrent.Executors


class APIService {
    private var executor: Executor = Executors.newSingleThreadExecutor()
    private var handler: Handler = Handler(Looper.getMainLooper())


    interface Callback<T> {
        fun onComplete(result: T)
    }

    fun <T> executeAsync(callable: Callable<T>, callback: Callback<T>) {

        executor.execute {
            val result: T = callable.call()

            handler.post {
                callback.onComplete(result)
            }
        }
    }

}