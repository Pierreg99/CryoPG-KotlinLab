package it.cryopg.lab.shared
import kotlin.test.*
class CounterTest {
    @Test fun immutableAndBounded() {
        val original = Counter()
        assertEquals(0, original.value)
        assertEquals(1, original.increment().value)
        assertEquals(Counter(), Counter(Int.MAX_VALUE).increment())
        assertEquals(Counter(), Counter(42).reset())
    }
}
