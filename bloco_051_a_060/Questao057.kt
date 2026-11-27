package questao057

import kotlin.math.roundToInt

fun main() {
    print("Digite a PR1: ")
    val pr1 = readln().toDouble()
    print("Digite a PR2: ")
    val pr2 = readln().toDouble()
    val mf = (pr1 + pr2) / 2
    println("média truncada = ${mf.toInt()}")
    println("média arredondada = ${mf.roundToInt()}")
}
