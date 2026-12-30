package `Advanced-Kotlin`.`02-ScopeFunctions`

/*
 * let - Transform or work with an object
 * Uses it and returns the lambda result
 */

fun main() {
//01.Example
    val name = "Android"
    val result = name.let {
        "Welcome $it"
    }
    println(result)

    //02.Example
    val username: String = "Kunal"
    username?.let {
        println("Welcome $it")
    }
}