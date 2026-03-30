fun volume(length: Int, width: Int = length, height: Int = length): Int {
    return length * width * height
}

// Приклади використання:
fun main() {
    println(volume(3))
    println(volume(2, 3, 4))
    println(volume(5, 2))
}