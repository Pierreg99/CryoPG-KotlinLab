package it.cryopg.lab.kotlincore

import kotlin.test.*
import kotlinx.coroutines.*
class MainTest {
    @Test fun validatesInput() {
        assertEquals(Outcome.Ok(3), parsePositive("3"))
        assertIs<Outcome.Invalid>(parsePositive("-1"))
        assertIs<Outcome.Invalid>(parsePositive("overflow"))
    }
    @Test fun preservesOrder() = runBlocking {
        assertEquals(listOf(4, 9), listOf(2, 3).parallelMap { it * it })
    }
    @Test fun genericTransforms() = runBlocking {
        assertEquals(listOf("n=1", "n=2"), listOf(1, 2).parallelMap { "n=$it" })
        assertEquals(emptyList<String>(), emptyList<Int>().parallelMap { it.toString() })
    }

    @Test fun childFailureCancelsSibling() = runBlocking {
        val started = CompletableDeferred<Unit>()
        val cancelled = CompletableDeferred<Unit>()
        withTimeout(5_000) {
            assertFailsWith<IllegalStateException> {
                listOf(0, 1).parallelMap { item ->
                    if (item == 0) {
                        try {
                            started.complete(Unit)
                            awaitCancellation()
                        } finally {
                            cancelled.complete(Unit)
                        }
                    } else {
                        started.await()
                        error("intentional test failure")
                    }
                }
            }
            assertTrue(cancelled.isCompleted)
        }
    }
}
