package questao095

fun main() {
    print("Digite o número: ")
    val numero = readln().toInt()
    if (numero % 5 == 0) {
        println("é divisível por 5")
    } else {
        println("não é divisível por 5")
    }
}
