package `Kotlin-Basic`.`03_Controlflow`

//A range represents a sequence of values between a starting and ending value.
fun main() {
    val numbers = 1..5
    for (number in numbers) {
        println(number)
    }

    //2.downTo - reverse range
    for(number in 5 downTo 1){
        println(number)
    }

    /* 3. step - skip values
    Suppose you want to print only even number
    Here step 2 means increase by 2 each time
     */
    for (number in 2..10 step 2){
        println("even numbers: $number")
    }

    //4. combine downTo and step
     for (number in 10 downTo 2 step 2){
         println(number)
     }

    //same for char 'a'..'b'

}
