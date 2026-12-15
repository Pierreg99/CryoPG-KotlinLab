package it.cryopg.lab.android
import android.os.Bundle
import it.cryopg.lab.shared.Counter
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

fun nextCount(value: Int): Int = Counter(value).increment().value
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var count by rememberSaveable { mutableIntStateOf(0) }
                Surface(Modifier.fillMaxSize()) {
                    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text("CryoPG KotlinLab", style = MaterialTheme.typography.headlineMedium)
                        Text("Count: " + count)
                        Button(onClick = { count = nextCount(count) }) { Text("Increment") }
                        TextButton(onClick = { count = 0 }) { Text("Reset") }
                    }
                }
            }
        }
    }
}
