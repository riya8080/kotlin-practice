package `Advanced-Kotlin`.`03-OOPS`

// 1. Interface - abstraction
interface Connectable{
    fun connect()
    fun disconnect()
}

// 2. Parent class - inheritance
open class Device(
    val deviceName: String,
    val batteryLevel: Int
){
    init{
        require(batteryLevel in 0..100){
            "Battery level must be between 0 and 100"
        }
    }

    open fun displayInfo(){
        println("Device: $deviceName")
        println("Battery: $batteryLevel")
    }
}

// 3. Child class - inheritance and polymorphism
class BluetoothSenser(
    deviceName: String,
    batteryLevel: Int,
    val sensorType: String
): Device(deviceName, batteryLevel), Connectable{

    override fun connect() {
        println("$deviceName connected")
    }

    override fun disconnect() {
        println("$deviceName disconnected")
    }

    override fun displayInfo() {
        println("Name: $deviceName")
        println("Sensor: $sensorType")
        println("Battery: $batteryLevel")
    }
}

// 4. Encapsulation
class OShoppingCart{
    private val products = mutableListOf<String>()

    fun addProduct(product: String){
        products.add(product)
    }

    fun displayProducts(){
        println("Cart: $products")
    }
}

//5, Data class
data class OUser(
    val id: Int,
    val name: String
)

enum class OConnectionState{
    CONNECTED,
    DISCONNECTED,
    CONNECTING
}

// 7. Object declaration - Singleton
object OAppLogger{
    fun log(message: String){
        println("LOG: $message")
    }
}


// 8. Companion object
class AppConfig{
    companion object {
        const val APP_NAME = "Android Kotlin Mastery"
    }
}

// 9. Method overloading

class OCalculator{
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    fun add(a: Double, b: Double): Double {
        return a + b
    }
}

//Main function
fun main(){

    println("-----------Device-------")

    val sensor = BluetoothSenser(
        "Ble Sensor",
        85,
        "Temperature"
    )

    sensor.displayInfo()
    sensor.sensorType
    sensor.disconnect()

    println("\n---------Shopping cart-------")
    val cart = OShoppingCart()
    cart.addProduct("Mobile")
    cart.addProduct("Laptop")
    cart.displayProducts()

    println("\n--------- Data class ---------")
    val user = OUser(1, "Riya")
    println(user)

    val updateUser = user.copy(name = "Alex")
    println(updateUser)

    println("\n------- ENUM ---------")
    val state = OConnectionState.CONNECTED
    println(state)

    println("\n--------- Singleton------")
    OAppLogger.log("Application started")

    println("\n-------- Companion object--------")
    println(AppConfig.APP_NAME)

    println("\n------- Overloading----------")
    val calculator = OCalculator()
    println(calculator.add(10, 20))
    println(calculator.add(10.4, 20.5))
}