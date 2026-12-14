package `Kotlin-Basic`.`06_Null_safety`

/**
 * The Elvis Operator(?:) provide a default value when a nullable expression is null
 * val result = nullableValue ?: defaultValue
 */


fun main(){
    //Elvis Operator
    var name: String? = "Kunal"
    val result= name ?: "Unknown"
    println(result)

    //When value is null
    val user:String? = null
    val result2 = user ?: "Unknown"
    println(result2)

    //Safe call + elvis operator
    val student: String? = null
    val lenght = student?.length ?: 0
    println(lenght)
}