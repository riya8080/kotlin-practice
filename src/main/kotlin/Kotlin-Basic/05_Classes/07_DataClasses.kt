package `Kotlin-Basic`.`05_Classes`

/**
 * ## Data Classes
 *
 * A data class is used primarily to store data.
 *
 * ### Syntax
 *
 * data class Student(
 *     val name: String,
 *     val age: Int
 * )
 *
 * ### Automatically Generated Functions
 *
 * 1. toString() - Displays object properties.
 * 2. equals() - Compares object values.
 * 3. hashCode() - Generates hash code.
 * 4. copy() - Creates a copy of an object.
 * 5. componentN() - Supports destructuring.
 *
 * ### Important Points
 *
 * - Use the data keyword before class.
 * - Must have at least one primary constructor parameter.
 * - Primary constructor parameters must be val or var.
 * - == compares property values.
 * - === compares object references.
 * - copy() creates a new object.
 * - Commonly used for Android API response models.*/

data class DStudent(
    val name: String,
    val age: Int,
    val course: String
)

data class DStudent1(
    val name: String,
    val age: Int
)

data class DEmployee(
    val name: String,
    val salary: Int,
)

fun main(){
    val student = DStudent("Ashu", 25, "Android")
    println(student)


    //Comparing data class object
    val student1 = DStudent1("Riya", 25)
    val student2 = DStudent1("Riya", 25)
    println(student1 == student2)
    println(student1 === student2)

    //Copying a data class object
    val employee1 = DEmployee("Rahul",30000)
    val employee2 = employee1.copy()
    val employee3 = employee1.copy(salary = 40000)
    println(employee1)
    println(employee2)
    println(employee3)
}

/**
 * Data classes are very common in Android applications.
 * For example, when receiving API responses:
 * data class User(
 *     val id: Int,
 *     val name: String,
 *     val email: String
 * )
 *
 * When working with a user API response, this class can represent the user data.
 *
 * Other common uses:
 * - Retrofit API response models.
 * - Room database entities.
 * - RecyclerView list items.
 * - UI state models.
 * - Kotlin Flow and StateFlow data.
 * */