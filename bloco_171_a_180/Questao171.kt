package questao171

// Diagonal secundária: soma das posições = 11
fun main() {
    println("DIAGONAL SECUNDÁRIA")
    for (l in 1..10) {
        for (t in 10 - l downTo 1) {
            print("\t")
        }
        println("$l-${11 - l}")
    }
}
