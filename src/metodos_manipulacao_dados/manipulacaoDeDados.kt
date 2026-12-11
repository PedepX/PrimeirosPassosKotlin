package metodos_manipulacao_dados

data class Pessoa(val nomeCompleto: String,
                  val email: String,
                  val cidade: String)

val pessoas = listOf(
    Pessoa(nomeCompleto = "Pedro", email = "xxxx@gmail.com", cidade = "Salvador"),
    Pessoa(nomeCompleto = "Mariana", email = "mariana.costa@outlook.com", cidade = "Camaçari"),
    Pessoa(nomeCompleto = "Lucas", email = "lucas.almeida@gmail.com", cidade = "Feira de Santana"),
    Pessoa(nomeCompleto = "Beatriz", email = "bia.lima@yahoo.com.br", cidade = "Lauro de Freitas"),
    Pessoa(nomeCompleto = "Gabriel", email = "gabriel.rocha@gmail.com", cidade = "Vitória da Conquista"),
    Pessoa(nomeCompleto = "Camila", email = "camila.mendes@hotmail.com", cidade = "Ilhéus"),
    Pessoa(nomeCompleto = "Rafael", email = "rafael.pereira@gmail.com", cidade = "São Paulo"),
    Pessoa(nomeCompleto = "Juliana", email = "juliana.cardoso@gmail.com", cidade = "Recife"),
    Pessoa(nomeCompleto = "Thiago", email = "thiago.gomes@outlook.com", cidade = "Belo Horizonte"),
    Pessoa(nomeCompleto = "Larissa", email = "larissa.dias@gmail.com", cidade = "Curitiba")
)


fun main () {
    println(pessoas[0].nomeCompleto);
    println(pessoas[0].email);
    println(pessoas[0].cidade);

    //Método MAP
    //print(pessoas.map {a -> a.nomeCompleto});
    //print(pessoas.map {a -> a.cidade});

    println(pessoas.map { a ->
        if (a.cidade == "Camaçari") "Camaçariense" else "blé"
    })

    //Retorna a quantidade de elementos de uma lista/vetor/array
    println(pessoas.count());

    // Find - Retorna um resultado com base em uma busca (filtro)
    println(pessoas.find {pessoa -> pessoa.cidade == "Salvador"})

    val listOfNumbers = listOf(10, 20, 30, 40, 50, 60, 70, 80, 90, 100)

    //all - Retorna todos os valores que correspondem ao que vc procura

    println(listOfNumbers.all {num -> num != 0 });

    //none - Verifica se nenhuma correspondência se encaixa

    println(listOfNumbers.none { num -> num < 10})

    //forEach

    println(pessoas.forEach{(nomeCompleto, email) -> println("Nome: $nomeCompleto, Email: $email");})

    //any - Retorna true se encontra pelo menos um elemento que corresponda ao que você quer
    println(listOfNumbers.any {num -> num == -90})

    val grade = listOf(4, 5, 6, 7)


   val result =  grade.map {
        when {
            it >= 7 -> "Aprovado"
            it < 7 && it != 0 -> "Reprovado"
            else -> "Inválido"
        }
    }
    println(result)
}