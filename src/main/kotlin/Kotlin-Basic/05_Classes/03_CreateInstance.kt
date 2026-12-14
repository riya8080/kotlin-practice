package `Kotlin-Basic`.`05_Classes`

class Employee(
    val name: String,
    var salary: Int
)

class Employee1(
    val name: String
)

fun main() {
    val employee1 = Employee("Rahul", 30000)
    val employee2 = Employee("Priya", 40000)
    val employee3 = Employee("Sam", 50000)
    println(employee1.name)
    println(employee2.name)
    println(employee3.name)

    //Updating individual instances
    employee1.salary = 35000

    println("${employee1.name}: ${employee1.salary}")
    println("${employee2.name}: ${employee2.salary}")

    //Comparing two instances
    val employee4 = Employee1("Rahul")
    val employee5 = Employee1("Rahul")

    println(employee4 == employee5)
    println(employee4 === employee5)

}


/**
 * ## Creating Instances
 *
 * An instance is an object created from a class.
 *
 * ### Syntax
 *
 * val employee1 = Employee("Rahul", 30000)
 *
 * ### Multiple Instances
 *
 * val employee1 = Employee("Rahul", 30000)
 * val employee2 = Employee("Priya", 40000)
 *
 * ### Important Points
 *
 * - One class can create multiple instances.
 * - Each instance maintains its own property values.
 * - Access properties using object.propertyName.
 * - Mutable properties can be updated independently.
 * - == checks structural equality.
 * - === checks referential equality.*/

