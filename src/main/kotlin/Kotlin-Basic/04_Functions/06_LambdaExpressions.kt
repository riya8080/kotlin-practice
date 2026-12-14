package `Kotlin-Basic`.`04_Functions`

/**
 * A lambda expression is an anonymous function(a function without a name)
 * It allows you to write the function directly inside a variable or pass it as argument to another function
 * val variableName = { parameters -> expression}
 * {} - Contains the lambda body
 * -> - Separates parameters from the function body
 * Parameters - I put values
 */

fun main() {

    //1. example
    val add = { a: Int, b: Int -> a + b }
    val result = add(10, 20)
    println("Addition: $result")

    //2. example
    val greet = { name: String ->
        println("Hello $name!")
    }
    greet("Riya")

    //3.example
    val upperCaseString = { text: String -> text.uppercase()}
    println(upperCaseString("hello"))
}

/**
 * If you declare a lambda without parameter, then there is no need to use-> For
 * eg: {println("log message"}
 */

