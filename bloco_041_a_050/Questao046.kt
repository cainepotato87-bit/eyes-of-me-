package questao046

// Reajuste de 1% = multiplicar por 1.01
fun main() {
    print("Digite o saldo: ")
    val saldo = readln().toDouble()
    val novoSaldo = saldo * 1.01
    println("Novo saldo: $novoSaldo")
}
