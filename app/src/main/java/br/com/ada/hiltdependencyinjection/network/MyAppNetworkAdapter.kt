package br.com.ada.hiltdependencyinjection.network

import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG
import javax.inject.Inject

class MyAppNetworkAdapter @Inject constructor(): NetworkAdapter {
    override fun log(message: String) {
        Log.d(TAG, "My app network adapter message: $message")
    }
}
