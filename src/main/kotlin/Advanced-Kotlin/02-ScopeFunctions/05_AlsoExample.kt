package `Advanced-Kotlin`.`02-ScopeFunctions`

data class User2(
    val name: String,
    val age: Int
)
fun main(){
    val user = User2("Riya", 35).also{
        println("Create user: ${it.name}")
    }
    println(user)
}

/**Note
 * Quick comparison
 * Function	        Reference	        Return value	        Common use
 * let	                it	            Lambda result	        Nullable handling
 * run	                this	        Lambda result	        Calculate a result
 * with	                this	        Lambda result	        Group object operations
 * apply	            this	        Original object	        Object configuration
 * also	                it	            Original object	        Logging and debugging
 * Easy way to remember:
 * - let → Work with the object.
 * - run → Calculate something.
 * - with → Work with an existing object.
 * - apply → Configure an object.
 * - also → Do something extra.*/