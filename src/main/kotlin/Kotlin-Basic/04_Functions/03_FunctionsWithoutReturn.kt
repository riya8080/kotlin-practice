package `Kotlin-Basic`.`04_Functions`

/**
 * A function without a return value performs an action but does
 * not send any result back to the caller
 */

fun displayEmployee(name: String, age: Int){
    println("Employee Name: $name")
    println("Employee Age: $age")
}

fun main(){
    displayEmployee("Suma",25)
}