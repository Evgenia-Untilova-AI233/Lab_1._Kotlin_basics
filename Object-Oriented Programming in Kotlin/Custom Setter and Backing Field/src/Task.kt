class BankAccount {
    var balance: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
            // якщо value < 0 — нічого не робимо, старе значення зберігається
        }
}