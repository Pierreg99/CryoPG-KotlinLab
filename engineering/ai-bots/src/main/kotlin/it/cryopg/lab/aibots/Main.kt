package it.cryopg.lab.aibots

fun interface ReplyProvider { fun reply(input: String): String }
class OfflineProvider : ReplyProvider {
    override fun reply(input: String) = "Local demo: " + input.reversed()
}
class Bot(private val provider: ReplyProvider) {
    fun handle(input: String): String {
        require(input.isNotBlank() && input.length <= 500) { "Input must contain 1–500 characters" }
        return when (input.trim()) {
            "/help" -> "/help, /echo <text>"
            else -> if (input.startsWith("/echo ")) provider.reply(input.removePrefix("/echo ").trim())
                    else "Unknown command. Use /help."
        }
    }
}
fun main(args: Array<String>) = println(Bot(OfflineProvider()).handle(args.joinToString(" ").ifBlank { "/help" }))
