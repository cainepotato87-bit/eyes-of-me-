package questao079

import kotlin.math.pow

// valor acumulado = P * ((1 + i)^n - 1) / i
fun main() {
    print("Digite o valor da aplicação: ")
    val p = readln().toDouble()
    print("Digite a taxa (0 a 1): ")
    val i = readln().toDouble()
    print("Digite o número de meses: ")
    val n = readln().toInt()
    val va = p * ((1 + i).pow(n) - 1) / i
    println("O valor acumulado: $va")
}
