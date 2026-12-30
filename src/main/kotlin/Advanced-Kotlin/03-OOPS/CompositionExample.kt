package `Advanced-Kotlin`.`03-OOPS`

import kotlin.math.E

/**Composition - An important design concept
 * Composition means building class by combining object of other classes
 * Instead of always using inheritance, we can create object that contain other objects
 * */

class Engine{
    fun start(){
        println("Engine started")
    }
}

class CCar(
    private val engine: Engine
){
    fun startCar(){
        engine.start()
        println("Car started")
    }
}

fun main(){
    val engine = Engine()
    val car = CCar(engine)

    car.startCar()
}

/**Here, a Car has an Engine.

This is called a has-a relationship.

Compare:
- Inheritance: Dog is an Animal.
- Composition: Car has an Engine.
In Android development, composition is extremely useful for building maintainable applications. A ViewModel can use a
repository, and a repository can use an API service or database.*/