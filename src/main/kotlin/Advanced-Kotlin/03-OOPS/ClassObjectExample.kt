package `Advanced-Kotlin`.`03-OOPS`


/**Object-Oriented Programming is a programming approach in which we organize code around objects rather than writing all functionality as separate procedures.

An object represents something that has:
- State: Data or properties.
- Behavior: Actions or functions.

Why do we need OOP
OOP helps us:
1. Organize code into reusable classes.
2. Protect data from unwanted modification.
3. Reuse behavior through inheritance.
4. Achieve flexibility through polymorphism.
5. Hide implementation details through abstraction.
6. Make large applications easier to maintain and test.

These are the foundation of OOP.

Class: A blueprint or template that defines properties and behavior.
Object: An actual instance created from a class.
 * */

class Car{
    var brand = "Toyota"
    var color = "Yellow"

    fun start(){
        println("Car started")
    }
}

fun main(){
    val car1 = Car()
    println(car1.brand)
    println(car1.color)

    car1.start()
}
/**
 * Understanding:
 * - class Car defines the blueprint.
 * - brand and color are properties.
 * - start() is a member function.
 * - Car() creates an object.
 * - car1 holds a reference to that object.
 * - car1.start() calls its function.
 * Important: A class is not the object itself. The object is an instance created from that class.*/