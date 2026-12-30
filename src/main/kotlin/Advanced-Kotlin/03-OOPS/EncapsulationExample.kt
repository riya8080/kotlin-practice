package `Advanced-Kotlin`.`03-OOPS`

/**Encapsulation means combining data and the functions that operate on it inside a class,
 * while controlling access to that data.*/

class ShoppingCart {
    private val products = mutableListOf<String>()

    fun addProduct(product: String){
        products.add(product)
    }

    fun getProducts(): List<String>{
        return products.toList()
    }
}

fun main(){
    val cart = ShoppingCart()

    cart.addProduct("Laptop")
    cart.addProduct("Mobile")

    println(cart.getProducts())
}

/**Note
 *Why private?
 *
 * The internal mutable list cannot be accessed directly from outside the class.
 *
 * The class exposes controlled functions instead.
 *
 * Real-world Android use case: A repository can hide its internal cache and expose only approved operations such as
 * getProducts() and refreshProducts(). */