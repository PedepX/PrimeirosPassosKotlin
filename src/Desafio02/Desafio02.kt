package Desafio02

fun main() {
    val veiculos = listOf("JPQ-9398", "JLD-0427", "JOX-5464")
    val horas = listOf(1, 2, 3)

    for (veiculo in veiculos.indices) {
        if (horas[veiculo] <= 0) {
            println("${veiculos[veiculo]}: Tempo inválido! O mínimo é 1 hora.")
        } else {
            val total = 10.0 + (horas[veiculo] - 1) * 4.0
            println("${veiculos[veiculo]} (${horas[veiculo]}h): R$ ${"%.2f".format(total)}")
        }
    }
}