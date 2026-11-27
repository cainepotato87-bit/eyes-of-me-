package questao124

// Classificação do triângulo quanto aos ângulos: compara o quadrado do maior lado
// com a soma dos quadrados dos outros dois.
fun main() {
    print("Digite o 1º lado: ")
    val a = readln().toDouble()
    print("Digite o 2º lado: ")
    val b = readln().toDouble()
    print("Digite o 3º lado: ")
    val c = readln().toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        val maior: Double
        val lados: Double
        if (a > b && a > c) {
            maior = a * a; lados = b * b + c * c
        } else if (b > c) {
            maior = b * b; lados = a * a + c * c
        } else {
            maior = c * c; lados = a * a + b * b
        }
        if (maior == lados) {
            println("Triângulo retângulo")
        } else if (maior > lados) {
            println("Triângulo obtusângulo")
        } else {
            println("Triângulo acutângulo")
        }
    } else {
        println("As medidas não formam um triângulo")
    }
}
