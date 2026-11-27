package questao022

import kotlin.math.roundToInt

fun main() {
    println("TESTANDO HIERARQUIA")

    // No livro, 18 / 6 % 2 dá Infinity porque % é executado primeiro (6 % 2 = 0).
    // Em Kotlin a conta vai da esquerda para a direita: (18 / 6) % 2.
    println("\n18 / 6 % 2 em Kotlin é: ${18 / 6 % 2}")
    println("18.0 / (6 % 2) força a ordem do livro: ${18.0 / (6 % 2)}")

    println("\n20 / 4 / 2 é: ${20 / 4 / 2}")
    println("(20 / 4) / 2 é: ${(20 / 4) / 2}")
    println("30 / 4 / 2 com inteiros é: ${30 / 4 / 2} (o livro usa / real e arredonda: ${(30 / 4.0 / 2).roundToInt()})")

    println("\n7 div 4: ${7 / 4}")
    println("7. div 4 (real arredondado): ${(7.0 / 4).roundToInt()}")
    println("6 div 4: ${6 / 4}")
    println("6. div 4 (real arredondado): ${(6.0 / 4).roundToInt()}")
}
