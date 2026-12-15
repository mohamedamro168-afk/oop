package androide
fun main() {
    val acc = BankAccount("ACC-101", 1000.0)
    acc.deposit(500.0)
    acc.withdraw(400.0)
    acc.withdraw(2000.0)
}
class BankAccount(val accountID: String, var balance: Double) {

    init {
        println("Account $accountID created with balance: ${balance.toInt()}")
    }

    constructor() : this("", 0.0)

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${amount.toInt()} -> New balance: ${balance.toInt()}")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdrew ${amount.toInt()} -> New balance: ${balance.toInt()}")
        } else {
            println("Error: Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}