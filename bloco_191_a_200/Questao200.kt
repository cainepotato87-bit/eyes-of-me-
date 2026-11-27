package questao200

// Múltiplos de um número no intervalo aberto (sem incluir os limites)
fun main() {
    print("Limite inferior: ")
    val ini = readln().toInt()
    print("Limite superior: ")
    val fim = readln().toInt()
    print("Número: ")
    val num = readln().toInt()
    val primeiro = ini + (num - ini % num)   // primeiro múltiplo maior que ini
    var i = primeiro
    while (i < fim) {
        print("$i ")
        i += num
    }
    println()
}
