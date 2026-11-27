package questao097

fun main() {
    print("Digite o número: ")
    val numero = readln().toInt()
    if (numero % 10 == 0) {
        println("múltiplo de 10")
    } else if (numero % 2 == 0) {
        println("múltiplo de 2")
    } else if (numero % 5 == 0) {
        println("múltiplo de 5")
    } else {
        println("não é múltiplo de 2 nem de 5")
    }
}
