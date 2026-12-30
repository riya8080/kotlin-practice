package `Advanced-Kotlin`.`02-ScopeFunctions`

/**
 * ruin-Execute operation and return a result */
fun main(){
    val name = "Kotlin"
    val result = name.run{
        uppercase()
    }
    println(result)

    //2 example
    val message = "Android".run{
        val uppercase  = uppercase()
        "Welcome to $uppercase"
    }
    println(message)
}