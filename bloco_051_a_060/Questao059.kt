package questao059

import kotlin.math.sqrt

fun main() {
    print("Entrar com o 1º cateto: ")
    val b = readln().toDouble()
    print("Entrar com o 2º cateto: ")
    val c = readln().toDouble()
    val a = sqrt(b * b + c * c)
    println("A hipotenusa é: $a")
}
