package questao169

// Abaixo da diagonal principal
fun main() {
    println("ABAIXO DA DIAGONAL PRINCIPAL")
    for (l in 2..10) {
        for (c in 1 until l) {
            print("$l-$c\t")
        }
        println()
    }
}
