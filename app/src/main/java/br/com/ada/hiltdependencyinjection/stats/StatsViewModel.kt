package br.com.ada.hiltdependencyinjection.stats

import android.os.Handler
import android.os.Looper
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class StatsViewModel @Inject constructor(): ViewModel() {

    val statsLiveData = MutableLiveData<Int>()
    private var stats = 0
    private var runnable: Runnable? = null

    fun startStatsCollection() {
        val handler = Handler(Looper.getMainLooper())
        runnable = Runnable {
            stats++
            statsLiveData.postValue(stats)
            handler.postDelayed(runnable!!, 10000)
        }
        handler.postDelayed(runnable!!, 10000)
    }

}