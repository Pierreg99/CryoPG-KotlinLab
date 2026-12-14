package it.cryopg.lab.games

data class World(val tick: Long = 0, val x: Int = 0)
enum class Input { LEFT, RIGHT, IDLE }
fun step(world: World, input: Input): World {
    require(world.x in -100..100 && world.tick in 0 until Long.MAX_VALUE)
    val delta = when(input) { Input.LEFT -> -1; Input.RIGHT -> 1; Input.IDLE -> 0 }
    return World(world.tick + 1, (world.x + delta).coerceIn(-100, 100))
}
fun replay(inputs: List<Input>): World = inputs.fold(World(), ::step)
fun main() = println(replay(listOf(Input.RIGHT, Input.RIGHT, Input.LEFT)))
