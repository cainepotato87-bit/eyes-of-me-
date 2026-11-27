package questao096

fun main() {
    print("Digite o número: ")
    val numero = readln().toInt()
    // também poderia testar numero % 21 == 0
    if (numero % 3 == 0 && numero % 7 == 0) {
        println("divisível por 3 e por 7")
    } else {
        println("não é divisível por 3 e por 7")
    }
}
