package `Kotlin-Basic`.`01_Basics`

fun main(){

    //Immutable variable
    val name = "Kotlin Developer"

    //Mutable variable
    var experience = 4

    println("Name: $name")
    println("Experience: $experience years")


    experience = 5
    println("Updated experience: $experience years")
}