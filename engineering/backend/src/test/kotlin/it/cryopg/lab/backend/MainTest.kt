package it.cryopg.lab.backend

import kotlin.test.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
class MainTest {
    @Test fun healthAndValidation() = testApplication {
        application { labModule() }
        assertEquals("ok", client.get("/health").bodyAsText())
        assertEquals("49", client.get("/square/7").bodyAsText())
        assertEquals(HttpStatusCode.BadRequest, client.get("/square/no").status)
        assertEquals(HttpStatusCode.BadRequest, client.get("/square/50000").status)
    }
}
