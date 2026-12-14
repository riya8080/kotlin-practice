package `Kotlin-Basic`.`02_Collection`

/*
Set : Whereas lists are ordered and allow duplicate items,
sets are unordered and only store unique items.
*/
fun main() {
    val numbers = setOf(10, 20, 30, 20, 10)

    println("Number: $numbers")
    //count
    println("the set has: ${numbers.count()} items")

    println("Contains 20: ${numbers.contains(20)}")

    val mutableNumbers = mutableSetOf(10, 20, 30)

    mutableNumbers.add(40)
    mutableNumbers.remove(10)

    print("Updated: $mutableNumbers")
}

/*Notes:
* To create a read only set 'Set', use the 'setOf()' function.
* To create a mutable set 'MutableSet', use the 'mutableSetOf()' function.
* */