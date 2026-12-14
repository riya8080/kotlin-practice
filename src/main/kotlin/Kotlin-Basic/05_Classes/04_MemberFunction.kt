package `Kotlin-Basic`.`05_Classes`

//Function inside a class

class MEmployee(
    val name: String,
    var salary: Int
) {
    fun displayDetails() {
        println("Employee Name: $name")
        println("Employee Salary: $salary")
    }
}

fun main() {
    val employee = MEmployee("Jack", 30000)
    employee.displayDetails()
}

/**
 * ## Member Functions
 *
 * A member function is a function declared inside a class.
 *
 * ### Syntax
 *
 * class Employee {
 *     fun displayDetails() {
 *         println("Employee Details")
 *     }
 * }
 *
 * ### Calling a member function
 *
 * val employee = Employee()
 * employee.displayDetails()
 *
 * ### Function with parameters
 *
 * fun add(a: Int, b: Int) {
 *     println(a + b)
 * }
 *
 * ### Function with return value
 *
 * fun calculateSalary(): Int {
 *     return 30000 * 12
 * }
 *
 * ### Important Points
 *
 * - Member functions are declared inside classes.
 * - They define the behaviour of objects.
 * - They can access class properties directly.
 * - They can accept parameters.
 * - They can return values.
 * - Call them using objectName.functionName().
 */