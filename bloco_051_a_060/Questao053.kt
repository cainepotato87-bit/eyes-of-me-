package questao053

import kotlin.math.sqrt

// Diagonal do paralelepípedo = raiz(a² + b² + c²)
fun main() {
    print("Entre com a base: ")
    val a = readln().toDouble()
    print("Entre com a altura: ")
    val b = readln().toDouble()
    print("Entre com a profundidade: ")
    val c = readln().toDouble()
    val diagonal = sqrt(a * a + b * b + c * c)
    println("diagonal: $diagonal")
}
