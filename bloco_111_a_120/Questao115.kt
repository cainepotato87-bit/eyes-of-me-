package questao115

import kotlin.math.sqrt

// Raiz quadrada do maior e quadrado do menor
fun main() {
    print("Digite o valor de x: ")
    val x = readln().toDouble()
    print("Digite o valor de y: ")
    val y = readln().toDouble()
    if (x > y) {
        println("raiz do maior: ${sqrt(x)}")
        println("quadrado do menor: ${y * y}")
    } else if (y > x) {
        println("raiz do maior: ${sqrt(y)}")
        println("quadrado do menor: ${x * x}")
    } else {
        println("números iguais")
    }
}
