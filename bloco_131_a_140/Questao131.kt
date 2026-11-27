package questao131

// Sala da prova conforme a primeira letra do nome
fun main() {
    print("Digite o nome: ")
    val nome = readln().trim()
    val letra = nome.firstOrNull()?.uppercaseChar()
    if (letra != null && letra in 'A'..'K') {
        println("$nome sala: 101")
    } else if (letra != null && letra in 'L'..'N') {
        println("$nome sala: 102")
    } else if (letra != null && letra in 'O'..'Z') {
        println("$nome sala: 103")
    } else {
        println("NOME INVÁLIDO")
    }
}
