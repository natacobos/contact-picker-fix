import java.text.Normalizer

// The logic behind the contact picker of the "send money" screen: each contact shows a circle with their
// initials, the user searches contacts by name as they type, and the people they paid most recently are
// shown at the top.

data class Contact(
    val id: Int,
    val name: String,
    val lastPaidAt: Long?, // when the user last paid this contact (milliseconds); null if never
)

object Text {
    var normalizeCalls = 0

    /** "José Núñez" -> "jose nunez": lowercase, without accents. Slow: it is called a lot. */
    fun normalize(text: String): String {
        normalizeCalls++
        val decomposed = Normalizer.normalize(text, Normalizer.Form.NFD)
        return decomposed.replace(Regex("\\p{M}+"), "").lowercase()
    }
}

class ContactSearch(private val contacts: List<Contact>) {

    /** Initials for the circle: the first letter of the first two words, "ana lopez" -> "AL".
     *  A contact with no name shows "?". */
    fun initials(contact: Contact): String =
        contact.name.split(" ").take(2).map { it[0].uppercaseChar() }.joinToString("")

    /** Called on every keystroke. Contacts whose name contains the typed text, ignoring case and accents,
     *  in the original order. "jose" finds "José Núñez". */
    fun search(query: String): List<Contact> {
        val typed = Text.normalize(query)
        return contacts.filter { Text.normalize(it.name).contains(typed) }
    }

    /** Up to [limit] contacts the user has paid before: the most recently paid first;
     *  if two were paid at the same moment, by name (A to Z). */
    fun recent(limit: Int = 5): List<Contact> =
        contacts
            .filter { it.lastPaidAt != null }
            .sortedWith(compareBy<Contact> { it.lastPaidAt }.thenBy { it.name })
            .take(limit)
}
