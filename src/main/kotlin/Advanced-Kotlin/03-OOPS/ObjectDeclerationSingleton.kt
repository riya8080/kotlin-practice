package `Advanced-Kotlin`.`03-OOPS`

/**Sometimes an application needs one shared object rather than creating multiple instances
 *
 * Kotlin provide the object keyword
 */

object AppLogger {
    fun log(message: String){
        println("LOG: $message")
    }
}

fun main(){
    AppLogger.log("Application started")
}

/** There is no need to call a constructor.

Android use case: Shared logging utilities or stateless application-wide helpers.

Kotlin object declarations are initialized safely on first access.*/