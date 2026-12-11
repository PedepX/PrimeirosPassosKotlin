package Desafio01

data class Produto(val nomeProdutos: String, val precoUni: Double, val quantidade: Int)

fun main() {
    val produtos = listOf(
        Produto("Arroz", 12.50, 4),
        Produto("Feijão", 8.00, 2),
        Produto("Oléo", 7.50, 3)
    )
    var soma = 0.0
    for (produto in produtos) {
        soma += produto.precoUni * produto.quantidade
    }
    println("Valor Total da Compra: R$ $soma")
}
