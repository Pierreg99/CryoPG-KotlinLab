package it.cryopg.lab.data

import java.sql.Connection
import java.sql.DriverManager

class NoteStore(private val db: Connection) {
    fun init() { db.createStatement().use { it.execute("CREATE TABLE IF NOT EXISTS notes (id INTEGER PRIMARY KEY, title TEXT NOT NULL)") } }
    fun insert(title: String) {
        require(title.isNotBlank() && title.length <= 200)
        db.prepareStatement("INSERT INTO notes(title) VALUES (?)").use {
            it.setString(1, title); it.executeUpdate()
        }
    }
    fun all(): List<String> = db.createStatement().use { s ->
        s.executeQuery("SELECT title FROM notes ORDER BY id").use { r ->
            buildList { while (r.next()) add(r.getString(1)) }
        }
    }
    fun insertBatch(titles: List<String>) {
        require(db.autoCommit)
        db.autoCommit = false
        try { titles.forEach(::insert); db.commit() }
        catch (e: Exception) { db.rollback(); throw e }
        finally { db.autoCommit = true }
    }
}
fun main() = DriverManager.getConnection("jdbc:sqlite::memory:").use { db ->
    val store = NoteStore(db); store.init(); store.insertBatch(listOf("Kotlin", "SQLite")); println(store.all())
}
