package it.cryopg.lab.kotlincore

import kotlin.test.*
import kotlinx.coroutines.runBlocking
class MainTest {
    @Test fun validatesInput() {
        assertEquals(Outcome.Ok(3), parsePositive("3"))
        assertIs<Outcome.Invalid>(parsePositive("-1"))
        assertIs<Outcome.Invalid>(parsePositive("overflow"))
    }
    @Test fun preservesOrder() = runBlocking {
        assertEquals(listOf(4, 9), listOf(2, 3).parallelMap { it * it })
    }
}
