package questao170

// Acima da diagonal secundária
fun main() {
    println("ACIMA DA DIAGONAL SECUNDÁRIA")
    for (l in 1..9) {
        for (c in 1 until 11 - l) {
            print("$l-$c\t")
        }
        println()
    }
}
