package questao050

import kotlin.math.sqrt

fun main() {
    print("Digite a base: ")
    val base = readln().toDouble()
    print("Digite a altura: ")
    val altura = readln().toDouble()
    val perimetro = 2 * (base + altura)
    val area = base * altura
    val diagonal = sqrt(base * base + altura * altura)
    println("perímetro = $perimetro")
    println("área = $area")
    println("diagonal = $diagonal")
}
