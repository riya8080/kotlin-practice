package `Kotlin-Basic`.`05_Classes`

/**
 * Member function with parameters
 * */
class Calculator {

    fun add(a: Int, b: Int) {
        println("Addition: ${a + b}")
    }

    fun multiply(a: Int, b: Int) {
        println("Multiplication: ${a * b}")
    }
}

fun main(){

    val calculator = Calculator()

    calculator.add(2,3)
    calculator.multiply(5,4)
}
