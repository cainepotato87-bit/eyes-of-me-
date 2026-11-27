package questao020

// Funções de String do livro e seus equivalentes em Kotlin.
// Atenção: c[3] exige palavra com pelo menos 4 letras.
fun main() {
    print("digite palavra 1: ")
    val c = readln()
    print("digite palavra 2: ")
    val c1 = readln()

    println("tamanho da 1 palavra: ${c.length}")
    println("concatenando sem armazenar: ${c + c1}")
    val d = c
    println("conteúdo de d (copiado de c): $d")
    val d1 = c + c1
    println("concatenação com armazenamento: $d1")
    println("primeiro caractere: ${c.first()}")
    println("último caractere: ${c.last()}")
    println("todos menos o primeiro: ${c.drop(1)}")
    println("o terceiro elemento (índice 3 = 4º caractere): ${c[3]}")
    println("os três primeiros elementos: ${c.take(3)}")
    println("os três últimos elementos: ${c.takeLast(3)}")
}
