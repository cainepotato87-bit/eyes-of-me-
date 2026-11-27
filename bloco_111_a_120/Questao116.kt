package questao116

// Maior de três números com if aninhado
fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    print("Digite o 3º número: ")
    val c = readln().toDouble()
    if (a > b) {
        if (a > c) {
            println("maior: $a")
        } else {
            println("maior: $c")
        }
    } else {
        if (b > c) {
            println("maior: $b")
        } else {
            println("maior: $c")
        }
    }
}
