package `Kotlin-Basic`.`02_Collection`

fun main() {
    //Read-only list
    val names = listOf("Ravi", "Priya", "John")

    //Mutable list
    val employees = mutableListOf(
        "Ravi",
        "Priya",
        "John"
    )

    //Add element
    employees.add("Rahul")

    //Update element
    employees[0] = "Kumar"

    //Remove element
    employees.remove("John")

    println(names)
    println(employees)

    /*Note
    * listOf() - cannot modify through the list interface.
    * mutableListOf() - can add, remove and update elements.
    * */
}