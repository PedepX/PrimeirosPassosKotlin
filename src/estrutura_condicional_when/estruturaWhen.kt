package estrutura_condicional_when

fun main () {
    var y = 150

    val resultado = when(y) {
        in 1..100 -> "Entre 1 a 100"
        in 101..150 -> "Entre 101 e 150"
        else -> "Não está em nenhum valor intervalo observado"
    }

    println(resultado);
}