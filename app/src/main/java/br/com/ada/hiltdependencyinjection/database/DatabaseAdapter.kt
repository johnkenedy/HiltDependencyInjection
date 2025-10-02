package br.com.ada.hiltdependencyinjection.database

import android.content.Context
import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG
import dagger.hilt.android.qualifiers.ActivityContext
import javax.inject.Inject


// Constructor injection
class DatabaseAdapter @Inject constructor(
    @ActivityContext private val context: Context,
    var databaseService: DatabaseService
) {
    fun log(message: String) {
        Log.d(TAG, "Database Adapter message: $message")
        databaseService.log(message)
        Log.d(TAG, "Context available: $context")
    }
}
