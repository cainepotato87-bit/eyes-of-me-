package questao085

// Maior entre três números usando if aninhado
fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    print("Digite o 3º número: ")
    val c = readln().toDouble()

    val max: Double
    if (a > b) {
        max = if (a > c) a else c
    } else {
        max = if (b > c) b else c
    }
    println("O maior é: $max")
}
