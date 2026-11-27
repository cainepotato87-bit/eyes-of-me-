package questao145

// Recibo de empréstimo: professor 10 dias, aluno 3 dias
fun main() {
    print("Digite o nome do livro: ")
    val livro = readln()
    print("Digite o tipo de usuário (professor/aluno): ")
    val tipo = readln().trim()
    val dias = if (tipo.lowercase() == "professor") {
        10
    } else if (tipo.lowercase() == "aluno") {
        3
    } else {
        0
    }
    if (dias == 0) {
        println("Tipo de usuário desconhecido")
    } else {
        println("Nome do livro: $livro")
        println("Tipo de usuário: $tipo")
        println("Total de dias: $dias")
    }
}
