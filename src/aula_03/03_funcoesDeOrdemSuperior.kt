package aula_03

//Funções de ordem superior ou Higher Order Functions
//São funções que podem ser passadas como parâmetros de outras funções
fun sum2(a: Number, b: Number): Double = a.toDouble() + b.toDouble()

fun subtract2(a: Number, b: Number): Double = a.toDouble() - b.toDouble()

fun multiply2(a: Number, b: Number): Double = a.toDouble() * b.toDouble()

fun divide2(a: Number, b: Number): Double = if (b.toDouble() == 0.0) 0.0 else a.toDouble() / b.toDouble()

fun mathOperation(a: Number, b: Number, operation: (a: Number, b: Number) -> Double ): Double {
    return operation(a,  b);
}

fun main() {
    println("Operação soma: ${mathOperation(a = 55, b = 22, operation = ::sum2)}")
    println("Operação subtração: ${mathOperation(920,520, ::subtract2)}")
    println("Operação multiplicação: ${mathOperation(73, 42, ::multiply2)}")
    println("Operação divisão: ${"%.2f".format(mathOperation(55.2, 4.2, ::divide2))}")

    println("Operação divisão inválida: ${mathOperation(55.2, 0.0, ::divide2)}")

}