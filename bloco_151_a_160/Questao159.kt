package questao159

import kotlin.math.sqrt

// f(x) = (5x + 3) / raiz(x² - 16), definida para x > 4 ou x < -4
fun main() {
    print("Digite o valor de x: ")
    val x = readln().toDouble()
    if (x > 4 || x < -4) {
        println("f(x) = ${(5 * x + 3) / sqrt(x * x - 16)}")
    } else {
        println("NÃO PODE SER FEITA")
    }
}
