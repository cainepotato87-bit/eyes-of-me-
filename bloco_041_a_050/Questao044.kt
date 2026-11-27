package questao044

import kotlin.math.ln

// Mudança de base: log_b(x) = ln(x) / ln(b)
fun main() {
    print("Entre com o logaritmando: ")
    val num = readln().toDouble()
    print("Entre com a base: ")
    val base = readln().toDouble()
    val logaritmo = ln(num) / ln(base)
    println("O logaritmo de $num na base $base é: $logaritmo")
}
