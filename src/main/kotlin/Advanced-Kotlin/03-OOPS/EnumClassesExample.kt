package `Advanced-Kotlin`.`03-OOPS`

//Enum class represent a fixed set of constants

enum class OrderStatus{
    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELED
}

fun main(){

    val status = OrderStatus.SHIPPED

    when(status){
        OrderStatus.PENDING -> println("Order pending")
        OrderStatus.PROCESSING -> println("Order processing")
        OrderStatus.SHIPPED -> println("Order shipped")
        OrderStatus.DELIVERED -> println("Order delivered")
        OrderStatus.CANCELED -> println("Order cancelled")
    }
}

/**
 * Note
 * Android use case: Login status, order status, Bluetooth connection state and fixed UI categories.
 * */