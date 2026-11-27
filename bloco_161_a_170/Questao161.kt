package questao161

// Cinco números: imprime o quadrado de cada um (for com contador)
fun main() {
    for (c in 1..5) {
        print("número: ")
        val num = readln().toDouble()
        println("quadrado: ${num * num}")
    }
}
