package questao122

// Condição de existência: cada lado menor que a soma dos outros dois
fun main() {
    print("Digite o 1º lado: ")
    val a = readln().toDouble()
    print("Digite o 2º lado: ")
    val b = readln().toDouble()
    print("Digite o 3º lado: ")
    val c = readln().toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        println("Podem ser lados de um triângulo")
    } else {
        println("Não podem ser lados de um triângulo")
    }
}
