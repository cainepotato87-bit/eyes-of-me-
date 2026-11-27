package questao021

import kotlin.math.pow

// Atenção: no livro, % tem precedência MAIOR que * e /.
// Em Kotlin, *, / e % têm a MESMA precedência (esquerda para direita).
fun main() {
    println("TESTANDO HIERARQUIA\n")
    println("12 + 5 / 2 é igual a: ${12 + 5 / 2.0}")
    println("É DIFERENTE de (12 + 5) / 2, que é igual a: ${(12 + 5) / 2.0}")

    println("\n64 ** 1 / 4 é igual a: ${64.0.pow(1) / 4}")
    println("É DIFERENTE de 64 ** (1/4), que é igual a: ${64.0.pow(1.0 / 4)}")

    println("\n3 * 7 % 5 em Kotlin é igual a: ${3 * 7 % 5} (esquerda para direita)")
    println("Para ter a ordem do livro, use parênteses: 3 * (7 % 5) = ${3 * (7 % 5)}")

    println("\n3 * 7 / 5 (divisão inteira, o 'div' do livro) é igual a: ${3 * 7 / 5}")
    println("É IGUAL a (3 * 7) / 5: ${(3 * 7) / 5}")
}
