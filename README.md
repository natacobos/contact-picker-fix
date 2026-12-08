# Fix the contact picker

`ContactSearch.kt` is the logic behind the contact picker of a "send money" screen: each contact shows a circle
with their initials, the user searches contacts by name as they type, and the people they paid most recently are
shown at the top. There is no Android code and no Gradle project: just plain Kotlin.

See it working, from this folder:

```
sh run.sh
```

You need the Kotlin command-line compiler and a JDK: `kotlinc -version` and `java -version` should work in a
terminal. Nothing else to install. You may use your usual AI tool; we will watch how you use it. Please think out
loud.

## Your task: 8 minutes

Users report **3 problems** in production. Fix each one in `ContactSearch.kt`. They are independent: you can fix
them in any order.

1. **The app crashes for some contacts.** Showing the initials crashes for a contact with no name, or with extra
   spaces in the name (for example `"Mia  Kim"`). Initials are the first letter of the first two words (`"MK"`);
   a contact with no name shows `?`.
2. **Search is slow.** Users with 20,000 contacts see the screen freeze on every letter they type, because each
   search prepares (normalizes) every contact's name again. Each contact's name must be normalized only once, not on
   every search. Results must stay the same: ignoring case and accents, in the original order.
3. **Recent contacts are in the wrong order.** The most recently paid contact must come first; if two were paid at
   the same moment, by name from A to Z.

If one problem takes you more than 3 minutes, move on to the next.

At 8 minutes we stop. Then run, from this folder:

```
sh check/check.sh
```

It shows which fixes work. Do not edit the `check` folder.
