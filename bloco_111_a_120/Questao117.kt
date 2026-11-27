package questao117

// Maior de três números guardando em uma variável (menos testes)
fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    print("Digite o 3º número: ")
    val c = readln().toDouble()
    var maior = a
    if (b > maior) {
        maior = b
    }
    if (c > maior) {
        maior = c
    }
    println("maior: $maior")
}
