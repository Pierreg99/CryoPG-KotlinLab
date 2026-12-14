package it.cryopg.lab.security

import java.security.MessageDigest
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

class Signer(key: ByteArray) {
    private val keyBytes = key.copyOf().also { require(it.size >= 32) }
    fun sign(message: ByteArray): ByteArray = Mac.getInstance("HmacSHA256").run {
        init(SecretKeySpec(keyBytes, "HmacSHA256")); doFinal(message)
    }
    fun verify(message: ByteArray, signature: ByteArray): Boolean =
        MessageDigest.isEqual(sign(message), signature)
}
fun main() {
    val key = ByteArray(32).also { java.security.SecureRandom().nextBytes(it) }
    val signer = Signer(key)
    val message = "Kotlin Lab".encodeToByteArray()
    println("Signature valid: " + signer.verify(message, signer.sign(message)))
}
