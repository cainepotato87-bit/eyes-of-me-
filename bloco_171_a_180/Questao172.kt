package questao172

// Abaixo da diagonal secundária
fun main() {
    println("ABAIXO DA DIAGONAL SECUNDÁRIA")
    for (l in 2..10) {
        for (t in 11 - l downTo 1) {
            print("\t")
        }
        for (c in 12 - l..10) {
            print("$l-$c\t")
        }
        println()
    }
}
