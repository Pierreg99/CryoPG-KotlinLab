package it.cryopg.lab.android
import org.junit.Test
import org.junit.Assert.assertEquals
class CounterTest {
    @Test fun incrementsAndWraps() {
        assertEquals(1, nextCount(0))
        assertEquals(0, nextCount(Int.MAX_VALUE))
    }
}
