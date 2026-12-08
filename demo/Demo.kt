// A small demo with 20,000 contacts. Run it from the repository folder with: sh run.sh

fun main() {
    val first = listOf("Ana", "José", "Mia", "Noah", "Zoë", "Liam", "Sofía", "Omar")
    val last = listOf("Lopez", "Núñez", "Smith", "Kim", "García", "Chen", "Müller", "Ali")
    val contacts = (0 until 20_000).map { i ->
        Contact(
            id = i,
            name = "${first[i % first.size]} ${last[(i / first.size) % last.size]} ${i}",
            lastPaidAt = if (i % 500 == 0) 1_700_000_000_000L + i * 1_000L else null,
        )
    }
    val picker = ContactSearch(contacts)

    println("Most recent first:")
    picker.recent(3).forEach { println("  ${it.name} (paid at ${it.lastPaidAt})") }

    Text.normalizeCalls = 0
    val started = System.nanoTime()
    var found = 0
    for (typed in listOf("j", "jo", "jos", "jose", "jose n")) {
        found = picker.search(typed).size
    }
    val millis = (System.nanoTime() - started) / 1_000_000
    println("Typing \"jose n\" letter by letter: $found contacts found, ${Text.normalizeCalls} normalize calls, $millis ms")

    println("Initials:")
    for (contact in listOf(Contact(1, "ana lopez", null), Contact(2, "Mia  Kim", null), Contact(3, "", null))) {
        println("  \"${contact.name}\" -> ${picker.initials(contact)}")
    }
}
