package questao184

import kotlin.math.ln

// Logaritmo na base 10 de 8 números (só números positivos)
fun main() {
    for (a in 1..8) {
        print("Digite o número: ")
        val numero = readln().toDouble()
        if (numero > 0) {
            println("logaritmo: ${ln(numero) / ln(10.0)}")
        } else {
            println("Não faço logaritmo de número negativo ou zero")
        }
    }
}
