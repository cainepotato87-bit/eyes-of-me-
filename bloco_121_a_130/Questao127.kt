package questao127

// Média 7 ou mais: aprovado; menor que 3: reprovado; demais: prova final
fun main() {
    print("Digite o nome: ")
    val nome = readln()
    print("Digite a 1ª nota: ")
    val nota1 = readln().toDouble()
    print("Digite a 2ª nota: ")
    val nota2 = readln().toDouble()
    val media = (nota1 + nota2) / 2
    println("nome: $nome | PR1: $nota1 | PR2: $nota2 | média: $media")
    if (media >= 7) {
        println("Aprovado")
    } else if (media < 3) {
        println("Reprovado")
    } else {
        println("Em prova final")
    }
}
