package questao045

import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
    print("Digite o número: ")
    val num = readln().toDouble()
    val quad = num.pow(2)
    val raizQuad = sqrt(num)
    println("número: $num")
    println("quadrado: $quad")
    println("raiz quadrada: $raizQuad")
}
