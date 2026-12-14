package `Kotlin-Basic`.`04_Functions`

/**
 * A single-expression function is a function that contains only one expression
 **/

fun calculateSalary(basicSalary: Double, bonus: Double): Double =
    basicSalary + bonus

fun main(){
    val salary = calculateSalary(30000.0, 5000.0)
    println("Total Salary: $salary")

    println(add1(2,4))
    println(add2(4,6))
}

//normal function
fun add1(a:Int, b:Int): Int{
    return a + b
}

//Single- expression function
fun add2(a: Int, b: Int): Int = a + b
