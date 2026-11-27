package questao077

import kotlin.math.pow

fun main() {
    print("Digite o 1º número: ")
    val a = readln().toDouble()
    print("Digite o 2º número: ")
    val b = readln().toDouble()
    val quadradoDaDiferenca = (a - b).pow(2)
    val diferencaDosQuadrados = a.pow(2) - b.pow(2)
    println("o quadrado da diferença = $quadradoDaDiferenca")
    println("diferença dos quadrados = $diferencaDosQuadrados")
}
