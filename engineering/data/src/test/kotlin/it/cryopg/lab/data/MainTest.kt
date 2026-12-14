package it.cryopg.lab.data

import kotlin.test.*
import java.sql.DriverManager
class MainTest {
    @Test fun parameterizedAndRollback() = DriverManager.getConnection("jdbc:sqlite::memory:").use { db ->
        val s = NoteStore(db); s.init()
        s.insert("O'Reilly")
        assertFailsWith<IllegalArgumentException> { s.insertBatch(listOf("valid", "")) }
        assertEquals(listOf("O'Reilly"), s.all())
    }
}
