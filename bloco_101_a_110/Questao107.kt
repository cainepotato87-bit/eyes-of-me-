package questao107

// O nome pode ser só "JOSÉ" ou "JOSÉ" seguido de espaço e sobrenome.
fun main() {
    print("Digite o nome: ")
    val nome = readln()
    if (nome == "JOSÉ" || nome.startsWith("JOSÉ ")) {
        println(nome)
    }
}
