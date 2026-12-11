import java.util.Scanner

fun main () {
    println("Digite o seu nome: ")

    var nome = readln();

    println("Nome: $nome");

    println("Informe a sua idade: ");

    val reader = Scanner(System.`in`);

    var idade = reader.nextInt();

    println("Nome: $nome \nIdade: $idade");
}