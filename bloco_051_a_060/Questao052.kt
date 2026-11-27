package questao052

import kotlin.math.sqrt

fun main() {
    print("Digite o lado do quadrado: ")
    val lado = readln().toDouble()
    val perimetro = 4 * lado
    val area = lado * lado
    val diagonal = lado * sqrt(2.0)
    println("perímetro: $perimetro")
    println("área: $area")
    println("diagonal: $diagonal")
}
