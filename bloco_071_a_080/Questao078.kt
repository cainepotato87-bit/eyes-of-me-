package questao078

// nd = n * (n - 3) / 2
fun main() {
    print("Digite o número de lados do polígono: ")
    val n = readln().toInt()
    val nd = n * (n - 3) / 2.0
    println("número de diagonais: $nd")
}
