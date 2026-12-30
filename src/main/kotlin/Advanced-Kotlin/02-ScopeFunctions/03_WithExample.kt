package `Advanced-Kotlin`.`02-ScopeFunctions`

/**
 * with - Perform multiple operation on an object
 *
 * Where useful? When you want to access multiple properties or functions
 * of an existing object.
 * */

fun main(){
  val user = User("Riya", 25)
    val detils= with(user){
        "Name: $name, Age: $age"
    }
    println(detils)
}

data class User(
    val name: String,
    val age: Int)