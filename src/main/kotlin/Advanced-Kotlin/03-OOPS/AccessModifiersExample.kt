package `Advanced-Kotlin`.`03-OOPS`

/**
 * Access modifiers control where classes, properties and functions can be accessed.
 *
 * Kotlin has four access modifiers.
 * Modifier	Accessibility
 * public	Accessible everywhere; default
 * private	Accessible within the declaring scope
 * protected	Accessible in the declaring class and subclasses
 * internal	Accessible within the same Kotlin module*/

open class Employee{
    public val name = "Riya"

    private val salary = 50000

    protected fun employeeDetails(){
        println("Employee details")
    }

    internal fun department(){
        println("Android")
    }
}

class Developer : Employee(){
    fun showDetails(){
        println(name)
        employeeDetails()
    }
}

fun main(){
    val developer = Developer()
    println(developer.department())
    println(developer.showDetails())
}

/**Important:
 * - salary cannot be accessed directly outside Employee.
 * - employeeDetails() can be accessed by its subclass.
 * - department() is available within the same module.
 * - name is publicly accessible.*/