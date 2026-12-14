package it.cryopg.lab.desktop

import kotlin.test.*
class MainTest {
    @Test fun counter() {
        assertEquals(1, nextCount(0))
        assertEquals(0, nextCount(Int.MAX_VALUE))
    }
}
