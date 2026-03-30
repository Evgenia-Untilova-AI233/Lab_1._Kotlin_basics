class Worker(val name: String, val hourlyRate: Int) {

    init {
        if (hourlyRate <= 0) {
            throw IllegalArgumentException("Hourly rate must be greater than 0")
        }
    }

    var hoursWorked: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
        }

    val salary: Int
        get() = hourlyRate * hoursWorked
}

// Приклад використання
fun main() {
    val worker = Worker("Ivan", 100)
    worker.hoursWorked = 40
    println("${worker.name} worked ${worker.hoursWorked} hours, salary: ${worker.salary}")
}