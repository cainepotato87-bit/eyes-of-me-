package questao019

import java.util.Locale
import kotlin.math.*

// realint do livro: arredonda para o inteiro mais próximo (empate vai para o par).
fun realint(x: Double): Int = round(x).toInt()

fun formatar(x: Double, casas: Int): String = String.format(Locale.US, "%.${casas}f", x)

fun main() {
    println("raiz: ${sqrt(64.0)}")
    println("raiz com exp e log e realint: ${realint(exp(1.0 / 2 * ln(64.0)))}")
    println("raiz com exp e log sem realint: ${exp(1.0 / 2 * ln(64.0))}")
    println(formatar(sin(45 * PI / 180) + 0.0001, 3))
    println("potencia com exp e log e formatar: ${formatar(exp(3 * ln(8.0)) + 0.001, 3)}")
    println("potencia com exp e log sem formatar: ${exp(3 * ln(8.0))}")
    println("potencia com pow e formatar: ${formatar(8.0.pow(3), 3)}")
    println("raiz cubica: ${exp(1.0 / 3 * ln(8.0))}")
    println("absoluto: ${abs(-8)}")
    println("absoluto: ${abs(8)}")
    println("convertendo para inteiro 5.5: ${realint(5.5)}")
    println("convertendo para inteiro 6.5: ${realint(6.5)}")
    println("convertendo para inteiro 6.5 + 0.0001: ${realint(6.5 + 0.0001)}")
    println("convertendo para inteiro 5.45: ${realint(5.45)}")
    println("convertendo para inteiro 5.51: ${realint(5.51)}")
    println("convertendo para real 87: ${87.toDouble()}")
    println("convertendo para int 3/4: ${realint(3 / 4.0)}")
}
