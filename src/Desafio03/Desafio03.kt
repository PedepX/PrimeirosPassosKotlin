class Cliente(val nome: String, val cpf: String)

class Conta(val numero: Int, val titular: Cliente) {
    private var saldo: Double = 0.0

    fun get_saldo() = saldo

    fun depositar(valor: Double) {
        if (valor <= 0) throw Exception("Valor inválido")
        saldo += valor
    }

    fun sacar(valor: Double) {
        if (valor <= 0 || valor > saldo) throw Exception("Saque inválido")
        saldo -= valor
    }

    fun exibir_extrato() {
        println("Conta $numero | Titular: ${titular.nome} | Saldo: R$ $saldo")
    }
}

fun main() {
    // 1. Criando os 2 clientes e as 2 contas
    val conta1 = Conta(101, Cliente("Maria", "111.222.333-44"))
    val conta2 = Conta(102, Cliente("Carlos", "555.666.777-88"))

    // 2. Depositando nas duas contas
    conta1.depositar(100.0)
    conta2.depositar(250.0)

    // 3. Testando operações inválidas (Nível 2)
    try { conta1.depositar(-50.0) } catch (e: Exception) { println("Conta 1: ${e.message}") }
    try { conta2.sacar(500.0) } catch (e: Exception) { println("Conta 2: ${e.message}") }

    // 4. Sacando exatamente o saldo da conta 1 e exibindo os extratos
    conta1.sacar(100.0)

    conta1.exibir_extrato()
    conta2.exibir_extrato()
}
