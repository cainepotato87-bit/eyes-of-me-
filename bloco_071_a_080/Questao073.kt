package questao073

import kotlin.math.roundToInt

// Para números positivos, toInt() devolve a parte inteira.
fun main() {
    print("Entre com um número com parte fracionária: ")
    val num = readln().toDouble()
    val parteInteira = num.toInt()
    val parteFracionaria = num - parteInteira
    val arredondado = num.roundToInt()
    println("parte inteira: $parteInteira")
    println("parte fracionária: ${"%.3f".format(parteFracionaria)}")
    println("número arredondado: $arredondado")
}
