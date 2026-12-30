package `Advanced-Kotlin`.`02-ScopeFunctions`


data class User1(
    var name: String = "",
    var age: Int = 0
)

fun main(){
    val user = User1().apply{
        name = "Riya"
        age = 25
    }
    println(user)
}