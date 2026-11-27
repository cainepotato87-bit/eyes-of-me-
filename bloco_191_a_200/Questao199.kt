package questao199

// Múltiplos de 6 no intervalo fechado: acha o primeiro múltiplo e anda de 6 em 6
fun main() {
    print("Limite inferior: ")
    val ini = readln().toInt()
    print("Limite superior: ")
    val fim = readln().toInt()
    val primeiro = if (ini % 6 == 0) ini else ini + (6 - ini % 6)
    for (i in primeiro..fim step 6) {
        print("$i ")
    }
    println()
}
