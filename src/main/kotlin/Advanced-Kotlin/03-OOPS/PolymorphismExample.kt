package `Advanced-Kotlin`.`03-OOPS`

/** Polymorphism means once common parent type can represent different object types,
 * each providing its own behavior*/

/** 1. Run time Polymorphism
 * Even though both object are referenced as Payment, Kotlin executes
 * the overridden implementation belonging to the actual object
 *
 * This is running polymorphism through overriding*/

open class Payment(){
    open fun pay(){
        println("Processing payment")
    }
}

class CardPayment: Payment(){
    override fun pay() {
        println("Processing card payment")
    }
}

class UpiPayment: Payment(){
    override fun pay() {
        println("Processing UPI pay")
    }
}



/** Another related concepts it method overloading
 * 2. Compile-time Polymorphism
 * Same function name, different parameter types. This is compile-time overload resolution.
 * */

class Calculator{

    fun add(a: Int, b: Int): Int{
        return a + b
    }

    fun add(a: Double, b: Double): Double{
        return a + b
    }
}

/* */

fun main(){
    //1. Overloading
    val payments: List<Payment> = listOf(
        CardPayment(),
        UpiPayment()
    )

    payments.forEach {
        it.pay()
    }

    //2. Overloading
    val calc = Calculator()
    println(calc.add(1, 2))
    println(calc.add(2.0, 3.0))

}

