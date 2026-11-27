package questao106

fun main() {
    print("Digite o nome: ")
    val nome = readln()
    val letra = nome.first()
    if (letra == 'A' || letra == 'a') {
        println(nome)
    }
}
