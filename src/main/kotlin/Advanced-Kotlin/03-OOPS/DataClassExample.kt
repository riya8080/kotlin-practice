package `Advanced-Kotlin`.`03-OOPS`

//A data class is designed to hold data
data class User(
    val id: Int,
    val name: String,
    val email: String
)

fun main(){
    val user1 = User(1, "Riya", "riya@example.com")

    val user2 = user1.copy(name = "Alex")

    println(user1)
    println(user2)
    println(user1 == user2)
}

/**Kotlin automatically generates useful functions:
- toString() – readable object representation.
- equals() – compares property values.
- hashCode() – supports hash-based collections.
- copy() – creates a copy with selected changes.
- componentN() – supports destructuring declarations.
Android use case: API response models, Room entities, UI state and configuration data.

Important: copy() performs a shallow copy. If a data class contains a mutable list, the copied object may still
refer to the same list.*/