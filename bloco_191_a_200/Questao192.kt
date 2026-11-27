package questao192

// Números ímpares menores que o limite
fun main() {
    print("Digite o limite superior: ")
    val num = readln().toInt()
    for (i in 1 until num step 2) {
        print("$i ")
    }
    println()
}
