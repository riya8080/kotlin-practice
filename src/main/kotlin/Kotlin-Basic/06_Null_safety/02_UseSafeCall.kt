package `Kotlin-Basic`.`06_Null_safety`

/**
 * A safe call allows us to access a property or function only when the object is not null.
 * We use the ?. operator.*/

class SStudent(
    val name: String
)

fun main(){
    //1. Safe Call (?.) operator
    var user: String? = "Safeena"
    println(user?.length)

    user = null             // if it is null, Kotlin returns null.
    println(user?.length)   // No NullPointerException occurs from this safe call.

    //2.Safe Call with Class Properties
    val student : SStudent? = SStudent("Kunal")
    println(student?.name)

    val student2 : SStudent? = null
    println(student2?.name)

    /**
     *Android example: Suppose an API response contains an optional user
     *  profile. You can safely access its name:
     *  val userName = user?.name
     */

}