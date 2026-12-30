package `Advanced-Kotlin`.`03-OOPS`

/** A companion object contains members associated with class rather than a particular instance */

class CUser private constructor(val name: String){
    companion object {
        const val DEFAULT_NAME = "Guest"

        fun createDefault(): CUser{
            return CUser(DEFAULT_NAME)
        }
    }

}

fun main(){
    val user = CUser.createDefault()

    println(user.name)
    println(CUser.DEFAULT_NAME)
}