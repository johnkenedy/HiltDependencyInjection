package br.com.ada.hiltdependencyinjection.database

import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG
import javax.inject.Inject

class DatabaseService @Inject constructor() {
    fun log(message: String) {
        Log.d(TAG, "Database Service message: $message")
    }
}