package questao195

// Soma dos pares entre 25 e 200 (de 26 até 198)
fun main() {
    var soma = 0
    for (i in 26..198 step 2) {
        soma += i
    }
    println("Soma dos pares entre 25 e 200: $soma")
}
