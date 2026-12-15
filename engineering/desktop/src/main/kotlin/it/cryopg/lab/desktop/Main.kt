package it.cryopg.lab.desktop

import javax.swing.*
import it.cryopg.lab.shared.Counter
import java.awt.BorderLayout

fun nextCount(current: Int): Int = Counter(current).increment().value
fun main() = SwingUtilities.invokeLater {
    var count = 0
    val label = JLabel("Count: 0", SwingConstants.CENTER)
    val button = JButton("Increment")
    button.addActionListener { count = nextCount(count); label.text = "Count: " + count }
    JFrame("CryoPG Kotlin Desktop").apply {
        defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        add(label, BorderLayout.CENTER)
        add(button, BorderLayout.SOUTH)
        setSize(440, 240)
        setLocationRelativeTo(null)
        isVisible = true
    }
}
