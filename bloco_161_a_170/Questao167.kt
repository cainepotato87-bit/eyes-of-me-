package questao167

// Elementos acima da diagonal principal
fun main() {
    println("ACIMA DA DIAGONAL PRINCIPAL")
    for (l in 1..9) {
        for (t in 1..l) {
            print("\t")
        }
        for (c in l + 1..10) {
            print("$l-$c\t")
        }
        println()
    }
}
