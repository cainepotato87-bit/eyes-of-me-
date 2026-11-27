package questao108

// Aceita JOSÉ, José ou josé como primeiro nome.
fun main() {
    print("Digite o nome: ")
    val nome = readln()
    val prenome = nome.trim().split(" ").first()
    if (prenome.lowercase() == "josé") {
        println(nome)
    }
}
