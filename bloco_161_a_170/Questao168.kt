package questao168

// Diagonal principal: a linha L começa com L - 1 tabulações
fun main() {
    println("DIAGONAL PRINCIPAL")
    for (l in 1..10) {
        for (t in 1 until l) {
            print("\t")
        }
        println("$l-$l")
    }
}
