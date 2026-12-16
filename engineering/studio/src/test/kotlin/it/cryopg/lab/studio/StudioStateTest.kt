package it.cryopg.lab.studio
import kotlin.test.*
import it.cryopg.lab.shared.Counter
class StudioStateTest {
    @Test fun actionsAndLocale() {
        val original = StudioState(Counter(Int.MAX_VALUE))
        assertEquals(0, original.increment().counter.value)
        assertEquals(0, original.reset().counter.value)
        assertEquals("Hallo", original.toggleLanguage().label("Hello", "Hallo"))
        assertEquals(Int.MAX_VALUE, original.counter.value)
    }
}
