package functions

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

fun main(){
    checkEmployeeAge(16)
    checkEmployeeAge(25)
}

/*Note
- Early returns help reduce nested if conditions.
- Code becomes easier to read.
- return immediately exits the function.
- In a function returning a value, make sure every possible execution
path returns the required type.*/