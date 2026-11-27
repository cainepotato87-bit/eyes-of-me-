package questao043

import kotlin.math.ln

// log10(x) = ln(x) / ln(10)
fun main() {
    print("Entre com o logaritmando: ")
    val num = readln().toDouble()
    val logaritmo = ln(num) / ln(10.0)
    println("logaritmo: $logaritmo")
}
