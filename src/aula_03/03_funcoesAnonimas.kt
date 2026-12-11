package aula_03

//Funções anônimas não precisam ser criadas utilizando a palavra-chave fun
//Você só irá utilizar funções anônimas em cenários específicos
val funSum = {x: Int, y: Int -> x + y};

fun main () {
    println(funSum(44,55));
}
