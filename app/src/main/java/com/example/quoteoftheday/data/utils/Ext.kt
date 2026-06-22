package com.example.quoteoftheday.data.utils

import android.util.Log
import kotlinx.coroutines.flow.Flow

suspend fun <T> Flow<Response<T>>.handleResponse(
    onError: (Throwable?) -> Unit = {
      Log.e("msg", "msg $it")
    },
    onLoading: ()  -> Unit = {},
    onSuccess : (T) -> Unit
) {
    collect { response ->
        when (response) {
            is Response.Error -> {
                onError(response.error)
            }

            is Response.Success -> {
                onSuccess(response.data)
            }

            is Response.Loading -> {
                onLoading()
            }
        }
    }
}