package questao065

import kotlin.math.PI

// volume = pi * R² * altura
fun main() {
    print("Digite a altura da lata: ")
    val altura = readln().toDouble()
    print("Digite o raio da lata: ")
    val raio = readln().toDouble()
    val volume = PI * raio * raio * altura
    println("O volume da lata é = $volume")
}
