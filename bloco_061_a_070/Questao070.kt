package questao070

// Gorjeta de 10% = multiplicar por 1.1
fun main() {
    print("Entre com o valor da conta: ")
    val conta = readln().toDouble()
    val comGorjeta = conta * 1.1
    println("O valor da conta com a gorjeta será: ${"%.2f".format(comGorjeta)}")
}
