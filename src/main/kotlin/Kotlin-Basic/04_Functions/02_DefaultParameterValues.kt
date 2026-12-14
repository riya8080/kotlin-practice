package `Kotlin-Basic`.`04_Functions`

fun greetUser(
    name: String,
    message: String = "Welcome"
){
    println("$message, $name!")
}

fun main(){
    greetUser("Meenu")
    greetUser("Heena", "Good Morning")
    greetUser("Kunal", "Good Evening")
}

/* Note
A default parameter value is a value assigned to a function
parameter when declaring the function
If the caller doesn't provide that argument, Kotlin automatically uses the default value.
* */