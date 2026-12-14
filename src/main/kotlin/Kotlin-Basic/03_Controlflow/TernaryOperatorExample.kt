package `Kotlin-Basic`.`03_Controlflow`

/*There is no ternary operator condition ? then :
else in Kotlin. Instead, if can be used as an expression.
If there is only one line of code per action, the curly braces {}
are optional:
 */

fun main() {
    // if as an expression
    val marks = 85
    val result = if(marks >=40){
        "Pass"
    }else{
        "Fail"
    }
    println(result)
    /* Remember: When using if as an expression, Kotlin requires an
    else branch so that a value is available for every outcome.
    */
}