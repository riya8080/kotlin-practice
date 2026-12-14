package `Kotlin-Basic`.`05_Classes`

//Member function with return value

class REmployee(
    val name: String,
    val monthlySalary: Int
){
    fun calculateAnnualSalary(): Int{
        return monthlySalary * 12
    }
}

fun main(){
    val employee = REmployee("Rahul", 30000)

    val annualSalary = employee.calculateAnnualSalary()

    println("Annual Salary: $annualSalary")
}