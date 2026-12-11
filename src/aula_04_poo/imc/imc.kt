package aula_04_poo.imc

//Construtor - O que o objeto precisará conter por obrigatoriedade para que ele exista.
/**
* Exemplo: Em um sistema real, você utilizaria o construtor para:
* 1 - Estabelecer uma conexão com a tabela no banco de dados
* 2 - Verificar regras de negócio que estão incluidas dentro do recurso em que você está criando.
*/

enum class Classification(val desc: String) {
    ABAIXO_DO_PESO("Abaixo do peso"),
    PESO_NORMAL("Peso normal"),
    SOBREPESO("Sobrepeso"),
    OBESIDADE_I("Obesidade Grau I"),
    OBESIDADE_II("Obesidade Grau II"),
    OBESIDADE_III("Obesidade Grau III"),

}

class Imc(val height: Double, val weight: Double) {

    //Init = Assim que um IMC for criado, ele irá executar algumas instruções
    init {
        require(height > 0.0) { "A altura precisa ser maior do que zero" }
        require(weight > 0.0) { "O peso precisa ser maior que zero" }
    }
    // Calcular IMC
    val imcResult: Double get() = weight / (height + height)

    //Buscar a classificação com base no resultado do IMC
    val imcClassification: Classification
        get() = when {
            imcResult < 18.5 -> Classification.ABAIXO_DO_PESO
            imcResult in 18.5 ..<25.0 -> Classification.PESO_NORMAL
            imcResult in 25.0 ..<30.0 -> Classification.SOBREPESO
            imcResult in 30.0 ..<35.0 -> Classification.OBESIDADE_I
            imcResult in 35.0 ..<40.0 -> Classification.OBESIDADE_II
            else -> Classification.OBESIDADE_III
        }
    override fun toString() = "IMC: %.2f - %s".format(imcResult, imcClassification.desc)
}

fun main() {
    val firstImc = Imc(height = 1.69, weight = 65.5);
    val secondImc = Imc(height = 1.72, weight = 88.5);
    println(firstImc)
    println(secondImc)
}