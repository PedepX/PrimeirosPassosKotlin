package aula_03

fun sum(a: Int, b: Int): Int = a + b

fun subtract(a: Int, b: Int): Int = a - b

fun multiply(a: Int, b: Int) = a * b

fun divide(a: Double, b: Double): Double? = if (b == 0.0) null else a / b

fun main () {
    println("Total soma: ${sum(a = 55, b = 72)}")
    println("Total subtração: ${subtract(a = 55, b = 72)}")
    println("Total multiplicação: ${multiply(a = 5, b = 72)}")
    // Divisão formatada para retornar o resultado somente com 2 casas decimais após a virgula
    println("Total divisão: ${"%.2f".format(divide(a = 52.2, b = 5.5))}")

    // Divisão impossível
    print(divide(a = 5.2, b = 0.0));
}