package `Advanced-Kotlin`.`03-OOPS`

/** Abstraction means exposing what an object can do while hiding the details of how it does it.
Kotlin supports abstraction through:
- Abstract classes.
- Interfaces.

Important:
- An abstract class cannot be instantiated directly.
- An abstract function has no implementation in the abstract class.
- A concrete child class must implement inherited abstract members.
Real-world Android use case: A common base contract can define operations while individual implementations
handle the details.
 */

//1. Abstract class
abstract class Vehicle {
    abstract fun start()

    fun stop() {
        println("Vehicle stopped")
    }
}

class ElectricCar : Vehicle() {
    override fun start() {
        println("Electric car started")
    }
}

//2. Interfaces
/*An interface defines a contract that a class agrees to implement.
It describes what a class must provide, without requiring all implementing classes to
share the same parent class.*/

interface BluetoothDevice {
    fun connect()
    fun disconnect()

    fun deviceInfo() {
        println("Bluetooth device")
    }
}

class SmartWatch : BluetoothDevice {

    override fun connect() {
        println("SmartWatch connected")
    }

    override fun disconnect() {
        println("SmartWatch disconnected")
    }

}

fun main() {
    val vehicle = ElectricCar()
    vehicle.start()

    //Interface
    val watch = SmartWatch()
    watch.connect()
    watch.deviceInfo()
    watch.disconnect()

}

/** Why use interfaces?
Suppose your Android application supports:
- Bluetooth devices.
- NFC devices.
- Wi-Fi devices.
You can define a common contract and create different implementations.
Interface vs Abstract Class
Feature	                    Interface	                                Abstract class
Object creation	            Cannot instantiate directly	                Cannot instantiate directly

Constructor	                No constructors	                            Can have constructors

Multiple inheritance	    A class can implement multiple interfaces	A class can inherit only one class

Properties	                Abstract properties or accessor             Can hold state
implementations

Functions	                Abstract or implemented	                    Abstract or implemented

Purpose	                    Define a contract	                        Share common state and behavior

Remember: Kotlin interfaces can provide default implementations, but they cannot hold backing fields for properties.*/
