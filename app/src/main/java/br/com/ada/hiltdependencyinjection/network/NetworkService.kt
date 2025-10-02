package br.com.ada.hiltdependencyinjection.network

import android.util.Log
import br.com.ada.hiltdependencyinjection.di.TAG

class NetworkService private constructor(build: Builder) {

    private val host: String?
    private val path: String?
    private val protocol: String?
    private val interceptor: Interceptor?

    init {
        this.host = build.host
        this.path = build.path
        this.protocol = build.protocol
        this.interceptor = build.interceptor
    }

    fun performNetworkCall() {
        interceptor?.log("Call performed")
        Log.d(TAG, "Network Service call performed: $this")
    }

    class Builder {
        var host: String? = null
            private set
        var path: String? = null
            private set
        var protocol: String? = null
            private set
        var interceptor: Interceptor? = null
            private set

        fun host(host: String) = apply { this.host = host }
        fun path(path: String) = apply { this.path = path }
        fun protocol(protocol: String) = apply { this.protocol = protocol }
        fun interceptor(interceptor: Interceptor) = apply { this.interceptor = interceptor }
        fun build() = NetworkService(this)



    }

}