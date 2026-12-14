package it.cryopg.lab.backend

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Application.labModule() {
    routing {
        get("/health") { call.respondText("ok") }
        get("/square/{value}") {
            val value = call.parameters["value"]?.toIntOrNull()
            if (value == null || value !in -46340..46340) {
                call.respondText("invalid integer", status = HttpStatusCode.BadRequest)
            } else {
                call.respondText((value * value).toString())
            }
        }
    }
}
fun main() {
    val port = System.getenv("PORT")?.toIntOrNull()?.takeIf { it in 1..65535 } ?: 8080
    embeddedServer(Netty, port = port, host = "0.0.0.0", module = Application::labModule).start(wait = true)
}
