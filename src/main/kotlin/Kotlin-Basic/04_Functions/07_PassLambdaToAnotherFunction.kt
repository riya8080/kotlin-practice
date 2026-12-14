package `Kotlin-Basic`.`04_Functions`

/**
 * Passing a lambda to another function
 * Kotlin allows us to pass a lambda expression as an argument to another function
 * This means one function can receive function as its parameter and executes it.
 * This concept is called a Higher-Order Function
 * */


fun performAction(action: () -> Unit) {
    println("Starting action")

    action()

    println("Action completed")

}

fun calculate(
    a: Int,
    b: Int,
    operation: (Int, Int) -> Int
) {
    val result = operation(a, b)
    println("Result: $result")
}

fun main() {
    performAction {
        println("Hello Kotiln!")
    }

    calculate(10, 20) { x, y -> x + y }
}