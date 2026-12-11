package aula_04_poo

class Car {
    // Propriedades
    var color: String = "" //Cor
    var model: String = "" //Modelo
    var brand: String = "" //Marca
    var year: Int = 0;
}
fun main () {
    //Instância = Criar um Objeto
    val car1 = Car();
    car1.color = "Black"
    car1.model = "Uno"
    car1.brand = "Fiat"
    car1.year = 1983

    println("Modelo: ${car1.model} \nMarca: ${car1.brand} \n" + "Cor: ${car1.color}\nAno: ${car1.year}")
}