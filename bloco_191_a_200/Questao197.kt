package questao197

// Soma dos N primeiros ímpares (1, 3, 5, ...)
fun main() {
    print("Quantos: ")
    val num = readln().toInt()
    var soma = 0
    for (i in 1..num * 2 step 2) {
        soma += i
    }
    println(soma)
}
