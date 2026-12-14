package it.cryopg.lab.devops

data class Config(val port: Int, val environment: String)
fun parseConfig(env: Map<String, String>): Config {
    val port = env["PORT"]?.let { requireNotNull(it.toIntOrNull()) } ?: 8080
    require(port in 1..65535)
    val mode = env["APP_ENV"] ?: "dev"
    require(mode in setOf("dev", "test", "prod"))
    return Config(port, mode)
}
fun main() = println(parseConfig(System.getenv()))
