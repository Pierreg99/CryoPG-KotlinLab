package it.cryopg.lab.shared
data class Counter(val value: Int = 0) {
    fun increment(): Counter = copy(value = if (value == Int.MAX_VALUE) 0 else value + 1)
    fun reset(): Counter = Counter()
}
fun greeting(platform: String): String = "CryoPG KotlinLab on " + platform
