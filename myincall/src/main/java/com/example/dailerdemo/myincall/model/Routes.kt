package com.example.dailerdemo.myincall.model

object Routes {
    const val Recents = "recents"
    const val Contacts = "contacts"
    const val Favorites = "favorites"
    const val Dialpad ="dialpad"
    const val Detail = "details/{id}"
}

data class Contact(
    val id: String,
    val name: String,
    val phone: String,
    val label: String = "Mobile",
    val avatar: Int? = null // drawable resource
)

data class RecentCall(
    val contactId: String,
    val type: CallType,
    val timestamp: Long
)

enum class CallType { Incoming, Outgoing, Missed }

val sampleContacts = listOf(
    Contact("1", "Alice Johnson", "+1 555-201-8842"),
    Contact("2", "Michael Chen", "+1 555-992-1134", label = "Work"),
    Contact("3", "Sofia Martinez", "+1 555-443-2211"),
    Contact("4", "Daniel Kim", "+1 555-771-0045"),
    Contact("5", "Emma Davis", "+1 555-330-9988"),
    Contact("6", "Liam Patel", "+1 555-882-4410"),
    Contact("7", "Noah Thompson", "+1 555-119-7722"),
    Contact("8", "Olivia Brown", "+1 555-663-5500"),
    Contact("9", "Ethan Wilson", "+1 555-447-8899"),
    Contact("10", "Ava Robinson", "+1 555-220-3344"),
    Contact("11", "Lucas Wright", "+1 555-778-9911"),
    Contact("12", "Mia Anderson", "+1 555-552-6677"),
    Contact("13", "Benjamin Clark", "+1 555-990-1122"),
    Contact("14", "Harper Lewis", "+1 555-774-3300"),
    Contact("15", "James Walker", "+1 555-661-8822"),
    Contact("16", "Isabella Young", "+1 555-443-5599"),
    Contact("17", "Alexander Hall", "+1 555-221-7788"),
    Contact("18", "Charlotte King", "+1 555-889-0044"),
    Contact("19", "Henry Scott", "+1 555-332-9911"),
    Contact("20", "Amelia Turner", "+1 555-110-7733")
)

val sampleRecents = listOf(
    RecentCall("1", CallType.Missed, System.currentTimeMillis() - 5 * 60_000),
    RecentCall("3", CallType.Outgoing, System.currentTimeMillis() - 30 * 60_000),
    RecentCall("7", CallType.Incoming, System.currentTimeMillis() - 2 * 60 * 60_000),
    RecentCall("12", CallType.Missed, System.currentTimeMillis() - 4 * 60 * 60_000),
    RecentCall("5", CallType.Outgoing, System.currentTimeMillis() - 24 * 60 * 60_000),
    RecentCall("18", CallType.Incoming, System.currentTimeMillis() - 48 * 60 * 60_000)
)

val sampleFavorites = listOf(
    sampleContacts[0],  // Alice Johnson
    sampleContacts[2],  // Sofia Martinez
    sampleContacts[4],  // Emma Davis
    sampleContacts[7],  // Olivia Brown
    sampleContacts[10]  // Lucas Wright
)
