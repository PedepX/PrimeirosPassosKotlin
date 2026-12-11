package aula_03

fun main () {
    val name: String = "Pedro"

    val city: String? = "Camaçari"
    print(city)

    val emailAndress: String = "contato.pedro@gmail.com"

    println(emailAndress?.length ?: null)
}