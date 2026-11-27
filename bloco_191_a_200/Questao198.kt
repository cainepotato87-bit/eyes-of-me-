package questao198

// Números naturais no intervalo fechado
fun main() {
    print("Limite inferior: ")
    val ini = readln().toInt()
    print("Limite superior: ")
    val fim = readln().toInt()
    for (i in ini..fim) {
        print("$i ")
    }
    println()
}
