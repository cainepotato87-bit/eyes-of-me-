package questao201

// Pares no intervalo aberto e o somatório
fun main() {
    print("Limite inferior: ")
    val ini = readln().toInt()
    print("Limite superior: ")
    val fim = readln().toInt()
    val primeiro = if (ini % 2 == 0) ini + 2 else ini + 1
    var soma = 0
    for (i in primeiro until fim step 2) {
        soma += i
        print("$i ")
    }
    println("\nSoma: $soma")
}
