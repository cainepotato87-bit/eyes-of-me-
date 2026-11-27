package questao091

fun main() {
    print("Digite o 1º número: ")
    val num1 = readln().toInt()
    print("Digite o 2º número: ")
    val num2 = readln().toInt()
    val soma = num1 + num2
    if (soma > 10) {
        println("soma: $soma")
    }
}
