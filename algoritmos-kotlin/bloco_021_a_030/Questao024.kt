package questao024

// Outra forma: a / 10 % 10
fun main() {
    print("Digite número de três casas: ")
    val a = readln().toInt()
    val d = a / 10 % 10
    println("algarismo da casa das dezenas: $d")
}
