package br.com.ada.hiltdependencyinjection

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.ada.hiltdependencyinjection.database.DatabaseAdapter
import br.com.ada.hiltdependencyinjection.database.DatabaseService
import br.com.ada.hiltdependencyinjection.hilt.CallInterceptor
import br.com.ada.hiltdependencyinjection.hilt.ResponseInterceptor
import br.com.ada.hiltdependencyinjection.network.NetworkAdapter
import br.com.ada.hiltdependencyinjection.network.NetworkService
import br.com.ada.hiltdependencyinjection.ui.theme.HiltDependencyInjectionTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**

Modules:
- Code setup
- Modules
- Interface injection with @Binds
- Instance injection with @Provides
- Qualifiers - Same types multiple bindings
- Providing Context

 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    //Field injection
    @Inject lateinit var databaseAdapter: DatabaseAdapter
//    @Inject lateinit var networkAdapter: NetworkAdapter
    @ResponseInterceptor
    @Inject lateinit var networkService: NetworkService


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HiltDependencyInjectionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    databaseAdapter.log("Hello Hilt")
//                    networkAdapter.log("Interface binding")
                    networkService.performNetworkCall()
                }
            }
        }
    }

    // Method injection
    @Inject
    fun directToDatabase(databaseService: DatabaseService) {
        databaseService.log("Method injection")
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HiltDependencyInjectionTheme {
        Greeting("Android")
    }
}