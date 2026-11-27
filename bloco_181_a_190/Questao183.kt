package questao183

fun main() {
    for (a in 1..10) {
        print("Digite o número: ")
        val numero = readln().toDouble()
        println("quadrado: ${numero * numero}")
    }
}
