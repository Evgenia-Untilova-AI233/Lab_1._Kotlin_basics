// sealed class та його підкласи
sealed class NetworkResult

data class Success(val data: String) : NetworkResult()
data class Error(val errorMsg: String) : NetworkResult()

// функція обробки результату
fun processResult(result: NetworkResult): String {
    return when (result) {
        is Success -> "Дані: ${result.data}"
        is Error -> "Помилка: ${result.errorMsg}"
    }
}

// Тестовий виклик
fun main() {
    val success: NetworkResult = Success("200 OK")
    val error: NetworkResult = Error("404 Not Found")

    println(processResult(success)) // Дані: 200 OK
    println(processResult(error))   // Помилка: 404 Not Found
}