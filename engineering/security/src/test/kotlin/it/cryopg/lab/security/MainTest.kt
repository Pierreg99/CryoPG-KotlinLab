package it.cryopg.lab.security

import kotlin.test.*
class MainTest {
    @Test fun detectsTampering() {
        val s = Signer(ByteArray(32) { 1 })
        val message = "hello".encodeToByteArray()
        assertTrue(s.verify(message, s.sign(message)))
        assertFalse(s.verify("changed".encodeToByteArray(), s.sign(message)))
        assertFailsWith<IllegalArgumentException> { Signer(ByteArray(2)) }
    }
}
