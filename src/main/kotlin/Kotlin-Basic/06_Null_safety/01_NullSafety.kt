package `Kotlin-Basic`.`06_Null_safety`

/**
 * # Kotlin Null Safety
 *
 * ## 1. Null Safety
 * Kotlin protects against NullPointerException.
 *
 * ## 2. Nullable Types
 * Use ? to allow null values.
 *
 * var name: String? = null
 *
 * ## 3. Check for Null
 * Sometimes we need to check whether a variable contains null before using it.
 * we can use if-else to check null.
 *
 * if (name != null) {
 *     println(name)
 * } else {
 *     println("Name is null")
 * }
 *
 * ## 4. Safe Calls (?.)
 * Access properties or functions safely. (only when the object is not null)
 *
 * val length = name?.length
 *
 * If name is null, result is null.
 *
 * ## 5. Elvis Operator (?:)
 * Provides a default value when the expression is null.
 *
 * val result = name ?: "Unknown"
 *
 * ## 6. Combined Example
 *
 * val length = name?.length ?: 0
 *
 * ## Important Symbols
 *
 * ?   - Nullable type
 * ?.  - Safe call
 * ?:  - Elvis operator
 * !=  - Not equal
 * */

fun main() {
    //1. Null safety: Non nullable variable
    var name: String = "Riya"
    println(name)
    name = "Rahul"
    println(name)
    println("------------------------------------")

    //name = null     //throw error
    //println(name)

    //2.Nullable Types
    var student: String? = "Komal"
    println(student)
    student = null
    println(student)
    println("------------------------------------")

    //3.Check for null values
    var user: String? = "Meenu"
    if(user != null){
        println("User: $user")
    }else{
        println("User is null")
    }
    println("------------------------------------")

    // When value is null
    var user1: String? = null
    if(user1 != null){
        println("Name: $user1")
    }else{
        println("Name is null")
    }

}