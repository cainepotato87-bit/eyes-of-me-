package questao185

import kotlin.math.sqrt

fun main() {
    for (a in 1..15) {
        print("Digite o número: ")
        val numero = readln().toDouble()
        if (numero >= 0) {
            println("raiz: ${sqrt(numero)}")
        } else {
            println("Não faço raiz de número negativo")
        }
    }
}
