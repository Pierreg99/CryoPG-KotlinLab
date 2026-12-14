package it.cryopg.lab.web
import it.cryopg.lab.shared.Counter
import kotlinx.browser.document
import org.w3c.dom.HTMLButtonElement

fun main() {
    var counter = Counter()
    val button = document.getElementById("increment") as? HTMLButtonElement ?: return
    val output = document.getElementById("count") ?: return
    button.addEventListener("click", {
        counter = counter.increment()
        output.textContent = counter.value.toString()
    })
}
