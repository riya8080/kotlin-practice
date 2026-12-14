package `Kotlin-Basic`.`04_Functions`

fun studentDetails(
    name: String,
    age: Int,
    course: String
) {
    println("$name is $age year old")
    println("course: $course")
}

fun main() {
    studentDetails(
        name = "Komal",
        age = 25,
        course = "Kotlin"
    )
}

/*Note
* Name = "Komal is a name argument.
* you don't have to remember the parameter order when using name argument.
* They improve readability.
* They are especially useful when function have multiple parameter */