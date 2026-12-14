package it.cryopg.lab.games

import kotlin.test.*
class MainTest {
    @Test fun replayIsDeterministic() {
        val inputs = List(200) { Input.RIGHT }
        assertEquals(World(200, 100), replay(inputs))
        assertEquals(replay(inputs), replay(inputs))
    }
}
