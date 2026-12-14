package `Kotlin-Basic`.`05_Classes`

class Student1(
    val name: String,       //Properties in class constructor (parentheses)
    var age: Int
){
    val college: String = "ABC College" //properties declared inside {} class body
}

fun main()
{
    val student = Student1("Suma", 25)
    println(student.name)
    println(student.age)
    println(student.college)

    //Changing property values
    println("Before: ${student.age}")
    student.age = 26
    println("After: ${student.age}")
}




/**
 * ## Properties in Kotlin
 *
 * Properties represent the characteristics or data of a class.
 *
 * ### Types
 *
 * 1. val – Read-only property.
 * 2. var – Mutable property.
 *
 * ### Declaration inside constructor
 *
 * class Student(
 *     val name: String,
 *     var age: Int
 * )
 *
 * ### Declaration inside class body
 *
 * class Student(val name: String) {
 *     val college = "ABC College"
 * }
 *
 * ### Default values
 *
 * class Student(
 *     val name: String,
 *     var age: Int = 20
 * )
 *
 * ### Important points
 *
 * - val cannot be reassigned.
 * - var can be reassigned.
 * - Properties can be declared in constructor or class body.
 * - Properties can have default values.
 * - Access properties using object.propertyName.*/