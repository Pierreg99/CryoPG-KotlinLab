package it.cryopg.lab.aibots

import kotlin.test.*
class MainTest {
    @Test fun routingAndLimits() {
        val bot = Bot(ReplyProvider { "ok:" + it })
        assertEquals("ok:hello", bot.handle("/echo hello"))
        assertEquals("Unknown command. Use /help.", bot.handle("/delete"))
        assertFailsWith<IllegalArgumentException> { bot.handle("x".repeat(501)) }
    }
}
