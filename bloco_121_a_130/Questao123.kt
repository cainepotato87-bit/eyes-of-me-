package questao123

// Classificação do triângulo quanto aos lados
fun main() {
    print("Digite o 1º lado: ")
    val a = readln().toDouble()
    print("Digite o 2º lado: ")
    val b = readln().toDouble()
    print("Digite o 3º lado: ")
    val c = readln().toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        if (a == b && a == c) {
            println("Triângulo equilátero")
        } else if (a == b || a == c || b == c) {
            println("Triângulo isósceles")
        } else {
            println("Triângulo escaleno")
        }
    } else {
        println("As medidas não formam um triângulo")
    }
}
