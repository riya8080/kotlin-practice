package `Kotlin-Basic`.`04_Functions`

/* Early return allows a function to stop execution immediately
when a particular condition is met

In kotlin, we use the return keyword to exit a function
*/

fun checkEmployeeAge(age: Int) {
    if (age < 18) {
        println("Employee is not eligible")
        return
    }
    println("Employee is eligible")
}

val registeredUsernames = mutableListOf("john_doe","jane_smith")
val registeredEmails = mutableListOf("john@example","jane@example.com")

fun registerUser(username: String, email: String): String {
    if(username in registeredUsernames){
        return "Username already taken. Please choose a diffrent username."
    }

    if(email in registeredEmails){
        return "Email is already registered. Please use a diffrent email."
    }

    registeredUsernames.add(username)
    registeredEmails.add(email)

    return "User registered successfully: $username"
}

fun main(){
    checkEmployeeAge(16)
    checkEmployeeAge(25)

    println(registerUser("john_doe","newjohn@example.com"))
    println(registerUser("new_user","newuser@example.com"))

}

/*Note
- Early returns help reduce nested if conditions.
- Code becomes easier to read.
- return immediately exits the function.
- In a function returning a value, make sure every possible execution
path returns the required type.*/