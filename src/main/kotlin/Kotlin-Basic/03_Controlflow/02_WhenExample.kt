package `Kotlin-Basic`.`03_Controlflow`

//Ise 'when' when you have a conditional expression with multiple branches
fun main() {
    val obj = "Hello"

    when (obj) {
        "1" -> println("One")
        "Hello" -> println("Greeting")
        else -> println("Unknown")
    }

    /*This example uses a when expression without a subject to check a
    chain of Boolean expressions:
     */


    val trafficLightState = "Red"

    val trafficAction = when {
        trafficLightState == "Green" -> "Go"
        trafficLightState == "Yellow" -> "Show down"
        trafficLightState == "Red" -> "Stop"
        else -> "Malfunction"
    }
    println(trafficAction)

    // You can also write
    val trafficAction1 = when(trafficLightState){
        "Green" -> "Go"
        "Yellow" -> "Stop"
        "Red" -> "Go"
        else -> "Malfunction"
    }
    println(trafficAction1)
}