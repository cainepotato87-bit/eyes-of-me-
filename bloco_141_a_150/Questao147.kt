package questao147

// Calorias da refeição: prato + sobremesa + bebida
fun main() {
    var calorias = 0

    print("Prato: 1-Vegetariano 2-Peixe 3-Frango 4-Carne: ")
    calorias += when (readln().toInt()) {
        1 -> 180
        2 -> 230
        3 -> 250
        4 -> 350
        else -> 0
    }

    print("Sobremesa: 1-Abacaxi 2-Sorvete diet 3-Mousse diet 4-Mousse de chocolate: ")
    calorias += when (readln().toInt()) {
        1 -> 75
        2 -> 110
        3 -> 170
        4 -> 200
        else -> 0
    }

    print("Bebida: 1-Chá 2-Suco de laranja 3-Suco de melão 4-Refrigerante diet: ")
    calorias += when (readln().toInt()) {
        1 -> 20
        2 -> 70
        3 -> 100
        4 -> 65
        else -> 0
    }

    println("Total de calorias: $calorias")
}
