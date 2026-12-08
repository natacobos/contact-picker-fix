// Checks the three fixes. Do not edit this folder. Run from the repository folder: sh check/check.sh

fun checkInitials(): Boolean {
    val picker = ContactSearch(emptyList())
    fun of(name: String) = picker.initials(Contact(1, name, null))
    return of("ana lopez") == "AL" && of("Mia  Kim") == "MK" && of(" Zoë Chen ") == "ZC" &&
        of("Omar") == "O" && of("") == "?" && of("   ") == "?" && of("José Luis Núñez") == "JL"
}

fun checkSearch(): Boolean {
    val names = listOf("José Núñez", "Ana Lopez", "Zoë García", "JOSEFINA Kim", "Mia Chen")
    val contacts = (0 until 2_000).map { Contact(it, names[it % names.size] + " $it", null) }
    val picker = ContactSearch(contacts)
    Text.normalizeCalls = 0
    val typed = listOf("j", "jo", "jos", "jose", "Jose", "JOSÉ", "zoe", "garcia", "x", "")
    val all = typed.map { picker.search(it) }
    val callsOk = Text.normalizeCalls <= contacts.size + 2 * typed.size
    val expectedJose = contacts.filter { it.name.startsWith("José") || it.name.startsWith("JOSEFINA") }
    val expectedZoe = contacts.filter { it.name.startsWith("Zoë") }
    return callsOk && all[3] == expectedJose && all[5] == expectedJose && all[6] == expectedZoe &&
        all[7] == expectedZoe && all[8].isEmpty() && all[9] == contacts
}

fun checkRecent(): Boolean {
    val contacts = listOf(
        Contact(1, "Omar", 500L), Contact(2, "Ana", null), Contact(3, "Mia", 900L),
        Contact(4, "Liam", 900L), Contact(5, "Zoë", 100L), Contact(6, "Noah", 700L), Contact(7, "Chen", 300L),
    )
    val picker = ContactSearch(contacts)
    return picker.recent(4).map { it.name } == listOf("Liam", "Mia", "Noah", "Omar") &&
        picker.recent().map { it.name } == listOf("Liam", "Mia", "Noah", "Omar", "Chen")
}

fun main() {
    val cases = listOf(
        "1. Initials never crash (\"?\" for no name)" to ::checkInitials,
        "2. Search normalizes each contact once" to ::checkSearch,
        "3. Recent: most recently paid first" to ::checkRecent,
    )
    var working = 0
    for ((label, check) in cases) {
        val ok = try { check() } catch (e: Throwable) { false }
        if (ok) working++
        println((if (ok) "pass  " else "-     ") + label)
    }
    println("Fixes working: $working/3")
}
