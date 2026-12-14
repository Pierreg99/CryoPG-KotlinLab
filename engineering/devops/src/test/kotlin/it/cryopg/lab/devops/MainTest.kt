package it.cryopg.lab.devops

import kotlin.test.*
class MainTest {
    @Test fun configContract() {
        assertEquals(Config(8080, "dev"), parseConfig(emptyMap()))
        assertEquals(Config(9000, "prod"), parseConfig(mapOf("PORT" to "9000", "APP_ENV" to "prod")))
        assertFailsWith<IllegalArgumentException> { parseConfig(mapOf("PORT" to "0")) }
    }
}
