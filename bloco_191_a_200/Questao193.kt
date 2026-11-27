package questao193

// Os N primeiros números pares, a partir de 2
fun main() {
    print("Quantos: ")
    val num = readln().toInt()
    for (i in 2..num * 2 step 2) {
        print("$i ")
    }
    println()
}
