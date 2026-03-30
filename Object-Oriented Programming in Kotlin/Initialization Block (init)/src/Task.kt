class Product(val price: Double) {
    init {
        if (price < 0) {
            throw IllegalArgumentException("Price cannot be negative")
        }
    }
}

// Приклад використання
fun main() {
    val product1 = Product(100.0)   // працює нормально
    val product2 = Product(-50.0)   // кине IllegalArgumentException
}