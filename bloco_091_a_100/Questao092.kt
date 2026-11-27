package questao092

fun main() {
    print("Digite o 1º número: ")
    val num1 = readln().toDouble()
    print("Digite o 2º número: ")
    val num2 = readln().toDouble()
    val soma = num1 + num2
    if (soma > 20) {
        println("soma: ${soma + 8}")
    } else {
        println("soma: ${soma - 5}")
    }
}
