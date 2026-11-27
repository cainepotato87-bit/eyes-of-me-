package questao058

import kotlin.math.ln

// x = xnum1 + xnum2 / (xnum3 + xnum1) + 2 * (xnum1 - xnum2) + log2(64)
fun main() {
    print("Entrar com 1º valor: ")
    val xnum1 = readln().toDouble()
    print("Entrar com 2º valor: ")
    val xnum2 = readln().toDouble()
    print("Entrar com 3º valor: ")
    val xnum3 = readln().toDouble()
    val x = xnum1 + xnum2 / (xnum3 + xnum1) + 2 * (xnum1 - xnum2) + ln(64.0) / ln(2.0)
    println("X = $x")
}
