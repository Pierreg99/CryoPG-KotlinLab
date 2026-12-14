package it.cryopg.lab.kotlincore

import kotlinx.coroutines.*

sealed interface Outcome<out T> {
    data class Ok<T>(val value: T): Outcome<T>
    data class Invalid(val reason: String): Outcome<Nothing>
}
fun parsePositive(raw: String): Outcome<Int> =
    raw.toIntOrNull()?.takeIf { it > 0 }?.let { Outcome.Ok(it) }
        ?: Outcome.Invalid("Expected a positive integer")

suspend fun <T, R> List<T>.parallelMap(transform: suspend (T) -> R): List<R> =
    coroutineScope { map { item -> async { transform(item) } }.awaitAll() }

fun main() = runBlocking {
    println(listOf("2", "-1", "3").parallelMap { parsePositive(it) })
}
