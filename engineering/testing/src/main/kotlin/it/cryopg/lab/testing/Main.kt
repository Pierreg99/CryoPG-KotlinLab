package it.cryopg.lab.testing

import kotlin.system.measureNanoTime
fun checksum(values: IntArray): Long = values.fold(0L) { total, value -> total + value }
data class Sample(val result: Long, val nanos: Long)
fun sample(size: Int): Sample {
    require(size in 1..1_000_000)
    val values = IntArray(size) { it }
    var result: Long
    val elapsed = measureNanoTime { result = checksum(values) }
    return Sample(result, elapsed)
}
fun main() {
    repeat(5) { sample(100_000) }
    println(sample(100_000))
}
