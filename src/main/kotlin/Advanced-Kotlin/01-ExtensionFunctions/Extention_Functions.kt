package `Advanced-Kotlin`.`01-ExtensionFunctions`

fun main() {

    val name = "Android"
    println(name.addPrefix())

    val number = 10
    println(number.isEven())

    val sentence = "Kotiln makes Android development fun"
    println(sentence.wordCount())

    println("Hi ".repeatText(3))

    val username: String? = null
    println(username.displayValue())
}

//Example 1. Extension function for String
private fun String.addPrefix(): String {
    return "Hello, $this"
}

//Example 2. Extension function for Int
private fun Int.isEven(): Boolean {
    return this % 2 == 0
}

//Example 3. Extension function for String
private fun String.wordCount():Int {
    return this.trim()
        .split(Regex("\\s+"))
        .count{it.isNotEmpty()}
}

//Example 4. Extension function with a parameter
private fun String.repeatText(times: Int): String {
    return this.repeat(times)
}

//Example 5. Extension Function with nullable receiver
private fun String?.displayValue(): String {
    return this ?: "Unknown"
}
