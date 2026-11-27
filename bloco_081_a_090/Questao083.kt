package questao083

// Positivo: imprime o inverso. Caso contrário: imprime o valor absoluto.
import kotlin.math.abs

fun main() {
    print("Digite o número: ")
    val numero = readln().toDouble()
    if (numero > 0) {
        println("inverso: ${1 / numero}")
    } else {
        println("absoluto: ${abs(numero)}")
    }
}
