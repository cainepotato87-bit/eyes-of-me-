package questao042

import kotlin.math.*

fun main() {
    print("Digite um ângulo em graus: ")
    val angulo = readln().toDouble()
    val rang = angulo * PI / 180
    println("seno: ${sin(rang)}")
    println("co-seno: ${cos(rang)}")
    println("tangente: ${tan(rang)}")
    println("co-secante: ${1 / sin(rang)}")
    println("secante: ${1 / cos(rang)}")
    println("cotangente: ${1 / tan(rang)}")
}
