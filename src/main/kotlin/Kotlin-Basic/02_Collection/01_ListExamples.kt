package `Kotlin-Basic`.`02_Collection`

fun main() {

    // 1. Immutable list
    val languages = listOf(
        "Java",
        "Kotlin",
        "Python",
        "Java"
    )

    println("Languages: $languages")

    // 2. Access elements
    println("First: ${languages[0]}")
    println("Second: ${languages[1]}")

    // 3. List size
    println("Total: ${languages.size}")

    // 4. Check element
    println("Contains Kotlin: ${languages.contains("Kotlin")}")

    // 5. Loop through list
    for (language in languages){
        println(language)
    }

    //6. Filtered elements
    val filtered = languages.filter{ it.startsWith("K")}
    println("Filtered: $filtered")

    //7. Transform elements
    val uppercase = languages.map{it.uppercase()}
    println("Uppercase: $uppercase")

    //8. Remove Duplicates
    val uniqueLanguages = languages.distinct()
    println("Unique Languages: $uniqueLanguages")


    /*Note
    Function-> Purpose
    listOf() -> Creates read-only list
    mutableListOf() -> Creates modifiable list
    filter{} -> Selects matching elements
    map{} -> Transforms elements
    distinct() -> Remove duplicates
    contains() -> Checks an elements
    size -> Returns elements count
    forEach{} -> Iterates through elements
    */
}
