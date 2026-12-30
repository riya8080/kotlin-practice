package `Advanced-Kotlin`.`03-OOPS`

/**Inheritance
 * Allows one class to acquire and extends the behavior of another class
 * Parent class: Base class
 * Child class: Derived class*
 *
 * Kotlin classes are final by default. To allow inheritance, we use open*/

open class Animal{

    open fun makeSound(){
        println("Animal makes a sound")
    }
}

class Dog : Animal(){
    override fun makeSound() {
        println("Dog barks")
    }
}

fun main(){
    val dog = Dog()
    dog.makeSound()
}

/**
 * Important keywords:
 * Keyword	        Purpose
 * open	     -      Allows inheritance or overriding
 * override	 -      Replaces an inherited open implementation
 * super	 -      Accesses parent-class implementation
 * final	 -      Prevents further overriding or inheritance
 *
 * Real-world Android use case: AndroidX ComponentActivity is a base class used by activities that need lifecycle-aware
 * Android functionality.*/