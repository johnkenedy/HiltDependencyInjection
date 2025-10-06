package br.com.ada.hiltdependencyinjection.hilt

import br.com.ada.hiltdependencyinjection.network.CallInterceptorImpl
import br.com.ada.hiltdependencyinjection.network.MyAppNetworkAdapter
import br.com.ada.hiltdependencyinjection.network.NetworkAdapter
import br.com.ada.hiltdependencyinjection.network.NetworkService
import br.com.ada.hiltdependencyinjection.network.ResponseInterceptorImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import dagger.hilt.android.components.ViewComponent
import dagger.hilt.android.scopes.ActivityScoped

@Module
@InstallIn(
    ActivityComponent::class,
//    ViewComponent::class
)
class NetworkModule {

//    @Binds
//    abstract fun bindNetworkAdapterImpl(networkAdapterImpl: MyAppNetworkAdapter): NetworkAdapter

//    @Provides
//    fun provideNetworkService(): NetworkService {
//        return NetworkService.Builder()
//            .host("google.com")
//            .protocol("HTTPS")
//            .path("/abc")
//            .build()
//    }

    @ActivityScoped
    @CallInterceptor
    @Provides
    fun provideCallNetworkService(): NetworkService {
        return NetworkService.Builder()
            .host("google.com")
            .protocol("HTTPS")
            .path("/abc")
            .interceptor(CallInterceptorImpl())
            .build()
    }

    @ActivityScoped
    @ResponseInterceptor
    @Provides
    fun provideResponseNetworkService(): NetworkService {
        return NetworkService.Builder()
            .host("google.com")
            .protocol("HTTPS")
            .path("/abc")
            .interceptor(ResponseInterceptorImpl())
            .build()
    }


}