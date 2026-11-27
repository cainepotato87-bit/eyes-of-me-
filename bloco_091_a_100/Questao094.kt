package questao094

fun main() {
    print("Digite o número: ")
    val numero = readln().toInt()
    if (numero % 3 == 0) {
        println("múltiplo de 3")
    } else {
        println("não é múltiplo de 3")
    }
}
