package it.cryopg.lab.testing

import kotlin.test.*
class MainTest {
    @Test fun checksumContract() {
        assertEquals(0L, checksum(intArrayOf()))
        assertEquals(6L, checksum(intArrayOf(1, 2, 3)))
        assertEquals(45L, sample(10).result)
        assertFailsWith<IllegalArgumentException> { sample(0) }
    }
}
