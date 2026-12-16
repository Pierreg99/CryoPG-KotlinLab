package it.cryopg.lab.studio

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import it.cryopg.lab.shared.Counter

data class StudioState(val counter: Counter = Counter(), val german: Boolean = false) {
    fun increment() = copy(counter = counter.increment())
    fun reset() = copy(counter = counter.reset())
    fun toggleLanguage() = copy(german = !german)
    fun label(en: String, de: String) = if (german) de else en
}

@Composable
fun Studio() {
    var state by remember { mutableStateOf(StudioState()) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFFBDA8FF), background = Color(0xFF101426))) {
        Surface(Modifier.fillMaxSize()) {
            Column(Modifier.padding(28.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("KOTLIN-OM / ASTRA", style = MaterialTheme.typography.headlineMedium)
                Text(state.label("Shared engineering core", "Gemeinsamer Engineering-Kern"))
                Card {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(state.label("Counter", "Zähler"))
                        Text(state.counter.value.toString(), style = MaterialTheme.typography.displayMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = { state = state.increment() }) { Text(state.label("Increment", "Erhöhen")) }
                            OutlinedButton(onClick = { state = state.reset() }) { Text(state.label("Reset", "Zurücksetzen")) }
                        }
                    }
                }
                OutlinedButton(onClick = { state = state.toggleLanguage() }) { Text(state.label("Deutsch", "English")) }
                Text(state.label("Local demo · no network access", "Lokale Demo · kein Netzwerkzugriff"))
            }
        }
    }
}
fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Kotlin-OM Studio") { Studio() }
}
