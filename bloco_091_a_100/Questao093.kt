package questao093

import kotlin.math.sqrt

fun main() {
    print("Digite o número: ")
    val numero = readln().toDouble()
    if (numero > 0) {
        println("raiz: ${sqrt(numero)}")
    } else if (numero < 0) {
        println("quadrado: ${numero * numero}")
    }
}
