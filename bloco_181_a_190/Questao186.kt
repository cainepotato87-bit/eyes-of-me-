package questao186

import kotlin.math.pow

// Cubo e raiz cúbica de quatro números
fun main() {
    for (a in 1..4) {
        print("Digite o número: ")
        val numero = readln().toDouble()
        println("cubo: ${numero * numero * numero}")
        if (numero < 0) {
            println("Não faço raiz de número negativo")
        } else {
            println("raiz cúbica: ${numero.pow(1.0 / 3)}")
        }
    }
}
