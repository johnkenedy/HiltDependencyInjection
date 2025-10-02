package br.com.ada.hiltdependencyinjection.database

import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG
import javax.inject.Inject


// Constructor injection
class DatabaseAdapter @Inject constructor(var databaseService: DatabaseService) {
    fun log(message: String) {
        Log.d(TAG, "Database Adapter message: $message")
        databaseService.log(message)
    }
}
