package `Advanced-Kotlin`.`03-OOPS`

/** A constructor initializes an object when it is created
 * Kotlin support two types of constructor
 * 1.Primary constructor
 **/

class CEmployee(
    val name: String,
    val salary: Double
)

/** 2. Secondary constructor*/
class SEmployee(val name: String){
    var department: String = "Not assigned"

    constructor(name: String, department: String) : this(name){
        this.department =  department
    }
}

fun main(){
    val employee = CEmployee("Riya", 50000.0)

    println(employee.name)
    println(employee.salary)

    val employee1 = SEmployee("")
    println(employee1.department)
}
