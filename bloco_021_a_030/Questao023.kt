package questao023

// Algarismo das dezenas de um número de 3 casas: a % 100 / 10
fun main() {
    print("Digite número de três casas: ")
    val a = readln().toInt()
    val d = a % 100 / 10
    println("algarismo da casa das dezenas: $d")
}
