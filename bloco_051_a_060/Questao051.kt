package questao051

import kotlin.math.PI

fun main() {
    print("Digite o raio: ")
    val raio = readln().toDouble()
    val perimetro = 2 * PI * raio
    val area = PI * raio * raio
    println("perímetro: $perimetro")
    println("área: $area")
}
