package questao049

// Funções de String do livro e seus equivalentes em Kotlin
// Atenção: nome[3] exige nome com pelo menos 4 letras.
fun main() {
    print("Entre com o nome: ")
    val nome = readln()
    println("todo nome: $nome")
    println("primeiro caractere: ${nome.first()}")
    println("último caractere: ${nome.last()}")
    println("primeiro ao terceiro caractere: ${nome.take(3)}")
    println("quarto caractere: ${nome[3]}")
    println("todos menos o primeiro: ${nome.drop(1)}")
    println("os dois últimos: ${nome.takeLast(2)}")
}
