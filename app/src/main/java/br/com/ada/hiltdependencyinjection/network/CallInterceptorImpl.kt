package br.com.ada.hiltdependencyinjection.network

import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG
import javax.inject.Inject

class CallInterceptorImpl @Inject constructor() : Interceptor {
    override fun log(message: String) {
        Log.d(TAG, "CallInterceptorImpl message: $message")
    }
}