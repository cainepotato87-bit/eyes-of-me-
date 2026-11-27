package questao144

// Crédito especial conforme o saldo médio
fun main() {
    print("Digite o saldo médio: ")
    val saldoMedio = readln().toDouble()
    val credito = if (saldoMedio < 501) {
        0.0
    } else if (saldoMedio < 1001) {
        saldoMedio * 0.3
    } else if (saldoMedio < 3001) {
        saldoMedio * 0.4
    } else {
        saldoMedio * 0.5
    }
    if (credito != 0.0) {
        println("Como seu saldo era de $saldoMedio, seu crédito será de $credito")
    } else {
        println("Como seu saldo era de $saldoMedio, você não terá nenhum crédito")
    }
}
