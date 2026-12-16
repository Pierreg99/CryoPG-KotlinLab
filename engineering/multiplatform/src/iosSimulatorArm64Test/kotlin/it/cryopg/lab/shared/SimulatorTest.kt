package it.cryopg.lab.shared
import kotlin.test.*
class SimulatorTest {
    @Test fun sharedLogicOnIosSimulator() {
        assertEquals(1, Counter().increment().value)
        assertEquals(0, Counter(Int.MAX_VALUE).increment().value)
        assertEquals("CryoPG KotlinLab on iOS", greeting("iOS"))
    }
}
