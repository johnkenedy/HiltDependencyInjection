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
import br.com.ada.hiltdependencyinjection.ui.theme.HiltDependencyInjectionTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**

 - Basics:
    - Setup Hilt - done
    - Application Class
    - AndroidEntryPoint
    - 3 types of Injection:
        - Constructor
        - Field
        - Method

 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    //Field injection
    @Inject lateinit var databaseAdapter: DatabaseAdapter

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