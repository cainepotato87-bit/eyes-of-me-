package questao061

import kotlin.math.pow

// 5º termo de uma PG: a5 = a1 * razão^4
fun main() {
    print("Entre com o 1º termo: ")
    val termo = readln().toDouble()
    print("Entre com a razão: ")
    val razao = readln().toDouble()
    val quinto = termo * razao.pow(4)
    println("O 5º termo desta P.G. é: $quinto")
}
