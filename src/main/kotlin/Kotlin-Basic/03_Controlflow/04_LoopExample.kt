package `Kotlin-Basic`.`03_Controlflow`

fun main() {
    /*
    A loop repeats a block of code until it has finished processing
    its values or a condition tells it to stop
    for loop
    while loop
    do-while loop
    break and continue
    practice loop exercises
    */

    //1. loop
    println(1)
    println(2)
    println(3)
    println(4)
    println(5)
    println("--------------------")

    //2. for loop
    for (number in 1..5) {
        println(number)
    }
    println("--------------------")

    //for loop with step
    for (number in 2..10 step 2) {
        println(number)
    }
    println("--------------------")

    //3.while loop
    /* while can be used in two ways:
    To execute a code block while a conditional expression is true. (while)
    To execute the code block first and then check the conditional expression. (do-while)
    * */
    var cakeEaten = 0
    var cakeBaked = 0
    while (cakeEaten < 3) {
        println("Eat a cake")
        cakeEaten++
    }

    //4. do-while
    do{
        println("Bake a cake")
        cakeBaked++
    }while(cakeBaked < cakeEaten)

}

/*Note
for: useful when iterating over a range or collection.
while: useful when repetition depends on a condition.
*/